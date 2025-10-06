package com.bytedance.sdk.component.adexpress.dynamic.interact.a;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.interact.h;

/* compiled from: SlideUpTouch.java */
/* loaded from: classes2.dex */
public class d implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    private float f2896a;

    /* renamed from: b, reason: collision with root package name */
    private float f2897b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f2898c;

    /* renamed from: d, reason: collision with root package name */
    private h f2899d;

    /* renamed from: e, reason: collision with root package name */
    private int f2900e;

    public d(h hVar, int i2) {
        this.f2899d = hVar;
        this.f2900e = i2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        h hVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f2896a = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float y = motionEvent.getY();
                this.f2897b = y;
                if (Math.abs(y - this.f2896a) > 10.0f) {
                    this.f2898c = true;
                }
            }
        } else {
            if (!this.f2898c) {
                return false;
            }
            int b2 = com.bytedance.sdk.component.adexpress.c.e.b(com.bytedance.sdk.component.adexpress.d.a(), Math.abs(this.f2897b - this.f2896a));
            if (this.f2897b - this.f2896a < 0.0f && b2 > this.f2900e && (hVar = this.f2899d) != null) {
                hVar.a();
            }
        }
        return true;
    }
}
