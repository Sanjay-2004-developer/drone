package com.iab.omid.library.amazon.adsession.media;

import com.iab.omid.library.amazon.adsession.AdSession;
import com.iab.omid.library.amazon.adsession.C6502a;
import com.iab.omid.library.amazon.internal.C6517h;
import com.iab.omid.library.amazon.utils.C6527c;
import com.iab.omid.library.amazon.utils.C6531g;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MediaEvents {
    private final C6502a adSession;

    private MediaEvents(C6502a c6502a) {
        this.adSession = c6502a;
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
        C6502a c6502a = (C6502a) adSession;
        C6531g.m19143a(adSession, "AdSession is null");
        C6531g.m19150f(c6502a);
        C6531g.m19147c(c6502a);
        C6531g.m19146b(c6502a);
        C6531g.m19152h(c6502a);
        MediaEvents mediaEvents = new MediaEvents(c6502a);
        c6502a.getAdSessionStatePublisher().m19088a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        C6531g.m19143a(interactionType, "InteractionType is null");
        C6531g.m19142a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6527c.m19120a(jSONObject, "interactionType", interactionType);
        this.adSession.getAdSessionStatePublisher().m19091a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        C6531g.m19142a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19089a("bufferFinish");
    }

    public void bufferStart() {
        C6531g.m19142a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19089a("bufferStart");
    }

    public void complete() {
        C6531g.m19142a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19089a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    public void firstQuartile() {
        C6531g.m19142a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19089a("firstQuartile");
    }

    public void midpoint() {
        C6531g.m19142a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19089a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public void pause() {
        C6531g.m19142a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19089a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public void playerStateChange(PlayerState playerState) {
        C6531g.m19143a(playerState, "PlayerState is null");
        C6531g.m19142a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6527c.m19120a(jSONObject, "state", playerState);
        this.adSession.getAdSessionStatePublisher().m19091a("playerStateChange", jSONObject);
    }

    public void resume() {
        C6531g.m19142a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19089a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public void skipped() {
        C6531g.m19142a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19089a("skipped");
    }

    public void start(float f2, float f3) {
        confirmValidDuration(f2);
        confirmValidVolume(f3);
        C6531g.m19142a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6527c.m19120a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f2));
        C6527c.m19120a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
        C6527c.m19120a(jSONObject, "deviceVolume", Float.valueOf(C6517h.m19067c().m19069b()));
        this.adSession.getAdSessionStatePublisher().m19091a("start", jSONObject);
    }

    public void thirdQuartile() {
        C6531g.m19142a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19089a("thirdQuartile");
    }

    public void volumeChange(float f2) {
        confirmValidVolume(f2);
        C6531g.m19142a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6527c.m19120a(jSONObject, "mediaPlayerVolume", Float.valueOf(f2));
        C6527c.m19120a(jSONObject, "deviceVolume", Float.valueOf(C6517h.m19067c().m19069b()));
        this.adSession.getAdSessionStatePublisher().m19091a("volumeChange", jSONObject);
    }
}
