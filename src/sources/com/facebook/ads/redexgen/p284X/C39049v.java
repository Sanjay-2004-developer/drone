package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.9v */
/* loaded from: assets/audience_network.dex */
public final class C39049v {
    public static final C39049v A02;
    public static final C39049v A03;
    public static final C39049v A04;
    public static final C39049v A05;
    public static final C39049v A06;
    public final long A00;
    public final long A01;

    static {
        C39049v c39049v = new C39049v(0L, 0L);
        A04 = c39049v;
        A02 = new C39049v(Long.MAX_VALUE, Long.MAX_VALUE);
        A06 = new C39049v(Long.MAX_VALUE, 0L);
        A05 = new C39049v(0L, Long.MAX_VALUE);
        A03 = c39049v;
    }

    public C39049v(long j2, long j3) {
        C4336HI.A03(j2 >= 0);
        C4336HI.A03(j3 >= 0);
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
        C39049v c39049v = (C39049v) obj;
        return this.A01 == c39049v.A01 && this.A00 == c39049v.A00;
    }

    public final int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }
}
