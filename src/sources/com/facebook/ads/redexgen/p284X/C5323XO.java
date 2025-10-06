package com.facebook.ads.redexgen.p284X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.XO */
/* loaded from: assets/audience_network.dex */
public final class C5323XO implements InterfaceC3928AJ {
    public boolean A04;
    public boolean A05;
    public int[] A06;
    public int[] A07;
    public ByteBuffer A02 = InterfaceC3928AJ.A00;
    public ByteBuffer A03 = InterfaceC3928AJ.A00;
    public int A00 = -1;
    public int A01 = -1;

    public final void A00(int[] iArr) {
        this.A07 = iArr;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final boolean A4N(int i2, int i3, int i4) throws C3927AI {
        boolean z = !Arrays.equals(this.A07, this.A06);
        int[] iArr = this.A07;
        this.A06 = iArr;
        if (iArr == null) {
            this.A04 = false;
            return z;
        }
        if (i4 == 2) {
            if (!z && this.A01 == i2 && this.A00 == i3) {
                return false;
            }
            this.A01 = i2;
            this.A00 = i3;
            boolean outputChannelsChanged = i3 != iArr.length;
            this.A04 = outputChannelsChanged;
            int i5 = 0;
            while (true) {
                int[] iArr2 = this.A06;
                if (i5 >= iArr2.length) {
                    return true;
                }
                int i6 = iArr2[i5];
                if (i6 < i3) {
                    boolean z2 = this.A04;
                    boolean outputChannelsChanged2 = i6 != i5;
                    this.A04 = z2 | outputChannelsChanged2;
                    i5++;
                } else {
                    throw new C3927AI(i2, i3, i4);
                }
            }
        } else {
            throw new C3927AI(i2, i3, i4);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final ByteBuffer A7O() {
        ByteBuffer byteBuffer = this.A03;
        ByteBuffer outputBuffer = InterfaceC3928AJ.A00;
        this.A03 = outputBuffer;
        return byteBuffer;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final int A7P() {
        int[] iArr = this.A06;
        return iArr == null ? this.A00 : iArr.length;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final int A7Q() {
        return 2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final int A7R() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final boolean A8l() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final boolean A8q() {
        return this.A05 && this.A03 == InterfaceC3928AJ.A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final void AE6() {
        this.A05 = true;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final void AE7(ByteBuffer byteBuffer) {
        C4336HI.A04(this.A06 != null);
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int position2 = this.A00;
        int i2 = (limit - position) / (position2 * 2);
        int position3 = this.A06.length;
        int i3 = position3 * i2 * 2;
        int position4 = this.A02.capacity();
        if (position4 < i3) {
            this.A02 = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
        } else {
            this.A02.clear();
        }
        while (position < limit) {
            for (int position5 : this.A06) {
                this.A02.putShort(byteBuffer.getShort((position5 * 2) + position));
            }
            int position6 = this.A00;
            position += position6 * 2;
        }
        byteBuffer.position(limit);
        this.A02.flip();
        this.A03 = this.A02;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final void flush() {
        this.A03 = InterfaceC3928AJ.A00;
        this.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final void reset() {
        flush();
        this.A02 = InterfaceC3928AJ.A00;
        this.A00 = -1;
        this.A01 = -1;
        this.A06 = null;
        this.A07 = null;
        this.A04 = false;
    }
}
