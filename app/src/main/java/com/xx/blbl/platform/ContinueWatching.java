package com.xx.blbl.platform;

import android.content.Context;
import android.content.SharedPreferences;
import com.xx.blbl.AppController;
import com.xx.blbl.model.video.VideoModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/** Resumable playback state per account: home shortcut + per-video progress cache. */
public final class ContinueWatching {
    private static final int MAX_SAVED_VIDEOS = 200;

    private ContinueWatching() {}

    private static SharedPreferences prefs() {
        return AppController.instance().getSharedPreferences("continue_watching", Context.MODE_PRIVATE);
    }

    private static String key() {
        return "video_" + AppController.state().userId;
    }

    private static String progressMapKey() {
        return "progress_map_" + AppController.state().userId;
    }

    private static String videoKey(long aid, long cid) {
        return aid + ":" + cid;
    }

    private static boolean valid(VideoModel video) {
        return video != null
                && video.getAid() > 0
                && video.getCid() > 0
                && ((video.getBvid() != null && video.getBvid().matches("BV[0-9A-Za-z]{10}"))
                        || (video.getSid() > 0 && video.getEpid() > 0));
    }

    private static JSONObject loadProgressMap() {
        try {
            String raw = prefs().getString(progressMapKey(), "");
            if (raw != null && !raw.isEmpty()) return new JSONObject(raw);
        } catch (Exception ignored) {
        }
        return new JSONObject();
    }

    private static void saveProgressMap(JSONObject map) {
        try {
            if (map.length() > MAX_SAVED_VIDEOS) {
                List<String> keys = new ArrayList<>();
                Iterator<String> it = map.keys();
                while (it.hasNext()) keys.add(it.next());
                keys.sort(
                        (a, b) -> {
                            JSONObject oa = map.optJSONObject(a);
                            JSONObject ob = map.optJSONObject(b);
                            long ta = oa == null ? 0L : oa.optLong("t", 0L);
                            long tb = ob == null ? 0L : ob.optLong("t", 0L);
                            return Long.compare(ta, tb);
                        });
                int removeCount = map.length() - MAX_SAVED_VIDEOS;
                for (int i = 0; i < removeCount && i < keys.size(); i++) {
                    map.remove(keys.get(i));
                }
            }
            prefs().edit().putString(progressMapKey(), map.toString()).apply();
        } catch (Exception ignored) {
        }
    }

    public static long loadProgress(long aid, long cid) {
        if (aid <= 0 || cid <= 0) return 0L;
        try {
            JSONObject entry = loadProgressMap().optJSONObject(videoKey(aid, cid));
            if (entry != null) {
                long p = entry.optLong("p", 0L);
                if (p >= 3000L) return p;
            }
            VideoModel latest = load();
            if (latest != null
                    && latest.getAid() == aid
                    && latest.getCid() == cid
                    && latest.getProgress() >= 3000L) {
                return latest.getProgress();
            }
        } catch (Exception ignored) {
        }
        return 0L;
    }

    public static void clearProgress(long aid, long cid) {
        if (aid <= 0 || cid <= 0) return;
        try {
            JSONObject map = loadProgressMap();
            if (map.has(videoKey(aid, cid))) {
                map.remove(videoKey(aid, cid));
                saveProgressMap(map);
            }
            VideoModel previous = load();
            if (previous != null && previous.getAid() == aid && previous.getCid() == cid) {
                prefs().edit().remove(key()).apply();
            }
        } catch (Exception ignored) {
        }
    }

    public static void save(VideoModel video, long positionMs, long durationMs) {
        if (video == null || video.getAid() <= 0 || video.getCid() <= 0 || positionMs < 3000) {
            return;
        }
        if (durationMs > 0 && positionMs >= durationMs - 5000) {
            clearProgress(video.getAid(), video.getCid());
            return;
        }
        try {
            JSONObject map = loadProgressMap();
            JSONObject entry = new JSONObject();
            entry.put("p", positionMs).put("t", System.currentTimeMillis());
            map.put(videoKey(video.getAid(), video.getCid()), entry);
            saveProgressMap(map);
        } catch (Exception ignored) {
        }
        if (!valid(video)) return;
        try {
            JSONObject value = new JSONObject();
            value.put("aid", video.getAid())
                    .put("cid", video.getCid())
                    .put("sid", video.getSid())
                    .put("epid", video.getEpid())
                    .put("bvid", video.getBvid())
                    .put("title", video.getTitle())
                    .put("pic", video.getPic())
                    .put("duration", video.getDuration())
                    .put("progress", positionMs);
            prefs().edit().putString(key(), value.toString()).apply();
        } catch (Exception ignored) { /* Playback must remain independent of local history. */ }
    }

    public static VideoModel load() {
        try {
            JSONObject value = new JSONObject(prefs().getString(key(), ""));
            VideoModel video = new VideoModel();
            video.setAid(value.getLong("aid"));
            video.setCid(value.getLong("cid"));
            video.setSid(value.optLong("sid"));
            video.setEpid(value.optLong("epid"));
            video.setBvid(value.getString("bvid"));
            video.setTitle(value.getString("title"));
            video.setPic(value.optString("pic"));
            video.setDuration(value.optLong("duration"));
            video.setProgress(value.getLong("progress"));
            return valid(video) && video.getProgress() >= 3000 ? video : null;
        } catch (Exception ignored) {
            return null;
        }
    }
}
