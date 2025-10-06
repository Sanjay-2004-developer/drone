package com.bytedance.sdk.component.adexpress.dynamic.interact.p172a;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2266h;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;

/* compiled from: SlideRightTouch.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.a.c */
/* loaded from: classes2.dex */
public class ViewOnTouchListenerC2256c implements View.OnTouchListener {

    /* renamed from: a */
    private float f7533a;

    /* renamed from: b */
    private float f7534b;

    /* renamed from: c */
    private boolean f7535c;

    /* renamed from: d */
    private InterfaceC2266h f7536d;

    /* renamed from: e */
    private int f7537e;

    public ViewOnTouchListenerC2256c(InterfaceC2266h interfaceC2266h) {
        this(interfaceC2266h, 5);
    }

    public ViewOnTouchListenerC2256c(InterfaceC2266h interfaceC2266h, int i2) {
        this.f7537e = 5;
        this.f7536d = interfaceC2266h;
        if (i2 > 0) {
            this.f7537e = i2;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        InterfaceC2266h interfaceC2266h;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f7533a = motionEvent.getX();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                this.f7534b = x;
                if (Math.abs(x - this.f7533a) > 10.0f) {
                    this.f7535c = true;
                }
            }
        } else {
            if (!this.f7535c) {
                return false;
            }
            int m11562b = C2170e.m11562b(C2172d.m11568a(), Math.abs(this.f7534b - this.f7533a));
            if (this.f7534b > this.f7533a && m11562b > this.f7537e && (interfaceC2266h = this.f7536d) != null) {
                interfaceC2266h.mo12107a();
            }
        }
        return true;
    }
}
