package com.facebook.ads.redexgen.p284X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* renamed from: com.facebook.ads.redexgen.X.XG */
/* loaded from: assets/audience_network.dex */
public final class C5315XG implements InterfaceC3928AJ {
    public static String[] A0D = {"pWxjFsNDaGkCJOJIXf3nBpXapJRDFAns", "UkLwcPvzhTn0p2HYHg4j6N15VQJC2l4J", "YJRY7F74jhCJ9GxMtbKfeDIDzZlQRHvd", "", "", "sMHZoQnzt9jO1PxekMXjLs1IjEAfMk8v", "KagcOA94TBJJAh6RgnCdHwb09FdTTp2T", "s5OQD0o5JvIPNjQnPDHHdNmWUeQWTVLd"};
    public int A04;
    public long A06;
    public long A07;
    public C3959Ao A08;
    public ByteBuffer A09;
    public ByteBuffer A0A;
    public ShortBuffer A0B;
    public boolean A0C;
    public float A01 = 1.0f;
    public float A00 = 1.0f;
    public int A02 = -1;
    public int A05 = -1;
    public int A03 = -1;

    public C5315XG() {
        ByteBuffer byteBuffer = InterfaceC3928AJ.A00;
        this.A09 = byteBuffer;
        this.A0B = byteBuffer.asShortBuffer();
        this.A0A = InterfaceC3928AJ.A00;
        this.A04 = -1;
    }

    public final float A00(float f2) {
        float A00 = C4377Hx.A00(f2, 0.1f, 8.0f);
        if (this.A00 != A00) {
            this.A00 = A00;
            this.A08 = null;
        }
        flush();
        return A00;
    }

    public final float A01(float f2) {
        float A00 = C4377Hx.A00(f2, 0.1f, 8.0f);
        if (this.A01 != A00) {
            this.A01 = A00;
            this.A08 = null;
        }
        flush();
        return A00;
    }

    public final long A02(long j2) {
        long j3 = this.A07;
        if (j3 >= 1024) {
            int i2 = this.A03;
            int i3 = this.A05;
            if (A0D[5].charAt(5) != 'Q') {
                throw new RuntimeException();
            }
            A0D[1] = "wo8T89BmhgCv6RPfRPDSoWflpmmFSmBw";
            if (i2 == i3) {
                return C4377Hx.A0F(j2, this.A06, j3);
            }
            return C4377Hx.A0F(j2, this.A06 * i2, j3 * i3);
        }
        return (long) (this.A01 * j2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final boolean A4N(int i2, int i3, int i4) throws C3927AI {
        if (i4 == 2) {
            int i5 = this.A04;
            if (i5 == -1) {
                i5 = i2;
            }
            int outputSampleRateHz = this.A05;
            if (outputSampleRateHz == i2) {
                int outputSampleRateHz2 = this.A02;
                if (outputSampleRateHz2 == i3) {
                    int outputSampleRateHz3 = this.A03;
                    if (outputSampleRateHz3 == i5) {
                        return false;
                    }
                }
            }
            this.A05 = i2;
            this.A02 = i3;
            this.A03 = i5;
            this.A08 = null;
            return true;
        }
        throw new C3927AI(i2, i3, i4);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final ByteBuffer A7O() {
        ByteBuffer byteBuffer = this.A0A;
        ByteBuffer outputBuffer = InterfaceC3928AJ.A00;
        this.A0A = outputBuffer;
        return byteBuffer;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final int A7P() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final int A7Q() {
        return 2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final int A7R() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final boolean A8l() {
        return this.A05 != -1 && (Math.abs(this.A01 - 1.0f) >= 0.01f || Math.abs(this.A00 - 1.0f) >= 0.01f || this.A03 != this.A05);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final boolean A8q() {
        C3959Ao c3959Ao;
        return this.A0C && ((c3959Ao = this.A08) == null || c3959Ao.A0H() == 0);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final void AE6() {
        C4336HI.A04(this.A08 != null);
        this.A08.A0J();
        this.A0C = true;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final void AE7(ByteBuffer byteBuffer) {
        C4336HI.A04(this.A08 != null);
        boolean hasRemaining = byteBuffer.hasRemaining();
        if (A0D[1].charAt(8) != 'h') {
            throw new RuntimeException();
        }
        A0D[0] = "CgSP7s2gOF1CWMy2qVo8ASfS0wZJy2y3";
        if (hasRemaining) {
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.A06 += remaining;
            this.A08.A0L(asShortBuffer);
            byteBuffer.position(byteBuffer.position() + remaining);
        }
        int A0H = this.A08.A0H() * this.A02 * 2;
        if (A0H > 0) {
            int outputSize = this.A09.capacity();
            if (outputSize < A0H) {
                ByteBuffer order = ByteBuffer.allocateDirect(A0H).order(ByteOrder.nativeOrder());
                this.A09 = order;
                this.A0B = order.asShortBuffer();
            } else {
                this.A09.clear();
                this.A0B.clear();
            }
            this.A08.A0K(this.A0B);
            this.A07 += A0H;
            this.A09.limit(A0H);
            this.A0A = this.A09;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final void flush() {
        if (A8l()) {
            C3959Ao c3959Ao = this.A08;
            if (c3959Ao == null) {
                this.A08 = new C3959Ao(this.A05, this.A02, this.A01, this.A00, this.A03);
            } else {
                c3959Ao.A0I();
            }
        }
        this.A0A = InterfaceC3928AJ.A00;
        this.A06 = 0L;
        this.A07 = 0L;
        this.A0C = false;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3928AJ
    public final void reset() {
        this.A01 = 1.0f;
        this.A00 = 1.0f;
        this.A02 = -1;
        this.A05 = -1;
        this.A03 = -1;
        ByteBuffer byteBuffer = InterfaceC3928AJ.A00;
        this.A09 = byteBuffer;
        this.A0B = byteBuffer.asShortBuffer();
        this.A0A = InterfaceC3928AJ.A00;
        this.A04 = -1;
        this.A08 = null;
        this.A06 = 0L;
        this.A07 = 0L;
        this.A0C = false;
    }
}
