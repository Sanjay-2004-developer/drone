package com.mbridge.msdk.splash.p393f;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import com.mbridge.msdk.out.Frame;
import java.util.List;

/* compiled from: SplashLoadResponseHandler.java */
/* renamed from: com.mbridge.msdk.splash.f.a */
/* loaded from: classes3.dex */
public abstract class AbstractC8130a extends AbstractC8132c {

    /* renamed from: a */
    private int f22894a;

    /* renamed from: a */
    public abstract void mo27671a(int i2, String str);

    /* renamed from: a */
    public abstract void mo27672a(CampaignUnit campaignUnit, int i2);

    @Override // com.mbridge.msdk.splash.p393f.AbstractC8132c
    /* renamed from: a */
    public final void mo27800a(List<Frame> list) {
    }

    public AbstractC8130a(int i2) {
        this.f22894a = i2;
    }

    @Override // com.mbridge.msdk.splash.p393f.AbstractC8132c
    /* renamed from: a */
    public final void mo27801a(List<C7642b> list, CampaignUnit campaignUnit) {
        mo27672a(campaignUnit, this.f22894a);
    }

    @Override // com.mbridge.msdk.splash.p393f.AbstractC8132c
    /* renamed from: b */
    public final void mo27802b(int i2, String str) {
        mo27671a(i2, str);
    }
}
