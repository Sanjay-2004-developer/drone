package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.60 */
/* loaded from: assets/audience_network.dex */
public final class C367760 {
    public final long A00;
    public final EnumC36765z A01;
    public final String A02;
    public final boolean A03;

    public C367760(String str, boolean z, EnumC36765z enumC36765z) {
        this(str, z, enumC36765z, System.currentTimeMillis());
    }

    public C367760(String str, boolean z, EnumC36765z enumC36765z, long j2) {
        this.A02 = str;
        this.A03 = z;
        this.A01 = enumC36765z;
        this.A00 = j2;
    }

    public static C367760 A00() {
        return new C367760("", true, EnumC36765z.A06, -1L);
    }

    public final long A01() {
        return this.A00;
    }

    public final EnumC36765z A02() {
        return this.A01;
    }

    public final String A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A03;
    }
}
