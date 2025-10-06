package com.applovin.exoplayer2.p066ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.applovin.sdk.C1872R;

/* loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: VJ */
    private final RunnableC1454b f5292VJ;

    /* renamed from: VK */
    private InterfaceC1453a f5293VK;

    /* renamed from: VL */
    private float f5294VL;

    /* renamed from: VM */
    private int f5295VM;

    /* renamed from: com.applovin.exoplayer2.ui.AspectRatioFrameLayout$a */
    public interface InterfaceC1453a {
        /* renamed from: a */
        void m6479a(float f2, float f3, boolean z);
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5295VM = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C1872R.styleable.AppLovinAspectRatioFrameLayout, 0, 0);
            try {
                this.f5295VM = obtainStyledAttributes.getInt(C1872R.styleable.AppLovinAspectRatioFrameLayout_al_resize_mode, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f5292VJ = new RunnableC1454b();
    }

    public void setAspectRatio(float f2) {
        if (this.f5294VL != f2) {
            this.f5294VL = f2;
            requestLayout();
        }
    }

    public void setAspectRatioListener(InterfaceC1453a interfaceC1453a) {
        this.f5293VK = interfaceC1453a;
    }

    public int getResizeMode() {
        return this.f5295VM;
    }

    public void setResizeMode(int i2) {
        if (this.f5295VM != i2) {
            this.f5295VM = i2;
            requestLayout();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        float f2;
        float f3;
        super.onMeasure(i2, i3);
        if (this.f5294VL <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f4 = measuredWidth;
        float f5 = measuredHeight;
        float f6 = f4 / f5;
        float f7 = (this.f5294VL / f6) - 1.0f;
        if (Math.abs(f7) <= 0.01f) {
            this.f5292VJ.m6480b(this.f5294VL, f6, false);
            return;
        }
        int i4 = this.f5295VM;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 == 2) {
                    f2 = this.f5294VL;
                } else if (i4 == 4) {
                    if (f7 > 0.0f) {
                        f2 = this.f5294VL;
                    } else {
                        f3 = this.f5294VL;
                    }
                }
                measuredWidth = (int) (f5 * f2);
            } else {
                f3 = this.f5294VL;
            }
            measuredHeight = (int) (f4 / f3);
        } else if (f7 > 0.0f) {
            f3 = this.f5294VL;
            measuredHeight = (int) (f4 / f3);
        } else {
            f2 = this.f5294VL;
            measuredWidth = (int) (f5 * f2);
        }
        this.f5292VJ.m6480b(this.f5294VL, f6, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    /* renamed from: com.applovin.exoplayer2.ui.AspectRatioFrameLayout$b */
    private final class RunnableC1454b implements Runnable {

        /* renamed from: VN */
        private float f5296VN;

        /* renamed from: VO */
        private float f5297VO;

        /* renamed from: VP */
        private boolean f5298VP;

        /* renamed from: VQ */
        private boolean f5299VQ;

        private RunnableC1454b() {
        }

        /* renamed from: b */
        public void m6480b(float f2, float f3, boolean z) {
            this.f5296VN = f2;
            this.f5297VO = f3;
            this.f5298VP = z;
            if (this.f5299VQ) {
                return;
            }
            this.f5299VQ = true;
            AspectRatioFrameLayout.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5299VQ = false;
            if (AspectRatioFrameLayout.this.f5293VK == null) {
                return;
            }
            AspectRatioFrameLayout.this.f5293VK.m6479a(this.f5296VN, this.f5297VO, this.f5298VP);
        }
    }
}
