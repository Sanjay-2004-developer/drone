package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.trackselection.DefaultTrackSelector$Parameters;

/* renamed from: com.facebook.ads.redexgen.X.GF */
/* loaded from: assets/audience_network.dex */
public final class C4273GF implements Comparable<C4273GF> {
    public static String[] A07 = {"eb8CGYK3prt3t", "dQfQVH0VaiNJA", "r8fXA", "r3rHNRtipUDB7ufPa7P3AvdqyjlNLgla", "2m", "YPC8s", "obzEXxZAmH6P4FrObF", "ImIsZWaiqjX9J"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final DefaultTrackSelector$Parameters A06;

    public C4273GF(Format format, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, int i2) {
        this.A06 = defaultTrackSelector$Parameters;
        this.A05 = C3969Ay.A0H(i2, false) ? 1 : 0;
        this.A03 = C3969Ay.A0K(format, defaultTrackSelector$Parameters.A07) ? 1 : 0;
        this.A02 = (format.A0D & 1) != 0 ? 1 : 0;
        this.A01 = format.A05;
        this.A04 = format.A0C;
        this.A00 = format.A04;
    }

    @Override // java.lang.Comparable
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C4273GF c4273gf) {
        int resultSign;
        int resultSign2;
        int A01;
        int A012;
        int A013;
        int A014;
        int A015;
        int i2 = this.A05;
        int i3 = c4273gf.A05;
        if (i2 != i3) {
            A015 = C3969Ay.A01(i2, i3);
            return A015;
        }
        int i4 = this.A03;
        int i5 = c4273gf.A03;
        if (i4 != i5) {
            A014 = C3969Ay.A01(i4, i5);
            return A014;
        }
        int i6 = this.A02;
        int i7 = c4273gf.A02;
        if (i6 != i7) {
            A013 = C3969Ay.A01(i6, i7);
            return A013;
        }
        if (this.A06.A0D) {
            A012 = C3969Ay.A01(c4273gf.A00, this.A00);
            return A012;
        }
        int i8 = this.A05 != 1 ? -1 : 1;
        int i9 = this.A01;
        int resultSign3 = c4273gf.A01;
        if (i9 != resultSign3) {
            A01 = C3969Ay.A01(i9, resultSign3);
            int i10 = A01 * i8;
            String[] strArr = A07;
            if (strArr[4].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[7] = "P8pKjaXeFiun6";
            strArr2[0] = "9cxjYqXmdfp1O";
            return i10;
        }
        int i11 = this.A04;
        int resultSign4 = c4273gf.A04;
        if (i11 != resultSign4) {
            resultSign2 = C3969Ay.A01(i11, resultSign4);
            return resultSign2 * i8;
        }
        resultSign = C3969Ay.A01(this.A00, c4273gf.A00);
        return resultSign * i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C4273GF c4273gf = (C4273GF) obj;
        if (this.A05 == c4273gf.A05 && this.A03 == c4273gf.A03 && this.A02 == c4273gf.A02 && this.A01 == c4273gf.A01) {
            int i2 = this.A04;
            if (A07[3].charAt(10) != 'D') {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[5] = "D3QBn";
            strArr[2] = "QopBq";
            if (i2 == c4273gf.A04 && this.A00 == c4273gf.A00) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int result = this.A05;
        int i2 = result * 31;
        int result2 = this.A03;
        int result3 = (((i2 + result2) * 31) + this.A02) * 31;
        int result4 = this.A01;
        int result5 = (((result3 + result4) * 31) + this.A04) * 31;
        int result6 = this.A00;
        return result5 + result6;
    }
}
