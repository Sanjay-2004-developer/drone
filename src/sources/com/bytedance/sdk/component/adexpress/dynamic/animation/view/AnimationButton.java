package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* loaded from: classes2.dex */
public class AnimationButton extends TextView implements InterfaceC2197b {

    /* renamed from: a */
    C2196a f7160a;

    /* renamed from: b */
    private float f7161b;

    /* renamed from: c */
    private float f7162c;

    /* renamed from: d */
    private float f7163d;

    /* renamed from: e */
    private float f7164e;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.InterfaceC2197b
    public float getShineValue() {
        return this.f7162c;
    }

    public void setShineValue(float f2) {
        this.f7162c = f2;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.InterfaceC2197b
    public float getRippleValue() {
        return this.f7161b;
    }

    public void setRippleValue(float f2) {
        this.f7161b = f2;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.InterfaceC2197b
    public float getMarqueeValue() {
        return this.f7163d;
    }

    public void setMarqueeValue(float f2) {
        this.f7163d = f2;
        postInvalidate();
    }

    public float getStretchValue() {
        return this.f7164e;
    }

    public void setStretchValue(float f2) {
        this.f7164e = f2;
        this.f7160a.m11646a(this, f2);
    }

    public AnimationButton(Context context) {
        super(context);
        this.f7160a = new C2196a();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f7160a.m11645a(canvas, this, this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f7160a.m11647a(this, i2, i3);
    }
}
