package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public class PangleViewStub extends View {

    /* renamed from: a */
    private final InterfaceC2743a f9816a;

    /* renamed from: b */
    private View f9817b;

    /* renamed from: com.bytedance.sdk.openadsdk.common.PangleViewStub$a */
    public interface InterfaceC2743a {
        /* renamed from: a */
        View mo13829a(Context context);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    public PangleViewStub(Context context, InterfaceC2743a interfaceC2743a) {
        super(context);
        this.f9816a = interfaceC2743a;
        m14471a();
    }

    /* renamed from: a */
    private void m14471a() {
        setVisibility(8);
        setWillNotDraw(true);
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        View view = this.f9817b;
        if (view != null) {
            view.setVisibility(i2);
            return;
        }
        super.setVisibility(i2);
        if (i2 == 0 || i2 == 4) {
            m14473b();
        }
    }

    /* renamed from: b */
    private View m14473b() {
        InterfaceC2743a interfaceC2743a;
        if (this.f9817b == null && (interfaceC2743a = this.f9816a) != null) {
            this.f9817b = interfaceC2743a.mo13829a(getContext());
            m14472a(this.f9817b, (ViewGroup) getParent());
        }
        return this.f9817b;
    }

    /* renamed from: a */
    private void m14472a(View view, ViewGroup viewGroup) {
        int indexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, indexOfChild);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }
}
