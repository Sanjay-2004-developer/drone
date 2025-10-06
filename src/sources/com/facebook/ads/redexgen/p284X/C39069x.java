package com.facebook.ads.redexgen.p284X;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.facebook.ads.redexgen.X.9x */
/* loaded from: assets/audience_network.dex */
public final class C39069x {
    public static String[] A06 = {"WwB4b7", "9U9mb9jKte7kllJhP3clLvI5b73", "TDqEL0AoY", "4IvfGYKFDovhkqqhRuF", "llxeZdB1AGHDFzy1eOGJjj7vjbGoDyRo", "wyDFlV", "VELYNO0Lyu3d7b6TF4mD3ooMbXgWeIiM", "iuggwru9v4rPlYsWAIf5ZcemLGs"};
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public long A04;
    public C4203F7 A05;

    public final int A00() {
        return this.A05.A00;
    }

    public final int A01(int i2) {
        return this.A05.A04[i2].A00;
    }

    public final int A02(int i2) {
        return this.A05.A04[i2].A00();
    }

    public final int A03(int i2, int i3) {
        return this.A05.A04[i2].A01(i3);
    }

    public final int A04(long j2) {
        return this.A05.A00(j2);
    }

    public final int A05(long j2) {
        return this.A05.A01(j2);
    }

    public final long A06() {
        return this.A05.A01;
    }

    public final long A07() {
        return this.A01;
    }

    public final long A08() {
        return C38629E.A01(this.A04);
    }

    public final long A09(int i2) {
        return this.A05.A03[i2];
    }

    public final long A0A(int i2, int i3) {
        C4201F5 c4201f5 = this.A05.A04[i2];
        if (c4201f5.A00 == -1) {
            return C7963C.TIME_UNSET;
        }
        long[] jArr = c4201f5.A02;
        if (A06[2].length() != 9) {
            throw new RuntimeException();
        }
        A06[2] = "IGBMGqW3m";
        return jArr[i3];
    }

    public final C39069x A0B(Object obj, Object obj2, int i2, long j2, long j3) {
        return A0C(obj, obj2, i2, j2, j3, C4203F7.A06);
    }

    public final C39069x A0C(Object obj, Object obj2, int i2, long j2, long j3, C4203F7 c4203f7) {
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = i2;
        this.A01 = j2;
        this.A04 = j3;
        this.A05 = c4203f7;
        return this;
    }

    public final boolean A0D(int i2) {
        return !this.A05.A04[i2].A02();
    }

    public final boolean A0E(int i2, int i3) {
        C4201F5 c4201f5 = this.A05.A04[i2];
        return (c4201f5.A00 == -1 || c4201f5.A01[i3] == 0) ? false : true;
    }
}
