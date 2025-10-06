package com.facebook.ads.redexgen.p284X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Pb */
/* loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC4844Pb implements View.OnTouchListener {
    public final /* synthetic */ C4964RX A00;

    public ViewOnTouchListenerC4844Pb(C4964RX c4964rx) {
        this.A00 = c4964rx;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C38218Z c38218z;
        c38218z = this.A00.A0B;
        c38218z.A02(new C4561L2(view, motionEvent));
        return false;
    }
}
