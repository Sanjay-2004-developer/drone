package com.facebook.ads.redexgen.p284X;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.WR */
/* loaded from: assets/audience_network.dex */
public final class C5264WR implements InterfaceC4003Ba {
    public static byte[] A04;
    public static String[] A05 = {"89ZAS4gKAvfsCOhGFLRndaPlzH5Jylu0", "WDj0w8iYShPhw5JkNLQVjMzFidij1YMB", "SZD8V9ebG6DMCxkEToUDQHseHkwYH45y", "flB69VC8Ebs69L5nDVZVAs6kLxLMfW9p", "Dc9Giep11FBAOEJK", "fiVRhSZcsaoyqUlEeIiHO4czNXpaN55t", "HHz5E2PDkz6p7na9zQig", "GASwop9kiLfFsL9tAHZWlbr16muWtU3x"};
    public static final InterfaceC4006Bd A06;
    public static final int A07;
    public boolean A00;
    public final long A01;
    public final C5263WQ A02;
    public final C4361Hh A03;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 70);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{-8, -13, -30};
        if (A05[3].charAt(6) != 'C') {
            throw new RuntimeException();
        }
        A05[6] = "Dcf";
    }

    static {
        A01();
        A06 = new C5265WS();
        A07 = C4377Hx.A08(A00(0, 3, 105));
    }

    public C5264WR() {
        this(0L);
    }

    public C5264WR(long j2) {
        this.A01 = j2;
        this.A02 = new C5263WQ();
        this.A03 = new C4361Hh(2786);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final void A8e(InterfaceC4005Bc interfaceC4005Bc) {
        this.A02.A4l(interfaceC4005Bc, new C4073Cu(0, 1));
        interfaceC4005Bc.A5T();
        interfaceC4005Bc.AEx(new C5299X0(C7963C.TIME_UNSET));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final int AE9(InterfaceC4004Bb interfaceC4004Bb, C4010Bh c4010Bh) throws IOException, InterruptedException {
        int read = interfaceC4004Bb.read(this.A03.A00, 0, 2786);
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
        int i2 = 0;
        while (true) {
            interfaceC4004Bb.ADl(c4361Hh.A00, 0, 5);
            c4361Hh.A0Y(0);
            int headerPosition = c4361Hh.A0I();
            if (headerPosition != 2935) {
                i2 = 0;
                interfaceC4004Bb.AEm();
                syncBytes++;
                int headerPosition2 = syncBytes - startPosition;
                if (headerPosition2 >= 8192) {
                    return false;
                }
                interfaceC4004Bb.A3S(syncBytes);
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                int headerPosition3 = C3917A8.A05(c4361Hh.A00);
                if (headerPosition3 == -1) {
                    return false;
                }
                interfaceC4004Bb.A3S(headerPosition3 - 5);
            }
        }
    }
}
