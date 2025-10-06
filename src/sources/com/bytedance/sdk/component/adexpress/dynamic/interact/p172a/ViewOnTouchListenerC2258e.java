package com.bytedance.sdk.component.adexpress.dynamic.interact.p172a;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2266h;

/* compiled from: TapTouch.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.a.e */
/* loaded from: classes2.dex */
public class ViewOnTouchListenerC2258e implements View.OnTouchListener {

    /* renamed from: c */
    private static int f7543c = 10;

    /* renamed from: a */
    private float f7544a;

    /* renamed from: b */
    private float f7545b;

    /* renamed from: d */
    private boolean f7546d;

    /* renamed from: e */
    private InterfaceC2266h f7547e;

    public ViewOnTouchListenerC2258e(InterfaceC2266h interfaceC2266h) {
        this.f7547e = interfaceC2266h;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f7544a = motionEvent.getX();
            this.f7545b = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (Math.abs(x - this.f7544a) >= f7543c || Math.abs(y - this.f7545b) >= f7543c) {
                    this.f7546d = true;
                }
            } else if (action == 3) {
                this.f7546d = false;
            }
        } else {
            if (this.f7546d) {
                this.f7546d = false;
                return false;
            }
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (Math.abs(x2 - this.f7544a) >= f7543c || Math.abs(y2 - this.f7545b) >= f7543c) {
                this.f7546d = false;
            } else {
                InterfaceC2266h interfaceC2266h = this.f7547e;
                if (interfaceC2266h != null) {
                    interfaceC2266h.mo12107a();
                }
            }
        }
        return true;
    }
}
