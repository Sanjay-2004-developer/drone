package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;

/* loaded from: classes2.dex */
public class ShadowTextView extends PAGTextView {

    /* renamed from: a */
    private Paint f12265a;

    /* renamed from: b */
    private RectF f12266b;

    /* renamed from: c */
    private int f12267c;

    public ShadowTextView(Context context) {
        this(context, null);
    }

    public ShadowTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShadowTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f12267c = 0;
        m17423a();
    }

    /* renamed from: a */
    private void m17423a() {
        setTextColor(-1);
        Paint paint = new Paint();
        this.f12265a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f12265a.setColor(Color.parseColor("#99333333"));
        this.f12265a.setAntiAlias(true);
        this.f12265a.setStrokeWidth(0.0f);
        this.f12266b = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth > 0 && measuredHeight > 0) {
            int measureText = (int) getPaint().measureText("00");
            this.f12267c = measureText;
            if (measuredWidth < measureText) {
                measuredWidth = measureText;
            }
            int i4 = measuredWidth + ((measuredHeight / 2) * 2);
            setMeasuredDimension(i4, measuredHeight);
            this.f12266b.set(0.0f, 0.0f, i4, measuredHeight);
            return;
        }
        this.f12266b.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.f12266b;
        canvas.drawRoundRect(rectF, rectF.bottom / 2.0f, this.f12266b.bottom / 2.0f, this.f12265a);
        canvas.translate((this.f12266b.right / 2.0f) - (getPaint().measureText(getText().toString()) / 2.0f), 0.0f);
        super.onDraw(canvas);
    }
}
