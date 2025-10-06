package com.facebook.ads.redexgen.p284X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Qc */
/* loaded from: assets/audience_network.dex */
public final class C4907Qc {
    public float A00;
    public EnumC33350Q A01;
    public Map<String, String> A02;

    public C4907Qc(EnumC33350Q enumC33350Q) {
        this(enumC33350Q, 0.0f);
    }

    public C4907Qc(EnumC33350Q enumC33350Q, float f2) {
        this(enumC33350Q, f2, null);
    }

    public C4907Qc(EnumC33350Q enumC33350Q, float f2, Map<String, String> windowParams) {
        this.A01 = enumC33350Q;
        this.A00 = f2;
        if (windowParams != null) {
            this.A02 = windowParams;
        } else {
            this.A02 = new HashMap();
        }
    }

    public final float A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01.A02();
    }

    public final EnumC33350Q A02() {
        return this.A01;
    }

    public final Map<String, String> A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A01 == EnumC33350Q.A0J;
    }
}
