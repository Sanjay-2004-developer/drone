package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.NativeAd;

/* renamed from: com.facebook.ads.redexgen.X.Yj */
/* loaded from: assets/audience_network.dex */
public class C5406Yj implements InterfaceC4777OW {
    public final /* synthetic */ NativeAd A00;
    public final /* synthetic */ C5401Ye A01;
    public final /* synthetic */ C5135UJ A02;

    public C5406Yj(C5401Ye c5401Ye, C5135UJ c5135uj, NativeAd nativeAd) {
        this.A01 = c5401Ye;
        this.A02 = c5135uj;
        this.A00 = nativeAd;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4777OW
    public final void A97() {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4777OW
    public final void ABE(C385395 c385395) {
        new Handler(Looper.getMainLooper()).postDelayed(new C5407Yk(this, c385395), 1L);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4777OW
    public final void ABT() {
        C385395 c385395;
        C385395 c3853952;
        c385395 = this.A01.A0A;
        if (c385395 != null) {
            c3853952 = this.A01.A0A;
            c3853952.A08();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4777OW
    public final void ADB(View view, MotionEvent motionEvent) {
        C5371YA c5371ya;
        boolean A0J;
        C4582LN A19 = this.A02.A19();
        c5371ya = this.A01.A07;
        A19.A06(c5371ya, motionEvent, view, view);
        if (motionEvent.getAction() == 1) {
            A0J = this.A01.A0J(this.A00);
            if (!A0J && this.A02.A12() != null) {
                this.A02.A12().onClick(view);
            }
        }
    }
}
