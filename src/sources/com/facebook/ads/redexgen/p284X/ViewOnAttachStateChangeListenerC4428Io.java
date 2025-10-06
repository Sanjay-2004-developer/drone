package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Io */
/* loaded from: assets/audience_network.dex */
public class ViewOnAttachStateChangeListenerC4428Io implements View.OnAttachStateChangeListener {
    public final /* synthetic */ EnumC4426Im A00;
    public final /* synthetic */ C4427In A01;

    public ViewOnAttachStateChangeListenerC4428Io(C4427In c4427In, EnumC4426Im enumC4426Im) {
        this.A01 = c4427In;
        this.A00 = enumC4426Im;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.A01.A04(this.A00, null);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
