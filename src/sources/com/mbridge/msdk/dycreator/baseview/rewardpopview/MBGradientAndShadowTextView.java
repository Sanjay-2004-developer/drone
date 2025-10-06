package com.mbridge.msdk.dycreator.baseview.rewardpopview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class MBGradientAndShadowTextView extends TextView {

    /* renamed from: a */
    private int f19679a;

    /* renamed from: b */
    private int f19680b;

    /* renamed from: c */
    private int f19681c;

    /* renamed from: d */
    private int f19682d;

    /* renamed from: e */
    private LinearGradient f19683e;
    public float mShadowDx;
    public float mShadowDy;
    public float mShadowRadius;

    public static class GradientAndShadowParameters {
        public int gradientEndColor;
        public int gradientStartColor;
        public int shadowColor;
        public int textSize = 40;
        public float shadowRadius = 3.0f;
        public float shadowDx = 1.5f;
        public float shadowDy = 1.8f;
    }

    public MBGradientAndShadowTextView(Context context) {
        super(context);
        this.f19679a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f19680b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f19681c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f19682d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        m24712a();
    }

    public MBGradientAndShadowTextView(Context context, GradientAndShadowParameters gradientAndShadowParameters) {
        super(context);
        this.f19679a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f19680b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f19681c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f19682d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        if (gradientAndShadowParameters != null) {
            this.f19679a = gradientAndShadowParameters.gradientStartColor;
            this.f19680b = gradientAndShadowParameters.gradientEndColor;
            this.f19681c = gradientAndShadowParameters.shadowColor;
            this.f19682d = gradientAndShadowParameters.textSize;
            this.mShadowRadius = gradientAndShadowParameters.shadowRadius;
            this.mShadowDx = gradientAndShadowParameters.shadowDx;
            this.mShadowDy = gradientAndShadowParameters.shadowDy;
        }
        m24712a();
    }

    public MBGradientAndShadowTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19679a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f19680b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f19681c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f19682d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    public MBGradientAndShadowTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19679a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f19680b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f19681c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f19682d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    public MBGradientAndShadowTextView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f19679a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f19680b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f19681c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f19682d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    /* renamed from: a */
    private void m24712a() {
        setTextSize(this.f19682d);
        setTypeface(Typeface.defaultFromStyle(3));
        this.f19683e = new LinearGradient(0.0f, 0.0f, 0.0f, getTextSize(), this.f19679a, this.f19680b, Shader.TileMode.CLAMP);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        getPaint().setShader(null);
        getPaint().setShadowLayer(3.0f, 1.5f, 1.8f, this.f19681c);
        super.onDraw(canvas);
        getPaint().clearShadowLayer();
        getPaint().setShader(this.f19683e);
        super.onDraw(canvas);
    }
}
