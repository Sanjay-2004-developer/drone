package com.bytedance.sdk.openadsdk.component.p234f;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.openadsdk.component.p236h.C2780a;

/* compiled from: TTAppOpenAdTopLayoutHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.f.b */
/* loaded from: classes2.dex */
public class C2777b {

    /* renamed from: a */
    private final C2780a f10032a;

    /* renamed from: b */
    private InterfaceC2776a f10033b;

    /* renamed from: c */
    private int f10034c = 0;

    /* renamed from: d */
    private float f10035d = 5.0f;

    /* renamed from: e */
    private int f10036e = 0;

    /* renamed from: f */
    private ValueAnimator f10037f;

    /* renamed from: g */
    private boolean f10038g;

    public C2777b(C2780a c2780a) {
        this.f10032a = c2780a;
    }

    /* renamed from: a */
    public void m14662a() {
        int i2 = (int) (this.f10035d * 1000.0f);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i2);
        this.f10037f = ofInt;
        ofInt.setDuration(i2);
        this.f10037f.setInterpolator(new LinearInterpolator());
        this.f10037f.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.f.b.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                C2777b.this.f10032a.m14698a(C2777b.this.f10034c);
                C2777b.this.m14664a(intValue);
            }
        });
    }

    /* renamed from: a */
    public void m14664a(int i2) {
        this.f10034c = i2;
        float f2 = (i2 * 1.0f) / 1000.0f;
        int ceil = (int) Math.ceil(this.f10035d - f2);
        if (ceil <= 0) {
            InterfaceC2776a interfaceC2776a = this.f10033b;
            if (interfaceC2776a != null && !this.f10038g) {
                interfaceC2776a.mo13735b();
                this.f10038g = true;
            }
            ceil = 0;
        }
        boolean z = f2 >= ((float) this.f10036e);
        InterfaceC2776a interfaceC2776a2 = this.f10033b;
        if (interfaceC2776a2 != null) {
            interfaceC2776a2.mo13733a(ceil, i2, z);
        }
    }

    /* renamed from: a */
    public void m14663a(float f2) {
        this.f10035d = f2;
        if (f2 <= 0.0f) {
            this.f10035d = 5.0f;
        }
        m14662a();
    }

    /* renamed from: a */
    public void m14665a(InterfaceC2776a interfaceC2776a) {
        this.f10033b = interfaceC2776a;
    }

    /* renamed from: b */
    public ValueAnimator m14666b() {
        return this.f10037f;
    }

    /* renamed from: c */
    public int m14668c() {
        return this.f10036e;
    }

    /* renamed from: b */
    public void m14667b(int i2) {
        this.f10036e = i2;
    }
}
