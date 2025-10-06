package com.bytedance.sdk.component.adexpress.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public class ShadowImageView extends ImageView {

    /* renamed from: a */
    private Paint f7801a;

    /* renamed from: b */
    private RectF f7802b;

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f7802b.right == getMeasuredWidth() && this.f7802b.bottom == getMeasuredHeight()) {
            return;
        }
        this.f7802b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.f7802b;
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, this.f7802b.bottom / 2.0f, this.f7801a);
        super.onDraw(canvas);
    }
}
