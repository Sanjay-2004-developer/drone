package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.VC */
/* loaded from: assets/audience_network.dex */
public final class C5190VC implements InterfaceC4293Gb {
    public final InterfaceC4316Gy<? super C5191VD> A00;

    public C5190VC() {
        this(null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.FileDataSource> */
    public C5190VC(InterfaceC4316Gy<? super C5191VD> interfaceC4316Gy) {
        this.A00 = interfaceC4316Gy;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4293Gb
    public final InterfaceC4294Gc A4U() {
        return new C5191VD(this.A00);
    }
}
