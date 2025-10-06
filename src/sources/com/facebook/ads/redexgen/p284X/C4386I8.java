package com.facebook.ads.redexgen.p284X;

import android.media.MediaCodec;
import android.os.Handler;

/* renamed from: com.facebook.ads.redexgen.X.I8 */
/* loaded from: assets/audience_network.dex */
public final class C4386I8 implements MediaCodec.OnFrameRenderedListener {
    public final /* synthetic */ C33801A A00;

    public C4386I8(C33801A c33801a, MediaCodec mediaCodec) {
        this.A00 = c33801a;
        mediaCodec.setOnFrameRenderedListener(this, new Handler());
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j2, long j3) {
        if (this != this.A00.A00) {
            return;
        }
        this.A00.A1R();
    }
}
