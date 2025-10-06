package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.WI */
/* loaded from: assets/audience_network.dex */
public final class C5255WI implements InterfaceC4060Cg {
    public static byte[] A0E;
    public static String[] A0F = {"FmtBUqGmzQvxm47AtoGl5GE", "5iXLyJPyDLcaPMUjk1v5bxBpoPhfo", "hif1Xiw3z0OLVixA8K1yUZiszA96", "VzETX2BwbL5Y", "rXQDE7FzOjIY2cTlxG1EbFIaNFkq3NBz", "hyxBaGmEw9nsGl9VO3HFyZpkQthqrgGl", "hfnp76HvDzKR", "cXQxcUyRSwddwq1B1B5vUbLw26Cn"};
    public long A00;
    public long A01;
    public InterfaceC4015Bm A02;
    public C4064Ck A03;
    public String A04;
    public boolean A05;
    public final C4069Cp A09;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean[] A0D = new boolean[3];
    public final C4066Cm A08 = new C4066Cm(7, 128);
    public final C4066Cm A06 = new C4066Cm(8, 128);
    public final C4066Cm A07 = new C4066Cm(6, 128);
    public final C4361Hh A0A = new C4361Hh();

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0E, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 73);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A0E = new byte[]{-47, -60, -65, -64, -54, -118, -68, -47, -66};
    }

    static {
        A01();
    }

    public C5255WI(C4069Cp c4069Cp, boolean z, boolean z2) {
        this.A09 = c4069Cp;
        this.A0B = z;
        this.A0C = z2;
    }

    private void A02(long j2, int i2, int i3, long j3) {
        if (!this.A05 || this.A03.A07()) {
            this.A08.A04(i3);
            this.A06.A04(i3);
            if (!this.A05) {
                if (this.A08.A03() && this.A06.A03()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf(this.A08.A01, this.A08.A00));
                    arrayList.add(Arrays.copyOf(this.A06.A01, this.A06.A00));
                    C4356Hc spsData = C4357Hd.A06(this.A08.A01, 3, this.A08.A00);
                    C4355Hb A05 = C4357Hd.A05(this.A06.A01, 3, this.A06.A00);
                    this.A02.A5j(Format.A03(this.A04, A00(0, 9, 18), null, -1, -1, spsData.A06, spsData.A02, -1.0f, arrayList, -1, spsData.A00, null));
                    this.A05 = true;
                    this.A03.A05(spsData);
                    this.A03.A04(A05);
                    this.A08.A00();
                    this.A06.A00();
                }
            } else if (this.A08.A03()) {
                this.A03.A05(C4357Hd.A06(this.A08.A01, 3, this.A08.A00));
                this.A08.A00();
            } else if (this.A06.A03()) {
                this.A03.A04(C4357Hd.A05(this.A06.A01, 3, this.A06.A00));
                this.A06.A00();
            }
        }
        if (this.A07.A04(i3)) {
            C4066Cm c4066Cm = this.A07;
            String[] strArr = A0F;
            if (strArr[4].charAt(26) == strArr[5].charAt(26)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[4] = "MYiVFEqyRoVR8PpaQvBVtWO0d80axIUe";
            strArr2[5] = "WESehlM6UD3i8IXgr5ZdByrcv93bSxFf";
            int unescapedLength = C4357Hd.A02(c4066Cm.A01, this.A07.A00);
            this.A0A.A0b(this.A07.A01, unescapedLength);
            this.A0A.A0Y(4);
            this.A09.A02(j3, this.A0A);
        }
        this.A03.A02(j2, i2);
    }

    private void A03(long j2, int i2, long j3) {
        if (!this.A05 || this.A03.A07()) {
            this.A08.A01(i2);
            this.A06.A01(i2);
        }
        this.A07.A01(i2);
        this.A03.A03(j2, i2, j3);
    }

    private void A04(byte[] bArr, int i2, int i3) {
        if (!this.A05 || this.A03.A07()) {
            this.A08.A02(bArr, i2, i3);
            this.A06.A02(bArr, i2, i3);
        }
        this.A07.A02(bArr, i2, i3);
        this.A03.A06(bArr, i2, i3);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void A4O(C4361Hh c4361Hh) {
        int offset;
        int A06 = c4361Hh.A06();
        int A07 = c4361Hh.A07();
        byte[] bArr = c4361Hh.A00;
        long j2 = this.A01;
        int offset2 = c4361Hh.A04();
        this.A01 = j2 + offset2;
        InterfaceC4015Bm interfaceC4015Bm = this.A02;
        int offset3 = c4361Hh.A04();
        interfaceC4015Bm.AEr(c4361Hh, offset3);
        while (true) {
            int A04 = C4357Hd.A04(bArr, A06, A07, this.A0D);
            if (A04 == A07) {
                A04(bArr, A06, A07);
                return;
            }
            int lengthToNalUnit = C4357Hd.A01(bArr, A04);
            int i2 = A04 - A06;
            String[] strArr = A0F;
            if (strArr[3].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[3] = "lQl99M6qnQlq";
            strArr2[6] = "jJKIbaSVKHql";
            if (i2 > 0) {
                A04(bArr, A06, A04);
            }
            int i3 = A07 - A04;
            long j3 = this.A01 - i3;
            if (i2 < 0) {
                offset = -i2;
                String[] strArr3 = A0F;
                if (strArr3[7].length() != strArr3[2].length()) {
                    String[] strArr4 = A0F;
                    strArr4[7] = "CFaupTF247UissJwn80OFqAOj9Vx";
                    strArr4[2] = "5OzpI30ijAeJlsq8Y1OyIdlDADpj";
                } else {
                    String[] strArr5 = A0F;
                    strArr5[1] = "eqTKDwhJaRXE4qM7uaf5ert1lQX8N";
                    strArr5[0] = "XXULpdZ36j09HmRAAM7fCX7";
                }
            } else {
                offset = 0;
            }
            A02(j3, i3, offset, this.A00);
            A03(j3, lengthToNalUnit, this.A00);
            A06 = A04 + 3;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void A4l(InterfaceC4005Bc interfaceC4005Bc, C4073Cu c4073Cu) {
        c4073Cu.A05();
        this.A04 = c4073Cu.A04();
        InterfaceC4015Bm AFx = interfaceC4005Bc.AFx(c4073Cu.A03(), 2);
        this.A02 = AFx;
        this.A03 = new C4064Ck(AFx, this.A0B, this.A0C);
        this.A09.A03(interfaceC4005Bc, c4073Cu);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void ADi() {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void ADj(long j2, boolean z) {
        this.A00 = j2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void AEv() {
        C4357Hd.A0B(this.A0D);
        this.A08.A00();
        this.A06.A00();
        this.A07.A00();
        this.A03.A01();
        this.A01 = 0L;
    }
}
