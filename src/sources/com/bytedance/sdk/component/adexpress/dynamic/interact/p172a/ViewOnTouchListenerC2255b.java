package com.bytedance.sdk.component.adexpress.dynamic.interact.p172a;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.interact.InteractViewContainer;
import com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2266h;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;

/* compiled from: LongPressTouch.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.a.b */
/* loaded from: classes2.dex */
public class ViewOnTouchListenerC2255b implements View.OnTouchListener {

    /* renamed from: a */
    private float f7527a;

    /* renamed from: b */
    private float f7528b;

    /* renamed from: c */
    private long f7529c;

    /* renamed from: d */
    private boolean f7530d;

    /* renamed from: e */
    private InteractViewContainer f7531e;

    /* renamed from: f */
    private InterfaceC2266h f7532f;

    public ViewOnTouchListenerC2255b(InteractViewContainer interactViewContainer, InterfaceC2266h interfaceC2266h) {
        this.f7531e = interactViewContainer;
        this.f7532f = interfaceC2266h;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f7529c = System.currentTimeMillis();
            this.f7527a = motionEvent.getX();
            this.f7528b = motionEvent.getY();
            this.f7531e.m12110d();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (Math.abs(x - this.f7527a) >= C2170e.m11558a(C2172d.m11568a(), 10.0f) || Math.abs(y - this.f7528b) >= C2170e.m11558a(C2172d.m11568a(), 10.0f)) {
                    this.f7530d = true;
                    this.f7531e.m12111e();
                }
            }
        } else {
            if (this.f7530d) {
                return false;
            }
            if (System.currentTimeMillis() - this.f7529c >= 1500) {
                InterfaceC2266h interfaceC2266h = this.f7532f;
                if (interfaceC2266h != null) {
                    interfaceC2266h.mo12107a();
                }
            } else {
                this.f7531e.m12111e();
            }
        }
        return true;
    }
}
