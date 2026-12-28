package com.xx.blbl.playback;

import android.content.Context;
import android.text.TextUtils;

import com.xx.blbl.AppController;
import com.xx.blbl.R;
import com.xx.blbl.model.ContinuationPlayEnum;
import com.xx.blbl.model.episode.EpisodeModel;
import com.xx.blbl.model.live.LiveQuality;
import com.xx.blbl.model.player.DashInfoModel;
import com.xx.blbl.model.player.DashMediaModel;
import com.xx.blbl.model.player.DolbyModel;
import com.xx.blbl.model.player.FlacInfoModel;
import com.xx.blbl.model.player.PlayInfoModel;
import com.xx.blbl.model.player.VideoCodecEnum;
import com.xx.blbl.model.player.VideoSegmentModel;
import com.xx.blbl.model.series.UgcEpisodeModel;
import com.xx.blbl.model.series.UgcSectionModel;
import com.xx.blbl.model.series.UgcSeriesModel;
import com.xx.blbl.model.subtitle.SubtitleInfoModel;
import com.xx.blbl.model.video.VideoModel;
import com.xx.blbl.model.video.VideoPvModel;
import com.xx.blbl.model.video.quality.AudioQuality;
import com.xx.blbl.model.video.quality.FnvalGenerator;
import com.xx.blbl.model.video.quality.VideoQuality;
import com.xx.blbl.network.NetResultCallback;
import com.xx.blbl.network.NetworkManager;
import com.xx.blbl.network.VideoPlayResponse;
import com.xx.blbl.network.chat.WebSocketEcho;
import com.xx.blbl.network.response.BaseResponse;
import com.xx.blbl.platform.VideoIdConverter;
import com.xx.blbl.state.AppState;
import com.xx.blbl.ui.MainActivity;
import com.xx.blbl.ui.playback.PlaybackFragment;
import com.xx.blbl.ui.view.exoplayer.MyPlayerView;

import kotlin.jvm.internal.Intrinsics;

