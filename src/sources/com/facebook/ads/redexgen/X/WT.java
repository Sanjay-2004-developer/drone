package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class WT extends CW {
    public static byte[] A05;
    public static String[] A06 = {"yJHQcBl4f4L", "G0ieIp3rn9VMbRQq", "FaSr", "diNTGhkPk6T4rZ0cbtlCtFUtzgnoDDOW", "ZsfK02RsUHO", "uQbwEIiYvgO", "fIpYaZEOmsgiiOCz2AK4PDqwDhI8GLBw", "t90Xt1PXy7A3GvR50K3KPdbeyD"};
    public int A00;
    public CY A01;
    public C0664Ca A02;
    public C0665Cc A03;
    public boolean A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final CY A02(C0788Hh c0788Hh) throws IOException {
        if (this.A03 == null) {
            this.A03 = C0666Cd.A04(c0788Hh);
            return null;
        }
        if (this.A02 == null) {
            this.A02 = C0666Cd.A03(c0788Hh);
            return null;
        }
        byte[] bArr = new byte[c0788Hh.A07()];
        System.arraycopy(c0788Hh.A00, 0, bArr, 0, c0788Hh.A07());
        return new CY(this.A03, this.A02, bArr, C0666Cd.A0C(c0788Hh, this.A03.A05), C0666Cd.A00(r4.length - 1));
    }

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 45);
        }
        return new String(copyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{88, 76, 93, 80, 86, 22, 79, 86, 75, 91, 80, 74};
    }

    static {
        A04();
    }

    public static int A00(byte b2, int i2, int i3) {
        return (b2 >> i3) & (255 >>> (8 - i2));
    }

    public static int A01(byte b2, CY cy) {
        if (!cy.A04[A00(b2, cy.A00, 1)].A03) {
            int modeNumber = cy.A02.A03;
            return modeNumber;
        }
        int modeNumber2 = cy.A02.A04;
        return modeNumber2;
    }

    public static void A05(C0788Hh c0788Hh, long j2) {
        c0788Hh.A0X(c0788Hh.A07() + 4);
        c0788Hh.A00[c0788Hh.A07() - 4] = (byte) (j2 & 255);
        c0788Hh.A00[c0788Hh.A07() - 3] = (byte) ((j2 >>> 8) & 255);
        c0788Hh.A00[c0788Hh.A07() - 2] = (byte) ((j2 >>> 16) & 255);
        c0788Hh.A00[c0788Hh.A07() - 1] = (byte) (255 & (j2 >>> 24));
    }

    public static boolean A06(C0788Hh c0788Hh) {
        try {
            return C0666Cd.A0A(1, c0788Hh, true);
        } catch (C05989d unused) {
            return false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.CW
    public final long A07(C0788Hh c0788Hh) {
        int i2 = 0;
        if ((c0788Hh.A00[0] & 1) == 1) {
            return -1L;
        }
        int A01 = A01(c0788Hh.A00[0], this.A01);
        if (this.A04) {
            int packetBlockSize = this.A00;
            i2 = (packetBlockSize + A01) / 4;
        }
        A05(c0788Hh, i2);
        this.A04 = true;
        int samplesInPacket = A06[2].length();
        if (samplesInPacket == 7) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[6] = "lV1SPFBYbG5lxAnFlWta4jj5erMHhp00";
        strArr[3] = "grWENQhpkSsLY54DCH6OLJaVWIdWM4Dq";
        this.A00 = A01;
        return i2;
    }

    @Override // com.facebook.ads.redexgen.X.CW
    public final void A08(long j2) {
        super.A08(j2);
        this.A04 = j2 != 0;
        C0665Cc c0665Cc = this.A03;
        this.A00 = c0665Cc != null ? c0665Cc.A03 : 0;
    }

    @Override // com.facebook.ads.redexgen.X.CW
    public final void A09(boolean z) {
        super.A09(z);
        if (z) {
            this.A01 = null;
            this.A03 = null;
            this.A02 = null;
        }
        this.A00 = 0;
        this.A04 = false;
    }

    @Override // com.facebook.ads.redexgen.X.CW
    public final boolean A0A(C0788Hh c0788Hh, long j2, CV cv) throws IOException, InterruptedException {
        if (this.A01 == null) {
            CY A02 = A02(c0788Hh);
            this.A01 = A02;
            if (A02 == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.A01.A02.A09);
            arrayList.add(this.A01.A03);
            cv.A00 = Format.A07(null, A03(0, 12, 20), null, this.A01.A02.A02, -1, this.A01.A02.A05, (int) this.A01.A02.A06, arrayList, null, 0, null);
            return true;
        }
        return false;
    }
}
