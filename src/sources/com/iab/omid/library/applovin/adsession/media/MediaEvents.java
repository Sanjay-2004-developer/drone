package com.iab.omid.library.applovin.adsession.media;

import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.C6548a;
import com.iab.omid.library.applovin.internal.C6563h;
import com.iab.omid.library.applovin.utils.C6573c;
import com.iab.omid.library.applovin.utils.C6577g;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MediaEvents {
    private final C6548a adSession;

    private MediaEvents(C6548a c6548a) {
        this.adSession = c6548a;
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
        C6548a c6548a = (C6548a) adSession;
        C6577g.m19377a(adSession, "AdSession is null");
        C6577g.m19384f(c6548a);
        C6577g.m19381c(c6548a);
        C6577g.m19380b(c6548a);
        C6577g.m19386h(c6548a);
        MediaEvents mediaEvents = new MediaEvents(c6548a);
        c6548a.getAdSessionStatePublisher().m19322a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        C6577g.m19377a(interactionType, "InteractionType is null");
        C6577g.m19376a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6573c.m19354a(jSONObject, "interactionType", interactionType);
        this.adSession.getAdSessionStatePublisher().m19325a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        C6577g.m19376a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19323a("bufferFinish");
    }

    public void bufferStart() {
        C6577g.m19376a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19323a("bufferStart");
    }

    public void complete() {
        C6577g.m19376a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19323a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    public void firstQuartile() {
        C6577g.m19376a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19323a("firstQuartile");
    }

    public void midpoint() {
        C6577g.m19376a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19323a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public void pause() {
        C6577g.m19376a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19323a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public void playerStateChange(PlayerState playerState) {
        C6577g.m19377a(playerState, "PlayerState is null");
        C6577g.m19376a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6573c.m19354a(jSONObject, "state", playerState);
        this.adSession.getAdSessionStatePublisher().m19325a("playerStateChange", jSONObject);
    }

    public void resume() {
        C6577g.m19376a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19323a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public void skipped() {
        C6577g.m19376a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19323a("skipped");
    }

    public void start(float f2, float f3) {
        confirmValidDuration(f2);
        confirmValidVolume(f3);
        C6577g.m19376a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6573c.m19354a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f2));
        C6573c.m19354a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
        C6573c.m19354a(jSONObject, "deviceVolume", Float.valueOf(C6563h.m19301c().m19303b()));
        this.adSession.getAdSessionStatePublisher().m19325a("start", jSONObject);
    }

    public void thirdQuartile() {
        C6577g.m19376a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19323a("thirdQuartile");
    }

    public void volumeChange(float f2) {
        confirmValidVolume(f2);
        C6577g.m19376a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6573c.m19354a(jSONObject, "mediaPlayerVolume", Float.valueOf(f2));
        C6573c.m19354a(jSONObject, "deviceVolume", Float.valueOf(C6563h.m19301c().m19303b()));
        this.adSession.getAdSessionStatePublisher().m19325a("volumeChange", jSONObject);
    }
}
