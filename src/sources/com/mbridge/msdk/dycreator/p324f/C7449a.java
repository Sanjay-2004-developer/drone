package com.mbridge.msdk.dycreator.p324f;

import com.mbridge.msdk.dycreator.p324f.p325a.InterfaceC7450a;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* compiled from: MBRewardData.java */
/* renamed from: com.mbridge.msdk.dycreator.f.a */
/* loaded from: classes3.dex */
public final class C7449a implements InterfaceC7450a {

    /* renamed from: a */
    private DyOption f19783a;

    /* renamed from: b */
    private CampaignEx f19784b;

    public C7449a(DyOption dyOption) {
        this.f19783a = dyOption;
        this.f19784b = dyOption.getCampaignEx();
    }

    @Override // com.mbridge.msdk.dycreator.p324f.p325a.InterfaceC7450a
    public final CampaignEx getBindData() {
        return this.f19784b;
    }

    @Override // com.mbridge.msdk.dycreator.p324f.p325a.InterfaceC7450a
    public final DyOption getEffectData() {
        return this.f19783a;
    }
}
