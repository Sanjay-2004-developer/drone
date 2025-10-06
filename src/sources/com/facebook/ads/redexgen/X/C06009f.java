package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.9f, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C06009f {
    public static final C06009f A04 = new C06009f(1.0f);
    public final float A00;
    public final float A01;
    public final boolean A02;
    public final int A03;

    public C06009f(float f2) {
        this(f2, 1.0f, false);
    }

    public C06009f(float f2, float f3, boolean z) {
        HI.A03(f2 > 0.0f);
        HI.A03(f3 > 0.0f);
        this.A01 = f2;
        this.A00 = f3;
        this.A02 = z;
        this.A03 = Math.round(1000.0f * f2);
    }

    public final long A00(long j2) {
        return this.A03 * j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C06009f c06009f = (C06009f) obj;
        return this.A01 == c06009f.A01 && this.A00 == c06009f.A00 && this.A02 == c06009f.A02;
    }

    public final int hashCode() {
        return (((((17 * 31) + Float.floatToRawIntBits(this.A01)) * 31) + Float.floatToRawIntBits(this.A00)) * 31) + (this.A02 ? 1 : 0);
    }
}
