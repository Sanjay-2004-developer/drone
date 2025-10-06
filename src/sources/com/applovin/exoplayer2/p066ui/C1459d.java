package com.applovin.exoplayer2.p066ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p066ui.InterfaceC1466k;
import com.applovin.sdk.C1872R;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.applovin.exoplayer2.ui.d */
/* loaded from: classes.dex */
public class C1459d extends View implements InterfaceC1466k {

    /* renamed from: NK */
    private int f5327NK;

    /* renamed from: WA */
    private long f5328WA;

    /* renamed from: WB */
    private int f5329WB;

    /* renamed from: WC */
    private Rect f5330WC;

    /* renamed from: WD */
    private ValueAnimator f5331WD;

    /* renamed from: WE */
    private float f5332WE;

    /* renamed from: WF */
    private boolean f5333WF;

    /* renamed from: WG */
    private boolean f5334WG;

    /* renamed from: WH */
    private long f5335WH;

    /* renamed from: WI */
    private long f5336WI;

    /* renamed from: WJ */
    private long[] f5337WJ;

    /* renamed from: WK */
    private boolean[] f5338WK;

    /* renamed from: Wa */
    private final Rect f5339Wa;

    /* renamed from: Wb */
    private final Rect f5340Wb;

    /* renamed from: Wc */
    private final Rect f5341Wc;

    /* renamed from: Wd */
    private final Rect f5342Wd;

    /* renamed from: We */
    private final Paint f5343We;

    /* renamed from: Wf */
    private final Paint f5344Wf;

    /* renamed from: Wg */
    private final Paint f5345Wg;

    /* renamed from: Wh */
    private final Paint f5346Wh;

    /* renamed from: Wi */
    private final Paint f5347Wi;

    /* renamed from: Wj */
    private final Paint f5348Wj;

    /* renamed from: Wk */
    private final Drawable f5349Wk;

    /* renamed from: Wl */
    private final int f5350Wl;

    /* renamed from: Wm */
    private final int f5351Wm;

    /* renamed from: Wn */
    private final int f5352Wn;

    /* renamed from: Wo */
    private final int f5353Wo;

    /* renamed from: Wp */
    private final int f5354Wp;

    /* renamed from: Wq */
    private final int f5355Wq;

    /* renamed from: Wr */
    private final int f5356Wr;

    /* renamed from: Ws */
    private final int f5357Ws;

    /* renamed from: Wt */
    private final int f5358Wt;

    /* renamed from: Wu */
    private final StringBuilder f5359Wu;

    /* renamed from: Wv */
    private final Formatter f5360Wv;

    /* renamed from: Ww */
    private final Runnable f5361Ww;

    /* renamed from: Wx */
    private final Point f5362Wx;

    /* renamed from: Wy */
    private final float f5363Wy;

    /* renamed from: Wz */
    private int f5364Wz;

    /* renamed from: hv */
    private final CopyOnWriteArraySet<InterfaceC1466k.a> f5365hv;

    /* renamed from: uc */
    private long f5366uc;

    /* renamed from: zE */
    private long f5367zE;

    /* renamed from: e */
    private static int m6504e(float f2, int i2) {
        return (int) ((i2 * f2) + 0.5f);
    }

    /* renamed from: f */
    private static int m6505f(float f2, int i2) {
        return (int) (i2 / f2);
    }

    public C1459d(Context context, AttributeSet attributeSet, int i2, AttributeSet attributeSet2) {
        this(context, attributeSet, i2, attributeSet2, 0);
    }

