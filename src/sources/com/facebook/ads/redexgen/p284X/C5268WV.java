package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.WV */
/* loaded from: assets/audience_network.dex */
public final class C5268WV extends AbstractC4052CW {
    public static byte[] A01;
    public static String[] A02 = {"sf1snlIsJ6W0T2FnClxHrZdECoWprGfm", "N", "", "r2HEyqcTBk5ynLpIwHNeKGT5pvsr0hUz", "VJBF4MChRorpvGWaO0TH3IkbIinT6ci", "gVX", "V2gxFGplaBAwDTpDKBzIrO8nmlXbG3Ru", "XRqJkaMKHgiwUJro7qWKl9bCL3sckU6K"};
    public static final int A03;
    public static final byte[] A04;
    public boolean A00;

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 10);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{42, 21, 16, 22, 79, 91, 74, 71, 65, 1, 65, 94, 91, 93};
    }

    static {
        A02();
        A03 = C4377Hx.A08(A01(0, 4, 111));
        A04 = new byte[]{79, 112, 117, 115, 72, 101, 97, 100};
    }

    private long A00(byte[] bArr) {
        int i2;
        int i3;
        int frames = bArr[0] & 255;
        int toc = frames & 3;
        switch (toc) {
            case 0:
                i2 = 1;
                break;
            case 1:
            case 2:
                i2 = 2;
                break;
            default:
                int toc2 = bArr[1];
                i2 = toc2 & 63;
                break;
        }
        int frames2 = frames >> 3;
        int i4 = frames2 & 3;
        if (frames2 >= 16) {
            if (A02[5].length() != 3) {
                throw new RuntimeException();
            }
            A02[5] = "Fg3";
            i3 = 2500 << i4;
        } else if (frames2 >= 12) {
            int toc3 = i4 & 1;
            i3 = 10000 << toc3;
        } else if (A02[2].length() != 12) {
            A02[2] = "pnsJXiCpejNcXc3iNsNdzofu9hZ";
            if (i4 == 3) {
                i3 = 60000;
            } else {
                i3 = 10000 << i4;
            }
        } else {
            throw new RuntimeException();
        }
        return i2 * i3;
    }

    private void A03(List<byte[]> initializationData, int i2) {
        initializationData.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((i2 * C7963C.NANOS_PER_SECOND) / 48000).array());
    }

    public static boolean A04(C4361Hh c4361Hh) {
        int A042 = c4361Hh.A04();
        byte[] bArr = A04;
        if (A042 < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        c4361Hh.A0c(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4052CW
    public final long A07(C4361Hh c4361Hh) {
        return A04(A00(c4361Hh.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4052CW
    public final void A09(boolean z) {
        super.A09(z);
        if (z) {
            this.A00 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4052CW
    public final boolean A0A(C4361Hh c4361Hh, long j2, C4051CV c4051cv) throws IOException, InterruptedException {
        if (!this.A00) {
            byte[] copyOf = Arrays.copyOf(c4361Hh.A00, c4361Hh.A07());
            int i2 = copyOf[9] & 255;
            int i3 = ((copyOf[11] & 255) << 8) | (copyOf[10] & 255);
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(copyOf);
            A03(arrayList, i3);
            A03(arrayList, 3840);
            c4051cv.A00 = Format.A07(null, A01(4, 10, 36), null, -1, -1, i2, 48000, arrayList, null, 0, null);
            this.A00 = true;
            return true;
        }
        boolean z = c4361Hh.A08() == A03;
        c4361Hh.A0Y(0);
        return z;
    }
}
