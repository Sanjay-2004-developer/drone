package com.adcolony.sdk;

import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import androidx.core.view.MotionEventCompat;
import com.google.android.material.badge.BadgeDrawable;

/* renamed from: com.adcolony.sdk.y0 */
/* loaded from: classes.dex */
class C0709y0 extends Button {

    /* renamed from: a */
    private int f904a;

    /* renamed from: b */
    private int f905b;

    /* renamed from: c */
    private int f906c;

    /* renamed from: d */
    private int f907d;

    /* renamed from: e */
    private int f908e;

    /* renamed from: f */
    private int f909f;

    /* renamed from: g */
    private int f910g;

    /* renamed from: h */
    private int f911h;

    /* renamed from: i */
    private int f912i;

    /* renamed from: j */
    private int f913j;

    /* renamed from: k */
    private String f914k;

    /* renamed from: l */
    private String f915l;

    /* renamed from: m */
    private String f916m;

    /* renamed from: n */
    private String f917n;

    /* renamed from: o */
    private C0659c f918o;

    /* renamed from: p */
    private C0675h0 f919p;

    /* renamed from: com.adcolony.sdk.y0$a */
    class a implements InterfaceC0679j0 {
        a() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0709y0.this.m1021c(c0675h0)) {
                C0709y0.this.m1019a(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.y0$b */
    class b implements InterfaceC0679j0 {
        b() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0709y0.this.m1021c(c0675h0)) {
                C0709y0.this.m1029k(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.y0$c */
    class c implements InterfaceC0679j0 {
        c() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0709y0.this.m1021c(c0675h0)) {
                C0709y0.this.m1023e(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.y0$d */
    class d implements InterfaceC0679j0 {
        d() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0709y0.this.m1021c(c0675h0)) {
                C0709y0.this.m1024f(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.y0$e */
    class e implements InterfaceC0679j0 {
        e() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0709y0.this.m1021c(c0675h0)) {
                C0709y0.this.m1022d(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.y0$f */
    class f implements InterfaceC0679j0 {
        f() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0709y0.this.m1021c(c0675h0)) {
                C0709y0.this.m1028j(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.y0$g */
    class g implements InterfaceC0679j0 {
        g() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0709y0.this.m1021c(c0675h0)) {
                C0709y0.this.m1025g(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.y0$h */
    class h implements InterfaceC0679j0 {
        h() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0709y0.this.m1021c(c0675h0)) {
                C0709y0.this.m1026h(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.y0$i */
    class i implements InterfaceC0679j0 {
        i() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0709y0.this.m1021c(c0675h0)) {
                C0709y0.this.m1020b(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.y0$j */
    class j implements InterfaceC0679j0 {
        j() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0709y0.this.m1021c(c0675h0)) {
                C0709y0.this.m1027i(c0675h0);
            }
        }
    }

    C0709y0(Context context, C0675h0 c0675h0, int i2, C0659c c0659c) {
        super(context);
        this.f904a = i2;
        this.f919p = c0675h0;
        this.f918o = c0659c;
    }

    /* renamed from: a */
    int m1017a(boolean z, int i2) {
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
    void m1019a(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        this.f912i = C0660c0.m333d(m537a, "x");
        this.f913j = C0660c0.m333d(m537a, "y");
        setGravity(m1017a(true, this.f912i) | m1017a(false, this.f913j));
    }

    /* renamed from: b */
    void m1020b(C0675h0 c0675h0) {
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "text", getText().toString());
        c0675h0.m538a(m323b).m541c();
    }

    /* renamed from: c */
    boolean m1021c(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        return C0660c0.m333d(m537a, "id") == this.f904a && C0660c0.m333d(m537a, "container_id") == this.f918o.m281c() && C0660c0.m337h(m537a, "ad_session_id").equals(this.f918o.m272a());
    }

    /* renamed from: d */
    void m1022d(C0675h0 c0675h0) {
        String m337h = C0660c0.m337h(c0675h0.m537a(), "background_color");
        this.f914k = m337h;
        setBackgroundColor(C0711z0.m1084f(m337h));
    }

    /* renamed from: e */
    void m1023e(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        this.f905b = C0660c0.m333d(m537a, "x");
        this.f906c = C0660c0.m333d(m537a, "y");
        this.f907d = C0660c0.m333d(m537a, "width");
        this.f908e = C0660c0.m333d(m537a, "height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.f905b, this.f906c, 0, 0);
        layoutParams.width = this.f907d;
        layoutParams.height = this.f908e;
        setLayoutParams(layoutParams);
    }

    /* renamed from: f */
    void m1024f(C0675h0 c0675h0) {
        String m337h = C0660c0.m337h(c0675h0.m537a(), "font_color");
        this.f915l = m337h;
        setTextColor(C0711z0.m1084f(m337h));
    }

    /* renamed from: g */
    void m1025g(C0675h0 c0675h0) {
        int m333d = C0660c0.m333d(c0675h0.m537a(), "font_size");
        this.f911h = m333d;
        setTextSize(m333d);
    }

    /* renamed from: h */
    void m1026h(C0675h0 c0675h0) {
        int m333d = C0660c0.m333d(c0675h0.m537a(), "font_style");
        this.f909f = m333d;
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
    void m1027i(C0675h0 c0675h0) {
        String m337h = C0660c0.m337h(c0675h0.m537a(), "text");
        this.f916m = m337h;
        setText(m337h);
    }

    /* renamed from: j */
    void m1028j(C0675h0 c0675h0) {
        int m333d = C0660c0.m333d(c0675h0.m537a(), "font_family");
        this.f910g = m333d;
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
    void m1029k(C0675h0 c0675h0) {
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
        C0660c0.m327b(m323b, "view_id", this.f904a);
        C0660c0.m320a(m323b, "ad_session_id", this.f917n);
        C0660c0.m327b(m323b, "container_x", this.f905b + x);
        C0660c0.m327b(m323b, "container_y", this.f906c + y);
        C0660c0.m327b(m323b, "view_x", x);
        C0660c0.m327b(m323b, "view_y", y);
        C0660c0.m327b(m323b, "id", this.f918o.getId());
        if (action == 0) {
            new C0675h0("AdContainer.on_touch_began", this.f918o.m300k(), m323b).m541c();
            return true;
        }
        if (action == 1) {
            if (!this.f918o.m305p()) {
                m159b.m637a(m647c.m409d().get(this.f917n));
            }
            if (x <= 0 || x >= getWidth() || y <= 0 || y >= getHeight()) {
                new C0675h0("AdContainer.on_touch_cancelled", this.f918o.m300k(), m323b).m541c();
                return true;
            }
            new C0675h0("AdContainer.on_touch_ended", this.f918o.m300k(), m323b).m541c();
            return true;
        }
        if (action == 2) {
            new C0675h0("AdContainer.on_touch_moved", this.f918o.m300k(), m323b).m541c();
            return true;
        }
        if (action == 3) {
            new C0675h0("AdContainer.on_touch_cancelled", this.f918o.m300k(), m323b).m541c();
            return true;
        }
        if (action == 5) {
            int action2 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            C0660c0.m327b(m323b, "container_x", ((int) motionEvent.getX(action2)) + this.f905b);
            C0660c0.m327b(m323b, "container_y", ((int) motionEvent.getY(action2)) + this.f906c);
            C0660c0.m327b(m323b, "view_x", (int) motionEvent.getX(action2));
            C0660c0.m327b(m323b, "view_y", (int) motionEvent.getY(action2));
            new C0675h0("AdContainer.on_touch_began", this.f918o.m300k(), m323b).m541c();
            return true;
        }
        if (action != 6) {
            return true;
        }
        int action3 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
        int x2 = (int) motionEvent.getX(action3);
        int y2 = (int) motionEvent.getY(action3);
        C0660c0.m327b(m323b, "container_x", ((int) motionEvent.getX(action3)) + this.f905b);
        C0660c0.m327b(m323b, "container_y", ((int) motionEvent.getY(action3)) + this.f906c);
        C0660c0.m327b(m323b, "view_x", (int) motionEvent.getX(action3));
        C0660c0.m327b(m323b, "view_y", (int) motionEvent.getY(action3));
        if (!this.f918o.m305p()) {
            m159b.m637a(m647c.m409d().get(this.f917n));
        }
        if (x2 <= 0 || x2 >= getWidth() || y2 <= 0 || y2 >= getHeight()) {
            new C0675h0("AdContainer.on_touch_cancelled", this.f918o.m300k(), m323b).m541c();
            return true;
        }
        new C0675h0("AdContainer.on_touch_ended", this.f918o.m300k(), m323b).m541c();
        return true;
    }

    C0709y0(Context context, int i2, C0675h0 c0675h0, int i3, C0659c c0659c) {
        super(context, null, i2);
        this.f904a = i3;
        this.f919p = c0675h0;
        this.f918o = c0659c;
    }

    /* renamed from: a */
    void m1018a() {
        FrameLayout.LayoutParams layoutParams;
        int i2;
        int i3;
        C0670f1 m537a = this.f919p.m537a();
        this.f917n = C0660c0.m337h(m537a, "ad_session_id");
        this.f905b = C0660c0.m333d(m537a, "x");
        this.f906c = C0660c0.m333d(m537a, "y");
        this.f907d = C0660c0.m333d(m537a, "width");
        this.f908e = C0660c0.m333d(m537a, "height");
        this.f910g = C0660c0.m333d(m537a, "font_family");
        this.f909f = C0660c0.m333d(m537a, "font_style");
        this.f911h = C0660c0.m333d(m537a, "font_size");
        this.f914k = C0660c0.m337h(m537a, "background_color");
        this.f915l = C0660c0.m337h(m537a, "font_color");
        this.f916m = C0660c0.m337h(m537a, "text");
        this.f912i = C0660c0.m333d(m537a, "align_x");
        this.f913j = C0660c0.m333d(m537a, "align_y");
        C0680k m159b = C0653a.m159b();
        if (this.f916m.equals("")) {
            this.f916m = "Learn More";
        }
        setVisibility(4);
        if (C0660c0.m326b(m537a, "wrap_content")) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f907d, this.f908e);
        }
        layoutParams.gravity = 0;
        setText(this.f916m);
        setTextSize(this.f911h);
        if (C0660c0.m326b(m537a, "overlay")) {
            this.f905b = 0;
            this.f906c = 0;
            i2 = (int) (m159b.m663n().m846s() * 6.0f);
            i3 = (int) (m159b.m663n().m846s() * 6.0f);
            int m846s = (int) (m159b.m663n().m846s() * 4.0f);
            setPadding(m846s, m846s, m846s, m846s);
            layoutParams.gravity = BadgeDrawable.BOTTOM_END;
        } else {
            i2 = 0;
            i3 = 0;
        }
        layoutParams.setMargins(this.f905b, this.f906c, i2, i3);
        this.f918o.addView(this, layoutParams);
        int i4 = this.f910g;
        if (i4 == 0) {
            setTypeface(Typeface.DEFAULT);
        } else if (i4 == 1) {
            setTypeface(Typeface.SERIF);
        } else if (i4 == 2) {
            setTypeface(Typeface.SANS_SERIF);
        } else if (i4 == 3) {
            setTypeface(Typeface.MONOSPACE);
        }
        int i5 = this.f909f;
        if (i5 == 0) {
            setTypeface(getTypeface(), 0);
        } else if (i5 == 1) {
            setTypeface(getTypeface(), 1);
        } else if (i5 == 2) {
            setTypeface(getTypeface(), 2);
        } else if (i5 == 3) {
            setTypeface(getTypeface(), 3);
        }
        setGravity(m1017a(true, this.f912i) | m1017a(false, this.f913j));
        if (!this.f914k.equals("")) {
            setBackgroundColor(C0711z0.m1084f(this.f914k));
        }
        if (!this.f915l.equals("")) {
            setTextColor(C0711z0.m1084f(this.f915l));
        }
        this.f918o.m296i().add(C0653a.m153a("TextView.set_visible", (InterfaceC0679j0) new b(), true));
        this.f918o.m296i().add(C0653a.m153a("TextView.set_bounds", (InterfaceC0679j0) new c(), true));
        this.f918o.m296i().add(C0653a.m153a("TextView.set_font_color", (InterfaceC0679j0) new d(), true));
        this.f918o.m296i().add(C0653a.m153a("TextView.set_background_color", (InterfaceC0679j0) new e(), true));
        this.f918o.m296i().add(C0653a.m153a("TextView.set_typeface", (InterfaceC0679j0) new f(), true));
        this.f918o.m296i().add(C0653a.m153a("TextView.set_font_size", (InterfaceC0679j0) new g(), true));
        this.f918o.m296i().add(C0653a.m153a("TextView.set_font_style", (InterfaceC0679j0) new h(), true));
        this.f918o.m296i().add(C0653a.m153a("TextView.get_text", (InterfaceC0679j0) new i(), true));
        this.f918o.m296i().add(C0653a.m153a("TextView.set_text", (InterfaceC0679j0) new j(), true));
        this.f918o.m296i().add(C0653a.m153a("TextView.align", (InterfaceC0679j0) new a(), true));
        this.f918o.m298j().add("TextView.set_visible");
        this.f918o.m298j().add("TextView.set_bounds");
        this.f918o.m298j().add("TextView.set_font_color");
        this.f918o.m298j().add("TextView.set_background_color");
        this.f918o.m298j().add("TextView.set_typeface");
        this.f918o.m298j().add("TextView.set_font_size");
        this.f918o.m298j().add("TextView.set_font_style");
        this.f918o.m298j().add("TextView.get_text");
        this.f918o.m298j().add("TextView.set_text");
        this.f918o.m298j().add("TextView.align");
    }
}
