package com.bytedance.sdk.openadsdk.core.widget;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public class TTCountdownView extends View {

    /* renamed from: a */
    public static final String f12273a = C2535s.m13523a(C2985o.m16723a(), "tt_count_down_view");

    /* renamed from: b */
    private float f12274b;

    /* renamed from: c */
    private float f12275c;

    /* renamed from: d */
    private int f12276d;

    /* renamed from: e */
    private float f12277e;

    /* renamed from: f */
    private float f12278f;

    /* renamed from: g */
    private final String f12279g;

    /* renamed from: h */
    private Paint f12280h;

    /* renamed from: i */
    private Paint f12281i;

    /* renamed from: j */
    private Paint f12282j;

    /* renamed from: k */
    private Paint f12283k;

    /* renamed from: l */
    private float f12284l;

    /* renamed from: m */
    private float f12285m;

    /* renamed from: n */
    private RectF f12286n;

    /* renamed from: o */
    private InterfaceC3035a f12287o;

    /* renamed from: p */
    private AnimatorSet f12288p;

    /* renamed from: q */
    private ValueAnimator f12289q;

    /* renamed from: r */
    private ValueAnimator f12290r;

    /* renamed from: s */
    private ValueAnimator f12291s;

    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.TTCountdownView$a */
    public interface InterfaceC3035a {
    }

    /* renamed from: a */
    public float m17429a(float f2, float f3) {
        return f2 * f3;
    }

    /* renamed from: a */
    public float m17430a(float f2, int i2) {
        return i2 * f2;
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i3);
        if (mode != 1073741824) {
            size = m17427b();
        }
        if (mode2 != 1073741824) {
            size2 = m17427b();
        }
        setMeasuredDimension(size, size2);
    }

    /* renamed from: b */
    private int m17427b() {
        return (int) ((((this.f12274b / 2.0f) + this.f12275c) * 2.0f) + C3165ad.m18372b(getContext(), 4.0f));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        m17428b(canvas);
        m17425a(canvas);
    }

    /* renamed from: a */
    private void m17425a(Canvas canvas) {
        canvas.save();
        Paint.FontMetrics fontMetrics = this.f12283k.getFontMetrics();
        String str = f12273a;
        String str2 = this.f12279g;
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        canvas.drawText(str, 0.0f, 0.0f - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), this.f12283k);
        canvas.restore();
    }

    /* renamed from: b */
    private void m17428b(Canvas canvas) {
        canvas.save();
        float m17430a = m17430a(this.f12284l, 360);
        float f2 = this.f12276d;
        canvas.drawCircle(0.0f, 0.0f, this.f12275c, this.f12281i);
        canvas.drawCircle(0.0f, 0.0f, this.f12275c, this.f12282j);
        canvas.drawArc(this.f12286n, f2, m17430a, false, this.f12280h);
        canvas.restore();
    }

    private ValueAnimator getNumAnim() {
        ValueAnimator valueAnimator = this.f12289q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f12289q = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f12285m, 0.0f);
        this.f12289q = ofFloat;
        ofFloat.setInterpolator(new LinearInterpolator());
        this.f12289q.setDuration((long) (m17429a(this.f12285m, this.f12278f) * 1000.0f));
        this.f12289q.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.TTCountdownView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                TTCountdownView.this.f12285m = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                TTCountdownView.this.postInvalidate();
            }
        });
        return this.f12289q;
    }

    private ValueAnimator getArcAnim() {
        ValueAnimator valueAnimator = this.f12290r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f12290r = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f12284l, 0.0f);
        this.f12290r = ofFloat;
        ofFloat.setInterpolator(new LinearInterpolator());
        this.f12290r.setDuration((long) (m17429a(this.f12284l, this.f12277e) * 1000.0f));
        this.f12290r.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.TTCountdownView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                TTCountdownView.this.f12284l = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                TTCountdownView.this.postInvalidate();
            }
        });
        return this.f12290r;
    }

    /* renamed from: a */
    public void m17431a() {
        AnimatorSet animatorSet = this.f12288p;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f12288p = null;
        }
        ValueAnimator valueAnimator = this.f12291s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f12291s = null;
        }
        ValueAnimator valueAnimator2 = this.f12289q;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.f12289q = null;
        }
        ValueAnimator valueAnimator3 = this.f12290r;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
            this.f12290r = null;
        }
        this.f12284l = 1.0f;
        this.f12285m = 1.0f;
        invalidate();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        m17431a();
        super.onDetachedFromWindow();
    }

    public void setCountDownTime(int i2) {
        float f2 = i2;
        this.f12278f = f2;
        this.f12277e = f2;
        m17431a();
    }

    public InterfaceC3035a getCountdownListener() {
        return this.f12287o;
    }

    public void setCountdownListener(InterfaceC3035a interfaceC3035a) {
        this.f12287o = interfaceC3035a;
    }
}
