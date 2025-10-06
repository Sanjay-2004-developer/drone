package com.bytedance.sdk.component.adexpress.dynamic.interact.a;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.interact.h;
import java.lang.ref.SoftReference;

/* compiled from: UnlockTapTouch.java */
/* loaded from: classes2.dex */
public class f implements View.OnTouchListener {

    /* renamed from: c, reason: collision with root package name */
    private static int f2906c = 10;

    /* renamed from: a, reason: collision with root package name */
    private float f2907a;

    /* renamed from: b, reason: collision with root package name */
    private float f2908b;

    /* renamed from: d, reason: collision with root package name */
    private h f2909d;

    /* renamed from: e, reason: collision with root package name */
    private int f2910e;

    /* renamed from: f, reason: collision with root package name */
    private RectF f2911f = new RectF();

    /* renamed from: g, reason: collision with root package name */
    private long f2912g = 0;

    /* renamed from: h, reason: collision with root package name */
    private final int f2913h = 200;

    /* renamed from: i, reason: collision with root package name */
    private final int f2914i = 3;

    /* renamed from: j, reason: collision with root package name */
    private SoftReference<View> f2915j = new SoftReference<>(null);

    public f(h hVar, int i2, final ViewGroup viewGroup) {
        this.f2910e = f2906c;
        this.f2909d = hVar;
        if (i2 > 0) {
            this.f2910e = i2;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.a.f.1
                @Override // java.lang.Runnable
                public void run() {
                    View findViewById = viewGroup.findViewById(com.bytedance.sdk.component.adexpress.dynamic.a.f2561g);
                    f.this.f2915j = new SoftReference(findViewById);
                }
            });
        }
    }

    private RectF a(View view) {
        if (view == null) {
            return new RectF();
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], r2 + view.getWidth(), iArr[1] + view.getHeight());
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        h hVar;
        h hVar2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f2911f = a(this.f2915j.get());
            this.f2907a = motionEvent.getRawX();
            this.f2908b = motionEvent.getRawY();
            this.f2912g = System.currentTimeMillis();
        } else if (action == 1) {
            RectF rectF = this.f2911f;
            if (rectF != null && !rectF.contains(this.f2907a, this.f2908b)) {
                return false;
            }
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float abs = Math.abs(rawX - this.f2907a);
            float abs2 = Math.abs(rawY - this.f2908b);
            int b2 = com.bytedance.sdk.component.adexpress.c.e.b(com.bytedance.sdk.component.adexpress.d.a(), Math.abs(rawX - this.f2907a));
            int i2 = f2906c;
            if (abs < i2 || abs2 < i2) {
                if ((System.currentTimeMillis() - this.f2912g < 200 || (abs < 3.0f && abs2 < 3.0f)) && (hVar = this.f2909d) != null) {
                    hVar.a();
                }
            } else if (rawX > this.f2907a && b2 > this.f2910e && (hVar2 = this.f2909d) != null) {
                hVar2.a();
            }
        }
        return true;
    }
}
