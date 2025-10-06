package com.iab.omid.library.bytedance2.adsession.media;

import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.C6648a;
import com.iab.omid.library.bytedance2.internal.C6663h;
import com.iab.omid.library.bytedance2.utils.C6673c;
import com.iab.omid.library.bytedance2.utils.C6677g;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MediaEvents {
    private final C6648a adSession;

    private MediaEvents(C6648a c6648a) {
        this.adSession = c6648a;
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
        C6648a c6648a = (C6648a) adSession;
        C6677g.m19726a(adSession, "AdSession is null");
        C6677g.m19733f(c6648a);
        C6677g.m19730c(c6648a);
        C6677g.m19729b(c6648a);
        C6677g.m19735h(c6648a);
        MediaEvents mediaEvents = new MediaEvents(c6648a);
        c6648a.getAdSessionStatePublisher().m19671a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        C6677g.m19726a(interactionType, "InteractionType is null");
        C6677g.m19725a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6673c.m19703a(jSONObject, "interactionType", interactionType);
        this.adSession.getAdSessionStatePublisher().m19674a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        C6677g.m19725a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19672a("bufferFinish");
    }

    public void bufferStart() {
        C6677g.m19725a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19672a("bufferStart");
    }

    public void complete() {
        C6677g.m19725a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19672a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    public void firstQuartile() {
        C6677g.m19725a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19672a("firstQuartile");
    }

    public void midpoint() {
        C6677g.m19725a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19672a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public void pause() {
        C6677g.m19725a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19672a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public void playerStateChange(PlayerState playerState) {
        C6677g.m19726a(playerState, "PlayerState is null");
        C6677g.m19725a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6673c.m19703a(jSONObject, "state", playerState);
        this.adSession.getAdSessionStatePublisher().m19674a("playerStateChange", jSONObject);
    }

    public void resume() {
        C6677g.m19725a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19672a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public void skipped() {
        C6677g.m19725a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19672a("skipped");
    }

    public void start(float f2, float f3) {
        confirmValidDuration(f2);
        confirmValidVolume(f3);
        C6677g.m19725a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6673c.m19703a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f2));
        C6673c.m19703a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
        C6673c.m19703a(jSONObject, "deviceVolume", Float.valueOf(C6663h.m19650c().m19652b()));
        this.adSession.getAdSessionStatePublisher().m19674a("start", jSONObject);
    }

    public void thirdQuartile() {
        C6677g.m19725a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m19672a("thirdQuartile");
    }

    public void volumeChange(float f2) {
        confirmValidVolume(f2);
        C6677g.m19725a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C6673c.m19703a(jSONObject, "mediaPlayerVolume", Float.valueOf(f2));
        C6673c.m19703a(jSONObject, "deviceVolume", Float.valueOf(C6663h.m19650c().m19652b()));
        this.adSession.getAdSessionStatePublisher().m19674a("volumeChange", jSONObject);
    }
}
