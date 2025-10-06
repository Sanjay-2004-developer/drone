package com.mbridge.msdk.splash.f;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.out.Frame;
import java.util.List;

/* compiled from: SplashLoadResponseHandler.java */
/* loaded from: classes3.dex */
public abstract class a extends c {

    /* renamed from: a, reason: collision with root package name */
    private int f15710a;

    public abstract void a(int i2, String str);

    public abstract void a(CampaignUnit campaignUnit, int i2);

    @Override // com.mbridge.msdk.splash.f.c
    public final void a(List<Frame> list) {
    }

    public a(int i2) {
        this.f15710a = i2;
    }

    @Override // com.mbridge.msdk.splash.f.c
    public final void a(List<com.mbridge.msdk.foundation.same.net.d.b> list, CampaignUnit campaignUnit) {
        a(campaignUnit, this.f15710a);
    }

    @Override // com.mbridge.msdk.splash.f.c
    public final void b(int i2, String str) {
        a(i2, str);
    }
}
