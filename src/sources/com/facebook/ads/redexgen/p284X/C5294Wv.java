package com.facebook.ads.redexgen.p284X;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Wv */
/* loaded from: assets/audience_network.dex */
public final class C5294Wv implements InterfaceC4003Ba {
    public static byte[] A0F;
    public static String[] A0G = {"QnLOeuXESrCaGCWmeMmr3ccgSJivirlh", "YhzsmTzzzxhtyY2gbPt9z7nrByNpJ8AG", "zwujZ5tU8kb2uxp5tp3MFQMZqwl6Xl8T", "kc6RUJmY0MGel4Ws9MlGHroinjQjp2AB", "ZiGWNZua4Zts1sNsjYBSU4OXsNo5k01z", "vZczIWNBPrLvTkXGahgR3lrPVHA61MAE", "WEnNwLMqAaXyN6vSaeVfRhJYgSEHaora", "u0NJWOpvT5UyzhfOPQB88kiisy6mVL7a"};
    public static final InterfaceC4006Bd A0H;
    public static final int A0I;
    public int A00;
    public int A02;
    public int A03;
    public long A05;
    public InterfaceC4005Bc A06;
    public C5296Wx A07;
    public C5291Ws A08;
    public boolean A09;
    public final C4361Hh A0C = new C4361Hh(4);
    public final C4361Hh A0B = new C4361Hh(9);
    public final C4361Hh A0E = new C4361Hh(11);
    public final C4361Hh A0D = new C4361Hh();
    public final C5293Wu A0A = new C5293Wu();
    public int A01 = 1;
    public long A04 = C7963C.TIME_UNSET;

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0F, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 84);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A0F = new byte[]{-41, -35, -25};
    }

    static {
        A03();
        A0H = new C5295Ww();
        A0I = C4377Hx.A08(A01(0, 3, 61));
    }

    private C4361Hh A00(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        if (this.A02 > this.A0D.A05()) {
            C4361Hh c4361Hh = this.A0D;
            c4361Hh.A0b(new byte[Math.max(c4361Hh.A05() * 2, this.A02)], 0);
        } else {
            this.A0D.A0Y(0);
        }
        this.A0D.A0X(this.A02);
        interfaceC4004Bb.readFully(this.A0D.A00, 0, this.A02);
        return this.A0D;
    }

    private void A02() {
        long j2;
        if (!this.A09) {
            this.A06.AEx(new C5299X0(C7963C.TIME_UNSET));
            this.A09 = true;
        }
        if (this.A04 == C7963C.TIME_UNSET) {
            if (this.A0A.A0D() == C7963C.TIME_UNSET) {
                long j3 = this.A05;
                String[] strArr = A0G;
                if (strArr[5].charAt(20) != strArr[0].charAt(20)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0G;
                strArr2[7] = "L5UStG7DYoKpX710PXz3zQwSbfDogpGa";
                strArr2[6] = "NY6hXsIFzv8ItyXdU8z07IBZswL3MGXa";
                j2 = -j3;
            } else {
                j2 = 0;
            }
            this.A04 = j2;
        }
    }

    private void A04(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        interfaceC4004Bb.AFe(this.A00);
        this.A00 = 0;
        this.A01 = 3;
    }

    private boolean A05(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        if (!interfaceC4004Bb.AEE(this.A0B.A00, 0, 9, true)) {
            return false;
        }
        this.A0B.A0Y(0);
        this.A0B.A0Z(4);
        int A0E = this.A0B.A0E();
        int flags = A0E & 4;
        boolean hasVideo = flags != 0;
        int flags2 = A0E & 1;
        boolean z = flags2 != 0;
        if (hasVideo && this.A07 == null) {
            this.A07 = new C5296Wx(this.A06.AFx(8, 1));
        }
        if (z && this.A08 == null) {
            this.A08 = new C5291Ws(this.A06.AFx(9, 2));
        }
        this.A06.A5T();
        int flags3 = this.A0B.A08();
        this.A00 = (flags3 - 9) + 4;
        this.A01 = 2;
        return true;
    }

    private boolean A06(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        boolean z = true;
        int i2 = this.A03;
        if (i2 == 8 && this.A07 != null) {
            A02();
            C5296Wx c5296Wx = this.A07;
            C4361Hh A00 = A00(interfaceC4004Bb);
            long j2 = this.A04;
            String[] strArr = A0G;
            if (strArr[2].charAt(9) == strArr[1].charAt(9)) {
                throw new RuntimeException();
            }
            A0G[4] = "14LyfFoDFqyov0bzU05kIxDiosYU9C09";
            c5296Wx.A00(A00, j2 + this.A05);
        } else if (i2 == 9 && this.A08 != null) {
            A02();
            this.A08.A00(A00(interfaceC4004Bb), this.A04 + this.A05);
        } else {
            if (i2 == 18) {
                boolean wasConsumed = this.A09;
                if (!wasConsumed) {
                    this.A0A.A00(A00(interfaceC4004Bb), this.A05);
                    long A0D = this.A0A.A0D();
                    if (A0D != C7963C.TIME_UNSET) {
                        this.A06.AEx(new C5299X0(A0D));
                        this.A09 = true;
                    }
                }
            }
            interfaceC4004Bb.AFe(this.A02);
            z = false;
        }
        this.A00 = 4;
        this.A01 = 2;
        return z;
    }

    private boolean A07(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        if (!interfaceC4004Bb.AEE(this.A0E.A00, 0, 11, true)) {
            return false;
        }
        this.A0E.A0Y(0);
        this.A03 = this.A0E.A0E();
        this.A02 = this.A0E.A0G();
        this.A05 = this.A0E.A0G();
        this.A05 = ((this.A0E.A0E() << 24) | this.A05) * 1000;
        this.A0E.A0Z(3);
        this.A01 = 4;
        return true;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final void A8e(InterfaceC4005Bc interfaceC4005Bc) {
        this.A06 = interfaceC4005Bc;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final int AE9(InterfaceC4004Bb interfaceC4004Bb, C4010Bh c4010Bh) throws IOException, InterruptedException {
        while (true) {
            switch (this.A01) {
                case 1:
                    if (!A05(interfaceC4004Bb)) {
                        return -1;
                    }
                    break;
                case 2:
                    A04(interfaceC4004Bb);
                    break;
                case 3:
                    if (!A07(interfaceC4004Bb)) {
                        return -1;
                    }
                    break;
                case 4:
                    if (!A06(interfaceC4004Bb)) {
                        break;
                    } else {
                        return 0;
                    }
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final void AEw(long j2, long j3) {
        this.A01 = 1;
        this.A04 = C7963C.TIME_UNSET;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final boolean AFg(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        interfaceC4004Bb.ADl(this.A0C.A00, 0, 3);
        this.A0C.A0Y(0);
        if (this.A0C.A0G() != A0I) {
            return false;
        }
        interfaceC4004Bb.ADl(this.A0C.A00, 0, 2);
        this.A0C.A0Y(0);
        if ((this.A0C.A0I() & 250) != 0) {
            return false;
        }
        interfaceC4004Bb.ADl(this.A0C.A00, 0, 4);
        this.A0C.A0Y(0);
        int dataOffset = this.A0C.A08();
        interfaceC4004Bb.AEm();
        interfaceC4004Bb.A3S(dataOffset);
        interfaceC4004Bb.ADl(this.A0C.A00, 0, 4);
        this.A0C.A0Y(0);
        int dataOffset2 = this.A0C.A08();
        return dataOffset2 == 0;
    }
}
