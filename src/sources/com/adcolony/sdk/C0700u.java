package com.adcolony.sdk;

import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import androidx.core.view.MotionEventCompat;

/* renamed from: com.adcolony.sdk.u */
/* loaded from: classes.dex */
class C0700u extends EditText {

    /* renamed from: a */
    private int f805a;

    /* renamed from: b */
    private int f806b;

    /* renamed from: c */
    private int f807c;

    /* renamed from: d */
    private int f808d;

    /* renamed from: e */
    private int f809e;

    /* renamed from: f */
    private int f810f;

    /* renamed from: g */
    private int f811g;

    /* renamed from: h */
    private int f812h;

    /* renamed from: i */
    private int f813i;

    /* renamed from: j */
    private int f814j;

    /* renamed from: k */
    private String f815k;

    /* renamed from: l */
    private String f816l;

    /* renamed from: m */
    private String f817m;

    /* renamed from: n */
    private String f818n;

    /* renamed from: o */
    private C0659c f819o;

    /* renamed from: p */
    private C0675h0 f820p;

    /* renamed from: com.adcolony.sdk.u$a */
    class a implements InterfaceC0679j0 {
        a() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0700u.this.m921c(c0675h0)) {
                C0700u.this.m919a(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.u$b */
    class b implements InterfaceC0679j0 {
        b() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0700u.this.m921c(c0675h0)) {
                C0700u.this.m929k(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.u$c */
    class c implements InterfaceC0679j0 {
        c() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0700u.this.m921c(c0675h0)) {
                C0700u.this.m923e(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.u$d */
    class d implements InterfaceC0679j0 {
        d() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0700u.this.m921c(c0675h0)) {
                C0700u.this.m924f(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.u$e */
    class e implements InterfaceC0679j0 {
        e() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0700u.this.m921c(c0675h0)) {
                C0700u.this.m922d(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.u$f */
    class f implements InterfaceC0679j0 {
        f() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0700u.this.m921c(c0675h0)) {
                C0700u.this.m928j(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.u$g */
    class g implements InterfaceC0679j0 {
        g() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0700u.this.m921c(c0675h0)) {
                C0700u.this.m925g(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.u$h */
    class h implements InterfaceC0679j0 {
        h() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0700u.this.m921c(c0675h0)) {
                C0700u.this.m926h(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.u$i */
    class i implements InterfaceC0679j0 {
        i() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0700u.this.m921c(c0675h0)) {
                C0700u.this.m920b(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.u$j */
    class j implements InterfaceC0679j0 {
        j() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0700u.this.m921c(c0675h0)) {
                C0700u.this.m927i(c0675h0);
            }
        }
    }

    C0700u(Context context, C0675h0 c0675h0, int i2, C0659c c0659c) {
        super(context);
        this.f805a = i2;
        this.f820p = c0675h0;
        this.f819o = c0659c;
    }

    /* renamed from: a */
    int m917a(boolean z, int i2) {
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

    /* renamed from: a */
    void m919a(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        this.f813i = C0660c0.m333d(m537a, "x");
        this.f814j = C0660c0.m333d(m537a, "y");
        setGravity(m917a(true, this.f813i) | m917a(false, this.f814j));
    }

    /* renamed from: b */
    void m920b(C0675h0 c0675h0) {
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "text", getText().toString());
        c0675h0.m538a(m323b).m541c();
    }

    /* renamed from: c */
    boolean m921c(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        return C0660c0.m333d(m537a, "id") == this.f805a && C0660c0.m333d(m537a, "container_id") == this.f819o.m281c() && C0660c0.m337h(m537a, "ad_session_id").equals(this.f819o.m272a());
    }

    /* renamed from: d */
    void m922d(C0675h0 c0675h0) {
        String m337h = C0660c0.m337h(c0675h0.m537a(), "background_color");
        this.f816l = m337h;
        setBackgroundColor(C0711z0.m1084f(m337h));
    }

    /* renamed from: e */
    void m923e(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        this.f806b = C0660c0.m333d(m537a, "x");
        this.f807c = C0660c0.m333d(m537a, "y");
        this.f808d = C0660c0.m333d(m537a, "width");
        this.f809e = C0660c0.m333d(m537a, "height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.f806b, this.f807c, 0, 0);
        layoutParams.width = this.f808d;
        layoutParams.height = this.f809e;
        setLayoutParams(layoutParams);
    }

    /* renamed from: f */
    void m924f(C0675h0 c0675h0) {
        String m337h = C0660c0.m337h(c0675h0.m537a(), "font_color");
        this.f817m = m337h;
        setTextColor(C0711z0.m1084f(m337h));
    }

    /* renamed from: g */
    void m925g(C0675h0 c0675h0) {
        int m333d = C0660c0.m333d(c0675h0.m537a(), "font_size");
        this.f812h = m333d;
        setTextSize(m333d);
    }

    /* renamed from: h */
    void m926h(C0675h0 c0675h0) {
        int m333d = C0660c0.m333d(c0675h0.m537a(), "font_style");
        this.f810f = m333d;
        if (m333d == 0) {
            setTypeface(getTypeface(), 0);
            return;
        }
        if (m333d == 1) {
            setTypeface(getTypeface(), 1);
        } else if (m333d == 2) {
            setTypeface(getTypeface(), 2);
        } else {
            if (m333d != 3) {
                return;
            }
            setTypeface(getTypeface(), 3);
        }
    }

    /* renamed from: i */
    void m927i(C0675h0 c0675h0) {
        String m337h = C0660c0.m337h(c0675h0.m537a(), "text");
        this.f818n = m337h;
        setText(m337h);
    }

    /* renamed from: j */
    void m928j(C0675h0 c0675h0) {
        int m333d = C0660c0.m333d(c0675h0.m537a(), "font_family");
        this.f811g = m333d;
        if (m333d == 0) {
            setTypeface(Typeface.DEFAULT);
            return;
        }
        if (m333d == 1) {
            setTypeface(Typeface.SERIF);
        } else if (m333d == 2) {
            setTypeface(Typeface.SANS_SERIF);
        } else {
            if (m333d != 3) {
                return;
            }
            setTypeface(Typeface.MONOSPACE);
        }
    }

    /* renamed from: k */
    void m929k(C0675h0 c0675h0) {
        if (C0660c0.m326b(c0675h0.m537a(), "visible")) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C0680k m159b = C0653a.m159b();
        C0662d m647c = m159b.m647c();
        int action = motionEvent.getAction() & 255;
        if (action != 0 && action != 1 && action != 3 && action != 2 && action != 5 && action != 6) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m327b(m323b, "view_id", this.f805a);
        C0660c0.m320a(m323b, "ad_session_id", this.f815k);
        C0660c0.m327b(m323b, "container_x", this.f806b + x);
        C0660c0.m327b(m323b, "container_y", this.f807c + y);
        C0660c0.m327b(m323b, "view_x", x);
        C0660c0.m327b(m323b, "view_y", y);
        C0660c0.m327b(m323b, "id", this.f819o.m281c());
        if (action == 0) {
            new C0675h0("AdContainer.on_touch_began", this.f819o.m300k(), m323b).m541c();
        } else if (action == 1) {
            if (!this.f819o.m305p()) {
                m159b.m637a(m647c.m409d().get(this.f815k));
            }
            new C0675h0("AdContainer.on_touch_ended", this.f819o.m300k(), m323b).m541c();
        } else if (action == 2) {
            new C0675h0("AdContainer.on_touch_moved", this.f819o.m300k(), m323b).m541c();
        } else if (action == 3) {
            new C0675h0("AdContainer.on_touch_cancelled", this.f819o.m300k(), m323b).m541c();
        } else if (action == 5) {
            int action2 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            C0660c0.m327b(m323b, "container_x", ((int) motionEvent.getX(action2)) + this.f806b);
            C0660c0.m327b(m323b, "container_y", ((int) motionEvent.getY(action2)) + this.f807c);
            C0660c0.m327b(m323b, "view_x", (int) motionEvent.getX(action2));
            C0660c0.m327b(m323b, "view_y", (int) motionEvent.getY(action2));
            new C0675h0("AdContainer.on_touch_began", this.f819o.m300k(), m323b).m541c();
        } else if (action == 6) {
            int action3 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            C0660c0.m327b(m323b, "container_x", ((int) motionEvent.getX(action3)) + this.f806b);
            C0660c0.m327b(m323b, "container_y", ((int) motionEvent.getY(action3)) + this.f807c);
            C0660c0.m327b(m323b, "view_x", (int) motionEvent.getX(action3));
            C0660c0.m327b(m323b, "view_y", (int) motionEvent.getY(action3));
            if (!this.f819o.m305p()) {
                m159b.m637a(m647c.m409d().get(this.f815k));
            }
            new C0675h0("AdContainer.on_touch_ended", this.f819o.m300k(), m323b).m541c();
        }
        return true;
    }

    /* renamed from: a */
    void m918a() {
        C0670f1 m537a = this.f820p.m537a();
        this.f815k = C0660c0.m337h(m537a, "ad_session_id");
        this.f806b = C0660c0.m333d(m537a, "x");
        this.f807c = C0660c0.m333d(m537a, "y");
        this.f808d = C0660c0.m333d(m537a, "width");
        this.f809e = C0660c0.m333d(m537a, "height");
        this.f811g = C0660c0.m333d(m537a, "font_family");
        this.f810f = C0660c0.m333d(m537a, "font_style");
        this.f812h = C0660c0.m333d(m537a, "font_size");
        this.f816l = C0660c0.m337h(m537a, "background_color");
        this.f817m = C0660c0.m337h(m537a, "font_color");
        this.f818n = C0660c0.m337h(m537a, "text");
        this.f813i = C0660c0.m333d(m537a, "align_x");
        this.f814j = C0660c0.m333d(m537a, "align_y");
        setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f808d, this.f809e);
        layoutParams.setMargins(this.f806b, this.f807c, 0, 0);
        layoutParams.gravity = 0;
        this.f819o.addView(this, layoutParams);
        int i2 = this.f811g;
        if (i2 == 0) {
            setTypeface(Typeface.DEFAULT);
        } else if (i2 == 1) {
            setTypeface(Typeface.SERIF);
        } else if (i2 == 2) {
            setTypeface(Typeface.SANS_SERIF);
        } else if (i2 == 3) {
            setTypeface(Typeface.MONOSPACE);
        }
        int i3 = this.f810f;
        if (i3 == 0) {
            setTypeface(getTypeface(), 0);
        } else if (i3 == 1) {
            setTypeface(getTypeface(), 1);
        } else if (i3 == 2) {
            setTypeface(getTypeface(), 2);
        } else if (i3 == 3) {
            setTypeface(getTypeface(), 3);
        }
        setText(this.f818n);
        setTextSize(this.f812h);
        setGravity(m917a(true, this.f813i) | m917a(false, this.f814j));
        if (!this.f816l.equals("")) {
            setBackgroundColor(C0711z0.m1084f(this.f816l));
        }
        if (!this.f817m.equals("")) {
            setTextColor(C0711z0.m1084f(this.f817m));
        }
        this.f819o.m296i().add(C0653a.m153a("TextView.set_visible", (InterfaceC0679j0) new b(), true));
        this.f819o.m296i().add(C0653a.m153a("TextView.set_bounds", (InterfaceC0679j0) new c(), true));
        this.f819o.m296i().add(C0653a.m153a("TextView.set_font_color", (InterfaceC0679j0) new d(), true));
        this.f819o.m296i().add(C0653a.m153a("TextView.set_background_color", (InterfaceC0679j0) new e(), true));
        this.f819o.m296i().add(C0653a.m153a("TextView.set_typeface", (InterfaceC0679j0) new f(), true));
        this.f819o.m296i().add(C0653a.m153a("TextView.set_font_size", (InterfaceC0679j0) new g(), true));
        this.f819o.m296i().add(C0653a.m153a("TextView.set_font_style", (InterfaceC0679j0) new h(), true));
        this.f819o.m296i().add(C0653a.m153a("TextView.get_text", (InterfaceC0679j0) new i(), true));
        this.f819o.m296i().add(C0653a.m153a("TextView.set_text", (InterfaceC0679j0) new j(), true));
        this.f819o.m296i().add(C0653a.m153a("TextView.align", (InterfaceC0679j0) new a(), true));
        this.f819o.m298j().add("TextView.set_visible");
        this.f819o.m298j().add("TextView.set_bounds");
        this.f819o.m298j().add("TextView.set_font_color");
        this.f819o.m298j().add("TextView.set_background_color");
        this.f819o.m298j().add("TextView.set_typeface");
        this.f819o.m298j().add("TextView.set_font_size");
        this.f819o.m298j().add("TextView.set_font_style");
        this.f819o.m298j().add("TextView.get_text");
        this.f819o.m298j().add("TextView.set_text");
        this.f819o.m298j().add("TextView.align");
    }
}
