package com.mbridge.msdk.reward.p386d;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import com.mbridge.msdk.out.Frame;
import java.util.List;

/* compiled from: RewarLoadVideoResponseHandler.java */
/* renamed from: com.mbridge.msdk.reward.d.a */
/* loaded from: classes3.dex */
public abstract class AbstractC8101a extends AbstractC8103c {
    /* renamed from: a */
    public abstract void mo27387a(int i2, String str, int i3);

    /* renamed from: a */
    public abstract void mo27388a(CampaignUnit campaignUnit);

    @Override // com.mbridge.msdk.reward.p386d.AbstractC8103c
    /* renamed from: a */
    public final void mo27505a(List<Frame> list) {
    }

    @Override // com.mbridge.msdk.reward.p386d.AbstractC8103c
    /* renamed from: a */
    public final void mo27506a(List<C7642b> list, CampaignUnit campaignUnit) {
        mo27388a(campaignUnit);
    }

    @Override // com.mbridge.msdk.reward.p386d.AbstractC8103c
    /* renamed from: b */
    public final void mo27507b(int i2, String str, int i3) {
        mo27387a(i2, str, i3);
    }
}
