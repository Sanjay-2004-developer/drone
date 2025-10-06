package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.facebook.ads.redexgen.X.Vf, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1144Vf implements InterfaceC0656Bm {
    public static String[] A0F = {"J778k2tN1A71aNteuaiayf8W9Cwuw9", "SddvXAFvjaaaNZPS5hBFE72C4u8NAkzU", "DlS6L0Rs4yOHZbnixJzGuxf7gpgZ1", "jQlCDwUBXdtP", "ybgFHcAQFxf90xR6S9k4k72uXmSANsHZ", "TXMpPdQfareL1guTNfB0PsKfFvbJoTHv", "R2X9ywuliv1XsGmKXBlkokivcnsZ5nAf", "17XTwjN4yTPZEt52JUGlNgZMXTvW6CfX"};
    public long A00;
    public long A01;
    public Format A02;
    public Format A03;
    public C0722Er A04;
    public C0722Er A05;
    public C0722Er A06;
    public InterfaceC0723Es A07;
    public boolean A08;
    public boolean A09;
    public final int A0A;
    public final C0720Ep A0B;
    public final C0721Eq A0C;
    public final GU A0D;
    public final C0788Hh A0E;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A07(XE xe, C0720Ep c0720Ep) {
        int i2;
        long j2 = c0720Ep.A01;
        this.A0E.A0W(1);
        A06(j2, this.A0E.A00, 1);
        long j3 = j2 + 1;
        byte b2 = this.A0E.A00[0];
        boolean z = (b2 & 128) != 0;
        int i3 = b2 & Byte.MAX_VALUE;
        if (xe.A02.A04 == null) {
            xe.A02.A04 = new byte[16];
        }
        A06(j3, xe.A02.A04, i3);
        long j4 = j3 + i3;
        if (z) {
            this.A0E.A0W(2);
            A06(j4, this.A0E.A00, 2);
            j4 += 2;
            i2 = this.A0E.A0I();
        } else {
            i2 = 1;
            if (A0F[4].charAt(3) != 'F') {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[7] = "qfwCamou4xH4TsJy70kUYaPJ1paRPrQS";
            strArr[6] = "GMGbKrn5SK4TcHFeKaSIsaM2NwTeIDah";
        }
        int[] iArr = xe.A02.A06;
        if (iArr == null || iArr.length < i2) {
            iArr = new int[i2];
        }
        int[] iArr2 = xe.A02.A07;
        if (A0F[1].charAt(27) == 'T') {
            throw new RuntimeException();
        }
        A0F[3] = "l74rmj1cvzMl";
        if (iArr2 == null || iArr2.length < i2) {
            iArr2 = new int[i2];
            if (A0F[3].length() != 12) {
                A0F[5] = "mTjJh6O10GTQKtsNTzpZkGXCEgBidJyY";
            } else {
                String[] strArr2 = A0F;
                strArr2[2] = "gGnYbSzqov18WRGS84osGLTli7oQ4";
                strArr2[0] = "bcZjTvBd8pDqGicoFFRFmeT3NfcxuZ";
            }
        }
        if (z) {
            int i4 = i2 * 6;
            this.A0E.A0W(i4);
            A06(j4, this.A0E.A00, i4);
            j4 += i4;
            this.A0E.A0Y(0);
            for (int i5 = 0; i5 < i2; i5++) {
                iArr[i5] = this.A0E.A0I();
                iArr2[i5] = this.A0E.A0H();
            }
        } else {
            iArr[0] = 0;
            iArr2[0] = c0720Ep.A00 - ((int) (j4 - c0720Ep.A01));
        }
        C0655Bl c0655Bl = c0720Ep.A02;
        xe.A02.A03(i2, iArr, iArr2, c0655Bl.A03, xe.A02.A04, c0655Bl.A01, c0655Bl.A02, c0655Bl.A00);
        int i6 = (int) (j4 - c0720Ep.A01);
        c0720Ep.A01 += i6;
        c0720Ep.A00 -= i6;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0656Bm
    public final void AEs(long j2, int i2, int i3, int i4, C0655Bl c0655Bl) {
        if (this.A08) {
            A5j(this.A03);
        }
        if (this.A09) {
            if ((i2 & 1) == 0 || !this.A0C.A0J(j2)) {
                return;
            } else {
                this.A09 = false;
            }
        }
        this.A0C.A0G(j2 + this.A00, i2, (this.A01 - i3) - i4, i3, c0655Bl);
    }

    public C1144Vf(GU gu) {
        this.A0D = gu;
        int A76 = gu.A76();
        this.A0A = A76;
        this.A0C = new C0721Eq();
        this.A0B = new C0720Ep();
        this.A0E = new C0788Hh(32);
        C0722Er c0722Er = new C0722Er(0L, A76);
        this.A04 = c0722Er;
        this.A05 = c0722Er;
        this.A06 = c0722Er;
    }

    private int A00(int i2) {
        if (!this.A06.A02) {
            this.A06.A02(this.A0D.A3T(), new C0722Er(this.A06.A03, this.A0A));
        }
        return Math.min(i2, (int) (this.A06.A03 - this.A01));
    }

    public static Format A01(Format format, long j2) {
        if (format == null) {
            return null;
        }
        if (A0F[5].charAt(18) == 'x') {
            throw new RuntimeException();
        }
        A0F[5] = "lOB1PW6jUN1Flr4ublIocLHYYSFUXZqB";
        if (j2 != 0 && format.A0G != Long.MAX_VALUE) {
            return format.A0H(format.A0G + j2);
        }
        return format;
    }

    private void A02(int i2) {
        long j2 = this.A01 + i2;
        this.A01 = j2;
        if (j2 == this.A06.A03) {
            this.A06 = this.A06.A00;
        }
    }

    private void A03(long j2) {
        while (j2 >= this.A05.A03) {
            this.A05 = this.A05.A00;
        }
    }

    private void A04(long j2) {
        if (j2 == -1) {
            return;
        }
        while (j2 >= this.A04.A03) {
            this.A0D.AEP(this.A04.A01);
            this.A04 = this.A04.A01();
        }
        if (this.A05.A04 < this.A04.A04) {
            this.A05 = this.A04;
        }
    }

    private void A05(long j2, ByteBuffer byteBuffer, int i2) {
        A03(j2);
        while (i2 > 0) {
            int remaining = (int) (this.A05.A03 - j2);
            int min = Math.min(i2, remaining);
            byte[] bArr = this.A05.A01.A01;
            int remaining2 = this.A05.A00(j2);
            byteBuffer.put(bArr, remaining2, min);
            i2 -= min;
            j2 += min;
            if (j2 == this.A05.A03) {
                this.A05 = this.A05.A00;
            }
        }
    }

    private void A06(long j2, byte[] bArr, int i2) {
        A03(j2);
        int i3 = i2;
        while (i3 > 0) {
            int min = Math.min(i3, (int) (this.A05.A03 - j2));
            byte[] bArr2 = this.A05.A01.A01;
            int toCopy = this.A05.A00(j2);
            int remaining = i2 - i3;
            System.arraycopy(bArr2, toCopy, bArr, remaining, min);
            i3 -= min;
            j2 += min;
            if (j2 == this.A05.A03) {
                this.A05 = this.A05.A00;
            }
        }
    }

    private void A08(C0722Er c0722Er) {
        if (!c0722Er.A02) {
            return;
        }
        boolean z = this.A06.A02;
        int i2 = (z ? 1 : 0) + (((int) (this.A06.A04 - c0722Er.A04)) / this.A0A);
        if (A0F[5].charAt(18) == 'x') {
            throw new RuntimeException();
        }
        A0F[1] = "iejtrz5gn5ypfg4If5spWIciPKrb2ZMM";
        GT[] gtArr = new GT[i2];
        for (int i3 = 0; i3 < gtArr.length; i3++) {
            gtArr[i3] = c0722Er.A01;
            c0722Er = c0722Er.A01();
        }
        this.A0D.AEQ(gtArr);
    }

    private final void A09(boolean z) {
        this.A0C.A0H(z);
        A08(this.A04);
        C0722Er c0722Er = new C0722Er(0L, this.A0A);
        this.A04 = c0722Er;
        this.A05 = c0722Er;
        this.A06 = c0722Er;
        this.A01 = 0L;
        this.A0D.AFy();
    }

    public final int A0A() {
        return this.A0C.A07();
    }

    public final int A0B() {
        return this.A0C.A05();
    }

    public final int A0C() {
        return this.A0C.A06();
    }

    public final int A0D(long j2, boolean z, boolean z2) {
        return this.A0C.A08(j2, z, z2);
    }

    public final int A0E(C9X c9x, XE xe, boolean z, boolean z2, long j2) {
        int result = this.A0C.A09(c9x, xe, z, z2, this.A02, this.A0B);
        switch (result) {
            case -5:
                this.A02 = c9x.A00;
                return -5;
            case -4:
                if (!xe.A04()) {
                    if (xe.A00 < j2) {
                        String[] strArr = A0F;
                        String str = strArr[2];
                        String str2 = strArr[0];
                        int length = str.length();
                        int result2 = str2.length();
                        if (length == result2) {
                            throw new RuntimeException();
                        }
                        A0F[3] = "3oC8GcXqxYNt";
                        xe.A00(Integer.MIN_VALUE);
                    }
                    if (xe.A0A()) {
                        A07(xe, this.A0B);
                    }
                    int result3 = this.A0B.A00;
                    xe.A09(result3);
                    long j3 = this.A0B.A01;
                    ByteBuffer byteBuffer = xe.A01;
                    int result4 = this.A0B.A00;
                    A05(j3, byteBuffer, result4);
                    return -4;
                }
                return -4;
            case -3:
                return -3;
            default:
                throw new IllegalStateException();
        }
    }

    public final long A0F() {
        return this.A0C.A0B();
    }

    public final Format A0G() {
        return this.A0C.A0E();
    }

    public final void A0H() {
        A04(this.A0C.A0A());
    }

    public final void A0I() {
        A09(false);
    }

    public final void A0J() {
        this.A0C.A0F();
        this.A05 = this.A04;
    }

    public final void A0K(long j2, boolean z, boolean z2) {
        A04(this.A0C.A0D(j2, z, z2));
    }

    public final void A0L(InterfaceC0723Es interfaceC0723Es) {
        this.A07 = interfaceC0723Es;
    }

    public final boolean A0M() {
        return this.A0C.A0I();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0656Bm
    public final void A5j(Format format) {
        Format A01 = A01(format, this.A00);
        boolean formatChanged = this.A0C.A0K(A01);
        this.A03 = format;
        this.A08 = false;
        InterfaceC0723Es interfaceC0723Es = this.A07;
        if (interfaceC0723Es != null && formatChanged) {
            interfaceC0723Es.ADI(A01);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0656Bm
    public final int AEq(InterfaceC0647Bb interfaceC0647Bb, int i2, boolean z) throws IOException, InterruptedException {
        int read = interfaceC0647Bb.read(this.A06.A01.A01, this.A06.A00(this.A01), A00(i2));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        A02(read);
        return read;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0656Bm
    public final void AEr(C0788Hh c0788Hh, int i2) {
        while (i2 > 0) {
            int A00 = A00(i2);
            byte[] bArr = this.A06.A01.A01;
            int bytesAppended = this.A06.A00(this.A01);
            c0788Hh.A0c(bArr, bytesAppended, A00);
            i2 -= A00;
            A02(A00);
        }
    }
}
