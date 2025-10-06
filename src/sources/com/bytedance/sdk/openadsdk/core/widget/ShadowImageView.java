package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;

/* loaded from: classes2.dex */
public class ShadowImageView extends PAGImageView {

    /* renamed from: a */
    private Paint f12263a;

    /* renamed from: b */
    private RectF f12264b;

    public ShadowImageView(Context context) {
        super(context);
        m17422a();
    }

    /* renamed from: a */
    private void m17422a() {
        Paint paint = new Paint();
        this.f12263a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f12263a.setColor(Color.parseColor("#99333333"));
        this.f12263a.setAntiAlias(true);
        this.f12263a.setStrokeWidth(0.0f);
        this.f12264b = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f12264b.right == getMeasuredWidth() && this.f12264b.bottom == getMeasuredHeight()) {
            return;
        }
        this.f12264b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.f12264b;
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, this.f12264b.bottom / 2.0f, this.f12263a);
        super.onDraw(canvas);
    }
}
