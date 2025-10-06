package com.mbridge.msdk.interstitial.d;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.out.Frame;
import java.util.List;

/* compiled from: InterstitialLoadVideoResponseHandler.java */
/* loaded from: classes3.dex */
public abstract class b extends c {
    public abstract void a(int i2, String str);

    public abstract void a(CampaignUnit campaignUnit);

    @Override // com.mbridge.msdk.interstitial.d.c
    public final void a(List<Frame> list) {
    }

    @Override // com.mbridge.msdk.interstitial.d.c
    public final void a(List<com.mbridge.msdk.foundation.same.net.d.b> list, CampaignUnit campaignUnit) {
        a(campaignUnit);
    }

    @Override // com.mbridge.msdk.interstitial.d.c
    public final void b(int i2, String str) {
        a(i2, str);
    }
}
