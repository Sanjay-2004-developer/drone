package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public final class GS {
    public static String[] A04 = {"1e59kXQlLqMkYu", "73uDxCsdQKWLV7ukq8JJdZs18UKd6swo", "mCuMZDHsEtXcrT2f0", "82", "pR5c7vVXcuaoTTpQp", "OeCOW4uYvzA4LVqnaAabDbQ1U", "2mUnq0j6yY0W6wQrn1U3Lg5rNBUJPBqf", "6oWLaazoE5vpCSBDL9uHOzoNvgEAVE9"};
    public final int A00;
    public final GP A01;
    public final Object A02;
    public final C06149t[] A03;

    public GS(C06149t[] c06149tArr, GO[] goArr, Object obj) {
        this.A03 = c06149tArr;
        this.A01 = new GP(goArr);
        this.A02 = obj;
        this.A00 = c06149tArr.length;
    }

    public final boolean A00(int i2) {
        return this.A03[i2] != null;
    }

    public final boolean A01(GS gs) {
        if (gs == null || gs.A01.A01 != this.A01.A01) {
            return false;
        }
        for (int i2 = 0; i2 < this.A01.A01; i2++) {
            if (!A02(gs, i2)) {
                return false;
            }
        }
        return true;
    }

    public final boolean A02(GS gs, int i2) {
        if (gs == null) {
            return false;
        }
        C06149t[] c06149tArr = this.A03;
        String[] strArr = A04;
        if (strArr[0].length() == strArr[3].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[0] = "XY11p18RHVDFci";
        strArr2[3] = "x2";
        return C0804Hx.A0g(c06149tArr[i2], gs.A03[i2]) && C0804Hx.A0g(this.A01.A00(i2), gs.A01.A00(i2));
    }
}
