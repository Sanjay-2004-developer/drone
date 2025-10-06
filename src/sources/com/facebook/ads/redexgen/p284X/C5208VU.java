package com.facebook.ads.redexgen.p284X;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.VU */
/* loaded from: assets/audience_network.dex */
public final class C5208VU implements InterfaceC4228FW {
    public final C4251Ft A00;
    public final Map<String, C4257Fz> A01;
    public final Map<String, C4252Fu> A02;
    public final long[] A03;

    public C5208VU(C4251Ft c4251Ft, Map<String, C4257Fz> map, Map<String, C4252Fu> map2) {
        Map<String, C4257Fz> emptyMap;
        this.A00 = c4251Ft;
        this.A02 = map2;
        if (map != null) {
            emptyMap = Collections.unmodifiableMap(map);
        } else {
            emptyMap = Collections.emptyMap();
        }
        this.A01 = emptyMap;
        this.A03 = c4251Ft.A0F();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final List<C4227FV> A6T(long j2) {
        return this.A00.A0D(j2, this.A01, this.A02);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final long A6t(int i2) {
        return this.A03[i2];
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final int A6u() {
        return this.A03.length;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final int A7L(long j2) {
        int A0A = C4377Hx.A0A(this.A03, j2, false, false);
        int index = this.A03.length;
        if (A0A < index) {
            return A0A;
        }
        return -1;
    }
}
