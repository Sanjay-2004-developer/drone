package com.iab.omid.library.adcolony.adsession.media;

import com.iab.omid.library.adcolony.adsession.AdSession;
import com.iab.omid.library.adcolony.adsession.C6465a;
import com.iab.omid.library.adcolony.p288b.C6472f;
import com.iab.omid.library.adcolony.p290d.C6479b;
import com.iab.omid.library.adcolony.p290d.C6482e;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MediaEvents {
    private final C6465a adSession;

    private MediaEvents(C6465a c6465a) {
        this.adSession = c6465a;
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
        C6465a c6465a = (C6465a) adSession;
        C6482e.m18883a(adSession, "AdSession is null");
        C6482e.m18891g(c6465a);
        C6482e.m18882a(c6465a);
        C6482e.m18886b(c6465a);
        C6482e.m18889e(c6465a);
        MediaEvents mediaEvents = new MediaEvents(c6465a);
        c6465a.getAdSessionStatePublisher().m18906a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        C6482e.m18883a(interactionType, "InteractionType is null");
        C6482e.m18887c(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6479b.m18866a(jSONObject, "interactionType", interactionType);
        this.adSession.getAdSessionStatePublisher().m18909a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        C6482e.m18887c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m18907a("bufferFinish");
    }

    public void bufferStart() {
        C6482e.m18887c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m18907a("bufferStart");
    }

    public void complete() {
        C6482e.m18887c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m18907a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    public void firstQuartile() {
        C6482e.m18887c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m18907a("firstQuartile");
    }

    public void midpoint() {
        C6482e.m18887c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m18907a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public void pause() {
        C6482e.m18887c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m18907a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public void playerStateChange(PlayerState playerState) {
        C6482e.m18883a(playerState, "PlayerState is null");
        C6482e.m18887c(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6479b.m18866a(jSONObject, "state", playerState);
        this.adSession.getAdSessionStatePublisher().m18909a("playerStateChange", jSONObject);
    }

    public void resume() {
        C6482e.m18887c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m18907a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public void skipped() {
        C6482e.m18887c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m18907a("skipped");
    }

    public void start(float f2, float f3) {
        confirmValidDuration(f2);
        confirmValidVolume(f3);
        C6482e.m18887c(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6479b.m18866a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f2));
        C6479b.m18866a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
        C6479b.m18866a(jSONObject, "deviceVolume", Float.valueOf(C6472f.m18835a().m18840d()));
        this.adSession.getAdSessionStatePublisher().m18909a("start", jSONObject);
    }

    public void thirdQuartile() {
        C6482e.m18887c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m18907a("thirdQuartile");
    }

    public void volumeChange(float f2) {
        confirmValidVolume(f2);
        C6482e.m18887c(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6479b.m18866a(jSONObject, "mediaPlayerVolume", Float.valueOf(f2));
        C6479b.m18866a(jSONObject, "deviceVolume", Float.valueOf(C6472f.m18835a().m18840d()));
        this.adSession.getAdSessionStatePublisher().m18909a("volumeChange", jSONObject);
    }
}
