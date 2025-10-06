package com.facebook.ads.redexgen.p284X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.O9 */
/* loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC4754O9 implements View.OnTouchListener {
    public final /* synthetic */ C5040Sl A00;

    public ViewOnTouchListenerC4754O9(C5040Sl c5040Sl) {
        this.A00 = c5040Sl;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        float f2;
        int action = motionEvent.getActionMasked();
        switch (action) {
            case 0:
                this.A00.A00 = motionEvent.getY();
                break;
            case 1:
                float browserFinalY = motionEvent.getY();
                f2 = this.A00.A00;
                if (f2 < browserFinalY) {
                    this.A00.A0f(false);
                    break;
                }
                break;
        }
        return true;
    }
}
