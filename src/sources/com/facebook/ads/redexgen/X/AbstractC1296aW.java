package com.facebook.ads.redexgen.X;

import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;

/* renamed from: com.facebook.ads.redexgen.X.aW, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC1296aW implements InterfaceC03900o {
    public int A00;
    public long A01;
    public RewardData A02;

    public abstract int A0G();

    public abstract C1C A0H();

    public abstract boolean A0I();

    public final void A00(int i2) {
        this.A00 = i2;
    }

    public final void A01(long j2) {
        this.A01 = j2;
    }

    public final void A02(RewardData rewardData) {
        this.A02 = rewardData;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03900o
    public final AdPlacementType A7W() {
        return AdPlacementType.REWARDED_VIDEO;
    }
}
