package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.2P, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C2P extends AbstractC0633An {
    public final int A00;
    public final int A01;
    public final InterfaceC0779Gy<? super InterfaceC0759Gc> A02;
    public final String A03;
    public final boolean A04;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C2P(String str, InterfaceC0779Gy<? super InterfaceC0759Gc> interfaceC0779Gy) {
        this(str, interfaceC0779Gy, 8000, 8000, false);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C2P(String str, InterfaceC0779Gy<? super InterfaceC0759Gc> interfaceC0779Gy, int i2, int i3, boolean z) {
        this.A03 = str;
        this.A02 = interfaceC0779Gy;
        this.A00 = i2;
        this.A01 = i3;
        this.A04 = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC0633An
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C0641Av A01(C0768Gn c0768Gn) {
        return new C0641Av(this.A03, null, this.A02, this.A00, this.A01, this.A04, c0768Gn);
    }
}
