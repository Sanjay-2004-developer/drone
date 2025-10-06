package com.mbridge.msdk.advanced.p308d;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import com.mbridge.msdk.out.Frame;
import java.util.List;

/* compiled from: NativeLoadAdvancedResponseHandler.java */
/* renamed from: com.mbridge.msdk.advanced.d.c */
/* loaded from: classes3.dex */
public abstract class AbstractC7330c extends AbstractC7329b {

    /* renamed from: a */
    private int f18849a;

    /* renamed from: a */
    public abstract void mo24041a(int i2, String str);

    /* renamed from: a */
    public abstract void mo24042a(CampaignUnit campaignUnit, int i2);

    @Override // com.mbridge.msdk.advanced.p308d.AbstractC7329b
    /* renamed from: a */
    public final void mo24152a(List<Frame> list) {
    }

    public AbstractC7330c(int i2) {
        this.f18849a = i2;
    }

    @Override // com.mbridge.msdk.advanced.p308d.AbstractC7329b
    /* renamed from: a */
    public final void mo24153a(List<C7642b> list, CampaignUnit campaignUnit) {
        mo24042a(campaignUnit, this.f18849a);
    }

    @Override // com.mbridge.msdk.advanced.p308d.AbstractC7329b
    /* renamed from: b */
    public final void mo24154b(int i2, String str) {
        mo24041a(i2, str);
    }
}
