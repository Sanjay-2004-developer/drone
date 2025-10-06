package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Dl */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC4121Dl implements InterfaceC5327XS, InterfaceC39019s {
    public int A00;
    public int A01;
    public long A02;
    public C39029t A03;
    public InterfaceC4191Et A04;
    public boolean A05 = true;
    public boolean A06;
    public Format[] A07;
    public final int A08;

    public AbstractC4121Dl(int i2) {
        this.A08 = i2;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BK != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<?> */
    public static boolean A0x(InterfaceC3989BK<?> interfaceC3989BK, DrmInitData drmInitData) {
        if (drmInitData == null) {
            return true;
        }
        if (interfaceC3989BK == null) {
            return false;
        }
        return interfaceC3989BK.A46(drmInitData);
    }

    public final int A0y() {
        return this.A00;
    }

    public final int A0z(long j2) {
        return this.A04.AFd(j2 - this.A02);
    }

    public final int A10(C38809X c38809x, C5313XE c5313xe, boolean z) {
        int AEC = this.A04.AEC(c38809x, c5313xe, z);
        if (AEC == -4) {
            if (c5313xe.A04()) {
                this.A05 = true;
                return this.A06 ? -4 : -3;
            }
            c5313xe.A00 += this.A02;
        } else if (AEC == -5) {
            Format format = c38809x.A00;
            if (format.A0G != Long.MAX_VALUE) {
                c38809x.A00 = format.A0H(format.A0G + this.A02);
            }
        }
        return AEC;
    }

    public final C39029t A11() {
        return this.A03;
    }

    public void A12() {
    }

    public void A13() throws C38689K {
    }

    public void A14() throws C38689K {
    }

    public void A15(long j2, boolean z) throws C38689K {
    }

    public void A16(boolean z) throws C38689K {
    }

    public void A17(Format[] formatArr, long j2) throws C38689K {
    }

    public final boolean A18() {
        return this.A05 ? this.A06 : this.A04.A90();
    }

    public final Format[] A19() {
        return this.A07;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final void A53() {
        C4336HI.A04(this.A01 == 1);
        this.A01 = 0;
        this.A04 = null;
        this.A07 = null;
        this.A06 = false;
        A12();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final void A5Q(C39029t c39029t, Format[] formatArr, InterfaceC4191Et interfaceC4191Et, long j2, boolean z, long j3) throws C38689K {
        C4336HI.A04(this.A01 == 0);
        this.A03 = c39029t;
        this.A01 = 1;
        A16(z);
        AEd(formatArr, interfaceC4191Et, j3);
        A15(j2, z);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final InterfaceC39019s A6D() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public InterfaceC4352HY A7F() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final int A7t() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final InterfaceC4191Et A7w() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS, com.facebook.ads.redexgen.p284X.InterfaceC39019s
    public final int A83() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38989p
    public void A8L(int i2, Object obj) throws C38689K {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final boolean A8Q() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final boolean A8n() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final void AA5() throws IOException {
        this.A04.AA2();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final void AEd(Format[] formatArr, InterfaceC4191Et interfaceC4191Et, long j2) throws C38689K {
        C4336HI.A04(!this.A06);
        this.A04 = interfaceC4191Et;
        this.A05 = false;
        this.A07 = formatArr;
        this.A02 = j2;
        A17(formatArr, j2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final void AEn(long j2) throws C38689K {
        this.A06 = false;
        this.A05 = false;
        A15(j2, false);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final void AFE() {
        this.A06 = true;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final void AFH(int i2) {
        this.A00 = i2;
    }

    public int AFv() throws C38689K {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final void start() throws C38689K {
        C4336HI.A04(this.A01 == 1);
        this.A01 = 2;
        A13();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final void stop() throws C38689K {
        C4336HI.A04(this.A01 == 2);
        this.A01 = 1;
        A14();
    }
}
