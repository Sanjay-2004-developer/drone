package com.adcolony.sdk;

import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import androidx.core.view.MotionEventCompat;
import com.google.android.material.badge.BadgeDrawable;

/* loaded from: classes.dex */
class y0 extends Button {

    /* renamed from: a, reason: collision with root package name */
    private int f761a;

    /* renamed from: b, reason: collision with root package name */
    private int f762b;

    /* renamed from: c, reason: collision with root package name */
    private int f763c;

    /* renamed from: d, reason: collision with root package name */
    private int f764d;

    /* renamed from: e, reason: collision with root package name */
    private int f765e;

    /* renamed from: f, reason: collision with root package name */
    private int f766f;

    /* renamed from: g, reason: collision with root package name */
    private int f767g;

    /* renamed from: h, reason: collision with root package name */
    private int f768h;

    /* renamed from: i, reason: collision with root package name */
    private int f769i;

    /* renamed from: j, reason: collision with root package name */
    private int f770j;

    /* renamed from: k, reason: collision with root package name */
    private String f771k;

    /* renamed from: l, reason: collision with root package name */
    private String f772l;

    /* renamed from: m, reason: collision with root package name */
    private String f773m;

    /* renamed from: n, reason: collision with root package name */
    private String f774n;

    /* renamed from: o, reason: collision with root package name */
    private com.adcolony.sdk.c f775o;

    /* renamed from: p, reason: collision with root package name */
    private h0 f776p;

