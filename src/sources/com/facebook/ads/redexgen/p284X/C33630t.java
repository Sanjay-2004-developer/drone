package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.protocol.AdPlacementType;

/* renamed from: com.facebook.ads.redexgen.X.0t */
/* loaded from: assets/audience_network.dex */
public final class C33630t {
    public static InterfaceC33580o A00;

    public final InterfaceC33580o A00(C5371YA c5371ya, AdPlacementType adPlacementType) {
        InterfaceC33580o interfaceC33580o = A00;
        if (interfaceC33580o != null) {
            return interfaceC33580o;
        }
        switch (C33620s.A00[adPlacementType.ordinal()]) {
            case 1:
                return new C5528ak();
            case 2:
                return new C5527aj();
            case 3:
                return new C5525ah(c5371ya);
            case 4:
                return new C4209FD(c5371ya);
            case 5:
                return new C4206FA();
            default:
                return null;
        }
    }
}
