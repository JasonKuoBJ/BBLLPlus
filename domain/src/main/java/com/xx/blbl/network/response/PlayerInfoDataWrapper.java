package com.xx.blbl.network.response;

import com.xx.blbl.model.interaction.InteractionInfo;
import com.xx.blbl.model.subtitle.SubtitleWrapper;
import java.io.Serializable;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public final class PlayerInfoDataWrapper implements Serializable {

    @SerializedName("interaction")
    private InteractionInfo interaction;

    @SerializedName("subtitle")
    private SubtitleWrapper subtitle;

    @SerializedName("last_play_time")
    private long last_play_time;

    @SerializedName("last_play_cid")
    private long last_play_cid;

    public final InteractionInfo getInteraction() {
        return this.interaction;
    }

    public final SubtitleWrapper getSubtitle() {
        return this.subtitle;
    }

    public final long getLast_play_time() {
        return this.last_play_time;
    }

    public final long getLast_play_cid() {
        return this.last_play_cid;
    }

    public final void setInteraction(InteractionInfo interactionInfo) {
        this.interaction = interactionInfo;
    }

    public final void setSubtitle(SubtitleWrapper subtitleWrapper) {
        this.subtitle = subtitleWrapper;
    }

    public String toString() {
        return "PlayerInfoDataWrapper(subtitle=" + this.subtitle + ", interaction=" + this.interaction + ')';
    }
}
