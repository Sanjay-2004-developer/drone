package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public final class VU implements FW {
    public final C0750Ft A00;
    public final Map<String, C0756Fz> A01;
    public final Map<String, C0751Fu> A02;
    public final long[] A03;

    public VU(C0750Ft c0750Ft, Map<String, C0756Fz> map, Map<String, C0751Fu> map2) {
        Map<String, C0756Fz> emptyMap;
        this.A00 = c0750Ft;
        this.A02 = map2;
        if (map != null) {
            emptyMap = Collections.unmodifiableMap(map);
        } else {
            emptyMap = Collections.emptyMap();
        }
        this.A01 = emptyMap;
        this.A03 = c0750Ft.A0F();
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final List<FV> A6T(long j2) {
        return this.A00.A0D(j2, this.A01, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final long A6t(int i2) {
        return this.A03[i2];
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final int A6u() {
        return this.A03.length;
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final int A7L(long j2) {
        int A0A = C0804Hx.A0A(this.A03, j2, false, false);
        int index = this.A03.length;
        if (A0A < index) {
            return A0A;
        }
        return -1;
    }
}
