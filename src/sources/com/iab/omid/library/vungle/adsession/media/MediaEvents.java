package com.iab.omid.library.vungle.adsession.media;

import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.adsession.C6786a;
import com.iab.omid.library.vungle.internal.C6801h;
import com.iab.omid.library.vungle.utils.C6811c;
import com.iab.omid.library.vungle.utils.C6815g;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MediaEvents {
    private final C6786a adSession;

    private MediaEvents(C6786a c6786a) {
        this.adSession = c6786a;
    }

    private void confirmValidDuration(float f2) {
        if (f2 <= 0.0f) {
            throw new IllegalArgumentException("Invalid Media duration");
        }
    }

    private void confirmValidVolume(float f2) {
        if (f2 < 0.0f || f2 > 1.0f) {
            throw new IllegalArgumentException("Invalid Media volume");
        }
    }

    public static MediaEvents createMediaEvents(AdSession adSession) {
        C6786a c6786a = (C6786a) adSession;
        C6815g.m20431a(adSession, "AdSession is null");
        C6815g.m20438f(c6786a);
        C6815g.m20435c(c6786a);
        C6815g.m20434b(c6786a);
        C6815g.m20440h(c6786a);
        MediaEvents mediaEvents = new MediaEvents(c6786a);
        c6786a.getAdSessionStatePublisher().m20376a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        C6815g.m20431a(interactionType, "InteractionType is null");
        C6815g.m20430a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6811c.m20408a(jSONObject, "interactionType", interactionType);
        this.adSession.getAdSessionStatePublisher().m20379a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        C6815g.m20430a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20377a("bufferFinish");
    }

    public void bufferStart() {
        C6815g.m20430a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20377a("bufferStart");
    }

    public void complete() {
        C6815g.m20430a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20377a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    public void firstQuartile() {
        C6815g.m20430a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20377a("firstQuartile");
    }

    public void midpoint() {
        C6815g.m20430a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20377a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public void pause() {
        C6815g.m20430a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20377a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public void playerStateChange(PlayerState playerState) {
        C6815g.m20431a(playerState, "PlayerState is null");
        C6815g.m20430a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6811c.m20408a(jSONObject, "state", playerState);
        this.adSession.getAdSessionStatePublisher().m20379a("playerStateChange", jSONObject);
    }

    public void resume() {
        C6815g.m20430a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20377a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public void skipped() {
        C6815g.m20430a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20377a("skipped");
    }

    public void start(float f2, float f3) {
        confirmValidDuration(f2);
        confirmValidVolume(f3);
        C6815g.m20430a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6811c.m20408a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f2));
        C6811c.m20408a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
        C6811c.m20408a(jSONObject, "deviceVolume", Float.valueOf(C6801h.m20355c().m20357b()));
        this.adSession.getAdSessionStatePublisher().m20379a("start", jSONObject);
    }

    public void thirdQuartile() {
        C6815g.m20430a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20377a("thirdQuartile");
    }

    public void volumeChange(float f2) {
        confirmValidVolume(f2);
        C6815g.m20430a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6811c.m20408a(jSONObject, "mediaPlayerVolume", Float.valueOf(f2));
        C6811c.m20408a(jSONObject, "deviceVolume", Float.valueOf(C6801h.m20355c().m20357b()));
        this.adSession.getAdSessionStatePublisher().m20379a("volumeChange", jSONObject);
    }
}
