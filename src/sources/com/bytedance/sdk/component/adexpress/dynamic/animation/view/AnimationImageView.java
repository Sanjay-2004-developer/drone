package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;

/* loaded from: classes2.dex */
public class AnimationImageView extends ImageView implements InterfaceC2197b {

    /* renamed from: a */
    C2196a f7165a;

    /* renamed from: b */
    private float f7166b;

    /* renamed from: c */
    private float f7167c;

    /* renamed from: d */
    private float f7168d;

    /* renamed from: e */
    private float f7169e;

    /* renamed from: f */
    private C2205g f7170f;

    public C2205g getBrickNativeValue() {
        return this.f7170f;
    }

    public void setBrickNativeValue(C2205g c2205g) {
        this.f7170f = c2205g;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.InterfaceC2197b
    public float getShineValue() {
        return this.f7167c;
    }

    public void setShineValue(float f2) {
        this.f7167c = f2;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.InterfaceC2197b
    public float getRippleValue() {
        return this.f7166b;
    }

    public void setRippleValue(float f2) {
        this.f7166b = f2;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.InterfaceC2197b
    public float getMarqueeValue() {
        return this.f7168d;
    }

    public void setMarqueeValue(float f2) {
        this.f7168d = f2;
        postInvalidate();
    }

    public float getStretchValue() {
        return this.f7169e;
    }

    public void setStretchValue(float f2) {
        this.f7169e = f2;
        this.f7165a.m11646a(this, f2);
    }

    public AnimationImageView(Context context) {
        super(context);
        this.f7165a = new C2196a();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        C2205g c2205g;
        super.onDraw(canvas);
        this.f7165a.m11645a(canvas, this, this);
        if (getRippleValue() == 0.0f || (c2205g = this.f7170f) == null || c2205g.m11913b() <= 0) {
            return;
        }
        ((ViewGroup) getParent()).setClipChildren(false);
        ((ViewGroup) getParent().getParent()).setClipChildren(false);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f7165a.m11647a(this, i2, i3);
    }
}
