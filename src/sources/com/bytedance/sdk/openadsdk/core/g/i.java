package com.bytedance.sdk.openadsdk.core.g;

import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.media.InteractionType;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.adsession.media.PlayerState;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;

/* compiled from: ViewabilityTrackerForVideo.java */
/* loaded from: classes2.dex */
public class i extends g {

    /* renamed from: e, reason: collision with root package name */
    private final MediaEvents f6191e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6192f;

    public i(AdSession adSession, AdEvents adEvents, View view, MediaEvents mediaEvents) {
        super(adSession, adEvents, view);
        this.f6191e = mediaEvents;
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.g
    public void a(boolean z, float f2) {
        if (z) {
            this.f6187d = VastProperties.createVastPropertiesForSkippableMedia(f2, true, Position.STANDALONE);
        } else {
            this.f6187d = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        }
        a(2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.g
    public void a(float f2, boolean z) {
        if (a()) {
            this.f6191e.start(f2, z ? 0.0f : 1.0f);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.g
    public void a(boolean z) {
        this.f6192f = z;
        b(12);
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.g
    public void b(int i2) {
        if (a()) {
            switch (i2) {
                case 0:
                    this.f6191e.pause();
                    break;
                case 1:
                    this.f6191e.resume();
                    break;
                case 2:
                case 14:
                    this.f6191e.skipped();
                    break;
                case 4:
                    this.f6191e.bufferStart();
                    break;
                case 5:
                    this.f6191e.bufferFinish();
                    break;
                case 6:
                    this.f6191e.firstQuartile();
                    break;
                case 7:
                    this.f6191e.midpoint();
                    break;
                case 8:
                    this.f6191e.thirdQuartile();
                    break;
                case 9:
                    this.f6191e.complete();
                    break;
                case 10:
                    this.f6191e.playerStateChange(PlayerState.FULLSCREEN);
                    break;
                case 11:
                    this.f6191e.playerStateChange(PlayerState.NORMAL);
                    break;
                case 12:
                    this.f6191e.volumeChange(this.f6192f ? 0.0f : 1.0f);
                    break;
                case 13:
                    this.f6191e.adUserInteraction(InteractionType.CLICK);
                    break;
            }
        }
    }
}
