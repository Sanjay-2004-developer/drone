package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Ws, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1180Ws extends AbstractC0657Bo {
    public static byte[] A05;
    public static String[] A06 = {"S6oix22WW3XrOL6PgcbxfAkEtHdPkPhf", "4OWz7hl1Zq8qyI8tM", "clV1g7mDIxTidmwZ1CuuG8s1lTi1VXAM", "4pPGx9", "ltKNubnfMHDxlo41G", "61sVTIAUswj0oFXzD6", "V6Pb0wOPN8cWCdQmqK9dHxyDUr6EkDd0", "qXRSabgl4tCI0bSRqPqCbhaUnodlSpfB"};
    public int A00;
    public int A01;
    public boolean A02;
    public final C0788Hh A03;
    public final C0788Hh A04;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 63);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{71, 120, 117, 116, 126, 49, 119, 126, 99, 124, 112, 101, 49, Byte.MAX_VALUE, 126, 101, 49, 98, 100, 97, 97, 126, 99, 101, 116, 117, 43, 49, 39, 56, 53, 52, 62, 126, 48, 39, 50};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.AbstractC0657Bo
    public final void A0B(C0788Hh c0788Hh, long j2) throws C05989d {
        int A0E = c0788Hh.A0E();
        long A09 = j2 + (c0788Hh.A09() * 1000);
        if (A0E == 0 && !this.A02) {
            C0788Hh c0788Hh2 = new C0788Hh(new byte[c0788Hh.A04()]);
            c0788Hh.A0c(c0788Hh2.A00, 0, c0788Hh.A04());
            C0806Hz A00 = C0806Hz.A00(c0788Hh2);
            this.A01 = A00.A02;
            super.A00.A5j(Format.A03(null, A00(28, 9, 110), null, -1, -1, A00.A03, A00.A01, -1.0f, A00.A04, -1, A00.A00, null));
            this.A02 = true;
            return;
        }
        if (A0E == 1 && this.A02) {
            byte[] bArr = this.A03.A00;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i2 = 4 - this.A01;
            int i3 = 0;
            while (c0788Hh.A04() > 0) {
                c0788Hh.A0c(this.A03.A00, i2, this.A01);
                this.A03.A0Y(0);
                int A0H = this.A03.A0H();
                this.A04.A0Y(0);
                super.A00.AEr(this.A04, 4);
                super.A00.AEr(c0788Hh, A0H);
                i3 = i3 + 4 + A0H;
            }
            super.A00.AEs(A09, this.A00 != 1 ? 0 : 1, i3, 0, null);
        }
    }

    static {
        A01();
    }

    public C1180Ws(InterfaceC0656Bm interfaceC0656Bm) {
        super(interfaceC0656Bm);
        this.A04 = new C0788Hh(C0784Hd.A03);
        this.A03 = new C0788Hh(4);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0657Bo
    public final boolean A0C(C0788Hh c0788Hh) throws C1181Wt {
        int frameType = c0788Hh.A0E();
        int header = frameType >> 4;
        int i2 = header & 15;
        int i3 = frameType & 15;
        if (i3 == 7) {
            this.A00 = i2;
            if (A06[2].charAt(25) == 118) {
                throw new RuntimeException();
            }
            A06[5] = "9goNtADcrLhK1amHV7";
            return i2 != 5;
        }
        throw new C1181Wt(A00(0, 28, 46) + i3);
    }
}
