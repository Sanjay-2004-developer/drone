package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Io, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnAttachStateChangeListenerC0821Io implements View.OnAttachStateChangeListener {
    public final /* synthetic */ EnumC0819Im A00;
    public final /* synthetic */ C0820In A01;

    public ViewOnAttachStateChangeListenerC0821Io(C0820In c0820In, EnumC0819Im enumC0819Im) {
        this.A01 = c0820In;
        this.A00 = enumC0819Im;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.A01.A04(this.A00, null);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
