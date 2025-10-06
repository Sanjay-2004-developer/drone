package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: assets/audience_network.dex */
public final class WJ implements InterfaceC0667Cg {
    public static byte[] A0D;
    public static final double[] A0E;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public InterfaceC0656Bm A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final boolean[] A0C = new boolean[4];
    public final Ch A0B = new Ch(128);

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Pair<Format, Long> A00(Ch ch, String str) {
        byte[] copyOf = Arrays.copyOf(ch.A02, ch.A00);
        int i2 = copyOf[4] & 255;
        int i3 = copyOf[5] & 255;
        int i4 = (i2 << 4) | (i3 >> 4);
        int i5 = ((i3 & 15) << 8) | (copyOf[6] & 255);
        float f2 = 1.0f;
        switch ((copyOf[7] & 240) >> 4) {
            case 2:
                f2 = (i5 * 4) / (i4 * 3);
                break;
            case 3:
                f2 = (i5 * 16) / (i4 * 9);
                break;
            case 4:
                f2 = (i5 * 121) / (i4 * 100);
                break;
        }
        Format A03 = Format.A03(str, A01(0, 11, 121), null, -1, -1, i4, i5, -1.0f, Collections.singletonList(copyOf), -1, f2, null);
        long j2 = 0;
        int i6 = (copyOf[7] & 15) - 1;
        if (i6 >= 0) {
            double[] dArr = A0E;
            if (i6 < dArr.length) {
                double d2 = dArr[i6];
                int i7 = ch.A01;
                int i8 = (copyOf[i7 + 9] & 96) >> 5;
                if (i8 != (copyOf[i7 + 9] & 31)) {
                    d2 *= (i8 + 1.0d) / (r4 + 1);
                }
                j2 = (long) (1000000.0d / d2);
            }
        }
        return Pair.create(A03, Long.valueOf(j2));
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0D, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 8);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A0D = new byte[]{7, 24, 21, 20, 30, 94, 28, 1, 20, 22, 67};
    }

    static {
        A02();
        A0E = new double[]{23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0667Cg
    public final void A4O(C0788Hh c0788Hh) {
        int A06 = c0788Hh.A06();
        int A07 = c0788Hh.A07();
        byte[] bArr = c0788Hh.A00;
        this.A04 += c0788Hh.A04();
        this.A05.AEr(c0788Hh, c0788Hh.A04());
        while (true) {
            int A04 = C0784Hd.A04(bArr, A06, A07, this.A0C);
            if (A04 == A07) {
                break;
            }
            int i2 = c0788Hh.A00[A04 + 3] & 255;
            if (!this.A07) {
                int i3 = A04 - A06;
                if (i3 > 0) {
                    this.A0B.A01(bArr, A06, A04);
                }
                if (this.A0B.A02(i2, i3 < 0 ? -i3 : 0)) {
                    Pair<Format, Long> A00 = A00(this.A0B, this.A06);
                    this.A05.A5j((Format) A00.first);
                    this.A00 = ((Long) A00.second).longValue();
                    this.A07 = true;
                }
            }
            if (i2 == 0 || i2 == 179) {
                int i4 = A07 - A04;
                if (this.A0A && this.A08 && this.A07) {
                    this.A05.AEs(this.A03, this.A09 ? 1 : 0, ((int) (this.A04 - this.A02)) - i4, i4, null);
                }
                boolean z = this.A0A;
                if (!z || this.A08) {
                    this.A02 = this.A04 - i4;
                    long j2 = this.A01;
                    if (j2 == C.TIME_UNSET) {
                        j2 = z ? this.A03 + this.A00 : 0L;
                    }
                    this.A03 = j2;
                    this.A09 = false;
                    this.A01 = C.TIME_UNSET;
                    this.A0A = true;
                }
                this.A08 = i2 == 0;
            } else if (i2 == 184) {
                this.A09 = true;
            }
            A06 = A04 + 3;
        }
        if (!this.A07) {
            this.A0B.A01(bArr, A06, A07);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0667Cg
    public final void A4l(InterfaceC0648Bc interfaceC0648Bc, C0678Cu c0678Cu) {
        c0678Cu.A05();
        this.A06 = c0678Cu.A04();
        this.A05 = interfaceC0648Bc.AFx(c0678Cu.A03(), 2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0667Cg
    public final void ADi() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0667Cg
    public final void ADj(long j2, boolean z) {
        this.A01 = j2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0667Cg
    public final void AEv() {
        C0784Hd.A0B(this.A0C);
        this.A0B.A00();
        this.A04 = 0L;
        this.A0A = false;
    }
}
