package com.iab.omid.library.mmadbridge.adsession.media;

import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.C6740a;
import com.iab.omid.library.mmadbridge.internal.C6755h;
import com.iab.omid.library.mmadbridge.utils.C6765c;
import com.iab.omid.library.mmadbridge.utils.C6769g;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MediaEvents {
    private final C6740a adSession;

    private MediaEvents(C6740a c6740a) {
        this.adSession = c6740a;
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
        C6740a c6740a = (C6740a) adSession;
        C6769g.m20196a(adSession, "AdSession is null");
        C6769g.m20203f(c6740a);
        C6769g.m20200c(c6740a);
        C6769g.m20199b(c6740a);
        C6769g.m20205h(c6740a);
        MediaEvents mediaEvents = new MediaEvents(c6740a);
        c6740a.getAdSessionStatePublisher().m20141a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        C6769g.m20196a(interactionType, "InteractionType is null");
        C6769g.m20195a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6765c.m20173a(jSONObject, "interactionType", interactionType);
        this.adSession.getAdSessionStatePublisher().m20144a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        C6769g.m20195a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20142a("bufferFinish");
    }

    public void bufferStart() {
        C6769g.m20195a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20142a("bufferStart");
    }

    public void complete() {
        C6769g.m20195a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20142a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    public void firstQuartile() {
        C6769g.m20195a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20142a("firstQuartile");
    }

    public void midpoint() {
        C6769g.m20195a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20142a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public void pause() {
        C6769g.m20195a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20142a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public void playerStateChange(PlayerState playerState) {
        C6769g.m20196a(playerState, "PlayerState is null");
        C6769g.m20195a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6765c.m20173a(jSONObject, "state", playerState);
        this.adSession.getAdSessionStatePublisher().m20144a("playerStateChange", jSONObject);
    }

    public void resume() {
        C6769g.m20195a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20142a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public void skipped() {
        C6769g.m20195a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20142a("skipped");
    }

    public void start(float f2, float f3) {
        confirmValidDuration(f2);
        confirmValidVolume(f3);
        C6769g.m20195a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6765c.m20173a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f2));
        C6765c.m20173a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
        C6765c.m20173a(jSONObject, "deviceVolume", Float.valueOf(C6755h.m20120c().m20122b()));
        this.adSession.getAdSessionStatePublisher().m20144a("start", jSONObject);
    }

    public void thirdQuartile() {
        C6769g.m20195a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m20142a("thirdQuartile");
    }

    public void volumeChange(float f2) {
        confirmValidVolume(f2);
        C6769g.m20195a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6765c.m20173a(jSONObject, "mediaPlayerVolume", Float.valueOf(f2));
        C6765c.m20173a(jSONObject, "deviceVolume", Float.valueOf(C6755h.m20120c().m20122b()));
        this.adSession.getAdSessionStatePublisher().m20144a("volumeChange", jSONObject);
    }
}
