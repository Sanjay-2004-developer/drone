package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.GS */
/* loaded from: assets/audience_network.dex */
public final class C4284GS {
    public static String[] A04 = {"1e59kXQlLqMkYu", "73uDxCsdQKWLV7ukq8JJdZs18UKd6swo", "mCuMZDHsEtXcrT2f0", "82", "pR5c7vVXcuaoTTpQp", "OeCOW4uYvzA4LVqnaAabDbQ1U", "2mUnq0j6yY0W6wQrn1U3Lg5rNBUJPBqf", "6oWLaazoE5vpCSBDL9uHOzoNvgEAVE9"};
    public final int A00;
    public final C4281GP A01;
    public final Object A02;
    public final C39029t[] A03;

    public C4284GS(C39029t[] c39029tArr, InterfaceC4280GO[] interfaceC4280GOArr, Object obj) {
        this.A03 = c39029tArr;
        this.A01 = new C4281GP(interfaceC4280GOArr);
        this.A02 = obj;
        this.A00 = c39029tArr.length;
    }

    public final boolean A00(int i2) {
        return this.A03[i2] != null;
    }

    public final boolean A01(C4284GS c4284gs) {
        if (c4284gs == null || c4284gs.A01.A01 != this.A01.A01) {
            return false;
        }
        for (int i2 = 0; i2 < this.A01.A01; i2++) {
            if (!A02(c4284gs, i2)) {
                return false;
            }
        }
        return true;
    }

    public final boolean A02(C4284GS c4284gs, int i2) {
        if (c4284gs == null) {
            return false;
        }
        C39029t[] c39029tArr = this.A03;
        String[] strArr = A04;
        if (strArr[0].length() == strArr[3].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[0] = "XY11p18RHVDFci";
        strArr2[3] = "x2";
        return C4377Hx.A0g(c39029tArr[i2], c4284gs.A03[i2]) && C4377Hx.A0g(this.A01.A00(i2), c4284gs.A01.A00(i2));
    }
}
