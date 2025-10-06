package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C06169v {
    public static final C06169v A02;
    public static final C06169v A03;
    public static final C06169v A04;
    public static final C06169v A05;
    public static final C06169v A06;
    public final long A00;
    public final long A01;

    static {
        C06169v c06169v = new C06169v(0L, 0L);
        A04 = c06169v;
        A02 = new C06169v(Long.MAX_VALUE, Long.MAX_VALUE);
        A06 = new C06169v(Long.MAX_VALUE, 0L);
        A05 = new C06169v(0L, Long.MAX_VALUE);
        A03 = c06169v;
    }

    public C06169v(long j2, long j3) {
        HI.A03(j2 >= 0);
        HI.A03(j3 >= 0);
        this.A01 = j2;
        this.A00 = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C06169v c06169v = (C06169v) obj;
        return this.A01 == c06169v.A01 && this.A00 == c06169v.A00;
    }

    public final int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }
}
