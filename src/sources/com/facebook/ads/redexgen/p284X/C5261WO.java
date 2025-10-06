package com.facebook.ads.redexgen.p284X;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.WO */
/* loaded from: assets/audience_network.dex */
public final class C5261WO implements InterfaceC4003Ba {
    public static byte[] A04;
    public static String[] A05 = {"zdP8mq1V4qx9ZCdsfAD4NG7cLFVpQAAe", "koAkuIv", "fyRTvmHGGGsRl9BV6D3JToZwd0QymLEV", "Ol6FmQC", "pWzJ4KWOtVeOprDRKRooJjLfCIz1i7Yl", "FaGWZpOEFJ3DEiDU22ljd64Ld5pUV9HD", "txEKQBUTk3v9kOkzxdvVTnLo1IME9gDG", "VQ1knBpCfCAoSCLl3kVfN2N5wBdN5LBp"};
    public static final InterfaceC4006Bd A06;
    public static final int A07;
    public boolean A00;
    public final long A01;
    public final C5260WN A02;
    public final C4361Hh A03;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = copyOfRange.length;
            String[] strArr = A05;
            if (strArr[2].charAt(21) == strArr[4].charAt(21)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[6] = "6nR4pRT1Z5KTQHbqvhpghrBhlvQkSoKV";
            strArr2[5] = "SkXTa4uQceGhkSQtr6wVij7rDC15CMq5";
            if (i5 >= length) {
                return new String(copyOfRange);
            }
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 67);
            i5++;
        }
    }

    public static void A01() {
        A04 = new byte[]{66, 79, 56};
    }

    static {
        A01();
        A06 = new C5262WP();
        A07 = C4377Hx.A08(A00(0, 3, 72));
    }

    public C5261WO() {
        this(0L);
    }

    public C5261WO(long j2) {
        this.A01 = j2;
        this.A02 = new C5260WN(true);
        this.A03 = new C4361Hh(200);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final void A8e(InterfaceC4005Bc interfaceC4005Bc) {
        this.A02.A4l(interfaceC4005Bc, new C4073Cu(0, 1));
        interfaceC4005Bc.A5T();
        interfaceC4005Bc.AEx(new C5299X0(C7963C.TIME_UNSET));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final int AE9(InterfaceC4004Bb interfaceC4004Bb, C4010Bh c4010Bh) throws IOException, InterruptedException {
        int read = interfaceC4004Bb.read(this.A03.A00, 0, 200);
        if (read == -1) {
            return -1;
        }
        this.A03.A0Y(0);
        this.A03.A0X(read);
        if (!this.A00) {
            this.A02.ADj(this.A01, true);
            this.A00 = true;
        }
        this.A02.A4O(this.A03);
        return 0;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final void AEw(long j2, long j3) {
        this.A00 = false;
        this.A02.AEv();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final boolean AFg(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        C4361Hh c4361Hh = new C4361Hh(10);
        C4360Hg c4360Hg = new C4360Hg(c4361Hh.A00);
        int startPosition = 0;
        while (true) {
            interfaceC4004Bb.ADl(c4361Hh.A00, 0, 10);
            c4361Hh.A0Y(0);
            if (c4361Hh.A0G() != A07) {
                break;
            }
            c4361Hh.A0Z(3);
            int A0D = c4361Hh.A0D();
            startPosition += A0D + 10;
            interfaceC4004Bb.A3S(A0D);
        }
        interfaceC4004Bb.AEm();
        interfaceC4004Bb.A3S(startPosition);
        int syncBytes = startPosition;
        int validFramesCount = 0;
        int i2 = 0;
        while (true) {
            interfaceC4004Bb.ADl(c4361Hh.A00, 0, 2);
            c4361Hh.A0Y(0);
            int headerPosition = 65526 & c4361Hh.A0I();
            if (headerPosition != 65520) {
                i2 = 0;
                validFramesCount = 0;
                interfaceC4004Bb.AEm();
                syncBytes++;
                int headerPosition2 = syncBytes - startPosition;
                if (headerPosition2 >= 8192) {
                    return false;
                }
                interfaceC4004Bb.A3S(syncBytes);
            } else {
                i2++;
                if (i2 >= 4 && validFramesCount > 188) {
                    return true;
                }
                interfaceC4004Bb.ADl(c4361Hh.A00, 0, 4);
                c4360Hg.A07(14);
                int headerPosition3 = c4360Hg.A04(13);
                if (headerPosition3 <= 6) {
                    return false;
                }
                interfaceC4004Bb.A3S(headerPosition3 - 6);
                validFramesCount += headerPosition3;
            }
        }
    }
}
