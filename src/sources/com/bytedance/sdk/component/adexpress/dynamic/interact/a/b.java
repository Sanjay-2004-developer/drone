package com.bytedance.sdk.component.adexpress.dynamic.interact.a;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.interact.InteractViewContainer;
import com.bytedance.sdk.component.adexpress.dynamic.interact.h;

/* compiled from: LongPressTouch.java */
/* loaded from: classes2.dex */
public class b implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    private float f2885a;

    /* renamed from: b, reason: collision with root package name */
    private float f2886b;

    /* renamed from: c, reason: collision with root package name */
    private long f2887c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f2888d;

    /* renamed from: e, reason: collision with root package name */
    private InteractViewContainer f2889e;

    /* renamed from: f, reason: collision with root package name */
    private h f2890f;

    public b(InteractViewContainer interactViewContainer, h hVar) {
        this.f2889e = interactViewContainer;
        this.f2890f = hVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f2887c = System.currentTimeMillis();
            this.f2885a = motionEvent.getX();
            this.f2886b = motionEvent.getY();
            this.f2889e.d();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (Math.abs(x - this.f2885a) >= com.bytedance.sdk.component.adexpress.c.e.a(com.bytedance.sdk.component.adexpress.d.a(), 10.0f) || Math.abs(y - this.f2886b) >= com.bytedance.sdk.component.adexpress.c.e.a(com.bytedance.sdk.component.adexpress.d.a(), 10.0f)) {
                    this.f2888d = true;
                    this.f2889e.e();
                }
            }
        } else {
            if (this.f2888d) {
                return false;
            }
            if (System.currentTimeMillis() - this.f2887c >= 1500) {
                h hVar = this.f2890f;
                if (hVar != null) {
                    hVar.a();
                }
            } else {
                this.f2889e.e();
            }
        }
        return true;
    }
}
