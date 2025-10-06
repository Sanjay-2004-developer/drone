package com.adcolony.sdk;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import java.io.File;

/* loaded from: classes.dex */
class a0 extends ImageView {

    /* renamed from: a, reason: collision with root package name */
    private int f159a;

    /* renamed from: b, reason: collision with root package name */
    private int f160b;

    /* renamed from: c, reason: collision with root package name */
    private int f161c;

    /* renamed from: d, reason: collision with root package name */
    private int f162d;

    /* renamed from: e, reason: collision with root package name */
    private int f163e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f164f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f165g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f166h;

    /* renamed from: i, reason: collision with root package name */
    private String f167i;

    /* renamed from: j, reason: collision with root package name */
    private String f168j;

    /* renamed from: k, reason: collision with root package name */
    private h0 f169k;

    /* renamed from: l, reason: collision with root package name */
    private com.adcolony.sdk.c f170l;

    class a implements j0 {
        a() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (a0.this.a(h0Var)) {
                a0.this.d(h0Var);
            }
        }
    }

    class b implements j0 {
        b() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (a0.this.a(h0Var)) {
                a0.this.b(h0Var);
            }
        }
    }

    class c implements j0 {
        c() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (a0.this.a(h0Var)) {
                a0.this.c(h0Var);
            }
        }
    }

    a0(Context context, h0 h0Var, int i2, com.adcolony.sdk.c cVar) {
        super(context);
        this.f159a = i2;
        this.f169k = h0Var;
        this.f170l = cVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        k b2 = com.adcolony.sdk.a.b();
        d c2 = b2.c();
        int action = motionEvent.getAction() & 255;
        if (action != 0 && action != 1 && action != 3 && action != 2 && action != 5 && action != 6) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        f1 b3 = c0.b();
        c0.b(b3, "view_id", this.f159a);
        c0.a(b3, "ad_session_id", this.f168j);
        c0.b(b3, "container_x", this.f160b + x);
        c0.b(b3, "container_y", this.f161c + y);
        c0.b(b3, "view_x", x);
        c0.b(b3, "view_y", y);
        c0.b(b3, "id", this.f170l.getId());
        if (action == 0) {
            new h0("AdContainer.on_touch_began", this.f170l.k(), b3).c();
            return true;
        }
        if (action == 1) {
            if (!this.f170l.p()) {
                b2.a(c2.d().get(this.f168j));
            }
            if (x <= 0 || x >= this.f162d || y <= 0 || y >= this.f163e) {
                new h0("AdContainer.on_touch_cancelled", this.f170l.k(), b3).c();
                return true;
            }
            new h0("AdContainer.on_touch_ended", this.f170l.k(), b3).c();
            return true;
        }
        if (action == 2) {
            new h0("AdContainer.on_touch_moved", this.f170l.k(), b3).c();
            return true;
        }
        if (action == 3) {
            new h0("AdContainer.on_touch_cancelled", this.f170l.k(), b3).c();
            return true;
        }
        if (action == 5) {
            int action2 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            c0.b(b3, "container_x", ((int) motionEvent.getX(action2)) + this.f160b);
            c0.b(b3, "container_y", ((int) motionEvent.getY(action2)) + this.f161c);
            c0.b(b3, "view_x", (int) motionEvent.getX(action2));
            c0.b(b3, "view_y", (int) motionEvent.getY(action2));
            new h0("AdContainer.on_touch_began", this.f170l.k(), b3).c();
            return true;
        }
        if (action != 6) {
            return true;
        }
        int action3 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
        int x2 = (int) motionEvent.getX(action3);
        int y2 = (int) motionEvent.getY(action3);
        c0.b(b3, "container_x", ((int) motionEvent.getX(action3)) + this.f160b);
        c0.b(b3, "container_y", ((int) motionEvent.getY(action3)) + this.f161c);
        c0.b(b3, "view_x", (int) motionEvent.getX(action3));
        c0.b(b3, "view_y", (int) motionEvent.getY(action3));
        if (!this.f170l.p()) {
            b2.a(c2.d().get(this.f168j));
        }
        if (x2 <= 0 || x2 >= this.f162d || y2 <= 0 || y2 >= this.f163e) {
            new h0("AdContainer.on_touch_cancelled", this.f170l.k(), b3).c();
            return true;
        }
        new h0("AdContainer.on_touch_ended", this.f170l.k(), b3).c();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(h0 h0Var) {
        f1 a2 = h0Var.a();
        return c0.d(a2, "id") == this.f159a && c0.d(a2, "container_id") == this.f170l.c() && c0.h(a2, "ad_session_id").equals(this.f170l.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(h0 h0Var) {
        f1 a2 = h0Var.a();
        this.f160b = c0.d(a2, "x");
        this.f161c = c0.d(a2, "y");
        this.f162d = c0.d(a2, "width");
        this.f163e = c0.d(a2, "height");
        if (this.f164f) {
            float s2 = (this.f163e * com.adcolony.sdk.a.b().n().s()) / getDrawable().getIntrinsicHeight();
            this.f163e = (int) (getDrawable().getIntrinsicHeight() * s2);
            int intrinsicWidth = (int) (getDrawable().getIntrinsicWidth() * s2);
            this.f162d = intrinsicWidth;
            this.f160b -= intrinsicWidth;
            this.f161c -= this.f163e;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.f160b, this.f161c, 0, 0);
        layoutParams.width = this.f162d;
        layoutParams.height = this.f163e;
        setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(h0 h0Var) {
        this.f167i = c0.h(h0Var.a(), "filepath");
        setImageURI(Uri.fromFile(new File(this.f167i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(h0 h0Var) {
        if (c0.b(h0Var.a(), "visible")) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
    }

    void a() {
        FrameLayout.LayoutParams layoutParams;
        int i2;
        f1 a2 = this.f169k.a();
        this.f168j = c0.h(a2, "ad_session_id");
        this.f160b = c0.d(a2, "x");
        this.f161c = c0.d(a2, "y");
        this.f162d = c0.d(a2, "width");
        this.f163e = c0.d(a2, "height");
        this.f167i = c0.h(a2, "filepath");
        this.f164f = c0.b(a2, "dpi");
        this.f165g = c0.b(a2, "invert_y");
        this.f166h = c0.b(a2, "wrap_content");
        setImageURI(Uri.fromFile(new File(this.f167i)));
        if (this.f164f) {
            float s2 = (this.f163e * com.adcolony.sdk.a.b().n().s()) / getDrawable().getIntrinsicHeight();
            this.f163e = (int) (getDrawable().getIntrinsicHeight() * s2);
            int intrinsicWidth = (int) (getDrawable().getIntrinsicWidth() * s2);
            this.f162d = intrinsicWidth;
            this.f160b -= intrinsicWidth;
            if (this.f165g) {
                i2 = this.f161c + this.f163e;
            } else {
                i2 = this.f161c - this.f163e;
            }
            this.f161c = i2;
        }
        setVisibility(4);
        if (this.f166h) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f162d, this.f163e);
        }
        layoutParams.setMargins(this.f160b, this.f161c, 0, 0);
        layoutParams.gravity = 0;
        this.f170l.addView(this, layoutParams);
        this.f170l.i().add(com.adcolony.sdk.a.a("ImageView.set_visible", (j0) new a(), true));
        this.f170l.i().add(com.adcolony.sdk.a.a("ImageView.set_bounds", (j0) new b(), true));
        this.f170l.i().add(com.adcolony.sdk.a.a("ImageView.set_image", (j0) new c(), true));
        this.f170l.j().add("ImageView.set_visible");
        this.f170l.j().add("ImageView.set_bounds");
        this.f170l.j().add("ImageView.set_image");
    }
}
