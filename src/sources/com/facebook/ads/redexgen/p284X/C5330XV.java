package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.XV */
/* loaded from: assets/audience_network.dex */
public final class C5330XV implements InterfaceC4352HY {
    public static byte[] A04;
    public static String[] A05 = {"Xobc5aSRFsnlTfq950Hm2L3uP2yqTx5R", "l", "qpzLH3olNTSgnmEJfqgMoILAygrv9Gvu", "rA2kHVtwjUdxF3LXQtoL786BdYvsVYLD", "0rBDFyThd5IBv1Jp4I3rS", "drj1vvUtkoX3RGiyI02l8il3i3aSfPCy", "cZlTLMFk7RrLemAAhuy1ARzIYrj9DMLk", "NSM"};
    public InterfaceC5327XS A00;
    public InterfaceC4352HY A01;
    public final InterfaceC38659H A02;
    public final C5172Uu A03;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 64);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{-84, -44, -53, -45, -56, -49, -53, -60, Byte.MAX_VALUE, -47, -60, -51, -61, -60, -47, -60, -47, Byte.MAX_VALUE, -52, -60, -61, -56, -64, Byte.MAX_VALUE, -62, -53, -50, -62, -54, -46, Byte.MAX_VALUE, -60, -51, -64, -63, -53, -60, -61, -115};
    }

    static {
        A02();
    }

    public C5330XV(InterfaceC38659H interfaceC38659H, InterfaceC4339HL interfaceC4339HL) {
        this.A02 = interfaceC38659H;
        this.A03 = new C5172Uu(interfaceC4339HL);
    }

    private void A01() {
        this.A03.A02(this.A01.A7c());
        C38889f A7Z = this.A01.A7Z();
        if (!A7Z.equals(this.A03.A7Z())) {
            this.A03.AFP(A7Z);
            this.A02.ACO(A7Z);
        }
    }

    private boolean A03() {
        InterfaceC5327XS interfaceC5327XS = this.A00;
        if (interfaceC5327XS != null && !interfaceC5327XS.A8q()) {
            boolean A90 = this.A00.A90();
            if (A05[1].length() == 23) {
                throw new RuntimeException();
            }
            A05[1] = "Da4vHoBMew1xMnwVwhw0NxQudcM";
            if (A90 || !this.A00.A8Q()) {
                return true;
            }
        }
        return false;
    }

    public final long A04() {
        if (A03()) {
            A01();
            long A7c = this.A01.A7c();
            if (A05[7].length() == 18) {
                throw new RuntimeException();
            }
            A05[7] = "L098bBK7xK";
            return A7c;
        }
        return this.A03.A7c();
    }

    public final void A05() {
        this.A03.A00();
    }

    public final void A06() {
        this.A03.A01();
    }

    public final void A07(long j2) {
        this.A03.A02(j2);
    }

    public final void A08(InterfaceC5327XS interfaceC5327XS) {
        if (interfaceC5327XS == this.A00) {
            this.A01 = null;
            this.A00 = null;
        }
    }

    public final void A09(InterfaceC5327XS interfaceC5327XS) throws C38689K {
        InterfaceC4352HY A7F = interfaceC5327XS.A7F();
        if (A7F != null) {
            InterfaceC4352HY interfaceC4352HY = this.A01;
            if (A05[0].charAt(12) != 'T') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[6] = "G6KpX7Ur5Z0x6RCw4xSrHpY3l6NonZ5O";
            strArr[3] = "DkiI2Rz4cuYvxyrSRslfvXTI6PdAzLXl";
            if (A7F != interfaceC4352HY) {
                if (interfaceC4352HY == null) {
                    this.A01 = A7F;
                    this.A00 = interfaceC5327XS;
                    InterfaceC4352HY rendererMediaClock = this.A03;
                    A7F.AFP(rendererMediaClock.A7Z());
                    A01();
                    return;
                }
                throw C38689K.A02(new IllegalStateException(A00(0, 39, 31)));
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4352HY
    public final C38889f A7Z() {
        InterfaceC4352HY interfaceC4352HY = this.A01;
        if (interfaceC4352HY != null) {
            return interfaceC4352HY.A7Z();
        }
        return this.A03.A7Z();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4352HY
    public final long A7c() {
        if (A03()) {
            return this.A01.A7c();
        }
        return this.A03.A7c();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4352HY
    public final C38889f AFP(C38889f c38889f) {
        InterfaceC4352HY interfaceC4352HY = this.A01;
        if (interfaceC4352HY != null) {
            c38889f = interfaceC4352HY.AFP(c38889f);
        }
        this.A03.AFP(c38889f);
        this.A02.ACO(c38889f);
        return c38889f;
    }
}
