package com.bytedance.sdk.openadsdk.core.p246g;

import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.media.InteractionType;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.adsession.media.PlayerState;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;

/* compiled from: ViewabilityTrackerForVideo.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.i */
/* loaded from: classes2.dex */
public class C2920i extends C2918g {

    /* renamed from: e */
    private final MediaEvents f11147e;

    /* renamed from: f */
    private boolean f11148f;

    public C2920i(AdSession adSession, AdEvents adEvents, View view, MediaEvents mediaEvents) {
        super(adSession, adEvents, view);
        this.f11147e = mediaEvents;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p246g.C2918g
    /* renamed from: a */
    public void mo15876a(boolean z, float f2) {
        if (z) {
            this.f11143d = VastProperties.createVastPropertiesForSkippableMedia(f2, true, Position.STANDALONE);
        } else {
            this.f11143d = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        }
        m15871a(2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p246g.C2918g
    /* renamed from: a */
    public void mo15870a(float f2, boolean z) {
        if (m15877a()) {
            this.f11147e.start(f2, z ? 0.0f : 1.0f);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p246g.C2918g
    /* renamed from: a */
    public void mo15875a(boolean z) {
        this.f11148f = z;
        mo15879b(12);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p246g.C2918g
    /* renamed from: b */
    public void mo15879b(int i2) {
        if (m15877a()) {
            switch (i2) {
                case 0:
                    this.f11147e.pause();
                    break;
                case 1:
                    this.f11147e.resume();
                    break;
                case 2:
                case 14:
                    this.f11147e.skipped();
                    break;
                case 4:
                    this.f11147e.bufferStart();
                    break;
                case 5:
                    this.f11147e.bufferFinish();
                    break;
                case 6:
                    this.f11147e.firstQuartile();
                    break;
                case 7:
                    this.f11147e.midpoint();
                    break;
                case 8:
                    this.f11147e.thirdQuartile();
                    break;
                case 9:
                    this.f11147e.complete();
                    break;
                case 10:
                    this.f11147e.playerStateChange(PlayerState.FULLSCREEN);
                    break;
                case 11:
                    this.f11147e.playerStateChange(PlayerState.NORMAL);
                    break;
                case 12:
                    this.f11147e.volumeChange(this.f11148f ? 0.0f : 1.0f);
                    break;
                case 13:
                    this.f11147e.adUserInteraction(InteractionType.CLICK);
                    break;
            }
        }
    }
}
