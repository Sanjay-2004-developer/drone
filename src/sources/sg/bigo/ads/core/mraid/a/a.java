package sg.bigo.ads.core.mraid.a;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import sg.bigo.ads.R;
import sg.bigo.ads.common.utils.e;

/* loaded from: classes4.dex */
public final class a extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f19735a;

    /* renamed from: b, reason: collision with root package name */
    private final int f19736b;

    /* renamed from: c, reason: collision with root package name */
    private b f19737c;

    /* renamed from: d, reason: collision with root package name */
    private EnumC0369a f19738d;

    /* renamed from: e, reason: collision with root package name */
    private final int f19739e;

    /* renamed from: f, reason: collision with root package name */
    private final int f19740f;

    /* renamed from: g, reason: collision with root package name */
    private final int f19741g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f19742h;

    /* renamed from: i, reason: collision with root package name */
    private final Rect f19743i;

    /* renamed from: j, reason: collision with root package name */
    private final Rect f19744j;

    /* renamed from: k, reason: collision with root package name */
    private final Rect f19745k;

    /* renamed from: l, reason: collision with root package name */
    private final Rect f19746l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f19747m;

    /* renamed from: n, reason: collision with root package name */
    private c f19748n;

    /* renamed from: sg.bigo.ads.core.mraid.a.a$a, reason: collision with other inner class name */
    public enum EnumC0369a {
        TOP_LEFT(51),
        TOP_CENTER(49),
        TOP_RIGHT(53),
        CENTER(17),
        BOTTOM_LEFT(83),
        BOTTOM_CENTER(81),
        BOTTOM_RIGHT(85);


        /* renamed from: h, reason: collision with root package name */
        final int f19757h;

        EnumC0369a(int i2) {
            this.f19757h = i2;
        }
    }

    public interface b {
        void a();
    }

    final class c implements Runnable {
        private c() {
        }

        /* synthetic */ c(a aVar, byte b2) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.setClosePressed(false);
        }
    }

    public a(Context context) {
        this(context, (byte) 0);
    }

    private a(Context context, byte b2) {
        super(context, null, 0);
        this.f19743i = new Rect();
        this.f19744j = new Rect();
        this.f19745k = new Rect();
        this.f19746l = new Rect();
        Drawable a2 = sg.bigo.ads.common.utils.a.a(context, R.drawable.bigo_ad_ic_close);
        this.f19735a = a2;
        this.f19738d = EnumC0369a.TOP_RIGHT;
        a2.setState(EMPTY_STATE_SET);
        a2.setCallback(this);
        this.f19736b = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f19739e = e.a(context, 50);
        this.f19740f = e.a(context, 30);
        this.f19741g = e.a(context, 8);
        setWillNotDraw(false);
        this.f19747m = true;
    }

    private static void a(EnumC0369a enumC0369a, int i2, Rect rect, Rect rect2) {
        Gravity.apply(enumC0369a.f19757h, i2, i2, rect, rect2);
    }

    private boolean a() {
        return this.f19735a.getState() == SELECTED_STATE_SET;
    }

    private boolean a(int i2, int i3, int i4) {
        return i2 >= this.f19744j.left - i4 && i3 >= this.f19744j.top - i4 && i2 < this.f19744j.right + i4 && i3 < this.f19744j.bottom + i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClosePressed(boolean z) {
        if (z == a()) {
            return;
        }
        this.f19735a.setState(z ? SELECTED_STATE_SET : EMPTY_STATE_SET);
        invalidate(this.f19744j);
    }

    public final void a(EnumC0369a enumC0369a, Rect rect, Rect rect2) {
        a(enumC0369a, this.f19739e, rect, rect2);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f19742h) {
            this.f19742h = false;
            this.f19743i.set(0, 0, getWidth(), getHeight());
            a(this.f19738d, this.f19743i, this.f19744j);
            this.f19746l.set(this.f19744j);
            Rect rect = this.f19746l;
            int i2 = this.f19741g;
            rect.inset(i2, i2);
            a(this.f19738d, this.f19740f, this.f19746l, this.f19745k);
            this.f19735a.setBounds(this.f19745k);
        }
        if (this.f19735a.isVisible()) {
            this.f19735a.draw(canvas);
        }
    }

    final Rect getCloseBounds() {
        return this.f19744j;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        return a((int) motionEvent.getX(), (int) motionEvent.getY(), 0);
    }

    @Override // android.view.View
    protected final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f19742h = true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b2 = 0;
        if (a((int) motionEvent.getX(), (int) motionEvent.getY(), this.f19736b)) {
            if (this.f19747m || this.f19735a.isVisible()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setClosePressed(true);
                } else if (action != 1) {
                    if (action == 3) {
                        setClosePressed(false);
                    }
                } else if (a()) {
                    if (this.f19748n == null) {
                        this.f19748n = new c(this, b2);
                    }
                    postDelayed(this.f19748n, ViewConfiguration.getPressedStateDuration());
                    playSoundEffect(0);
                    b bVar = this.f19737c;
                    if (bVar != null) {
                        bVar.a();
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
        this.f19747m = z;
    }

    final void setCloseBoundChanged(boolean z) {
        this.f19742h = z;
    }

    final void setCloseBounds(Rect rect) {
        this.f19744j.set(rect);
    }

    public final void setClosePosition(EnumC0369a enumC0369a) {
        this.f19738d = enumC0369a;
        this.f19742h = true;
        invalidate();
    }

    public final void setCloseVisible(boolean z) {
        if (this.f19735a.setVisible(z, false)) {
            invalidate(this.f19744j);
        }
    }

    public final void setOnCloseListener(b bVar) {
        this.f19737c = bVar;
    }
}
