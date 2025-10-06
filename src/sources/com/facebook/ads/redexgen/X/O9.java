package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: assets/audience_network.dex */
public class O9 implements View.OnTouchListener {
    public final /* synthetic */ C1073Sl A00;

    public O9(C1073Sl c1073Sl) {
        this.A00 = c1073Sl;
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
