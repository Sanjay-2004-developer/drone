package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;

/* renamed from: com.facebook.ads.redexgen.X.VP */
/* loaded from: assets/audience_network.dex */
public final class C5203VP implements InterfaceC4279GN {
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final long A05;
    public final InterfaceC4289GX A06;
    public final InterfaceC4339HL A07;

    public C5203VP(InterfaceC4289GX interfaceC4289GX) {
        this(interfaceC4289GX, 10000, 25000, 25000, 0.75f, 0.75f, 2000L, InterfaceC4339HL.A00);
    }

    public C5203VP(InterfaceC4289GX interfaceC4289GX, int i2, int i3, int i4, float f2, float f3, long j2, InterfaceC4339HL interfaceC4339HL) {
        this.A06 = interfaceC4289GX;
        this.A03 = i2;
        this.A02 = i3;
        this.A04 = i4;
        this.A00 = f2;
        this.A01 = f3;
        this.A05 = j2;
        this.A07 = interfaceC4339HL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4279GN
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C3983BC A4k(TrackGroup trackGroup, int... iArr) {
        return new C3983BC(trackGroup, iArr, this.A06, this.A03, this.A02, this.A04, this.A00, this.A01, this.A05, this.A07);
    }
}
