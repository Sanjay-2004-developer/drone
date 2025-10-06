package com.facebook.ads.redexgen.p284X;

import android.content.Context;

/* renamed from: com.facebook.ads.redexgen.X.VG */
/* loaded from: assets/audience_network.dex */
public final class C5194VG implements InterfaceC4293Gb {
    public final Context A00;
    public final InterfaceC4293Gb A01;
    public final InterfaceC4316Gy<? super InterfaceC4294Gc> A02;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C5194VG(Context context, InterfaceC4316Gy<? super InterfaceC4294Gc> interfaceC4316Gy, InterfaceC4293Gb interfaceC4293Gb) {
        this.A00 = context.getApplicationContext();
        this.A02 = interfaceC4316Gy;
        this.A01 = interfaceC4293Gb;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C5194VG(Context context, String str, InterfaceC4316Gy<? super InterfaceC4294Gc> interfaceC4316Gy) {
        this(context, interfaceC4316Gy, new C34572P(str, interfaceC4316Gy));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4293Gb
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C5195VH A4U() {
        return new C5195VH(this.A00, this.A02, this.A01.A4U());
    }
}
