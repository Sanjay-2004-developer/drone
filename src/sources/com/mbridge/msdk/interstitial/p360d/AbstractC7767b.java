package com.mbridge.msdk.interstitial.p360d;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import com.mbridge.msdk.out.Frame;
import java.util.List;

/* compiled from: InterstitialLoadVideoResponseHandler.java */
/* renamed from: com.mbridge.msdk.interstitial.d.b */
/* loaded from: classes3.dex */
public abstract class AbstractC7767b extends AbstractC7768c {
    /* renamed from: a */
    public abstract void mo26546a(int i2, String str);

    /* renamed from: a */
    public abstract void mo26547a(CampaignUnit campaignUnit);

    @Override // com.mbridge.msdk.interstitial.p360d.AbstractC7768c
    /* renamed from: a */
    public final void mo26586a(List<Frame> list) {
    }

    @Override // com.mbridge.msdk.interstitial.p360d.AbstractC7768c
    /* renamed from: a */
    public final void mo26587a(List<C7642b> list, CampaignUnit campaignUnit) {
        mo26547a(campaignUnit);
    }

    @Override // com.mbridge.msdk.interstitial.p360d.AbstractC7768c
    /* renamed from: b */
    public final void mo26588b(int i2, String str) {
        mo26546a(i2, str);
    }
}
