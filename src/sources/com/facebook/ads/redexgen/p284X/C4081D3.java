package com.facebook.ads.redexgen.p284X;

import android.util.Log;
import java.util.Arrays;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.D3 */
/* loaded from: assets/audience_network.dex */
public final class C4081D3 implements InterfaceC5285Wm {
    public static byte[] A03;
    public final long A00;
    public final long[] A01;
    public final long[] A02;

    static {
        A02();
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 1);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{71, 75, 29, 9, 25, 2, 107, 47, 42, Utf8.REPLACEMENT_BYTE, 42, 107, 56, 34, 49, 46, 107, 38, 34, 56, 38, 42, Utf8.REPLACEMENT_BYTE, 40, 35, 113, 107, 0, 52, 36, Utf8.REPLACEMENT_BYTE, 5, 51, 51, Base64.padSymbol, 51, 36};
    }

    public C4081D3(long[] jArr, long[] jArr2, long j2) {
        this.A02 = jArr;
        this.A01 = jArr2;
        this.A00 = j2;
    }

    public static C4081D3 A00(long j2, long j3, C4009Bg c4009Bg, C4361Hh c4361Hh) {
        int A0H;
        long j4 = j3;
        c4361Hh.A0Z(10);
        int numFrames = c4361Hh.A08();
        if (numFrames <= 0) {
            return null;
        }
        int sampleRate = c4009Bg.A03;
        long A0F = C4377Hx.A0F(numFrames, (sampleRate >= 32000 ? 1152 : 576) * 1000000, sampleRate);
        int A0I = c4361Hh.A0I();
        int numFrames2 = c4361Hh.A0I();
        int A0I2 = c4361Hh.A0I();
        c4361Hh.A0Z(2);
        long j5 = j4 + c4009Bg.A02;
        long[] jArr = new long[A0I];
        long[] jArr2 = new long[A0I];
        for (int scale = 0; scale < A0I; scale++) {
            jArr[scale] = (scale * A0F) / A0I;
            jArr2[scale] = Math.max(j4, j5);
            switch (A0I2) {
                case 1:
                    A0H = c4361Hh.A0E();
                    break;
                case 2:
                    A0H = c4361Hh.A0I();
                    break;
                case 3:
                    A0H = c4361Hh.A0G();
                    break;
                case 4:
                    A0H = c4361Hh.A0H();
                    break;
                default:
                    return null;
            }
            j4 += A0H * numFrames2;
        }
        if (j2 != -1 && j2 != j4) {
            Log.w(A01(27, 10, 87), A01(2, 25, 74) + j2 + A01(0, 2, 106) + j4);
        }
        return new C4081D3(jArr, jArr2, A0F);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final long A6k() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final C4011Bi A7l(long j2) {
        int A0B = C4377Hx.A0B(this.A02, j2, true, true);
        C4013Bk c4013Bk = new C4013Bk(this.A02[A0B], this.A01[A0B]);
        if (c4013Bk.A01 < j2) {
            int tableIndex = this.A02.length;
            if (A0B != tableIndex - 1) {
                int tableIndex2 = A0B + 1;
                long j3 = this.A02[tableIndex2];
                int tableIndex3 = A0B + 1;
                C4013Bk nextSeekPoint = new C4013Bk(j3, this.A01[tableIndex3]);
                return new C4011Bi(c4013Bk, nextSeekPoint);
            }
        }
        return new C4011Bi(c4013Bk);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5285Wm
    public final long A7z(long j2) {
        return this.A02[C4377Hx.A0B(this.A01, j2, true, true)];
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final boolean A95() {
        return true;
    }
}
