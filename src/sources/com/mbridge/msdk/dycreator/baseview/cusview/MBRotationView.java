package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public class MBRotationView extends FrameLayout {

    /* renamed from: a */
    Runnable f19536a;

    /* renamed from: b */
    private Camera f19537b;

    /* renamed from: c */
    private Matrix f19538c;

    /* renamed from: d */
    private int f19539d;

    /* renamed from: e */
    private int f19540e;

    /* renamed from: f */
    private int f19541f;

    /* renamed from: g */
    private int f19542g;

    /* renamed from: h */
    private int f19543h;

    /* renamed from: i */
    private int f19544i;

    /* renamed from: j */
    private int f19545j;

    /* renamed from: k */
    private int f19546k;

    /* renamed from: l */
    private float f19547l;

    /* renamed from: m */
    private float f19548m;

    /* renamed from: n */
    private boolean f19549n;

    /* renamed from: o */
    private boolean f19550o;

    /* renamed from: p */
    private boolean f19551p;

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public MBRotationView(Context context) {
        super(context);
        this.f19541f = 40;
        this.f19542g = 20;
        this.f19543h = 0;
        this.f19544i = 0;
        this.f19546k = 0;
        this.f19547l = 0.5f;
        this.f19548m = 0.9f;
        this.f19549n = true;
        this.f19550o = false;
        this.f19551p = false;
        this.f19536a = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView.1
            @Override // java.lang.Runnable
            public void run() {
                MBRotationView.m24678a(MBRotationView.this);
            }
        };
        m24675a();
    }

    public MBRotationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19541f = 40;
        this.f19542g = 20;
        this.f19543h = 0;
        this.f19544i = 0;
        this.f19546k = 0;
        this.f19547l = 0.5f;
        this.f19548m = 0.9f;
        this.f19549n = true;
        this.f19550o = false;
        this.f19551p = false;
        this.f19536a = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView.1
            @Override // java.lang.Runnable
            public void run() {
                MBRotationView.m24678a(MBRotationView.this);
            }
        };
        m24675a();
    }

    public MBRotationView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19541f = 40;
        this.f19542g = 20;
        this.f19543h = 0;
        this.f19544i = 0;
        this.f19546k = 0;
        this.f19547l = 0.5f;
        this.f19548m = 0.9f;
        this.f19549n = true;
        this.f19550o = false;
        this.f19551p = false;
        this.f19536a = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView.1
            @Override // java.lang.Runnable
            public void run() {
                MBRotationView.m24678a(MBRotationView.this);
            }
        };
        m24675a();
    }

    /* renamed from: a */
    private void m24675a() {
        this.f19537b = new Camera();
        this.f19538c = new Matrix();
        setWillNotDraw(false);
    }

    public void setWidthRatio(float f2) {
        this.f19547l = f2;
    }

    public void setHeightRatio(float f2) {
        this.f19548m = f2;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6 = i4 - i2;
        float f2 = i6;
        float f3 = this.f19547l;
        int i7 = (int) (((1.0f - f3) * f2) / 2.0f);
        int i8 = i5 - i3;
        float f4 = i8;
        float f5 = this.f19548m;
        int i9 = (int) (((1.0f - f5) * f4) / 2.0f);
        this.f19539d = (int) (f4 * f5);
        this.f19540e = (int) (f2 * f3);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            childAt.layout(i7, i9, i6 - i7, i8 - i9);
            childAt.setClickable(true);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            int i11 = layoutParams.width;
            int i12 = this.f19540e;
            if (i11 != i12) {
                layoutParams.width = i12;
                layoutParams.height = this.f19539d;
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public void setRotateV(boolean z) {
        this.f19550o = z;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (getChildCount() == 0) {
            return;
        }
        if (this.f19550o) {
            int height = getHeight() / 2;
            int i2 = ((this.f19543h * this.f19539d) / 2) / this.f19541f;
            m24677a(canvas, i2, height, 0);
            m24677a(canvas, i2, height, 1);
            if (Math.abs(this.f19543h) > this.f19541f / 2) {
                m24677a(canvas, i2, height, 3);
                m24677a(canvas, i2, height, 2);
                return;
            } else {
                m24677a(canvas, i2, height, 2);
                m24677a(canvas, i2, height, 3);
                return;
            }
        }
        int width = getWidth() / 2;
        int i3 = ((this.f19543h * this.f19540e) / 2) / this.f19541f;
        m24680b(canvas, i3, width, 0);
        m24680b(canvas, i3, width, 1);
        if (Math.abs(this.f19543h) > this.f19541f / 2) {
            m24680b(canvas, i3, width, 3);
            m24680b(canvas, i3, width, 2);
        } else {
            m24680b(canvas, i3, width, 2);
            m24680b(canvas, i3, width, 3);
        }
    }

    public void setAutoscroll(boolean z) {
        if (z) {
            postDelayed(this.f19536a, 1000 / this.f19542g);
        }
        this.f19549n = z;
    }

    /* renamed from: a */
    private void m24676a(int i2, int i3, int i4) {
        float f2 = (-i2) / 2.0f;
        if (i4 == 0) {
            this.f19537b.translate(0.0f, f2, 0.0f);
            float f3 = -i3;
            this.f19537b.rotateX(f3);
            this.f19537b.translate(0.0f, f2, 0.0f);
            this.f19537b.translate(0.0f, f2, 0.0f);
            this.f19537b.rotateX(f3);
            this.f19537b.translate(0.0f, f2, 0.0f);
            return;
        }
        if (i4 == 1) {
            this.f19537b.translate(0.0f, f2, 0.0f);
            this.f19537b.rotateX(i3);
            this.f19537b.translate(0.0f, f2, 0.0f);
        } else if (i4 != 2) {
            if (i4 != 3) {
                return;
            }
            this.f19537b.rotateX(0.0f);
        } else {
            this.f19537b.translate(0.0f, f2, 0.0f);
            this.f19537b.rotateX(-i3);
            this.f19537b.translate(0.0f, f2, 0.0f);
        }
    }

    /* renamed from: a */
    private void m24677a(Canvas canvas, int i2, int i3, int i4) {
        canvas.save();
        this.f19537b.save();
        this.f19538c.reset();
        float f2 = i2;
        this.f19537b.translate(0.0f, f2, 0.0f);
        this.f19537b.rotateX(this.f19543h);
        this.f19537b.translate(0.0f, f2, 0.0f);
        if (i2 == 0) {
            if (this.f19551p) {
                m24676a(this.f19539d, this.f19541f, i4);
            } else {
                m24676a(-this.f19539d, -this.f19541f, i4);
            }
        } else if (i2 > 0) {
            m24676a(this.f19539d, this.f19541f, i4);
        } else if (i2 < 0) {
            m24676a(-this.f19539d, -this.f19541f, i4);
        }
        this.f19537b.getMatrix(this.f19538c);
        this.f19537b.restore();
        this.f19538c.preTranslate((-getWidth()) / 2, -i3);
        this.f19538c.postTranslate(getWidth() / 2, i3);
        canvas.concat(this.f19538c);
        View childAt = getChildAt(m24674a(i4));
        if (childAt != null) {
            drawChild(canvas, childAt, 0L);
        }
        canvas.restore();
    }

    /* renamed from: a */
    private int m24674a(int i2) {
        int i3;
        int i4;
        int i5;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    if (this.f19551p) {
                        i4 = this.f19544i;
                        i3 = i4 - 1;
                    } else {
                        i5 = this.f19544i;
                        i3 = i5 + 1;
                    }
                } else {
                    i3 = i2 != 3 ? 0 : this.f19544i;
                }
            } else if (this.f19551p) {
                i5 = this.f19544i;
                i3 = i5 + 1;
            } else {
                i4 = this.f19544i;
                i3 = i4 - 1;
            }
        } else if (this.f19551p) {
            i3 = this.f19544i - 2;
        } else {
            i3 = this.f19544i + 2;
        }
        int childCount = i3 % getChildCount();
        return childCount >= 0 ? childCount : childCount + getChildCount();
    }

    /* renamed from: b */
    private void m24679b(int i2, int i3, int i4) {
        if (i4 == 0) {
            float f2 = (-i2) / 2;
            this.f19537b.translate(f2, 0.0f, 0.0f);
            float f3 = -i3;
            this.f19537b.rotateY(f3);
            this.f19537b.translate(f2, 0.0f, 0.0f);
            this.f19537b.translate(f2, 0.0f, 0.0f);
            this.f19537b.rotateY(f3);
            this.f19537b.translate(f2, 0.0f, 0.0f);
            return;
        }
        if (i4 == 1) {
            float f4 = i2 / 2;
            this.f19537b.translate(f4, 0.0f, 0.0f);
            this.f19537b.rotateY(i3);
            this.f19537b.translate(f4, 0.0f, 0.0f);
            return;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                return;
            }
            this.f19537b.rotateY(0.0f);
        } else {
            float f5 = (-i2) / 2;
            this.f19537b.translate(f5, 0.0f, 0.0f);
            this.f19537b.rotateY(-i3);
            this.f19537b.translate(f5, 0.0f, 0.0f);
        }
    }

    /* renamed from: b */
    private void m24680b(Canvas canvas, int i2, int i3, int i4) {
        canvas.save();
        this.f19537b.save();
        this.f19538c.reset();
        float f2 = i2;
        this.f19537b.translate(f2, 0.0f, 0.0f);
        this.f19537b.rotateY(this.f19543h);
        this.f19537b.translate(f2, 0.0f, 0.0f);
        if (i2 == 0) {
            if (this.f19551p) {
                m24679b(this.f19540e, this.f19541f, i4);
            } else {
                m24679b(-this.f19540e, -this.f19541f, i4);
            }
        } else if (i2 > 0) {
            m24679b(this.f19540e, this.f19541f, i4);
        } else if (i2 < 0) {
            m24679b(-this.f19540e, -this.f19541f, i4);
        }
        this.f19537b.getMatrix(this.f19538c);
        this.f19537b.restore();
        this.f19538c.preTranslate(-i3, (-getHeight()) / 2);
        this.f19538c.postTranslate(i3, getHeight() / 2);
        canvas.concat(this.f19538c);
        View childAt = getChildAt(m24674a(i4));
        if (childAt != null) {
            drawChild(canvas, childAt, 0L);
        }
        canvas.restore();
    }

    /* renamed from: a */
    static /* synthetic */ void m24678a(MBRotationView mBRotationView) {
        int m24674a;
        if (mBRotationView.getChildCount() == 0) {
            return;
        }
        int i2 = mBRotationView.f19543h - 1;
        mBRotationView.f19543h = i2;
        int i3 = mBRotationView.f19544i;
        mBRotationView.f19545j = i3;
        int i4 = mBRotationView.f19541f;
        int i5 = i3 - (i2 / i4);
        int i6 = i2 % i4;
        mBRotationView.f19543h = i6;
        mBRotationView.f19544i = i5;
        if (Math.abs(i6) > mBRotationView.f19541f / 2) {
            m24674a = mBRotationView.m24674a(2);
        } else {
            m24674a = mBRotationView.m24674a(3);
        }
        if (mBRotationView.f19546k != m24674a) {
            mBRotationView.f19546k = m24674a;
        }
        mBRotationView.invalidate();
        if (mBRotationView.f19549n) {
            mBRotationView.postDelayed(mBRotationView.f19536a, 1000 / mBRotationView.f19542g);
        }
    }
}
