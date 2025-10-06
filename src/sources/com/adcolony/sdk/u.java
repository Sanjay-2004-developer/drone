package com.adcolony.sdk;

import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import androidx.core.view.MotionEventCompat;

/* loaded from: classes.dex */
class u extends EditText {

    /* renamed from: a, reason: collision with root package name */
    private int f662a;

    /* renamed from: b, reason: collision with root package name */
    private int f663b;

    /* renamed from: c, reason: collision with root package name */
    private int f664c;

    /* renamed from: d, reason: collision with root package name */
    private int f665d;

    /* renamed from: e, reason: collision with root package name */
    private int f666e;

    /* renamed from: f, reason: collision with root package name */
    private int f667f;

    /* renamed from: g, reason: collision with root package name */
    private int f668g;

    /* renamed from: h, reason: collision with root package name */
    private int f669h;

    /* renamed from: i, reason: collision with root package name */
    private int f670i;

    /* renamed from: j, reason: collision with root package name */
    private int f671j;

    /* renamed from: k, reason: collision with root package name */
    private String f672k;

    /* renamed from: l, reason: collision with root package name */
    private String f673l;

    /* renamed from: m, reason: collision with root package name */
    private String f674m;

    /* renamed from: n, reason: collision with root package name */
    private String f675n;

    /* renamed from: o, reason: collision with root package name */
    private com.adcolony.sdk.c f676o;

    /* renamed from: p, reason: collision with root package name */
    private h0 f677p;

