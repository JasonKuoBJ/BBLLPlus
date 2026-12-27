package com.xx.blbl.ui.view.exoplayer;

import android.view.KeyEvent;
import android.view.View;

import com.xx.blbl.R;

import java.util.ArrayList;
import java.util.List;

/** The remote's explicit path between the time bar and visible player actions. */
final class PlayerFocusNavigator {
    private static final int[] ACTIONS = {
        R.id.button_play, R.id.button_more, R.id.button_comments, R.id.button_share,
        R.id.button_previous, R.id.button_next,
        R.id.button_rewind, R.id.button_fast_forward, R.id.button_dm_switch,
        R.id.button_choose_episode,
        R.id.button_up_info, R.id.button_subtitle, R.id.button_related,
        R.id.button_repeat, R.id.button_live_settings, R.id.button_restart, R.id.button_close
    };
    private final MyPlayerControlView controls;
    private View lastAction;

    PlayerFocusNavigator(MyPlayerControlView controls) {
        this.controls = controls;
    }

    private static boolean available(View view) {
        return view != null && view.isShown() && view.isEnabled() && view.isFocusable();
    }

    private List<View> actions() {
        List<View> result = new ArrayList<>();
        for (int id : ACTIONS) {
            View view = controls.findViewById(id);
            if (available(view)) result.add(view);
        }
        return result;
    }

    private void hideController() {
        controls.hide();
        if (controls.getParent() instanceof View) {
            ((View) controls.getParent()).requestFocus();
        }
    }

    void enter() {
        if (available(lastAction)) {
            lastAction.requestFocus();
            return;
        }
        List<View> buttons = actions();
        if (!buttons.isEmpty()) {
            lastAction = buttons.get(0);
            lastAction.requestFocus();
        }
    }

    boolean navigate(KeyEvent event, boolean relatedShortcutEnabled) {
        int key = event.getKeyCode();
        if (key != KeyEvent.KEYCODE_DPAD_UP
                && key != KeyEvent.KEYCODE_DPAD_DOWN
                && key != KeyEvent.KEYCODE_DPAD_LEFT
                && key != KeyEvent.KEYCODE_DPAD_RIGHT) {
            return false;
        }
        View focused = controls.findFocus();
        View timeBar = controls.findViewById(R.id.exo_progress);
        List<View> buttons = actions();
        int index = buttons.indexOf(focused);
        if (focused == timeBar
                && (key == KeyEvent.KEYCODE_DPAD_LEFT || key == KeyEvent.KEYCODE_DPAD_RIGHT)) {
            return false;
        }
        if (event.getAction() != KeyEvent.ACTION_DOWN) return true;
        if (focused == timeBar) {
            if (key == KeyEvent.KEYCODE_DPAD_DOWN) {
                enter();
            } else if (key == KeyEvent.KEYCODE_DPAD_UP) {
                hideController();
            }
            return true;
        }
        if (index < 0) {
            enter();
            return true;
        }
        lastAction = focused;
        if (key == KeyEvent.KEYCODE_DPAD_UP) {
            if (available(timeBar)) timeBar.requestFocus();
            else hideController();
        } else if (key == KeyEvent.KEYCODE_DPAD_LEFT || key == KeyEvent.KEYCODE_DPAD_RIGHT) {
            int size = buttons.size();
            if (size > 0) {
                int next =
                        key == KeyEvent.KEYCODE_DPAD_RIGHT
                                ? (index + 1) % size
                                : (index - 1 + size) % size;
                lastAction = buttons.get(next);
                lastAction.requestFocus();
            }
        } else if (key == KeyEvent.KEYCODE_DPAD_DOWN) {
            View comments = controls.findViewById(R.id.button_comments);
            if (available(comments)) {
                comments.performClick();
                return true;
            }
            androidx.media3.common.Player player = controls.getPlayer();
            boolean playing =
                    player != null
                            && player.getPlayWhenReady()
                            && player.getPlaybackState() != androidx.media3.common.Player.STATE_IDLE
                            && player.getPlaybackState()
                                    != androidx.media3.common.Player.STATE_ENDED;
            if (playing) {
                hideController();
            }
        }
        return true;
    }
}
