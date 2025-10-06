package com.bytedance.sdk.component.adexpress.dynamic.interact.a;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.interact.h;
import com.bytedance.sdk.component.utils.l;
import java.lang.ref.SoftReference;

/* compiled from: LimitBrushTapTouch.java */
/* loaded from: classes2.dex */
public class a implements View.OnTouchListener {

    /* renamed from: c, reason: collision with root package name */
    private static int f2873c = 10;

    /* renamed from: a, reason: collision with root package name */
    private float f2874a;

    /* renamed from: b, reason: collision with root package name */
    private float f2875b;

    /* renamed from: d, reason: collision with root package name */
    private h f2876d;

    /* renamed from: e, reason: collision with root package name */
    private int f2877e;

    /* renamed from: f, reason: collision with root package name */
    private RectF f2878f = new RectF();

    /* renamed from: g, reason: collision with root package name */
    private long f2879g = 0;

    /* renamed from: h, reason: collision with root package name */
    private final int f2880h = 200;

    /* renamed from: i, reason: collision with root package name */
    private final int f2881i = 3;

    /* renamed from: j, reason: collision with root package name */
    private SoftReference<ViewGroup> f2882j = new SoftReference<>(null);

    public a(h hVar, int i2, final ViewGroup viewGroup) {
        this.f2877e = f2873c;
        this.f2876d = hVar;
        if (i2 > 0) {
            this.f2877e = i2;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.a.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.f2882j = new SoftReference(viewGroup);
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
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f2878f = a(this.f2882j.get());
            this.f2874a = motionEvent.getRawX();
            this.f2875b = motionEvent.getRawY();
            this.f2879g = System.currentTimeMillis();
        } else if (action == 1) {
            RectF rectF = this.f2878f;
            if (rectF != null && !rectF.contains(this.f2874a, this.f2875b)) {
                return false;
            }
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float abs = Math.abs(rawX - this.f2874a);
            float abs2 = Math.abs(rawY - this.f2875b);
            int i2 = this.f2877e;
            if (abs < i2 || abs2 < i2) {
                long currentTimeMillis = System.currentTimeMillis() - this.f2879g;
                l.b("limittouch", "d:" + currentTimeMillis + " a:" + abs + " b:" + abs2);
                if ((currentTimeMillis < 200 || (abs < 3.0f && abs2 < 3.0f)) && (hVar = this.f2876d) != null) {
                    hVar.a();
                }
            } else {
                h hVar2 = this.f2876d;
                if (hVar2 != null) {
                    hVar2.a();
                }
            }
        }
        return true;
    }
}
