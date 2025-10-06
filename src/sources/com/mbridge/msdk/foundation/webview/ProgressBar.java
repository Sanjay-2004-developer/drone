package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.webview.InterfaceC7761c;

/* loaded from: classes3.dex */
public class ProgressBar extends View implements InterfaceC7761c {

    /* renamed from: a */
    Runnable f21267a;

    /* renamed from: b */
    private Rect f21268b;

    /* renamed from: c */
    private float f21269c;

    /* renamed from: d */
    private float f21270d;

    /* renamed from: e */
    private long f21271e;

    /* renamed from: f */
    private float f21272f;

    /* renamed from: g */
    private boolean f21273g;

    /* renamed from: h */
    private float f21274h;

    /* renamed from: i */
    private float f21275i;

    /* renamed from: j */
    private float f21276j;

    /* renamed from: k */
    private long f21277k;

    /* renamed from: l */
    private int f21278l;

    /* renamed from: m */
    private int f21279m;

    /* renamed from: n */
    private int f21280n;

    /* renamed from: o */
    private int f21281o;

    /* renamed from: p */
    private long f21282p;

    /* renamed from: q */
    private Drawable f21283q;

    /* renamed from: r */
    private Drawable f21284r;

    /* renamed from: s */
    private Drawable f21285s;

    /* renamed from: t */
    private Drawable f21286t;

    /* renamed from: u */
    private boolean f21287u;

    /* renamed from: v */
    private InterfaceC7761c.a f21288v;

    /* renamed from: w */
    private Handler f21289w;

    /* renamed from: x */
    private boolean f21290x;

    /* renamed from: y */
    private boolean f21291y;

    @Override // android.view.View
    public Bitmap getDrawingCache(boolean z) {
        return null;
    }

    public ProgressBar(Context context) {
        super(context);
        this.f21268b = new Rect();
        this.f21270d = 0.95f;
        this.f21282p = 25L;
        this.f21287u = false;
        this.f21289w = new Handler(Looper.getMainLooper());
        this.f21267a = new Runnable() { // from class: com.mbridge.msdk.foundation.webview.ProgressBar.1
            @Override // java.lang.Runnable
            public final void run() {
                ProgressBar.this.invalidate();
            }
        };
        this.f21291y = false;
        setWillNotDraw(false);
    }

    public ProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21268b = new Rect();
        this.f21270d = 0.95f;
        this.f21282p = 25L;
        this.f21287u = false;
        this.f21289w = new Handler(Looper.getMainLooper());
        this.f21267a = new Runnable() { // from class: com.mbridge.msdk.foundation.webview.ProgressBar.1
            @Override // java.lang.Runnable
            public final void run() {
                ProgressBar.this.invalidate();
            }
        };
        this.f21291y = false;
        setWillNotDraw(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        if (r12.f21290x != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x005f, code lost:
    
        r8 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x004b, code lost:
    
        if (r12.f21290x != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0054, code lost:
    
        if (r12.f21290x != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x005d, code lost:
    
        if (r12.f21290x != false) goto L30;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(android.graphics.Canvas r13) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.webview.ProgressBar.draw(android.graphics.Canvas):void");
    }

    public void onThemeChange() {
        if (this.f21287u) {
            initResource(true);
        }
    }

    public void initResource(boolean z) {
        if (z || (this.f21286t == null && this.f21283q == null && this.f21284r == null && this.f21285s == null)) {
            Drawable drawable = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_highlight", "drawable", C7535b.m25216d().m25227b()));
            this.f21286t = drawable;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.f21286t.getIntrinsicHeight());
            }
            Drawable drawable2 = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_head", "drawable", C7535b.m25216d().m25227b()));
            this.f21283q = drawable2;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.f21283q.getIntrinsicHeight());
            }
            this.f21284r = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_tail", "drawable", C7535b.m25216d().m25227b()));
            this.f21285s = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_end_animation", "drawable", C7535b.m25216d().m25227b()));
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        Drawable drawable = this.f21286t;
        if (drawable != null) {
            drawable.setBounds(0, 0, (int) (drawable.getIntrinsicWidth() * 1.5d), getHeight());
        }
        Drawable drawable2 = this.f21283q;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
    }

    public void startEndAnimation() {
        if (this.f21273g) {
            return;
        }
        this.f21273g = true;
        this.f21274h = 0.0f;
    }

    public void setProgress(float f2, boolean z) {
        if (!z || f2 < 1.0f) {
            return;
        }
        startEndAnimation();
    }

    public void setVisible(boolean z) {
        if (z) {
            this.f21290x = true;
            this.f21271e = System.currentTimeMillis();
            this.f21272f = 0.0f;
            this.f21277k = 0L;
            this.f21273g = false;
            this.f21274h = 0.0f;
            this.f21275i = 0.0f;
            this.f21269c = getMeasuredWidth();
            this.f21291y = false;
            this.f21279m = 0;
            this.f21280n = 0;
            this.f21281o = 0;
            Drawable drawable = this.f21286t;
            if (drawable != null) {
                this.f21278l = -drawable.getIntrinsicWidth();
            } else {
                this.f21278l = 0;
            }
            Drawable drawable2 = this.f21284r;
            if (drawable2 != null) {
                drawable2.setAlpha(255);
            }
            Drawable drawable3 = this.f21285s;
            if (drawable3 != null) {
                drawable3.setAlpha(255);
            }
            Drawable drawable4 = this.f21283q;
            if (drawable4 != null) {
                drawable4.setAlpha(255);
            }
            setVisibility(0);
            invalidate();
            return;
        }
        setVisibility(4);
    }

    public float getProgress() {
        return this.f21275i;
    }

    public void setProgressBarListener(InterfaceC7761c.a aVar) {
        this.f21288v = aVar;
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        if (i2 == 0) {
            InterfaceC7761c.a aVar = this.f21288v;
            if (aVar != null) {
                aVar.m26520a(true);
                return;
            }
            return;
        }
        InterfaceC7761c.a aVar2 = this.f21288v;
        if (aVar2 != null) {
            aVar2.m26520a(false);
        }
    }

    public void setProgressState(int i2) {
        if (i2 == 5) {
            this.f21279m = 1;
            this.f21280n = 0;
            this.f21281o = 0;
            this.f21277k = 0L;
            return;
        }
        if (i2 == 6) {
            this.f21280n = 1;
            if (this.f21281o == 1) {
                startEndAnimation();
            }
            this.f21277k = 0L;
            return;
        }
        if (i2 == 7) {
            startEndAnimation();
        } else {
            if (i2 != 8) {
                return;
            }
            this.f21281o = 1;
            if (this.f21280n == 1) {
                startEndAnimation();
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f21269c = getMeasuredWidth();
    }

    public void setPaused(boolean z) {
        this.f21291y = z;
        if (z) {
            return;
        }
        this.f21271e = System.currentTimeMillis();
    }
}