    class a implements j0 {
        a() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (u.this.c(h0Var)) {
                u.this.a(h0Var);
            }
        }
    }

    class b implements j0 {
        b() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (u.this.c(h0Var)) {
                u.this.k(h0Var);
            }
        }
    }

    class c implements j0 {
        c() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (u.this.c(h0Var)) {
                u.this.e(h0Var);
            }
        }
    }

    class d implements j0 {
        d() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (u.this.c(h0Var)) {
                u.this.f(h0Var);
            }
        }
    }

    class e implements j0 {
        e() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (u.this.c(h0Var)) {
                u.this.d(h0Var);
            }
        }
    }

    class f implements j0 {
        f() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (u.this.c(h0Var)) {
                u.this.j(h0Var);
            }
        }
    }

    class g implements j0 {
        g() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (u.this.c(h0Var)) {
                u.this.g(h0Var);
            }
        }
    }

    class h implements j0 {
        h() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (u.this.c(h0Var)) {
                u.this.h(h0Var);
            }
        }
    }

    class i implements j0 {
        i() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (u.this.c(h0Var)) {
                u.this.b(h0Var);
            }
        }
    }

    class j implements j0 {
        j() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (u.this.c(h0Var)) {
                u.this.i(h0Var);
            }
        }
    }

    u(Context context, h0 h0Var, int i2, com.adcolony.sdk.c cVar) {
        super(context);
        this.f662a = i2;
        this.f677p = h0Var;
        this.f676o = cVar;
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
        this.f670i = c0.d(a2, "x");
        this.f671j = c0.d(a2, "y");
        setGravity(a(true, this.f670i) | a(false, this.f671j));
    }

    void b(h0 h0Var) {
        f1 b2 = c0.b();
        c0.a(b2, "text", getText().toString());
        h0Var.a(b2).c();
    }

    boolean c(h0 h0Var) {
        f1 a2 = h0Var.a();
        return c0.d(a2, "id") == this.f662a && c0.d(a2, "container_id") == this.f676o.c() && c0.h(a2, "ad_session_id").equals(this.f676o.a());
    }

    void d(h0 h0Var) {
        String h2 = c0.h(h0Var.a(), "background_color");
        this.f673l = h2;
        setBackgroundColor(z0.f(h2));
    }

    void e(h0 h0Var) {
        f1 a2 = h0Var.a();
        this.f663b = c0.d(a2, "x");
        this.f664c = c0.d(a2, "y");
        this.f665d = c0.d(a2, "width");
        this.f666e = c0.d(a2, "height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.f663b, this.f664c, 0, 0);
        layoutParams.width = this.f665d;
        layoutParams.height = this.f666e;
        setLayoutParams(layoutParams);
    }

    void f(h0 h0Var) {
        String h2 = c0.h(h0Var.a(), "font_color");
        this.f674m = h2;
        setTextColor(z0.f(h2));
    }

    void g(h0 h0Var) {
        int d2 = c0.d(h0Var.a(), "font_size");
        this.f669h = d2;
        setTextSize(d2);
    }

    void h(h0 h0Var) {
        int d2 = c0.d(h0Var.a(), "font_style");
        this.f667f = d2;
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
        this.f675n = h2;
        setText(h2);
    }

    void j(h0 h0Var) {
        int d2 = c0.d(h0Var.a(), "font_family");
        this.f668g = d2;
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
        c0.b(b3, "view_id", this.f662a);
        c0.a(b3, "ad_session_id", this.f672k);
        c0.b(b3, "container_x", this.f663b + x);
        c0.b(b3, "container_y", this.f664c + y);
        c0.b(b3, "view_x", x);
        c0.b(b3, "view_y", y);
        c0.b(b3, "id", this.f676o.c());
        if (action == 0) {
            new h0("AdContainer.on_touch_began", this.f676o.k(), b3).c();
        } else if (action == 1) {
            if (!this.f676o.p()) {
                b2.a(c2.d().get(this.f672k));
            }
            new h0("AdContainer.on_touch_ended", this.f676o.k(), b3).c();
        } else if (action == 2) {
            new h0("AdContainer.on_touch_moved", this.f676o.k(), b3).c();
        } else if (action == 3) {
            new h0("AdContainer.on_touch_cancelled", this.f676o.k(), b3).c();
        } else if (action == 5) {
            int action2 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            c0.b(b3, "container_x", ((int) motionEvent.getX(action2)) + this.f663b);
            c0.b(b3, "container_y", ((int) motionEvent.getY(action2)) + this.f664c);
            c0.b(b3, "view_x", (int) motionEvent.getX(action2));
            c0.b(b3, "view_y", (int) motionEvent.getY(action2));
            new h0("AdContainer.on_touch_began", this.f676o.k(), b3).c();
        } else if (action == 6) {
            int action3 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            c0.b(b3, "container_x", ((int) motionEvent.getX(action3)) + this.f663b);
            c0.b(b3, "container_y", ((int) motionEvent.getY(action3)) + this.f664c);
            c0.b(b3, "view_x", (int) motionEvent.getX(action3));
            c0.b(b3, "view_y", (int) motionEvent.getY(action3));
            if (!this.f676o.p()) {
                b2.a(c2.d().get(this.f672k));
            }
            new h0("AdContainer.on_touch_ended", this.f676o.k(), b3).c();
        }
        return true;
    }

    void a() {
        f1 a2 = this.f677p.a();
        this.f672k = c0.h(a2, "ad_session_id");
        this.f663b = c0.d(a2, "x");
        this.f664c = c0.d(a2, "y");
        this.f665d = c0.d(a2, "width");
        this.f666e = c0.d(a2, "height");
        this.f668g = c0.d(a2, "font_family");
        this.f667f = c0.d(a2, "font_style");
        this.f669h = c0.d(a2, "font_size");
        this.f673l = c0.h(a2, "background_color");
        this.f674m = c0.h(a2, "font_color");
        this.f675n = c0.h(a2, "text");
        this.f670i = c0.d(a2, "align_x");
        this.f671j = c0.d(a2, "align_y");
        setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f665d, this.f666e);
        layoutParams.setMargins(this.f663b, this.f664c, 0, 0);
        layoutParams.gravity = 0;
        this.f676o.addView(this, layoutParams);
        int i2 = this.f668g;
        if (i2 == 0) {
            setTypeface(Typeface.DEFAULT);
        } else if (i2 == 1) {
            setTypeface(Typeface.SERIF);
        } else if (i2 == 2) {
            setTypeface(Typeface.SANS_SERIF);
        } else if (i2 == 3) {
            setTypeface(Typeface.MONOSPACE);
        }
        int i3 = this.f667f;
        if (i3 == 0) {
            setTypeface(getTypeface(), 0);
        } else if (i3 == 1) {
            setTypeface(getTypeface(), 1);
        } else if (i3 == 2) {
            setTypeface(getTypeface(), 2);
        } else if (i3 == 3) {
            setTypeface(getTypeface(), 3);
        }
        setText(this.f675n);
        setTextSize(this.f669h);
        setGravity(a(true, this.f670i) | a(false, this.f671j));
        if (!this.f673l.equals("")) {
            setBackgroundColor(z0.f(this.f673l));
        }
        if (!this.f674m.equals("")) {
            setTextColor(z0.f(this.f674m));
        }
        this.f676o.i().add(com.adcolony.sdk.a.a("TextView.set_visible", (j0) new b(), true));
        this.f676o.i().add(com.adcolony.sdk.a.a("TextView.set_bounds", (j0) new c(), true));
        this.f676o.i().add(com.adcolony.sdk.a.a("TextView.set_font_color", (j0) new d(), true));
        this.f676o.i().add(com.adcolony.sdk.a.a("TextView.set_background_color", (j0) new e(), true));
        this.f676o.i().add(com.adcolony.sdk.a.a("TextView.set_typeface", (j0) new f(), true));
        this.f676o.i().add(com.adcolony.sdk.a.a("TextView.set_font_size", (j0) new g(), true));
        this.f676o.i().add(com.adcolony.sdk.a.a("TextView.set_font_style", (j0) new h(), true));
        this.f676o.i().add(com.adcolony.sdk.a.a("TextView.get_text", (j0) new i(), true));
        this.f676o.i().add(com.adcolony.sdk.a.a("TextView.set_text", (j0) new j(), true));
        this.f676o.i().add(com.adcolony.sdk.a.a("TextView.align", (j0) new a(), true));
        this.f676o.j().add("TextView.set_visible");
        this.f676o.j().add("TextView.set_bounds");
        this.f676o.j().add("TextView.set_font_color");
        this.f676o.j().add("TextView.set_background_color");
        this.f676o.j().add("TextView.set_typeface");
        this.f676o.j().add("TextView.set_font_size");
        this.f676o.j().add("TextView.set_font_style");
        this.f676o.j().add("TextView.get_text");
        this.f676o.j().add("TextView.set_text");
        this.f676o.j().add("TextView.align");
    }
}
