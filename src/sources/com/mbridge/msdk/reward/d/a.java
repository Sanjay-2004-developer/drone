package com.mbridge.msdk.reward.d;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.out.Frame;
import java.util.List;

/* compiled from: RewarLoadVideoResponseHandler.java */
/* loaded from: classes3.dex */
public abstract class a extends c {
    public abstract void a(int i2, String str, int i3);

    public abstract void a(CampaignUnit campaignUnit);

    @Override // com.mbridge.msdk.reward.d.c
    public final void a(List<Frame> list) {
    }

    @Override // com.mbridge.msdk.reward.d.c
    public final void a(List<com.mbridge.msdk.foundation.same.net.d.b> list, CampaignUnit campaignUnit) {
        a(campaignUnit);
    }

    @Override // com.mbridge.msdk.reward.d.c
    public final void b(int i2, String str, int i3) {
        a(i2, str, i3);
    }
}