    class a implements j0 {
        a() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (y0.this.c(h0Var)) {
                y0.this.a(h0Var);
            }
        }
    }

    class b implements j0 {
        b() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (y0.this.c(h0Var)) {
                y0.this.k(h0Var);
            }
        }
    }

    class c implements j0 {
        c() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (y0.this.c(h0Var)) {
                y0.this.e(h0Var);
            }
        }
    }

    class d implements j0 {
        d() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (y0.this.c(h0Var)) {
                y0.this.f(h0Var);
            }
        }
    }

    class e implements j0 {
        e() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (y0.this.c(h0Var)) {
                y0.this.d(h0Var);
            }
        }
    }

    class f implements j0 {
        f() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (y0.this.c(h0Var)) {
                y0.this.j(h0Var);
            }
        }
    }

    class g implements j0 {
        g() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (y0.this.c(h0Var)) {
                y0.this.g(h0Var);
            }
        }
    }

    class h implements j0 {
        h() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (y0.this.c(h0Var)) {
                y0.this.h(h0Var);
            }
        }
    }

    class i implements j0 {
        i() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (y0.this.c(h0Var)) {
                y0.this.b(h0Var);
            }
        }
    }

    class j implements j0 {
        j() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (y0.this.c(h0Var)) {
                y0.this.i(h0Var);
            }
        }
    }

    y0(Context context, h0 h0Var, int i2, com.adcolony.sdk.c cVar) {
        super(context);
        this.f761a = i2;
        this.f776p = h0Var;
        this.f775o = cVar;
    }

    int a(boolean z, int i2) {
        if (i2 == 0) {
            return z ? 1 : 16;
        }
        if (i2 == 1) {
            if (z) {
                return GravityCompat.START;
            }
            return 48;
        }
        if (i2 != 2) {
            return 17;
        }
        if (z) {
            return GravityCompat.END;
        }
        return 80;
    }

    void a(h0 h0Var) {
        f1 a2 = h0Var.a();
        this.f769i = c0.d(a2, "x");
        this.f770j = c0.d(a2, "y");
        setGravity(a(true, this.f769i) | a(false, this.f770j));
    }

    void b(h0 h0Var) {
        f1 b2 = c0.b();
        c0.a(b2, "text", getText().toString());
        h0Var.a(b2).c();
    }

    boolean c(h0 h0Var) {
        f1 a2 = h0Var.a();
        return c0.d(a2, "id") == this.f761a && c0.d(a2, "container_id") == this.f775o.c() && c0.h(a2, "ad_session_id").equals(this.f775o.a());
    }

    void d(h0 h0Var) {
        String h2 = c0.h(h0Var.a(), "background_color");
        this.f771k = h2;
        setBackgroundColor(z0.f(h2));
    }

    void e(h0 h0Var) {
        f1 a2 = h0Var.a();
        this.f762b = c0.d(a2, "x");
        this.f763c = c0.d(a2, "y");
        this.f764d = c0.d(a2, "width");
        this.f765e = c0.d(a2, "height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.f762b, this.f763c, 0, 0);
        layoutParams.width = this.f764d;
        layoutParams.height = this.f765e;
        setLayoutParams(layoutParams);
    }

    void f(h0 h0Var) {
        String h2 = c0.h(h0Var.a(), "font_color");
        this.f772l = h2;
        setTextColor(z0.f(h2));
    }

    void g(h0 h0Var) {
        int d2 = c0.d(h0Var.a(), "font_size");
        this.f768h = d2;
        setTextSize(d2);
    }

    void h(h0 h0Var) {
        int d2 = c0.d(h0Var.a(), "font_style");
        this.f766f = d2;
        if (d2 == 0) {
            setTypeface(getTypeface(), 0);
            return;
        }
        if (d2 == 1) {
            setTypeface(getTypeface(), 1);
        } else if (d2 == 2) {
            setTypeface(getTypeface(), 2);
        } else {
            if (d2 != 3) {
                return;
            }
            setTypeface(getTypeface(), 3);
        }
    }

    void i(h0 h0Var) {
        String h2 = c0.h(h0Var.a(), "text");
        this.f773m = h2;
        setText(h2);
    }

    void j(h0 h0Var) {
        int d2 = c0.d(h0Var.a(), "font_family");
        this.f767g = d2;
        if (d2 == 0) {
            setTypeface(Typeface.DEFAULT);
            return;
        }
        if (d2 == 1) {
            setTypeface(Typeface.SERIF);
        } else if (d2 == 2) {
            setTypeface(Typeface.SANS_SERIF);
        } else {
            if (d2 != 3) {
                return;
            }
            setTypeface(Typeface.MONOSPACE);
        }
    }

    void k(h0 h0Var) {
        if (c0.b(h0Var.a(), "visible")) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        k b2 = com.adcolony.sdk.a.b();
        com.adcolony.sdk.d c2 = b2.c();
        int action = motionEvent.getAction() & 255;
        if (action != 0 && action != 1 && action != 3 && action != 2 && action != 5 && action != 6) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        f1 b3 = c0.b();
        c0.b(b3, "view_id", this.f761a);
        c0.a(b3, "ad_session_id", this.f774n);
        c0.b(b3, "container_x", this.f762b + x);
        c0.b(b3, "container_y", this.f763c + y);
        c0.b(b3, "view_x", x);
        c0.b(b3, "view_y", y);
        c0.b(b3, "id", this.f775o.getId());
        if (action == 0) {
            new h0("AdContainer.on_touch_began", this.f775o.k(), b3).c();
            return true;
        }
        if (action == 1) {
            if (!this.f775o.p()) {
                b2.a(c2.d().get(this.f774n));
            }
            if (x <= 0 || x >= getWidth() || y <= 0 || y >= getHeight()) {
                new h0("AdContainer.on_touch_cancelled", this.f775o.k(), b3).c();
                return true;
            }
            new h0("AdContainer.on_touch_ended", this.f775o.k(), b3).c();
            return true;
        }
        if (action == 2) {
            new h0("AdContainer.on_touch_moved", this.f775o.k(), b3).c();
            return true;
        }
        if (action == 3) {
            new h0("AdContainer.on_touch_cancelled", this.f775o.k(), b3).c();
            return true;
        }
        if (action == 5) {
            int action2 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            c0.b(b3, "container_x", ((int) motionEvent.getX(action2)) + this.f762b);
            c0.b(b3, "container_y", ((int) motionEvent.getY(action2)) + this.f763c);
            c0.b(b3, "view_x", (int) motionEvent.getX(action2));
            c0.b(b3, "view_y", (int) motionEvent.getY(action2));
            new h0("AdContainer.on_touch_began", this.f775o.k(), b3).c();
            return true;
        }
        if (action != 6) {
            return true;
        }
        int action3 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
        int x2 = (int) motionEvent.getX(action3);
        int y2 = (int) motionEvent.getY(action3);
        c0.b(b3, "container_x", ((int) motionEvent.getX(action3)) + this.f762b);
        c0.b(b3, "container_y", ((int) motionEvent.getY(action3)) + this.f763c);
        c0.b(b3, "view_x", (int) motionEvent.getX(action3));
        c0.b(b3, "view_y", (int) motionEvent.getY(action3));
        if (!this.f775o.p()) {
            b2.a(c2.d().get(this.f774n));
        }
        if (x2 <= 0 || x2 >= getWidth() || y2 <= 0 || y2 >= getHeight()) {
            new h0("AdContainer.on_touch_cancelled", this.f775o.k(), b3).c();
            return true;
        }
        new h0("AdContainer.on_touch_ended", this.f775o.k(), b3).c();
        return true;
    }

    y0(Context context, int i2, h0 h0Var, int i3, com.adcolony.sdk.c cVar) {
        super(context, null, i2);
        this.f761a = i3;
        this.f776p = h0Var;
        this.f775o = cVar;
    }

    void a() {
        FrameLayout.LayoutParams layoutParams;
        int i2;
        int i3;
        f1 a2 = this.f776p.a();
        this.f774n = c0.h(a2, "ad_session_id");
        this.f762b = c0.d(a2, "x");
        this.f763c = c0.d(a2, "y");
        this.f764d = c0.d(a2, "width");
        this.f765e = c0.d(a2, "height");
        this.f767g = c0.d(a2, "font_family");
        this.f766f = c0.d(a2, "font_style");
        this.f768h = c0.d(a2, "font_size");
        this.f771k = c0.h(a2, "background_color");
        this.f772l = c0.h(a2, "font_color");
        this.f773m = c0.h(a2, "text");
        this.f769i = c0.d(a2, "align_x");
        this.f770j = c0.d(a2, "align_y");
        k b2 = com.adcolony.sdk.a.b();
        if (this.f773m.equals("")) {
            this.f773m = "Learn More";
        }
        setVisibility(4);
        if (c0.b(a2, "wrap_content")) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f764d, this.f765e);
        }
        layoutParams.gravity = 0;
        setText(this.f773m);
        setTextSize(this.f768h);
        if (c0.b(a2, "overlay")) {
            this.f762b = 0;
            this.f763c = 0;
            i2 = (int) (b2.n().s() * 6.0f);
            i3 = (int) (b2.n().s() * 6.0f);
            int s2 = (int) (b2.n().s() * 4.0f);
            setPadding(s2, s2, s2, s2);
            layoutParams.gravity = BadgeDrawable.BOTTOM_END;
        } else {
            i2 = 0;
            i3 = 0;
        }
        layoutParams.setMargins(this.f762b, this.f763c, i2, i3);
        this.f775o.addView(this, layoutParams);
        int i4 = this.f767g;
        if (i4 == 0) {
            setTypeface(Typeface.DEFAULT);
        } else if (i4 == 1) {
            setTypeface(Typeface.SERIF);
        } else if (i4 == 2) {
            setTypeface(Typeface.SANS_SERIF);
        } else if (i4 == 3) {
            setTypeface(Typeface.MONOSPACE);
        }
        int i5 = this.f766f;
        if (i5 == 0) {
            setTypeface(getTypeface(), 0);
        } else if (i5 == 1) {
            setTypeface(getTypeface(), 1);
        } else if (i5 == 2) {
            setTypeface(getTypeface(), 2);
        } else if (i5 == 3) {
            setTypeface(getTypeface(), 3);
        }
        setGravity(a(true, this.f769i) | a(false, this.f770j));
        if (!this.f771k.equals("")) {
            setBackgroundColor(z0.f(this.f771k));
        }
        if (!this.f772l.equals("")) {
            setTextColor(z0.f(this.f772l));
        }
        this.f775o.i().add(com.adcolony.sdk.a.a("TextView.set_visible", (j0) new b(), true));
        this.f775o.i().add(com.adcolony.sdk.a.a("TextView.set_bounds", (j0) new c(), true));
        this.f775o.i().add(com.adcolony.sdk.a.a("TextView.set_font_color", (j0) new d(), true));
        this.f775o.i().add(com.adcolony.sdk.a.a("TextView.set_background_color", (j0) new e(), true));
        this.f775o.i().add(com.adcolony.sdk.a.a("TextView.set_typeface", (j0) new f(), true));
        this.f775o.i().add(com.adcolony.sdk.a.a("TextView.set_font_size", (j0) new g(), true));
        this.f775o.i().add(com.adcolony.sdk.a.a("TextView.set_font_style", (j0) new h(), true));
        this.f775o.i().add(com.adcolony.sdk.a.a("TextView.get_text", (j0) new i(), true));
        this.f775o.i().add(com.adcolony.sdk.a.a("TextView.set_text", (j0) new j(), true));
        this.f775o.i().add(com.adcolony.sdk.a.a("TextView.align", (j0) new a(), true));
        this.f775o.j().add("TextView.set_visible");
        this.f775o.j().add("TextView.set_bounds");
        this.f775o.j().add("TextView.set_font_color");
        this.f775o.j().add("TextView.set_background_color");
        this.f775o.j().add("TextView.set_typeface");
        this.f775o.j().add("TextView.set_font_size");
        this.f775o.j().add("TextView.set_font_style");
        this.f775o.j().add("TextView.get_text");
        this.f775o.j().add("TextView.set_text");
        this.f775o.j().add("TextView.align");
    }
}