    public C1459d(Context context, AttributeSet attributeSet, int i2, AttributeSet attributeSet2, int i3) {
        super(context, attributeSet, i2);
        this.f5339Wa = new Rect();
        this.f5340Wb = new Rect();
        this.f5341Wc = new Rect();
        this.f5342Wd = new Rect();
        Paint paint = new Paint();
        this.f5343We = paint;
        Paint paint2 = new Paint();
        this.f5344Wf = paint2;
        Paint paint3 = new Paint();
        this.f5345Wg = paint3;
        Paint paint4 = new Paint();
        this.f5346Wh = paint4;
        Paint paint5 = new Paint();
        this.f5347Wi = paint5;
        Paint paint6 = new Paint();
        this.f5348Wj = paint6;
        paint6.setAntiAlias(true);
        this.f5365hv = new CopyOnWriteArraySet<>();
        this.f5362Wx = new Point();
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f5363Wy = f2;
        this.f5358Wt = m6504e(f2, -50);
        int m6504e = m6504e(f2, 4);
        int m6504e2 = m6504e(f2, 26);
        int m6504e3 = m6504e(f2, 4);
        int m6504e4 = m6504e(f2, 12);
        int m6504e5 = m6504e(f2, 0);
        int m6504e6 = m6504e(f2, 16);
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C1872R.styleable.AppLovinDefaultTimeBar, i2, i3);
            try {
                Drawable drawable = obtainStyledAttributes.getDrawable(C1872R.styleable.AppLovinDefaultTimeBar_al_scrubber_drawable);
                this.f5349Wk = drawable;
                if (drawable != null) {
                    m6496a(drawable);
                    m6504e2 = Math.max(drawable.getMinimumHeight(), m6504e2);
                }
                this.f5350Wl = obtainStyledAttributes.getDimensionPixelSize(C1872R.styleable.AppLovinDefaultTimeBar_al_bar_height, m6504e);
                this.f5351Wm = obtainStyledAttributes.getDimensionPixelSize(C1872R.styleable.AppLovinDefaultTimeBar_al_touch_target_height, m6504e2);
                this.f5352Wn = obtainStyledAttributes.getInt(C1872R.styleable.AppLovinDefaultTimeBar_al_bar_gravity, 0);
                this.f5353Wo = obtainStyledAttributes.getDimensionPixelSize(C1872R.styleable.AppLovinDefaultTimeBar_al_ad_marker_width, m6504e3);
                this.f5354Wp = obtainStyledAttributes.getDimensionPixelSize(C1872R.styleable.AppLovinDefaultTimeBar_al_scrubber_enabled_size, m6504e4);
                this.f5355Wq = obtainStyledAttributes.getDimensionPixelSize(C1872R.styleable.AppLovinDefaultTimeBar_al_scrubber_disabled_size, m6504e5);
                this.f5356Wr = obtainStyledAttributes.getDimensionPixelSize(C1872R.styleable.AppLovinDefaultTimeBar_al_scrubber_dragged_size, m6504e6);
                int i4 = obtainStyledAttributes.getInt(C1872R.styleable.AppLovinDefaultTimeBar_al_played_color, -1);
                int i5 = obtainStyledAttributes.getInt(C1872R.styleable.AppLovinDefaultTimeBar_al_scrubber_color, -1);
                int i6 = obtainStyledAttributes.getInt(C1872R.styleable.AppLovinDefaultTimeBar_al_buffered_color, -855638017);
                int i7 = obtainStyledAttributes.getInt(C1872R.styleable.AppLovinDefaultTimeBar_al_unplayed_color, 872415231);
                int i8 = obtainStyledAttributes.getInt(C1872R.styleable.AppLovinDefaultTimeBar_al_ad_marker_color, -1291845888);
                int i9 = obtainStyledAttributes.getInt(C1872R.styleable.AppLovinDefaultTimeBar_al_played_ad_marker_color, 872414976);
                paint.setColor(i4);
                paint6.setColor(i5);
                paint2.setColor(i6);
                paint3.setColor(i7);
                paint4.setColor(i8);
                paint5.setColor(i9);
            } finally {
                obtainStyledAttributes.recycle();
            }
        } else {
            this.f5350Wl = m6504e;
            this.f5351Wm = m6504e2;
            this.f5352Wn = 0;
            this.f5353Wo = m6504e3;
            this.f5354Wp = m6504e4;
            this.f5355Wq = m6504e5;
            this.f5356Wr = m6504e6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f5349Wk = null;
        }
        StringBuilder sb = new StringBuilder();
        this.f5359Wu = sb;
        this.f5360Wv = new Formatter(sb, Locale.getDefault());
        this.f5361Ww = new Runnable() { // from class: com.applovin.exoplayer2.ui.d$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1459d.this.m6506ln();
            }
        };
        Drawable drawable2 = this.f5349Wk;
        if (drawable2 != null) {
            this.f5357Ws = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f5357Ws = (Math.max(this.f5355Wq, Math.max(this.f5354Wp, this.f5356Wr)) + 1) / 2;
        }
        this.f5332WE = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f5331WD = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.applovin.exoplayer2.ui.d$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                C1459d.this.m6494a(valueAnimator2);
            }
        });
        this.f5367zE = C7963C.TIME_UNSET;
        this.f5328WA = C7963C.TIME_UNSET;
        this.f5364Wz = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ln */
    public /* synthetic */ void m6506ln() {
        m6498an(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m6494a(ValueAnimator valueAnimator) {
        this.f5332WE = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate(this.f5339Wa);
    }

    public void setPlayedColor(int i2) {
        this.f5343We.setColor(i2);
        invalidate(this.f5339Wa);
    }

    public void setScrubberColor(int i2) {
        this.f5348Wj.setColor(i2);
        invalidate(this.f5339Wa);
    }

    public void setBufferedColor(int i2) {
        this.f5344Wf.setColor(i2);
        invalidate(this.f5339Wa);
    }

    public void setUnplayedColor(int i2) {
        this.f5345Wg.setColor(i2);
        invalidate(this.f5339Wa);
    }

    public void setAdMarkerColor(int i2) {
        this.f5346Wh.setColor(i2);
        invalidate(this.f5339Wa);
    }

    public void setPlayedAdMarkerColor(int i2) {
        this.f5347Wi.setColor(i2);
        invalidate(this.f5339Wa);
    }

    @Override // com.applovin.exoplayer2.p066ui.InterfaceC1466k
    /* renamed from: a */
    public void mo6510a(InterfaceC1466k.a aVar) {
        C1383a.checkNotNull(aVar);
        this.f5365hv.add(aVar);
    }

    public void setKeyTimeIncrement(long j2) {
        C1383a.checkArgument(j2 > 0);
        this.f5364Wz = -1;
        this.f5328WA = j2;
    }

    public void setKeyCountIncrement(int i2) {
        C1383a.checkArgument(i2 > 0);
        this.f5364Wz = i2;
        this.f5328WA = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.p066ui.InterfaceC1466k
    public void setPosition(long j2) {
        if (this.f5366uc == j2) {
            return;
        }
        this.f5366uc = j2;
        setContentDescription(getProgressText());
        m6507nr();
    }

    @Override // com.applovin.exoplayer2.p066ui.InterfaceC1466k
    public void setBufferedPosition(long j2) {
        if (this.f5336WI == j2) {
            return;
        }
        this.f5336WI = j2;
        m6507nr();
    }

    @Override // com.applovin.exoplayer2.p066ui.InterfaceC1466k
    public void setDuration(long j2) {
        if (this.f5367zE == j2) {
            return;
        }
        this.f5367zE = j2;
        if (this.f5334WG && j2 == C7963C.TIME_UNSET) {
            m6498an(true);
        }
        m6507nr();
    }

    @Override // com.applovin.exoplayer2.p066ui.InterfaceC1466k
    public long getPreferredUpdateDelay() {
        int m6505f = m6505f(this.f5363Wy, this.f5340Wb.width());
        if (m6505f != 0) {
            long j2 = this.f5367zE;
            if (j2 != 0 && j2 != C7963C.TIME_UNSET) {
                return j2 / m6505f;
            }
        }
        return Long.MAX_VALUE;
    }

    @Override // com.applovin.exoplayer2.p066ui.InterfaceC1466k
    /* renamed from: a */
    public void mo6511a(long[] jArr, boolean[] zArr, int i2) {
        C1383a.checkArgument(i2 == 0 || !(jArr == null || zArr == null));
        this.f5327NK = i2;
        this.f5337WJ = jArr;
        this.f5338WK = zArr;
        m6507nr();
    }

    @Override // android.view.View, com.applovin.exoplayer2.p066ui.InterfaceC1466k
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!this.f5334WG || z) {
            return;
        }
        m6498an(true);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        m6495a(canvas);
        m6499b(canvas);
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r3 != 3) goto L34;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.isEnabled()
            r1 = 0
            if (r0 == 0) goto L76
            long r2 = r7.f5367zE
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L10
            goto L76
        L10:
            android.graphics.Point r0 = r7.m6493a(r8)
            int r2 = r0.x
            int r0 = r0.y
            int r3 = r8.getAction()
            r4 = 1
            if (r3 == 0) goto L5d
            r5 = 3
            if (r3 == r4) goto L4e
            r6 = 2
            if (r3 == r6) goto L28
            if (r3 == r5) goto L4e
            goto L76
        L28:
            boolean r8 = r7.f5334WG
            if (r8 == 0) goto L76
            int r8 = r7.f5358Wt
            if (r0 >= r8) goto L3a
            int r8 = r7.f5329WB
            int r2 = r2 - r8
            int r2 = r2 / r5
            int r8 = r8 + r2
            float r8 = (float) r8
            r7.m6509w(r8)
            goto L40
        L3a:
            r7.f5329WB = r2
            float r8 = (float) r2
            r7.m6509w(r8)
        L40:
            long r0 = r7.getScrubberPosition()
            r7.m6502bj(r0)
            r7.m6507nr()
            r7.invalidate()
            return r4
        L4e:
            boolean r0 = r7.f5334WG
            if (r0 == 0) goto L76
            int r8 = r8.getAction()
            if (r8 != r5) goto L59
            r1 = 1
        L59:
            r7.m6498an(r1)
            return r4
        L5d:
            float r8 = (float) r2
            float r0 = (float) r0
            boolean r0 = r7.m6500b(r8, r0)
            if (r0 == 0) goto L76
            r7.m6509w(r8)
            long r0 = r7.getScrubberPosition()
            r7.m6501bi(r0)
            r7.m6507nr()
            r7.invalidate()
            return r4
        L76:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p066ui.C1459d.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onKeyDown(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            boolean r0 = r4.isEnabled()
            if (r0 == 0) goto L30
            long r0 = r4.getPositionIncrement()
            r2 = 66
            r3 = 1
            if (r5 == r2) goto L27
            switch(r5) {
                case 21: goto L13;
                case 22: goto L14;
                case 23: goto L27;
                default: goto L12;
            }
        L12:
            goto L30
        L13:
            long r0 = -r0
        L14:
            boolean r0 = r4.m6503bk(r0)
            if (r0 == 0) goto L30
            java.lang.Runnable r5 = r4.f5361Ww
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.f5361Ww
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L27:
            boolean r0 = r4.f5334WG
            if (r0 == 0) goto L30
            r5 = 0
            r4.m6498an(r5)
            return r3
        L30:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p066ui.C1459d.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i2, Rect rect) {
        super.onFocusChanged(z, i2, rect);
        if (!this.f5334WG || z) {
            return;
        }
        m6498an(false);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        m6508ns();
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5349Wk;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode == 0) {
            size = this.f5351Wm;
        } else if (mode != 1073741824) {
            size = Math.min(this.f5351Wm, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i2), size);
        m6508ns();
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8 = i4 - i2;
        int i9 = i5 - i3;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i8 - getPaddingRight();
        int i10 = this.f5333WF ? 0 : this.f5357Ws;
        if (this.f5352Wn == 1) {
            i6 = (i9 - getPaddingBottom()) - this.f5351Wm;
            int paddingBottom = i9 - getPaddingBottom();
            int i11 = this.f5350Wl;
            i7 = (paddingBottom - i11) - Math.max(i10 - (i11 / 2), 0);
        } else {
            i6 = (i9 - this.f5351Wm) / 2;
            i7 = (i9 - this.f5350Wl) / 2;
        }
        this.f5339Wa.set(paddingLeft, i6, paddingRight, this.f5351Wm + i6);
        this.f5340Wb.set(this.f5339Wa.left + i10, i7, this.f5339Wa.right - i10, this.f5350Wl + i7);
        if (C1392ai.acV >= 29) {
            m6492H(i8, i9);
        }
        m6507nr();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i2) {
        Drawable drawable = this.f5349Wk;
        if (drawable == null || !m6497a(drawable, i2)) {
            return;
        }
        invalidate();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f5367zE <= 0) {
            return;
        }
        if (C1392ai.acV >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        } else {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(8192);
        }
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i2, Bundle bundle) {
        if (super.performAccessibilityAction(i2, bundle)) {
            return true;
        }
        if (this.f5367zE <= 0) {
            return false;
        }
        if (i2 == 8192) {
            if (m6503bk(-getPositionIncrement())) {
                m6498an(false);
            }
        } else {
            if (i2 != 4096) {
                return false;
            }
            if (m6503bk(getPositionIncrement())) {
                m6498an(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    /* renamed from: bi */
    private void m6501bi(long j2) {
        this.f5335WH = j2;
        this.f5334WG = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<InterfaceC1466k.a> it = this.f5365hv.iterator();
        while (it.hasNext()) {
            it.next().mo6564a(this, j2);
        }
    }

    /* renamed from: bj */
    private void m6502bj(long j2) {
        if (this.f5335WH == j2) {
            return;
        }
        this.f5335WH = j2;
        Iterator<InterfaceC1466k.a> it = this.f5365hv.iterator();
        while (it.hasNext()) {
            it.next().mo6566b(this, j2);
        }
    }

    /* renamed from: an */
    private void m6498an(boolean z) {
        removeCallbacks(this.f5361Ww);
        this.f5334WG = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<InterfaceC1466k.a> it = this.f5365hv.iterator();
        while (it.hasNext()) {
            it.next().mo6565a(this, this.f5335WH, z);
        }
    }

    /* renamed from: bk */
    private boolean m6503bk(long j2) {
        long j3 = this.f5367zE;
        if (j3 <= 0) {
            return false;
        }
        long j4 = this.f5334WG ? this.f5335WH : this.f5366uc;
        long m5879b = C1392ai.m5879b(j4 + j2, 0L, j3);
        if (m5879b == j4) {
            return false;
        }
        if (!this.f5334WG) {
            m6501bi(m5879b);
        } else {
            m6502bj(m5879b);
        }
        m6507nr();
        return true;
    }

    /* renamed from: nr */
    private void m6507nr() {
        this.f5341Wc.set(this.f5340Wb);
        this.f5342Wd.set(this.f5340Wb);
        long j2 = this.f5334WG ? this.f5335WH : this.f5366uc;
        if (this.f5367zE > 0) {
            this.f5341Wc.right = Math.min(this.f5340Wb.left + ((int) ((this.f5340Wb.width() * this.f5336WI) / this.f5367zE)), this.f5340Wb.right);
            this.f5342Wd.right = Math.min(this.f5340Wb.left + ((int) ((this.f5340Wb.width() * j2) / this.f5367zE)), this.f5340Wb.right);
        } else {
            this.f5341Wc.right = this.f5340Wb.left;
            this.f5342Wd.right = this.f5340Wb.left;
        }
        invalidate(this.f5339Wa);
    }

    /* renamed from: w */
    private void m6509w(float f2) {
        this.f5342Wd.right = C1392ai.m5912k((int) f2, this.f5340Wb.left, this.f5340Wb.right);
    }

    /* renamed from: a */
    private Point m6493a(MotionEvent motionEvent) {
        this.f5362Wx.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f5362Wx;
    }

    private long getScrubberPosition() {
        if (this.f5340Wb.width() <= 0 || this.f5367zE == C7963C.TIME_UNSET) {
            return 0L;
        }
        return (this.f5342Wd.width() * this.f5367zE) / this.f5340Wb.width();
    }

    /* renamed from: b */
    private boolean m6500b(float f2, float f3) {
        return this.f5339Wa.contains((int) f2, (int) f3);
    }

    /* renamed from: a */
    private void m6495a(Canvas canvas) {
        int height = this.f5340Wb.height();
        int centerY = this.f5340Wb.centerY() - (height / 2);
        int i2 = height + centerY;
        if (this.f5367zE <= 0) {
            canvas.drawRect(this.f5340Wb.left, centerY, this.f5340Wb.right, i2, this.f5345Wg);
            return;
        }
        int i3 = this.f5341Wc.left;
        int i4 = this.f5341Wc.right;
        int max = Math.max(Math.max(this.f5340Wb.left, i4), this.f5342Wd.right);
        if (max < this.f5340Wb.right) {
            canvas.drawRect(max, centerY, this.f5340Wb.right, i2, this.f5345Wg);
        }
        int max2 = Math.max(i3, this.f5342Wd.right);
        if (i4 > max2) {
            canvas.drawRect(max2, centerY, i4, i2, this.f5344Wf);
        }
        if (this.f5342Wd.width() > 0) {
            canvas.drawRect(this.f5342Wd.left, centerY, this.f5342Wd.right, i2, this.f5343We);
        }
        if (this.f5327NK == 0) {
            return;
        }
        long[] jArr = (long[]) C1383a.checkNotNull(this.f5337WJ);
        boolean[] zArr = (boolean[]) C1383a.checkNotNull(this.f5338WK);
        int i5 = this.f5353Wo / 2;
        for (int i6 = 0; i6 < this.f5327NK; i6++) {
            canvas.drawRect(this.f5340Wb.left + Math.min(this.f5340Wb.width() - this.f5353Wo, Math.max(0, ((int) ((this.f5340Wb.width() * C1392ai.m5879b(jArr[i6], 0L, this.f5367zE)) / this.f5367zE)) - i5)), centerY, r9 + this.f5353Wo, i2, zArr[i6] ? this.f5347Wi : this.f5346Wh);
        }
    }

    /* renamed from: b */
    private void m6499b(Canvas canvas) {
        int i2;
        if (this.f5367zE <= 0) {
            return;
        }
        int m5912k = C1392ai.m5912k(this.f5342Wd.right, this.f5342Wd.left, this.f5340Wb.right);
        int centerY = this.f5342Wd.centerY();
        if (this.f5349Wk == null) {
            if (this.f5334WG || isFocused()) {
                i2 = this.f5356Wr;
            } else {
                i2 = isEnabled() ? this.f5354Wp : this.f5355Wq;
            }
            canvas.drawCircle(m5912k, centerY, (int) ((i2 * this.f5332WE) / 2.0f), this.f5348Wj);
            return;
        }
        int intrinsicWidth = ((int) (r2.getIntrinsicWidth() * this.f5332WE)) / 2;
        int intrinsicHeight = ((int) (this.f5349Wk.getIntrinsicHeight() * this.f5332WE)) / 2;
        this.f5349Wk.setBounds(m5912k - intrinsicWidth, centerY - intrinsicHeight, m5912k + intrinsicWidth, centerY + intrinsicHeight);
        this.f5349Wk.draw(canvas);
    }

    /* renamed from: ns */
    private void m6508ns() {
        Drawable drawable = this.f5349Wk;
        if (drawable != null && drawable.isStateful() && this.f5349Wk.setState(getDrawableState())) {
            invalidate();
        }
    }

    /* renamed from: H */
    private void m6492H(int i2, int i3) {
        Rect rect = this.f5330WC;
        if (rect != null && rect.width() == i2 && this.f5330WC.height() == i3) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i2, i3);
        this.f5330WC = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    private String getProgressText() {
        return C1392ai.m5860a(this.f5359Wu, this.f5360Wv, this.f5366uc);
    }

    private long getPositionIncrement() {
        long j2 = this.f5328WA;
        if (j2 != C7963C.TIME_UNSET) {
            return j2;
        }
        long j3 = this.f5367zE;
        if (j3 == C7963C.TIME_UNSET) {
            return 0L;
        }
        return j3 / this.f5364Wz;
    }

    /* renamed from: a */
    private boolean m6496a(Drawable drawable) {
        return C1392ai.acV >= 23 && m6497a(drawable, getLayoutDirection());
    }

    /* renamed from: a */
    private static boolean m6497a(Drawable drawable, int i2) {
        return C1392ai.acV >= 23 && drawable.setLayoutDirection(i2);
    }
}
