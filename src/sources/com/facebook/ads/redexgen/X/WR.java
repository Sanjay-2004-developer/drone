package com.facebook.ads.redexgen.X;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class WR implements InterfaceC0646Ba {
    public static byte[] A04;
    public static String[] A05 = {"89ZAS4gKAvfsCOhGFLRndaPlzH5Jylu0", "WDj0w8iYShPhw5JkNLQVjMzFidij1YMB", "SZD8V9ebG6DMCxkEToUDQHseHkwYH45y", "flB69VC8Ebs69L5nDVZVAs6kLxLMfW9p", "Dc9Giep11FBAOEJK", "fiVRhSZcsaoyqUlEeIiHO4czNXpaN55t", "HHz5E2PDkz6p7na9zQig", "GASwop9kiLfFsL9tAHZWlbr16muWtU3x"};
    public static final InterfaceC0649Bd A06;
    public static final int A07;
    public boolean A00;
    public final long A01;
    public final WQ A02;
    public final C0788Hh A03;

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
        A06 = new WS();
        A07 = C0804Hx.A08(A00(0, 3, 105));
    }

    public WR() {
        this(0L);
    }

    public WR(long j2) {
        this.A01 = j2;
        this.A02 = new WQ();
        this.A03 = new C0788Hh(2786);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0646Ba
    public final void A8e(InterfaceC0648Bc interfaceC0648Bc) {
        this.A02.A4l(interfaceC0648Bc, new C0678Cu(0, 1));
        interfaceC0648Bc.A5T();
        interfaceC0648Bc.AEx(new X0(C.TIME_UNSET));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0646Ba
    public final int AE9(InterfaceC0647Bb interfaceC0647Bb, C0651Bh c0651Bh) throws IOException, InterruptedException {
        int read = interfaceC0647Bb.read(this.A03.A00, 0, 2786);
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

    @Override // com.facebook.ads.redexgen.X.InterfaceC0646Ba
    public final void AEw(long j2, long j3) {
        this.A00 = false;
        this.A02.AEv();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0646Ba
    public final boolean AFg(InterfaceC0647Bb interfaceC0647Bb) throws IOException, InterruptedException {
        C0788Hh c0788Hh = new C0788Hh(10);
        int startPosition = 0;
        while (true) {
            interfaceC0647Bb.ADl(c0788Hh.A00, 0, 10);
            c0788Hh.A0Y(0);
            if (c0788Hh.A0G() != A07) {
                break;
            }
            c0788Hh.A0Z(3);
            int A0D = c0788Hh.A0D();
            startPosition += A0D + 10;
            interfaceC0647Bb.A3S(A0D);
        }
        interfaceC0647Bb.AEm();
        interfaceC0647Bb.A3S(startPosition);
        int syncBytes = startPosition;
        int i2 = 0;
        while (true) {
            interfaceC0647Bb.ADl(c0788Hh.A00, 0, 5);
            c0788Hh.A0Y(0);
            int headerPosition = c0788Hh.A0I();
            if (headerPosition != 2935) {
                i2 = 0;
                interfaceC0647Bb.AEm();
                syncBytes++;
                int headerPosition2 = syncBytes - startPosition;
                if (headerPosition2 >= 8192) {
                    return false;
                }
                interfaceC0647Bb.A3S(syncBytes);
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                int headerPosition3 = A8.A05(c0788Hh.A00);
                if (headerPosition3 == -1) {
                    return false;
                }
                interfaceC0647Bb.A3S(headerPosition3 - 5);
            }
        }
    }
}
