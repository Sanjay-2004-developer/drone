package com.bytedance.sdk.openadsdk.core.widget;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.webkit.WebView;

/* loaded from: classes2.dex */
public class TTCornersWebView extends WebView {

    /* renamed from: a */
    private int f12268a;

    /* renamed from: b */
    private int f12269b;

    /* renamed from: c */
    private int f12270c;

    /* renamed from: d */
    private int f12271d;

    /* renamed from: e */
    private final float[] f12272e;

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.f12268a = getMeasuredWidth();
        this.f12269b = getMeasuredHeight();
    }

    @Override // android.webkit.WebView, android.view.View
    public void onDraw(Canvas canvas) {
        this.f12270c = getScrollX();
        this.f12271d = getScrollY();
        Path path = new Path();
        path.addRoundRect(new RectF(0.0f, this.f12271d, this.f12270c + this.f12268a, r2 + this.f12269b), this.f12272e, Path.Direction.CW);
        canvas.clipPath(path);
        super.onDraw(canvas);
    }
}
