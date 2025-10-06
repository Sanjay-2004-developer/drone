package com.iab.omid.library.ironsrc.adsession.media;

import com.iab.omid.library.ironsrc.adsession.AdSession;
import com.iab.omid.library.ironsrc.adsession.C6694a;
import com.iab.omid.library.ironsrc.internal.C6709h;
import com.iab.omid.library.ironsrc.utils.C6719c;
import com.iab.omid.library.ironsrc.utils.C6723g;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MediaEvents {
    private final C6694a adSession;

    private MediaEvents(C6694a c6694a) {
        this.adSession = c6694a;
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
        C6694a c6694a = (C6694a) adSession;
        C6723g.m19961a(adSession, "AdSession is null");
        C6723g.m19968f(c6694a);
        C6723g.m19965c(c6694a);
        C6723g.m19964b(c6694a);
        C6723g.m19970h(c6694a);
        MediaEvents mediaEvents = new MediaEvents(c6694a);
        c6694a.getAdSessionStatePublisher().m19906a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        C6723g.m19961a(interactionType, "InteractionType is null");
        C6723g.m19960a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6719c.m19938a(jSONObject, "interactionType", interactionType);
        this.adSession.getAdSessionStatePublisher().m19909a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        C6723g.m19960a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19907a("bufferFinish");
    }

    public void bufferStart() {
        C6723g.m19960a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19907a("bufferStart");
    }

    public void complete() {
        C6723g.m19960a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19907a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    public void firstQuartile() {
        C6723g.m19960a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19907a("firstQuartile");
    }

    public void midpoint() {
        C6723g.m19960a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19907a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public void pause() {
        C6723g.m19960a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19907a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public void playerStateChange(PlayerState playerState) {
        C6723g.m19961a(playerState, "PlayerState is null");
        C6723g.m19960a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6719c.m19938a(jSONObject, "state", playerState);
        this.adSession.getAdSessionStatePublisher().m19909a("playerStateChange", jSONObject);
    }

    public void resume() {
        C6723g.m19960a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19907a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public void skipped() {
        C6723g.m19960a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19907a("skipped");
    }

    public void start(float f2, float f3) {
        confirmValidDuration(f2);
        confirmValidVolume(f3);
        C6723g.m19960a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6719c.m19938a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f2));
        C6719c.m19938a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
        C6719c.m19938a(jSONObject, "deviceVolume", Float.valueOf(C6709h.m19885c().m19887b()));
        this.adSession.getAdSessionStatePublisher().m19909a("start", jSONObject);
    }

    public void thirdQuartile() {
        C6723g.m19960a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19907a("thirdQuartile");
    }

    public void volumeChange(float f2) {
        confirmValidVolume(f2);
        C6723g.m19960a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6719c.m19938a(jSONObject, "mediaPlayerVolume", Float.valueOf(f2));
        C6719c.m19938a(jSONObject, "deviceVolume", Float.valueOf(C6709h.m19885c().m19887b()));
        this.adSession.getAdSessionStatePublisher().m19909a("volumeChange", jSONObject);
    }
}
