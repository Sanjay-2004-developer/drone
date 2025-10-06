package com.bytedance.sdk.component.adexpress.dynamic.interact.p172a;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2266h;
import com.bytedance.sdk.component.utils.C2528l;
import java.lang.ref.SoftReference;

/* compiled from: LimitBrushTapTouch.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.a.a */
/* loaded from: classes2.dex */
public class ViewOnTouchListenerC2254a implements View.OnTouchListener {

    /* renamed from: c */
    private static int f7515c = 10;

    /* renamed from: a */
    private float f7516a;

    /* renamed from: b */
    private float f7517b;

    /* renamed from: d */
    private InterfaceC2266h f7518d;

    /* renamed from: e */
    private int f7519e;

    /* renamed from: f */
    private RectF f7520f = new RectF();

    /* renamed from: g */
    private long f7521g = 0;

    /* renamed from: h */
    private final int f7522h = 200;

    /* renamed from: i */
    private final int f7523i = 3;

    /* renamed from: j */
    private SoftReference<ViewGroup> f7524j = new SoftReference<>(null);

    public ViewOnTouchListenerC2254a(InterfaceC2266h interfaceC2266h, int i2, final ViewGroup viewGroup) {
        this.f7519e = f7515c;
        this.f7518d = interfaceC2266h;
        if (i2 > 0) {
            this.f7519e = i2;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.a.a.1
                @Override // java.lang.Runnable
                public void run() {
                    ViewOnTouchListenerC2254a.this.f7524j = new SoftReference(viewGroup);
                }
            });
        }
    }

    /* renamed from: a */
    private RectF m12115a(View view) {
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
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f7520f = m12115a(this.f7524j.get());
            this.f7516a = motionEvent.getRawX();
            this.f7517b = motionEvent.getRawY();
            this.f7521g = System.currentTimeMillis();
        } else if (action == 1) {
            RectF rectF = this.f7520f;
            if (rectF != null && !rectF.contains(this.f7516a, this.f7517b)) {
                return false;
            }
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float abs = Math.abs(rawX - this.f7516a);
            float abs2 = Math.abs(rawY - this.f7517b);
            int i2 = this.f7519e;
            if (abs < i2 || abs2 < i2) {
                long currentTimeMillis = System.currentTimeMillis() - this.f7521g;
                C2528l.m13477b("limittouch", "d:" + currentTimeMillis + " a:" + abs + " b:" + abs2);
                if ((currentTimeMillis < 200 || (abs < 3.0f && abs2 < 3.0f)) && (interfaceC2266h = this.f7518d) != null) {
                    interfaceC2266h.mo12107a();
                }
            } else {
                InterfaceC2266h interfaceC2266h2 = this.f7518d;
                if (interfaceC2266h2 != null) {
                    interfaceC2266h2.mo12107a();
                }
            }
        }
        return true;
    }
}
