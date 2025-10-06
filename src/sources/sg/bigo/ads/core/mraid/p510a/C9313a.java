package sg.bigo.ads.core.mraid.p510a;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import sg.bigo.ads.C8922R;
import sg.bigo.ads.common.utils.C9116a;
import sg.bigo.ads.common.utils.C9120e;

/* renamed from: sg.bigo.ads.core.mraid.a.a */
/* loaded from: classes4.dex */
public final class C9313a extends FrameLayout {

    /* renamed from: a */
    public final Drawable f27611a;

    /* renamed from: b */
    private final int f27612b;

    /* renamed from: c */
    private b f27613c;

    /* renamed from: d */
    private a f27614d;

    /* renamed from: e */
    private final int f27615e;

    /* renamed from: f */
    private final int f27616f;

    /* renamed from: g */
    private final int f27617g;

    /* renamed from: h */
    private boolean f27618h;

    /* renamed from: i */
    private final Rect f27619i;

    /* renamed from: j */
    private final Rect f27620j;

    /* renamed from: k */
    private final Rect f27621k;

    /* renamed from: l */
    private final Rect f27622l;

    /* renamed from: m */
    private boolean f27623m;

    /* renamed from: n */
    private c f27624n;

    /* renamed from: sg.bigo.ads.core.mraid.a.a$a */
    public enum a {
        TOP_LEFT(51),
        TOP_CENTER(49),
        TOP_RIGHT(53),
        CENTER(17),
        BOTTOM_LEFT(83),
        BOTTOM_CENTER(81),
        BOTTOM_RIGHT(85);


        /* renamed from: h */
        final int f27633h;

        a(int i2) {
            this.f27633h = i2;
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.a.a$b */
    public interface b {
        /* renamed from: a */
        void mo31389a();
    }

    /* renamed from: sg.bigo.ads.core.mraid.a.a$c */
    final class c implements Runnable {
        private c() {
        }

        /* synthetic */ c(C9313a c9313a, byte b2) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            C9313a.this.setClosePressed(false);
        }
    }

    public C9313a(Context context) {
        this(context, (byte) 0);
    }

    private C9313a(Context context, byte b2) {
        super(context, null, 0);
        this.f27619i = new Rect();
        this.f27620j = new Rect();
        this.f27621k = new Rect();
        this.f27622l = new Rect();
        Drawable m30691a = C9116a.m30691a(context, C8922R.drawable.bigo_ad_ic_close);
        this.f27611a = m30691a;
        this.f27614d = a.TOP_RIGHT;
        m30691a.setState(EMPTY_STATE_SET);
        m30691a.setCallback(this);
        this.f27612b = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f27615e = C9120e.m30723a(context, 50);
        this.f27616f = C9120e.m30723a(context, 30);
        this.f27617g = C9120e.m30723a(context, 8);
        setWillNotDraw(false);
        this.f27623m = true;
    }

    /* renamed from: a */
    private static void m31384a(a aVar, int i2, Rect rect, Rect rect2) {
        Gravity.apply(aVar.f27633h, i2, i2, rect, rect2);
    }

    /* renamed from: a */
    private boolean m31386a() {
        return this.f27611a.getState() == SELECTED_STATE_SET;
    }

    /* renamed from: a */
    private boolean m31387a(int i2, int i3, int i4) {
        return i2 >= this.f27620j.left - i4 && i3 >= this.f27620j.top - i4 && i2 < this.f27620j.right + i4 && i3 < this.f27620j.bottom + i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClosePressed(boolean z) {
        if (z == m31386a()) {
            return;
        }
        this.f27611a.setState(z ? SELECTED_STATE_SET : EMPTY_STATE_SET);
        invalidate(this.f27620j);
    }

    /* renamed from: a */
    public final void m31388a(a aVar, Rect rect, Rect rect2) {
        m31384a(aVar, this.f27615e, rect, rect2);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f27618h) {
            this.f27618h = false;
            this.f27619i.set(0, 0, getWidth(), getHeight());
            m31388a(this.f27614d, this.f27619i, this.f27620j);
            this.f27622l.set(this.f27620j);
            Rect rect = this.f27622l;
            int i2 = this.f27617g;
            rect.inset(i2, i2);
            m31384a(this.f27614d, this.f27616f, this.f27622l, this.f27621k);
            this.f27611a.setBounds(this.f27621k);
        }
        if (this.f27611a.isVisible()) {
            this.f27611a.draw(canvas);
        }
    }

    final Rect getCloseBounds() {
        return this.f27620j;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        return m31387a((int) motionEvent.getX(), (int) motionEvent.getY(), 0);
    }

    @Override // android.view.View
    protected final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f27618h = true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b2 = 0;
        if (m31387a((int) motionEvent.getX(), (int) motionEvent.getY(), this.f27612b)) {
            if (this.f27623m || this.f27611a.isVisible()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setClosePressed(true);
                } else if (action != 1) {
                    if (action == 3) {
                        setClosePressed(false);
                    }
                } else if (m31386a()) {
                    if (this.f27624n == null) {
                        this.f27624n = new c(this, b2);
                    }
                    postDelayed(this.f27624n, ViewConfiguration.getPressedStateDuration());
                    playSoundEffect(0);
                    b bVar = this.f27613c;
                    if (bVar != null) {
                        bVar.mo31389a();
                    }
                }
                return true;
            }
        }
        setClosePressed(false);
        super.onTouchEvent(motionEvent);
        return false;
    }

    public final void setCloseAlwaysInteractable(boolean z) {
        this.f27623m = z;
    }

    final void setCloseBoundChanged(boolean z) {
        this.f27618h = z;
    }

    final void setCloseBounds(Rect rect) {
        this.f27620j.set(rect);
    }

    public final void setClosePosition(a aVar) {
        this.f27614d = aVar;
        this.f27618h = true;
        invalidate();
    }

    public final void setCloseVisible(boolean z) {
        if (this.f27611a.setVisible(z, false)) {
            invalidate(this.f27620j);
        }
    }

    public final void setOnCloseListener(b bVar) {
        this.f27613c = bVar;
    }
}
