package com.facebook.ads.redexgen.X;

import android.content.Context;

/* loaded from: assets/audience_network.dex */
public final class VG implements InterfaceC0758Gb {
    public final Context A00;
    public final InterfaceC0758Gb A01;
    public final InterfaceC0779Gy<? super InterfaceC0759Gc> A02;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public VG(Context context, InterfaceC0779Gy<? super InterfaceC0759Gc> interfaceC0779Gy, InterfaceC0758Gb interfaceC0758Gb) {
        this.A00 = context.getApplicationContext();
        this.A02 = interfaceC0779Gy;
        this.A01 = interfaceC0758Gb;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public VG(Context context, String str, InterfaceC0779Gy<? super InterfaceC0759Gc> interfaceC0779Gy) {
        this(context, interfaceC0779Gy, new C2P(str, interfaceC0779Gy));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0758Gb
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final VH A4U() {
        return new VH(this.A00, this.A02, this.A01.A4U());
    }
}
