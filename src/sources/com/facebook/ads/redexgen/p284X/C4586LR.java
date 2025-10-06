package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.VideoStartReason;

/* renamed from: com.facebook.ads.redexgen.X.LR */
/* loaded from: assets/audience_network.dex */
public final class C4586LR {
    public static EnumC4852Pj A00(VideoStartReason videoStartReason) {
        switch (C4585LQ.A00[videoStartReason.ordinal()]) {
            case 1:
                return EnumC4852Pj.A02;
            case 2:
                return EnumC4852Pj.A03;
            case 3:
                return EnumC4852Pj.A04;
            default:
                return EnumC4852Pj.A03;
        }
    }
}
