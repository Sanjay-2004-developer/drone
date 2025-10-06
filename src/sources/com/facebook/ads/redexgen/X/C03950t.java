package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdPlacementType;

/* renamed from: com.facebook.ads.redexgen.X.0t, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C03950t {
    public static InterfaceC03900o A00;

    public final InterfaceC03900o A00(YA ya, AdPlacementType adPlacementType) {
        InterfaceC03900o interfaceC03900o = A00;
        if (interfaceC03900o != null) {
            return interfaceC03900o;
        }
        switch (C03940s.A00[adPlacementType.ordinal()]) {
            case 1:
                return new C1310ak();
            case 2:
                return new C1309aj();
            case 3:
                return new C1307ah(ya);
            case 4:
                return new FD(ya);
            case 5:
                return new FA();
            default:
                return null;
        }
    }
}
