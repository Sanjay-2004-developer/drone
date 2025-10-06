package com.mbridge.msdk.advanced.d;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.out.Frame;
import java.util.List;

/* compiled from: NativeLoadAdvancedResponseHandler.java */
/* loaded from: classes3.dex */
public abstract class c extends b {

    /* renamed from: a, reason: collision with root package name */
    private int f12198a;

    public abstract void a(int i2, String str);

    public abstract void a(CampaignUnit campaignUnit, int i2);

    @Override // com.mbridge.msdk.advanced.d.b
    public final void a(List<Frame> list) {
    }

    public c(int i2) {
        this.f12198a = i2;
    }

    @Override // com.mbridge.msdk.advanced.d.b
    public final void a(List<com.mbridge.msdk.foundation.same.net.d.b> list, CampaignUnit campaignUnit) {
        a(campaignUnit, this.f12198a);
    }

    @Override // com.mbridge.msdk.advanced.d.b
    public final void b(int i2, String str) {
        a(i2, str);
    }
}
