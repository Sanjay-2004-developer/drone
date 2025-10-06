package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.BA */
/* loaded from: assets/audience_network.dex */
public class HandlerC3981BA extends Handler {
    public final /* synthetic */ C5309XA A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BA != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T>$MediaDrmHandler */
    public HandlerC3981BA(C5309XA c5309xa, Looper looper) {
        super(looper);
        this.A00 = c5309xa;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BA != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T>$MediaDrmHandler */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XB != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSession<T> */
    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        List<C5310XB> list;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            byte[] bArr = (byte[]) msg.obj;
            list = this.A00.A09;
            for (C5310XB c5310xb : list) {
                if (c5310xb.A0N(bArr)) {
                    c5310xb.A0J(msg.what);
                    return;
                }
            }
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
