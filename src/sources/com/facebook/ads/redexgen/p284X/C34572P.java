package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.2P */
/* loaded from: assets/audience_network.dex */
public final class C34572P extends AbstractC3958An {
    public final int A00;
    public final int A01;
    public final InterfaceC4316Gy<? super InterfaceC4294Gc> A02;
    public final String A03;
    public final boolean A04;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C34572P(String str, InterfaceC4316Gy<? super InterfaceC4294Gc> interfaceC4316Gy) {
        this(str, interfaceC4316Gy, 8000, 8000, false);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C34572P(String str, InterfaceC4316Gy<? super InterfaceC4294Gc> interfaceC4316Gy, int i2, int i3, boolean z) {
        this.A03 = str;
        this.A02 = interfaceC4316Gy;
        this.A00 = i2;
        this.A01 = i3;
        this.A04 = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC3958An
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C3966Av A01(C4305Gn c4305Gn) {
        return new C3966Av(this.A03, null, this.A02, this.A00, this.A01, this.A04, c4305Gn);
    }
}
