package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.NO */
/* loaded from: assets/audience_network.dex */
public final class C4707NO {
    public static void A00(View view, boolean z, View.OnClickListener onClickListener) {
        if (!z) {
            view.setOnClickListener(onClickListener);
        } else {
            if (!z) {
                return;
            }
            ViewOnClickListenerC4706NN viewOnClickListenerC4706NN = new ViewOnClickListenerC4706NN(onClickListener);
            view.setOnClickListener(viewOnClickListenerC4706NN);
            view.setOnTouchListener(new ViewOnTouchListenerC4705NM(viewOnClickListenerC4706NN));
        }
    }
}
