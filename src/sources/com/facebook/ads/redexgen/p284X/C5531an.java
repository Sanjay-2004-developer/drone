package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.an */
/* loaded from: assets/audience_network.dex */
public class C5531an implements InterfaceC4777OW {
    public final /* synthetic */ C5528ak A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4777OW
    public final void A97() {
        C4202F6 c4202f6;
        C4135Dz c4135Dz;
        c4202f6 = this.A00.A02;
        String A00 = c4202f6.A0z().A00();
        if (TextUtils.isEmpty(A00)) {
            return;
        }
        C4532KZ c4532kz = new C4532KZ();
        c4135Dz = this.A00.A03;
        C4532KZ.A0L(c4532kz, c4135Dz, C4535Kc.A00(A00), this.A00.A6N());
    }

    public C5531an(C5528ak c5528ak) {
        this.A00 = c5528ak;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4777OW
    public final void ABE(C385395 c385395) {
        new Handler(Looper.getMainLooper()).postDelayed(new C5532ao(this, c385395), 1L);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4777OW
    public final void ABT() {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4777OW
    public final void ADB(View view, MotionEvent motionEvent) {
    }
}
