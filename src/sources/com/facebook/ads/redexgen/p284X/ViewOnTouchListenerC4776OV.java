package com.facebook.ads.redexgen.p284X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.OV */
/* loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC4776OV implements View.OnTouchListener {
    public final /* synthetic */ C385496 A00;

    public ViewOnTouchListenerC4776OV(C385496 c385496) {
        this.A00 = c385496;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C4780OZ c4780oz;
        c4780oz = this.A00.A0E;
        c4780oz.dispatchTouchEvent(MotionEvent.obtain(motionEvent));
        return false;
    }
}
