package com.bytedance.sdk.component.adexpress.dynamic.interact.p172a;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.C2178a;
import com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2266h;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import java.lang.ref.SoftReference;

/* compiled from: UnlockTapTouch.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.a.f */
/* loaded from: classes2.dex */
public class ViewOnTouchListenerC2259f implements View.OnTouchListener {

    /* renamed from: c */
    private static int f7548c = 10;

    /* renamed from: a */
    private float f7549a;

    /* renamed from: b */
    private float f7550b;

    /* renamed from: d */
    private InterfaceC2266h f7551d;

    /* renamed from: e */
    private int f7552e;

    /* renamed from: f */
    private RectF f7553f = new RectF();

    /* renamed from: g */
    private long f7554g = 0;

    /* renamed from: h */
    private final int f7555h = 200;

    /* renamed from: i */
    private final int f7556i = 3;

    /* renamed from: j */
    private SoftReference<View> f7557j = new SoftReference<>(null);

    public ViewOnTouchListenerC2259f(InterfaceC2266h interfaceC2266h, int i2, final ViewGroup viewGroup) {
        this.f7552e = f7548c;
        this.f7551d = interfaceC2266h;
        if (i2 > 0) {
            this.f7552e = i2;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.a.f.1
                @Override // java.lang.Runnable
                public void run() {
                    View findViewById = viewGroup.findViewById(C2178a.f7107g);
                    ViewOnTouchListenerC2259f.this.f7557j = new SoftReference(findViewById);
                }
            });
        }
    }

    /* renamed from: a */
    private RectF m12117a(View view) {
        if (view == null) {
            return new RectF();
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], r2 + view.getWidth(), iArr[1] + view.getHeight());
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        InterfaceC2266h interfaceC2266h;
        InterfaceC2266h interfaceC2266h2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f7553f = m12117a(this.f7557j.get());
            this.f7549a = motionEvent.getRawX();
            this.f7550b = motionEvent.getRawY();
            this.f7554g = System.currentTimeMillis();
        } else if (action == 1) {
            RectF rectF = this.f7553f;
            if (rectF != null && !rectF.contains(this.f7549a, this.f7550b)) {
                return false;
            }
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float abs = Math.abs(rawX - this.f7549a);
            float abs2 = Math.abs(rawY - this.f7550b);
            int m11562b = C2170e.m11562b(C2172d.m11568a(), Math.abs(rawX - this.f7549a));
            int i2 = f7548c;
            if (abs < i2 || abs2 < i2) {
                if ((System.currentTimeMillis() - this.f7554g < 200 || (abs < 3.0f && abs2 < 3.0f)) && (interfaceC2266h = this.f7551d) != null) {
                    interfaceC2266h.mo12107a();
                }
            } else if (rawX > this.f7549a && m11562b > this.f7552e && (interfaceC2266h2 = this.f7551d) != null) {
                interfaceC2266h2.mo12107a();
            }
        }
        return true;
    }
}
