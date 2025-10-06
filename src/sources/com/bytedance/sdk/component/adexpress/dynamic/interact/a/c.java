package com.bytedance.sdk.component.adexpress.dynamic.interact.a;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.interact.h;

/* compiled from: SlideRightTouch.java */
/* loaded from: classes2.dex */
public class c implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    private float f2891a;

    /* renamed from: b, reason: collision with root package name */
    private float f2892b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f2893c;

    /* renamed from: d, reason: collision with root package name */
    private h f2894d;

    /* renamed from: e, reason: collision with root package name */
    private int f2895e;

    public c(h hVar) {
        this(hVar, 5);
    }

    public c(h hVar, int i2) {
        this.f2895e = 5;
        this.f2894d = hVar;
        if (i2 > 0) {
            this.f2895e = i2;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        h hVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f2891a = motionEvent.getX();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                this.f2892b = x;
                if (Math.abs(x - this.f2891a) > 10.0f) {
                    this.f2893c = true;
                }
            }
        } else {
            if (!this.f2893c) {
                return false;
            }
            int b2 = com.bytedance.sdk.component.adexpress.c.e.b(com.bytedance.sdk.component.adexpress.d.a(), Math.abs(this.f2892b - this.f2891a));
            if (this.f2892b > this.f2891a && b2 > this.f2895e && (hVar = this.f2894d) != null) {
                hVar.a();
            }
        }
        return true;
    }
}
