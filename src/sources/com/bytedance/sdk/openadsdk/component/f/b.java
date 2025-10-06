package com.bytedance.sdk.openadsdk.component.f;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;

/* compiled from: TTAppOpenAdTopLayoutHelper.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.component.h.a f5179a;

    /* renamed from: b, reason: collision with root package name */
    private a f5180b;

    /* renamed from: c, reason: collision with root package name */
    private int f5181c = 0;

    /* renamed from: d, reason: collision with root package name */
    private float f5182d = 5.0f;

    /* renamed from: e, reason: collision with root package name */
    private int f5183e = 0;

    /* renamed from: f, reason: collision with root package name */
    private ValueAnimator f5184f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f5185g;

    public b(com.bytedance.sdk.openadsdk.component.h.a aVar) {
        this.f5179a = aVar;
    }

    public void a() {
        int i2 = (int) (this.f5182d * 1000.0f);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i2);
        this.f5184f = ofInt;
        ofInt.setDuration(i2);
        this.f5184f.setInterpolator(new LinearInterpolator());
        this.f5184f.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.f.b.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                b.this.f5179a.a(b.this.f5181c);
                b.this.a(intValue);
            }
        });
    }

    public void a(int i2) {
        this.f5181c = i2;
        float f2 = (i2 * 1.0f) / 1000.0f;
        int ceil = (int) Math.ceil(this.f5182d - f2);
        if (ceil <= 0) {
            a aVar = this.f5180b;
            if (aVar != null && !this.f5185g) {
                aVar.b();
                this.f5185g = true;
            }
            ceil = 0;
        }
        boolean z = f2 >= ((float) this.f5183e);
        a aVar2 = this.f5180b;
        if (aVar2 != null) {
            aVar2.a(ceil, i2, z);
        }
    }

    public void a(float f2) {
        this.f5182d = f2;
        if (f2 <= 0.0f) {
            this.f5182d = 5.0f;
        }
        a();
    }

    public void a(a aVar) {
        this.f5180b = aVar;
    }

    public ValueAnimator b() {
        return this.f5184f;
    }

    public int c() {
        return this.f5183e;
    }

    public void b(int i2) {
        this.f5183e = i2;
    }
}