import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class PlaybackCoordinator {
    public int f12264G;
    public final ArrayList f12265H = new ArrayList();
    public ArrayList f12266I = new ArrayList();
    public ArrayList f12267J = new ArrayList();
    public VideoQuality f12268K;
    public AudioQuality f12269L;
    public VideoCodecEnum M;
    public LiveQuality f12270N;
    public float f12271O;
    public List f12272P;
    public List f12273Q;
    public final kotlin.Lazy<NetworkManager> f12274R;
    public final AppState settings;
    public final WeakReference fragmentReference;
    public int f12277U;
    public int f12278V;
    public int f12279W;
    public int f12280X;
    public boolean f12281Y;
    public boolean f12282Z;
    public Context context;
    public boolean f12284a0;
    public int afterFinishAction = 1;
    public boolean autoLikeAfterPlay;
    public VideoModel video;
    public VideoCodecEnum f12286b0;
    public List<VideoPvModel> f12287c;
    public AudioQuality f12288c0;
    public UgcSeriesModel d;
    public long f12289d0;
    public List e;
    public int f12290e0;
    public List f12291f;
    public boolean f12292f0 = true;
    public boolean showTopRightClock = true;
    public boolean f12293g0;
    public int f12294h0;
    public boolean f12295i0;
    public int f12296j0;
    public VideoQuality f12297k0;
    public boolean f12298l0;
    public boolean f12299m0;
    public boolean f12300n0;
    public boolean o0;
    public ArrayList videoSegments;
    public boolean f12302p0;
    public String f12303q0;
    public final long f12304r0;
    public float f12305s0;
    public boolean f12306t0;
    public String f12307u0;
    public List videoTracks;
    public long f12309v0;
    public ArrayList audioTracks;
    public WebSocketEcho liveChat;
    public List subtitleLines;
    public PlayInfoModel playInfo;
    public List liveStreams;
    public boolean f12315y0;
    public int f12316z;
    public final PlayerMetadataCallback liveDanmakuListener;
    private DashMediaModel activeVideoTrack;
    private int activeVideoUrlIndex;
    private DashMediaModel activeAudioTrack;
    private int activeAudioUrlIndex;
    private final Set<VideoCodecEnum> failedVideoCodecs = new LinkedHashSet<>();
    private final Set<Integer> failedAudioTrackIds = new LinkedHashSet<>();

    public PlaybackCoordinator(PlaybackFragment uVar) {
        VideoQuality videoQuality = VideoQuality.Q1080P60;
        this.f12268K = videoQuality;
        this.f12269L = AudioQuality.Q192K;
        this.M = VideoCodecEnum.HEVC;
        this.f12270N = LiveQuality.HighDefinition;
        this.f12271O = 1.0f;
        this.f12274R = kotlin.LazyKt.lazy(AppController::network);
        this.settings = AppController.state();
        this.fragmentReference = new WeakReference(uVar);
        this.f12277U = 1;
        this.f12282Z = true;
        this.f12286b0 = VideoCodecEnum.HEVC;
        this.f12288c0 = this.f12269L;
        this.f12294h0 = 12;
        this.f12296j0 = 10;
        this.f12297k0 = videoQuality;
        this.f12298l0 = true;
        this.f12300n0 = true;
        this.f12303q0 = "";
        this.f12304r0 = System.currentTimeMillis();
        this.f12305s0 = 45.0f;
        this.f12307u0 = "";
        this.liveDanmakuListener = new PlayerMetadataCallback(this, 5);
    }

    public static final void a(PlaybackCoordinator eVar) {
        VideoModel videoModel = eVar.video;
        if (videoModel != null) {
            eVar.network()
                    .getInteractionVideoInfo(
                            Long.valueOf(videoModel.getAid()),
                            videoModel.getBvid(),
                            eVar.f12307u0,
                            eVar.f12309v0,
                            new InteractionCallback(eVar, videoModel));
        }
    }

    public final void onPlayInfo(PlayInfoModel playInfoModel) {
        FlacInfoModel flac;
        DashMediaModel audio;
        DolbyModel dolby;
        List<DashMediaModel> audio2;
        List<DashMediaModel> audio3;
        DashInfoModel dash = playInfoModel.getDash();
        this.videoTracks = dash != null ? dash.getVideo() : null;
        if (this.videoTracks != null) {
            ArrayList<DashMediaModel> selected = new ArrayList<>();
            for (Object row : this.videoTracks) {
                DashMediaModel track = (DashMediaModel) row;
                if (track != null && track.getId() == playInfoModel.getQuality())
                    selected.add(track);
            }
            if (!selected.isEmpty()) this.videoTracks = selected;
        }
        ArrayList arrayList = new ArrayList();
        DashInfoModel dash2 = playInfoModel.getDash();
        if (dash2 != null && (audio3 = dash2.getAudio()) != null) {
            arrayList.addAll(audio3);
        }
        DashInfoModel dash3 = playInfoModel.getDash();
        if (dash3 != null
                && (dolby = dash3.getDolby()) != null
                && (audio2 = dolby.getAudio()) != null) {
            arrayList.addAll(audio2);
        }
        DashInfoModel dash4 = playInfoModel.getDash();
        if (dash4 != null
                && (flac = dash4.getFlac()) != null
                && (audio = flac.getAudio()) != null) {
            arrayList.add(audio);
        }
        this.audioTracks = arrayList;
        ArrayList<VideoSegmentModel> durl = playInfoModel.getDurl();
        this.videoSegments = durl;
        resetRecoveryState();
        WeakReference weakReference = this.fragmentReference;
        PlaybackFragment uVar = (PlaybackFragment) weakReference.get();
        if (uVar != null) {
            uVar.Y(playInfoModel);
        }
        if (this.f12278V == 0) {
            PlaybackFragment uVar2 = (PlaybackFragment) weakReference.get();
            if (uVar2 != null) {
                uVar2.m0(true);
            }
        } else {
            PlaybackFragment uVar3 = (PlaybackFragment) weakReference.get();
            if (uVar3 != null) {
                uVar3.m0(false);
            }
        }
        VideoModel videoModel = this.video;
        if (videoModel != null) {
            network()
                    .getVideoDetail(
                            Long.valueOf(videoModel.getAid()),
                            videoModel.getBvid(),
                            new PlaybackDetailsCallback(this, 4));
        }
        this.f12281Y = false;
        VideoModel videoModel2 = this.video;
        if (videoModel2 != null) {
            network()
                    .getPlayerInfoWbi(
                            Long.valueOf(videoModel2.getAid()),
                            videoModel2.getBvid(),
                            videoModel2.getCid(),
                            new PlaybackDetailsCallback(this, 3));
        }
        VideoModel videoModel3 = this.video;
        if (videoModel3 != null) {
            network()
                    .getWatchingNumber(
                            Long.valueOf(videoModel3.getAid()),
                            videoModel3.getBvid(),
                            videoModel3.getCid(),
                            new PlaybackDetailsCallback(this, 5));
        }
    }

    public final void loadPreferences() {
        MyPlayerView myPlayerView;
        android.content.SharedPreferences preferences =
                AppController.instance().getSharedPreferences("BLBL", 0);
        this.f12298l0 = preferences.getInt("dmSwitch", 1) == 1;
        AppState dVar = this.settings;
        this.f12282Z =
                dVar.continuationMode == ContinuationPlayEnum.Recommend.getOrder()
                        || dVar.continuationMode == ContinuationPlayEnum.CurrentList.getOrder()
                        || dVar.continuationMode == ContinuationPlayEnum.PlayEpisode.getOrder();
        this.f12284a0 = preferences.getBoolean("exitPlayerAfterPlay", false);
        this.afterFinishAction =
                preferences.getInt("afterVideoFinishAction", this.f12284a0 ? 0 : 1);
        this.autoLikeAfterPlay = preferences.getBoolean("autoLikeAfterPlay", false);
        this.f12300n0 = preferences.getBoolean("showDebug", false);
        this.f12299m0 = preferences.getInt("showSubtitle", 0) == 1;
        this.o0 = preferences.getBoolean("showFfRe", false);
        this.f12302p0 = preferences.getBoolean("showNextPrevious", false);
        this.f12271O = preferences.getFloat("defaultPlaySpeed", 1.0f);
        this.f12292f0 = preferences.getBoolean("showBottomProgressBar", true);
        this.showTopRightClock = preferences.getBoolean("showTopRightClock", true);
        this.f12293g0 = preferences.getBoolean("showDmSwitch", false);
        this.f12294h0 = preferences.getInt("dmFilterWeight", 12);
        this.f12295i0 = preferences.getBoolean("allowVipColorfulDm", false);
        this.f12296j0 = preferences.getInt("ffSeekSecond", 10);
        int iC = preferences.getInt("videoCodec", 1);
        for (VideoCodecEnum videoCodecEnum : VideoCodecEnum.values()) {
            if (videoCodecEnum.getCode() == iC) {
                this.f12286b0 = videoCodecEnum;
                this.M = videoCodecEnum;
            }
        }
        int i4 = preferences.getInt("defaultResolution", 116);
        for (VideoQuality videoQuality : VideoQuality.values()) {
            if (videoQuality.getCode() == i4) {
                this.f12268K = videoQuality;
            }
        }
        PlaybackFragment uVar = (PlaybackFragment) this.fragmentReference.get();
        if (uVar != null) {
            VideoCodecEnum videoCodec = this.f12286b0;
            Intrinsics.checkNotNullParameter(videoCodec, "videoCodec");
            if (uVar.q() && (myPlayerView = uVar.playerView) != null) {
                myPlayerView.selectVideoCodec(videoCodec);
            }
        }
        int i7 = preferences.getInt("defaultAudioTrack", 30280);
        for (AudioQuality audioQuality : AudioQuality.values()) {
            if (audioQuality.getCode() == i7) {
                this.f12269L = audioQuality;
            }
        }
        this.f12297k0 = this.f12268K;
        this.f12305s0 = (dVar.displayWidth / 1920.0f) * preferences.getInt("subtitleTextSize", 45);
    }

    public final void resetRecoveryState() {
        this.activeVideoTrack = null;
        this.activeVideoUrlIndex = 0;
        this.activeAudioTrack = null;
        this.activeAudioUrlIndex = 0;
        this.failedVideoCodecs.clear();
        this.failedAudioTrackIds.clear();
    }

    public static VideoCodecEnum codecForTrack(DashMediaModel track) {
        if (track == null) return null;
        String codecs = track.getCodecs();
        String lower = codecs == null ? "" : codecs.toLowerCase(Locale.ROOT);
        if (lower.startsWith("dvh")) return VideoCodecEnum.HEVCDolbyVision;
        if (lower.startsWith("hev") || lower.startsWith("hvc")) return VideoCodecEnum.HEVC;
        if (lower.startsWith("avc")) return VideoCodecEnum.AVC;
        if (lower.startsWith("av01")) return VideoCodecEnum.AV1;
        if (lower.startsWith("vp")) return VideoCodecEnum.VP9;
        int codecid = track.getCodecid();
        if (codecid == 12) return VideoCodecEnum.HEVC;
        if (codecid == 7) return VideoCodecEnum.AVC;
        if (codecid == 13) return VideoCodecEnum.AV1;
        return null;
    }

    private static boolean matchesCodec(DashMediaModel track, VideoCodecEnum codec) {
        if (track == null || codec == null) return false;
        String codecs = track.getCodecs();
        String lower = codecs == null ? "" : codecs.toLowerCase(Locale.ROOT);
        if (codec == VideoCodecEnum.HEVC) {
            return lower.startsWith("hev")
                    || lower.startsWith("hvc")
                    || (!lower.startsWith("dvh") && track.getCodecid() == 12);
        }
        if (codec == VideoCodecEnum.AVC) {
            return lower.startsWith("avc") || track.getCodecid() == 7;
        }
        if (codec == VideoCodecEnum.AV1) {
            return lower.startsWith("av01") || track.getCodecid() == 13;
        }
        return lower.startsWith(codec.getValue().toLowerCase(Locale.ROOT));
    }

    public final ArrayList<VideoCodecEnum> availableVideoCodecs(PlayInfoModel info) {
        ArrayList<VideoCodecEnum> codecs = new ArrayList<>();
        List<?> source = this.videoTracks;
        if ((source == null || source.isEmpty()) && info != null && info.getDash() != null) {
            source = info.getDash().getVideo();
        }
        if (source != null) {
            for (Object row : source) {
                if (!(row instanceof DashMediaModel)) continue;
                DashMediaModel video = (DashMediaModel) row;
                if (video.playableURLs().isEmpty()) continue;
                VideoCodecEnum codec = codecForTrack(video);
                if (codec != null && !codecs.contains(codec)) {
                    codecs.add(codec);
                }
            }
        }
        return codecs;
    }

    private DashMediaModel findVideoTrack(List<DashMediaModel> tracks, VideoCodecEnum codec) {
        if (tracks == null || codec == null || this.failedVideoCodecs.contains(codec)) return null;
        DashMediaModel secondary = null;
        String exactPrefix = codec.getValue().toLowerCase(Locale.ROOT);
        for (DashMediaModel track : tracks) {
            if (track == null || track.playableURLs().isEmpty()) continue;
            if (!matchesCodec(track, codec)) continue;
            String codecs = track.getCodecs();
            if (codecs != null && codecs.toLowerCase(Locale.ROOT).startsWith(exactPrefix)) {
                return track;
            }
            if (secondary == null) secondary = track;
        }
        return secondary;
    }

    private String activateVideoTrack(DashMediaModel track, VideoCodecEnum resolvedCodec) {
        if (track == null) return "";
        ArrayList<String> urls = track.playableURLs();
        if (urls.isEmpty()) return "";
        this.activeVideoTrack = track;
        this.activeVideoUrlIndex = 0;
        if (resolvedCodec != null) {
            this.f12286b0 = resolvedCodec;
        }
        return urls.get(0);
    }

    private String activateAudioTrack(DashMediaModel track) {
        if (track == null) return null;
        ArrayList<String> urls = track.playableURLs();
        if (urls.isEmpty()) return null;
        this.activeAudioTrack = track;
        this.activeAudioUrlIndex = 0;
        WeakReference weakReference = this.fragmentReference;
        for (AudioQuality audioQuality : AudioQuality.values()) {
            if (audioQuality.getCode() == track.getId()) {
                this.f12288c0 = audioQuality;
                this.f12269L = audioQuality;
                PlaybackFragment uVar = (PlaybackFragment) weakReference.get();
                if (uVar != null) {
                    uVar.d0(audioQuality);
                }
                break;
            }
        }
        return urls.get(0);
    }

    public final String currentVideoUrl() {
        if (this.activeVideoTrack == null) return "";
        ArrayList<String> urls = this.activeVideoTrack.playableURLs();
        if (this.activeVideoUrlIndex < 0 || this.activeVideoUrlIndex >= urls.size()) return "";
        return urls.get(this.activeVideoUrlIndex);
    }

    public final String currentAudioUrl() {
        if (this.activeAudioTrack == null) return null;
        ArrayList<String> urls = this.activeAudioTrack.playableURLs();
        if (this.activeAudioUrlIndex < 0 || this.activeAudioUrlIndex >= urls.size()) return null;
        return urls.get(this.activeAudioUrlIndex);
    }

    public final String nextBackupVideoUrl() {
        if (this.activeVideoTrack == null) return null;
        ArrayList<String> urls = this.activeVideoTrack.playableURLs();
        int next = this.activeVideoUrlIndex + 1;
        if (next >= urls.size()) return null;
        this.activeVideoUrlIndex = next;
        return urls.get(next);
    }

    public final String nextBackupAudioUrl() {
        if (this.activeAudioTrack == null) return null;
        ArrayList<String> urls = this.activeAudioTrack.playableURLs();
        int next = this.activeAudioUrlIndex + 1;
        if (next >= urls.size()) return null;
        this.activeAudioUrlIndex = next;
        return urls.get(next);
    }

    public final String fallbackVideoCodec() {
        if (this.f12286b0 != null) {
            this.failedVideoCodecs.add(this.f12286b0);
        }
        VideoCodecEnum activeCodec = codecForTrack(this.activeVideoTrack);
        if (activeCodec != null) {
            this.failedVideoCodecs.add(activeCodec);
        }
        String url = selectedVideoUrl();
        return TextUtils.isEmpty(url) ? null : url;
    }

    public final String fallbackAudioTrack() {
        if (this.activeAudioTrack != null) {
            this.failedAudioTrackIds.add(this.activeAudioTrack.getId());
        }
        return selectedAudioUrl();
    }

    public final String selectedAudioUrl() {
        ArrayList<DashMediaModel> arrayList = this.audioTracks;
        if (arrayList == null || arrayList.isEmpty()) {
            this.activeAudioTrack = null;
            this.activeAudioUrlIndex = 0;
            return null;
        }
        if (this.f12286b0 == VideoCodecEnum.HEVCDolbyVision
                && !this.failedAudioTrackIds.contains(AudioQuality.DolbyAtoms.getCode())) {
            for (DashMediaModel dashMediaModel : arrayList) {
                if (dashMediaModel != null
                        && dashMediaModel.getId() == AudioQuality.DolbyAtoms.getCode()
                        && !dashMediaModel.playableURLs().isEmpty()) {
                    return activateAudioTrack(dashMediaModel);
                }
            }
        }
        if (this.f12288c0 != null
                && !this.failedAudioTrackIds.contains(this.f12288c0.getCode())) {
            for (DashMediaModel dashMediaModel2 : arrayList) {
                if (dashMediaModel2 != null
                        && dashMediaModel2.getId() == this.f12288c0.getCode()
                        && !dashMediaModel2.playableURLs().isEmpty()) {
                    return activateAudioTrack(dashMediaModel2);
                }
            }
        }
        DashMediaModel bestStandard = null;
        DashMediaModel bestAny = null;
        for (DashMediaModel track : arrayList) {
            if (track == null
                    || track.playableURLs().isEmpty()
                    || this.failedAudioTrackIds.contains(track.getId())) {
                continue;
            }
            if (bestAny == null || track.getId() > bestAny.getId()) {
                bestAny = track;
            }
            int id = track.getId();
            boolean specialAudio =
                    id == AudioQuality.DolbyAtoms.getCode()
                            || id == AudioQuality.Lossless.getCode();
            if (!specialAudio && (bestStandard == null || id > bestStandard.getId())) {
                bestStandard = track;
            }
        }
        DashMediaModel chosen = bestStandard != null ? bestStandard : bestAny;
        if (chosen == null) {
            this.activeAudioTrack = null;
            this.activeAudioUrlIndex = 0;
            return null;
        }
        return activateAudioTrack(chosen);
    }

    public final NetworkManager network() {
        return this.f12274R.getValue();
    }

    public final void loadCurrentMedia() {
        VideoModel videoModel = this.video;
        if (videoModel != null) {
            if (videoModel.getEpid() == 0 && videoModel.getSid() == 0) {
                requestVodPlayback();
                return;
            }
            VideoModel videoModel2 = this.video;
            if (videoModel2 != null) {
                NetworkManager networkManagerF = network();
                Long lValueOf = Long.valueOf(videoModel2.getAid());
                String bvid = videoModel2.getBvid();
                Long lValueOf2 = Long.valueOf(videoModel2.getEpid());
                Long lValueOf3 = Long.valueOf(videoModel2.getCid());
                int code = this.f12297k0.getCode();
                FnvalGenerator fnvalGenerator = FnvalGenerator.INSTANCE;
                networkManagerF.getVideoPlayPgcInfo(
                        lValueOf,
                        bvid,
                        lValueOf2,
                        lValueOf3,
                        code,
                        fnvalGenerator.getFnval(this.f12297k0),
                        fnvalGenerator.getFourk(this.f12297k0),
                        new PlaybackDetailsCallback(this, 1));
            }
        }
    }

    private long videoRequestGeneration;

    public final void requestVodPlayback() {
        PlaybackFragment player = (PlaybackFragment) this.fragmentReference.get();
        if (this.video == null || player == null || !player.q()) return;
        player.clearPlaybackVerification();
        requestVideoPlayInfo(++videoRequestGeneration, false);
    }

    private void requestVideoPlayInfo(long generation, boolean legacy) {
        VideoModel video = this.video;
        long aid = video.getAid();
        long cid = video.getCid();
        NetResultCallback<BaseResponse<PlayInfoModel>> callback =
                new NetResultCallback<BaseResponse<PlayInfoModel>>() {
                    private PlaybackFragment currentPlayer() {
                        PlaybackFragment player =
                                (PlaybackFragment) PlaybackCoordinator.this.fragmentReference.get();
                        if (generation != videoRequestGeneration
                                || PlaybackCoordinator.this.video == null
                                || PlaybackCoordinator.this.video.getAid() != aid
                                || PlaybackCoordinator.this.video.getCid() != cid
                                || player == null
                                || !player.q()) return null;
                        return player;
                    }

                    @Override
                    public void onFailure(Throwable error) {
                        PlaybackFragment player = currentPlayer();
                        if (player != null)
                            player.showPlaybackRequestError(
                                    player.n(R.string.playback_request_failed));
                    }

                    @Override
                    public void onResponse(BaseResponse<PlayInfoModel> response) {
                        PlaybackFragment player = currentPlayer();
                        if (player == null) return;
                        VideoPlayResponse outcome = VideoPlayResponse.classify(response);
                        android.util.Log.d(
                                "BBLLPlayback", (legacy ? "legacy " : "primary ") + outcome);
                        switch (outcome) {
                            case VERIFICATION_REQUIRED:
                                player.showPlaybackVerification();
                                break;
                            case PLAYABLE:
                                onPlayInfo(response.getData());
                                break;
                            case MISSING_STREAMS:
                                if (!legacy) requestVideoPlayInfo(generation, true);
                                else
                                    player.showPlaybackRequestError(
                                            player.n(R.string.playback_no_stream));
                                break;
                            case FAILED:
                                String message = response == null ? null : response.getMessage();
                                player.showPlaybackRequestError(
                                        TextUtils.isEmpty(message)
                                                ? player.n(R.string.playback_request_failed)
                                                : message);
                                break;
                        }
                    }
                };
        int quality = f12297k0.getCode();
        FnvalGenerator generator = FnvalGenerator.INSTANCE;
        int fnval = generator.getFnval(f12297k0);
        int fourk = generator.getFourk(f12297k0);
        if (legacy)
            network().getVideoPlayInfo(aid, video.getBvid(), cid, quality, fnval, fourk, callback);
        else
            network()
                    .getVideoPlayInfoWbi(
                            aid, video.getBvid(), cid, quality, fnval, fourk, callback);
    }

    public final String selectedVideoUrl() {
        List<DashMediaModel> list = this.videoTracks;
        if (list == null || list.isEmpty()) {
            this.activeVideoTrack = null;
            this.activeVideoUrlIndex = 0;
            return "";
        }
        if (this.f12268K == VideoQuality.Dolby) {
            DashMediaModel dolby = findVideoTrack(list, VideoCodecEnum.HEVCDolbyVision);
            if (dolby != null) {
                return activateVideoTrack(dolby, VideoCodecEnum.HEVCDolbyVision);
            }
            DashMediaModel hvc = findVideoTrack(list, VideoCodecEnum.HVC1);
            if (hvc != null) {
                return activateVideoTrack(hvc, VideoCodecEnum.HEVC);
            }
        }
        DashMediaModel preferred = findVideoTrack(list, this.f12286b0);
        if (preferred != null) {
            return activateVideoTrack(preferred, this.f12286b0);
        }
        DashMediaModel fallbackDefault = findVideoTrack(list, this.M);
        if (fallbackDefault != null) {
            return activateVideoTrack(fallbackDefault, this.M);
        }
        VideoCodecEnum[] safeOrder = {
            VideoCodecEnum.HEVC, VideoCodecEnum.AVC, VideoCodecEnum.AV1, VideoCodecEnum.VP9
        };
        for (VideoCodecEnum candidate : safeOrder) {
            DashMediaModel track = findVideoTrack(list, candidate);
            if (track != null) {
                return activateVideoTrack(track, candidate);
            }
        }
        for (DashMediaModel track : list) {
            if (track == null || track.playableURLs().isEmpty()) continue;
            VideoCodecEnum codec = codecForTrack(track);
            if (codec != null && this.failedVideoCodecs.contains(codec)) continue;
            return activateVideoTrack(track, codec != null ? codec : this.f12286b0);
        }
        this.activeVideoTrack = null;
        this.activeVideoUrlIndex = 0;
        return "";
    }

    public final void loadSubtitle() {
        List list = this.f12291f;
        if (list != null) {
            int i4 = this.f12264G;
            if (i4 < 0
                    || i4 >= list.size()
                    || TextUtils.isEmpty(
                            ((SubtitleInfoModel) list.get(this.f12264G)).getSubtitle_url())) {
                this.subtitleLines = null;
            } else {
                network()
                        .getSubtitle(
                                ((SubtitleInfoModel) list.get(this.f12264G)).getSubtitle_url(),
                                new PlayerMetadataCallback(this, 3));
            }
        }
    }

    public final void loadVideoDetails() {
        loadVideoDetails(this.video == null ? null : this.video.getUgc_season());
    }

    private void loadVideoDetails(UgcSeriesModel collection) {
        this.d = collection;
        this.f12287c = this.video == null ? null : this.video.getPages();
        VideoModel videoModel;
        String bvid;
        VideoModel videoModel2;
        VideoModel videoModel3;
        int i4 = 0;
        this.f12278V = 0;
        VideoModel videoModel4 = this.video;
        if (videoModel4 != null) {
            String redirect_url = videoModel4.getRedirect_url();
            if (!TextUtils.isEmpty(redirect_url)) {
                try {
                    URL url = new URL(redirect_url);
                    String path = url.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    String str = path.substring(path.lastIndexOf('/') + 1);
                    if (kotlin.text.StringsKt.startsWith(str, "ss", false)
                            || kotlin.text.StringsKt.startsWith(str, "ep", false)) {
                        i4 = 1;
                    } else {
                        String host = url.getHost();
                        Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
                        if (kotlin.text.StringsKt.startsWith(host, "live", false)) {
                            i4 = 2;
                        }
                    }
                    this.f12278V = i4;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (videoModel4.getEpid() != 0 || videoModel4.getSid() != 0) {
                this.f12278V = 1;
            }
        }
        int i7 = this.f12278V;
        if (i7 == 1) {
            VideoModel videoModel5 = this.video;
            if (videoModel5 != null) {
                try {
                    if (videoModel5.getEpid() == 0 && videoModel5.getSid() == 0) {
                        n(videoModel5);
                    }
                    network()
                            .getVideoEpisodes(
                                    videoModel5.getSid() == 0
                                            ? null
                                            : Long.valueOf(videoModel5.getSid()),
                                    videoModel5.getEpid() == 0
                                            ? null
                                            : Long.valueOf(videoModel5.getEpid()),
                                    new PlaybackMetadataCallback(this, videoModel5, 1));
                } catch (Exception e2) {
                    e2.printStackTrace();
                    VideoModel videoModel6 = this.video;
                    if (videoModel6 != null) {
                        network()
                                .getVideoPv(
                                        Long.valueOf(videoModel6.getAid()),
                                        videoModel6.getBvid(),
                                        new PlayerMetadataCallback(this, 4));
                    }
                }
            }
            VideoModel videoModel7 = this.video;
            android.util.Log.d(
                    "playPgc", String.valueOf(videoModel7 != null ? videoModel7.getTitle() : null));
        } else if (i7 != 2) {
            VideoModel videoModel8 = this.video;
            if (videoModel8 != null) {
                network()
                        .getVideoPv(
                                Long.valueOf(videoModel8.getAid()),
                                videoModel8.getBvid(),
                                new PlayerMetadataCallback(this, 4));
            }
            VideoModel videoModel9 = this.video;
            android.util.Log.d(
                    "playUgc", String.valueOf(videoModel9 != null ? videoModel9.getTitle() : null));
        } else {
            VideoModel videoModel10 = this.video;
            if (videoModel10 != null) {
                network()
                        .getLiveUrl(
                                videoModel10.getAid(),
                                this.f12270N.getCode(),
                                new PlayerMetadataCallback(this, 0));
            }
            VideoModel videoModel11 = this.video;
            android.util.Log.d(
                    "playLive",
                    String.valueOf(videoModel11 != null ? videoModel11.getTitle() : null));
        }
        this.subtitleLines = null;
        VideoModel videoModel12 = this.video;
        if (videoModel12 != null
                && (bvid = videoModel12.getBvid()) != null
                && (videoModel2 = this.video) != null
                && videoModel2.getAid() == 0
                && !TextUtils.isEmpty(bvid)
                && (videoModel3 = this.video) != null) {
            videoModel3.setAid(VideoIdConverter.toAid(bvid).longValue());
        }
        VideoModel videoModel13 = this.video;
        if (videoModel13 != null) {
            long aid = videoModel13.getAid();
            if (aid != 0) {
                VideoModel videoModel14 = this.video;
                if (!TextUtils.isEmpty(videoModel14 != null ? videoModel14.getBvid() : null)
                        || (videoModel = this.video) == null) {
                    return;
                }
                String strA = VideoIdConverter.toBvid(Long.valueOf(aid));
                Intrinsics.checkNotNullExpressionValue(strA, "av2bv(...)");
                videoModel.setBvid(strA);
            }
        }
    }

    public final void l() {
        PlaybackFragment uVar = (PlaybackFragment) this.fragmentReference.get();
        if (uVar == null) {
            return;
        }
        if (this.afterFinishAction == 0) {
            uVar.f9697K0 = true;
            MainActivity mainActivityH = uVar.h();
            if (mainActivityH != null) {
                mainActivityH.onBackPressed();
            }
            return;
        }
        uVar.showAfterFinishCoverList();
    }

    public List<VideoPvModel> videoParts() {
        return this.f12287c == null ? Collections.emptyList() : this.f12287c;
    }

    public List<UgcEpisodeModel> collectionEpisodes() {
        if (this.d == null) return Collections.emptyList();
        List<UgcSectionModel> sections = this.d.getSections();
        if (sections == null || sections.isEmpty()) return Collections.emptyList();
        List<UgcEpisodeModel> episodes = sections.get(0).getEpisodes();
        return episodes == null ? Collections.emptyList() : episodes;
    }

    public List<?> episodeChoices() {
        if (this.f12278V == 1) return this.e == null ? Collections.emptyList() : this.e;
        if (this.f12278V != 0) return Collections.emptyList();
        List<VideoPvModel> parts = videoParts();
        List<UgcEpisodeModel> collection = collectionEpisodes();
        return parts.size() > 1 || collection.isEmpty() ? parts : collection;
    }

    public int currentEpisodeIndex(List<?> entries) {
        if (this.video == null) return -1;
        long cid = this.video.getCid();
        long aid = this.video.getAid();
        String bvid = this.video.getBvid();
        for (int index = 0; index < entries.size(); index++) {
            Object entry = entries.get(index);
            if (entry instanceof VideoPvModel && ((VideoPvModel) entry).getCid() == cid)
                return index;
            if (entry instanceof EpisodeModel && ((EpisodeModel) entry).getCid() == cid)
                return index;
            if (entry instanceof UgcEpisodeModel) {
                UgcEpisodeModel episode = (UgcEpisodeModel) entry;
                // A collection entry represents a whole video, including all of its CIDs.
                if ((aid > 0 && episode.getAid() == aid)
                        || (!TextUtils.isEmpty(bvid) && bvid.equals(episode.getBvid())))
                    return index;
            }
        }
        return -1;
    }

    private Object adjacentEpisode(List<?> entries, int offset) {
        int current = currentEpisodeIndex(entries);
        int target = current + offset;
        return current >= 0 && target >= 0 && target < entries.size() ? entries.get(target) : null;
    }

    public Object adjacentEpisode(int offset) {
        if (this.f12278V == 1) return adjacentEpisode(episodeChoices(), offset);
        if (this.f12278V != 0) return null;
        Object part = adjacentEpisode(videoParts(), offset);
        return part != null ? part : adjacentEpisode(collectionEpisodes(), offset);
    }

    public void playEpisode(Object entry) {
        if (this.video == null || entry == null) return;
        this.f12289d0 = 0;
        if (entry instanceof UgcEpisodeModel) {
            UgcEpisodeModel episode = (UgcEpisodeModel) entry;
            this.video = episode.getArc() == null ? new VideoModel() : episode.getArc();
            this.video.setCid(episode.getCid());
            this.video.setBvid(episode.getBvid());
            this.video.setAid(episode.getAid());
            this.video.setTitle(episode.getTitle());
            loadVideoDetails(this.d);
            return;
        }
        if (entry instanceof EpisodeModel) {
            EpisodeModel episode = (EpisodeModel) entry;
            this.video.setCid(episode.getCid());
            this.video.setBvid(episode.getBvid());
            this.video.setAid(episode.getAid());
            this.video.setEpid(episode.getId());
        } else {
            this.video.setCid(((VideoPvModel) entry).getCid());
        }
        PlaybackFragment player = (PlaybackFragment) this.fragmentReference.get();
        if (player != null) player.updateEpisodeHeader();
        loadCurrentMedia();
    }

    public final void playNext(boolean manual) {
        int continuation = this.settings.continuationMode;
        if (!manual && continuation == ContinuationPlayEnum.Disable.getOrder()) {
            l();
            return;
        }
        if (this.f12306t0) return;
        Object nextEpisode = adjacentEpisode(1);
        if (nextEpisode != null) {
            playEpisode(nextEpisode);
            return;
        }
        if (this.f12278V == 0) {
            boolean queueAllowed = manual || continuation == ContinuationPlayEnum.CurrentList.getOrder();
            boolean recommendAllowed = manual || continuation == ContinuationPlayEnum.Recommend.getOrder();
            if (queueAllowed && this.f12273Q != null && !this.f12273Q.isEmpty() && this.f12282Z) {
                this.video = (VideoModel) this.f12273Q.get(0);
                loadVideoDetails();
                PlaybackFragment player = (PlaybackFragment) this.fragmentReference.get();
                if (player != null) player.l0(false);
                this.f12273Q = this.f12273Q.size() > 1
                        ? this.f12273Q.subList(1, this.f12273Q.size())
                        : null;
                return;
            }
            if (recommendAllowed && this.f12272P != null && !this.f12272P.isEmpty() && this.f12282Z) {
                this.video = (VideoModel) this.f12272P.get(0);
                loadVideoDetails();
                PlaybackFragment player = (PlaybackFragment) this.fragmentReference.get();
                if (player != null) player.l0(false);
                return;
            }
        }
        l();
    }

    public final void n(VideoModel videoModel) {
        VideoModel videoModel2;
        VideoModel videoModel3;
        try {
            String path = new URL(videoModel.getRedirect_url()).getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            List<String> listL = java.util.Arrays.asList(path.split("/", -1));
            String str = (String) listL.get(listL.size() - 1);
            if (kotlin.text.StringsKt.startsWith(str, "ss", false)
                    && (videoModel3 = this.video) != null) {
                videoModel3.setSid(Long.parseLong(str.replace("ss", "")));
            }
            if (kotlin.text.StringsKt.startsWith(str, "ep", false)
                    && (videoModel2 = this.video) != null) {
                videoModel2.setEpid(Long.parseLong(str.replace("ep", "")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
