package com.facebook.ads.redexgen.p284X;

import android.view.MotionEvent;
import android.view.View;
import android.widget.MediaController;

/* renamed from: com.facebook.ads.redexgen.X.QR */
/* loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC4896QR implements View.OnTouchListener {
    public final /* synthetic */ TextureViewSurfaceTextureListenerC4425Il A00;

    public ViewOnTouchListenerC4896QR(TextureViewSurfaceTextureListenerC4425Il textureViewSurfaceTextureListenerC4425Il) {
        this.A00 = textureViewSurfaceTextureListenerC4425Il;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        MediaController mediaController;
        MediaController mediaController2;
        MediaController mediaController3;
        MediaController mediaController4;
        mediaController = this.A00.A09;
        if (mediaController != null && motionEvent.getAction() == 1) {
            mediaController2 = this.A00.A09;
            if (mediaController2.isShowing()) {
                mediaController4 = this.A00.A09;
                mediaController4.hide();
            } else {
                mediaController3 = this.A00.A09;
                mediaController3.show();
            }
        }
        return true;
    }
}
