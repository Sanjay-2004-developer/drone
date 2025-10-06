package com.bytedance.sdk.component.adexpress.dynamic.interact.p172a;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2266h;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;

/* compiled from: SlideUpTouch.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.a.d */
/* loaded from: classes2.dex */
public class ViewOnTouchListenerC2257d implements View.OnTouchListener {

    /* renamed from: a */
    private float f7538a;

    /* renamed from: b */
    private float f7539b;

    /* renamed from: c */
    private boolean f7540c;

    /* renamed from: d */
    private InterfaceC2266h f7541d;

    /* renamed from: e */
    private int f7542e;

    public ViewOnTouchListenerC2257d(InterfaceC2266h interfaceC2266h, int i2) {
        this.f7541d = interfaceC2266h;
        this.f7542e = i2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        InterfaceC2266h interfaceC2266h;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f7538a = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float y = motionEvent.getY();
                this.f7539b = y;
                if (Math.abs(y - this.f7538a) > 10.0f) {
                    this.f7540c = true;
                }
            }
        } else {
            if (!this.f7540c) {
                return false;
            }
            int m11562b = C2170e.m11562b(C2172d.m11568a(), Math.abs(this.f7539b - this.f7538a));
            if (this.f7539b - this.f7538a < 0.0f && m11562b > this.f7542e && (interfaceC2266h = this.f7541d) != null) {
                interfaceC2266h.mo12107a();
            }
        }
        return true;
    }
}
