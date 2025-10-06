package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.WT */
/* loaded from: assets/audience_network.dex */
public final class C5266WT extends AbstractC4052CW {
    public static byte[] A05;
    public static String[] A06 = {"yJHQcBl4f4L", "G0ieIp3rn9VMbRQq", "FaSr", "diNTGhkPk6T4rZ0cbtlCtFUtzgnoDDOW", "ZsfK02RsUHO", "uQbwEIiYvgO", "fIpYaZEOmsgiiOCz2AK4PDqwDhI8GLBw", "t90Xt1PXy7A3GvR50K3KPdbeyD"};
    public int A00;
    public C4054CY A01;
    public C4056Ca A02;
    public C4058Cc A03;
    public boolean A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final C4054CY A02(C4361Hh c4361Hh) throws IOException {
        if (this.A03 == null) {
            this.A03 = C4059Cd.A04(c4361Hh);
            return null;
        }
        if (this.A02 == null) {
            this.A02 = C4059Cd.A03(c4361Hh);
            return null;
        }
        byte[] bArr = new byte[c4361Hh.A07()];
        System.arraycopy(c4361Hh.A00, 0, bArr, 0, c4361Hh.A07());
        return new C4054CY(this.A03, this.A02, bArr, C4059Cd.A0C(c4361Hh, this.A03.A05), C4059Cd.A00(r4.length - 1));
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

    public static int A01(byte b2, C4054CY c4054cy) {
        if (!c4054cy.A04[A00(b2, c4054cy.A00, 1)].A03) {
            int modeNumber = c4054cy.A02.A03;
            return modeNumber;
        }
        int modeNumber2 = c4054cy.A02.A04;
        return modeNumber2;
    }

    public static void A05(C4361Hh c4361Hh, long j2) {
        c4361Hh.A0X(c4361Hh.A07() + 4);
        c4361Hh.A00[c4361Hh.A07() - 4] = (byte) (j2 & 255);
        c4361Hh.A00[c4361Hh.A07() - 3] = (byte) ((j2 >>> 8) & 255);
        c4361Hh.A00[c4361Hh.A07() - 2] = (byte) ((j2 >>> 16) & 255);
        c4361Hh.A00[c4361Hh.A07() - 1] = (byte) (255 & (j2 >>> 24));
    }

    public static boolean A06(C4361Hh c4361Hh) {
        try {
            return C4059Cd.A0A(1, c4361Hh, true);
        } catch (C38869d unused) {
            return false;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4052CW
    public final long A07(C4361Hh c4361Hh) {
        int i2 = 0;
        if ((c4361Hh.A00[0] & 1) == 1) {
            return -1L;
        }
        int A01 = A01(c4361Hh.A00[0], this.A01);
        if (this.A04) {
            int packetBlockSize = this.A00;
            i2 = (packetBlockSize + A01) / 4;
        }
        A05(c4361Hh, i2);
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

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4052CW
    public final void A08(long j2) {
        super.A08(j2);
        this.A04 = j2 != 0;
        C4058Cc c4058Cc = this.A03;
        this.A00 = c4058Cc != null ? c4058Cc.A03 : 0;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4052CW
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

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4052CW
    public final boolean A0A(C4361Hh c4361Hh, long j2, C4051CV c4051cv) throws IOException, InterruptedException {
        if (this.A01 == null) {
            C4054CY A02 = A02(c4361Hh);
            this.A01 = A02;
            if (A02 == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.A01.A02.A09);
            arrayList.add(this.A01.A03);
            c4051cv.A00 = Format.A07(null, A03(0, 12, 20), null, this.A01.A02.A02, -1, this.A01.A02.A05, (int) this.A01.A02.A06, arrayList, null, 0, null);
            return true;
        }
        return false;
    }
}
