package com.facebook.ads.redexgen.p284X;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.9a */
/* loaded from: assets/audience_network.dex */
public final class C38839a {
    public static byte[] A0F;
    public long A00;
    public C38839a A01;
    public C38849b A02;
    public TrackGroupArray A03;
    public C4284GS A04;
    public boolean A05;
    public boolean A06;
    public C4284GS A07;
    public final InterfaceC5220Vg A08;
    public final Object A09;
    public final InterfaceC4191Et[] A0A;
    public final boolean[] A0B;
    public final InterfaceC4170EY A0C;
    public final AbstractC4283GR A0D;
    public final InterfaceC39019s[] A0E;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0F, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 30);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A0F = new byte[]{79, 103, 102, 107, 99, 82, 103, 112, 107, 109, 102, 74, 109, 110, 102, 103, 112, 81, 100, 115, 104, 110, 101, 33, 115, 100, 109, 100, 96, 114, 100, 33, 103, 96, 104, 109, 100, 101, 47};
    }

    public C38839a(InterfaceC39019s[] interfaceC39019sArr, long j2, AbstractC4283GR abstractC4283GR, InterfaceC4286GU interfaceC4286GU, InterfaceC4170EY interfaceC4170EY, Object obj, C38849b c38849b) {
        this.A0E = interfaceC39019sArr;
        this.A00 = j2 - c38849b.A03;
        this.A0D = abstractC4283GR;
        this.A0C = interfaceC4170EY;
        this.A09 = C4336HI.A01(obj);
        this.A02 = c38849b;
        this.A0A = new InterfaceC4191Et[interfaceC39019sArr.length];
        this.A0B = new boolean[interfaceC39019sArr.length];
        InterfaceC5220Vg A4g = interfaceC4170EY.A4g(c38849b.A04, interfaceC4286GU);
        this.A08 = c38849b.A02 != Long.MIN_VALUE ? new C4001BW(A4g, true, 0L, c38849b.A02) : A4g;
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x0003 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A02(com.facebook.ads.redexgen.p284X.C4284GS r4) {
        /*
            r3 = this;
            r2 = 0
        L1:
            int r0 = r4.A00
            if (r2 >= r0) goto L19
            boolean r1 = r4.A00(r2)
            com.facebook.ads.redexgen.X.GP r0 = r4.A01
            com.facebook.ads.redexgen.X.GO r0 = r0.A00(r2)
            if (r1 == 0) goto L16
            if (r0 == 0) goto L16
            r0.A5P()
        L16:
            int r2 = r2 + 1
            goto L1
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C38839a.A02(com.facebook.ads.redexgen.X.GS):void");
    }

    private void A03(C4284GS c4284gs) {
        C4284GS c4284gs2 = this.A07;
        this.A07 = c4284gs;
        if (c4284gs != null) {
            A02(c4284gs);
        }
    }

    private void A04(InterfaceC4191Et[] interfaceC4191EtArr) {
        int i2 = 0;
        while (true) {
            InterfaceC39019s[] interfaceC39019sArr = this.A0E;
            int i3 = interfaceC39019sArr.length;
            if (i2 < i3) {
                if (interfaceC39019sArr[i2].A83() == 5 && this.A04.A00(i2)) {
                    interfaceC4191EtArr[i2] = new C5225Vl();
                }
                i2++;
            } else {
                return;
            }
        }
    }

    private void A05(InterfaceC4191Et[] interfaceC4191EtArr) {
        int i2 = 0;
        while (true) {
            InterfaceC39019s[] interfaceC39019sArr = this.A0E;
            int i3 = interfaceC39019sArr.length;
            if (i2 < i3) {
                if (interfaceC39019sArr[i2].A83() == 5) {
                    interfaceC4191EtArr[i2] = null;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final long A06() {
        if (this.A06) {
            return this.A08.A7M();
        }
        return 0L;
    }

    public final long A07() {
        return this.A00;
    }

    public final long A08(long j2) {
        return j2 - A07();
    }

    public final long A09(long j2) {
        return A07() + j2;
    }

    public final long A0A(long j2, boolean z) {
        return A0B(j2, z, new boolean[this.A0E.length]);
    }

    public final long A0B(long j2, boolean z, boolean[] zArr) {
        int i2 = 0;
        while (true) {
            int i3 = this.A04.A00;
            boolean z2 = false;
            if (i2 >= i3) {
                break;
            }
            boolean[] zArr2 = this.A0B;
            if (!z && this.A04.A02(this.A07, i2)) {
                z2 = true;
            }
            zArr2[i2] = z2;
            i2++;
        }
        A05(this.A0A);
        A03(this.A04);
        C4281GP c4281gp = this.A04.A01;
        long AF1 = this.A08.AF1(c4281gp.A01(), this.A0B, this.A0A, zArr, j2);
        A04(this.A0A);
        this.A05 = false;
        int i4 = 0;
        while (true) {
            InterfaceC4191Et[] interfaceC4191EtArr = this.A0A;
            if (i4 < interfaceC4191EtArr.length) {
                if (interfaceC4191EtArr[i4] != null) {
                    C4336HI.A04(this.A04.A00(i4));
                    int i5 = this.A0E[i4].A83();
                    if (i5 != 5) {
                        this.A05 = true;
                    }
                } else {
                    C4336HI.A04(c4281gp.A00(i4) == null);
                }
                i4++;
            } else {
                return AF1;
            }
        }
    }

    public final long A0C(boolean z) {
        if (!this.A06) {
            return this.A02.A03;
        }
        long A68 = this.A08.A68();
        if (A68 == Long.MIN_VALUE && z) {
            return this.A02.A01;
        }
        return A68;
    }

    public final void A0D() {
        A03(null);
        try {
            if (this.A02.A02 != Long.MIN_VALUE) {
                this.A0C.AET(((C4001BW) this.A08).A05);
            } else {
                this.A0C.AET(this.A08);
            }
        } catch (RuntimeException e2) {
            Log.e(A00(0, 17, 28), A00(17, 22, 31), e2);
        }
    }

    public final void A0E(float f2) throws C38689K {
        this.A06 = true;
        this.A03 = this.A08.A82();
        A0I(f2);
        long A0A = A0A(this.A02.A03, false);
        long j2 = this.A00;
        long newStartPositionUs = this.A02.A03;
        this.A00 = j2 + (newStartPositionUs - A0A);
        this.A02 = this.A02.A01(A0A);
    }

    public final void A0F(long j2) {
        this.A08.A4Q(A08(j2));
    }

    public final void A0G(long j2) {
        if (this.A06) {
            this.A08.AEK(A08(j2));
        }
    }

    public final boolean A0H() {
        return this.A06 && (!this.A05 || this.A08.A68() == Long.MIN_VALUE);
    }

    public final boolean A0I(float f2) throws C38689K {
        C4284GS A0T = this.A0D.A0T(this.A0E, this.A03);
        C4284GS selectorResult = this.A07;
        if (A0T.A01(selectorResult)) {
            return false;
        }
        this.A04 = A0T;
        for (InterfaceC4280GO interfaceC4280GO : A0T.A01.A01()) {
            if (interfaceC4280GO != null) {
                interfaceC4280GO.ACP(f2);
            }
        }
        return true;
    }
}
