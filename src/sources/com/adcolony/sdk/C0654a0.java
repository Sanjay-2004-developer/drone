package com.adcolony.sdk;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import java.io.File;

/* renamed from: com.adcolony.sdk.a0 */
/* loaded from: classes.dex */
class C0654a0 extends ImageView {

    /* renamed from: a */
    private int f211a;

    /* renamed from: b */
    private int f212b;

    /* renamed from: c */
    private int f213c;

    /* renamed from: d */
    private int f214d;

    /* renamed from: e */
    private int f215e;

    /* renamed from: f */
    private boolean f216f;

    /* renamed from: g */
    private boolean f217g;

    /* renamed from: h */
    private boolean f218h;

    /* renamed from: i */
    private String f219i;

    /* renamed from: j */
    private String f220j;

    /* renamed from: k */
    private C0675h0 f221k;

    /* renamed from: l */
    private C0659c f222l;

    /* renamed from: com.adcolony.sdk.a0$a */
    class a implements InterfaceC0679j0 {
        a() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0654a0.this.m166a(c0675h0)) {
                C0654a0.this.m172d(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.a0$b */
    class b implements InterfaceC0679j0 {
        b() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0654a0.this.m166a(c0675h0)) {
                C0654a0.this.m168b(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.a0$c */
    class c implements InterfaceC0679j0 {
        c() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0654a0.this.m166a(c0675h0)) {
                C0654a0.this.m170c(c0675h0);
            }
        }
    }

    C0654a0(Context context, C0675h0 c0675h0, int i2, C0659c c0659c) {
        super(context);
        this.f211a = i2;
        this.f221k = c0675h0;
        this.f222l = c0659c;
    }

    @Override // android.view.View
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
        C0660c0.m327b(m323b, "view_id", this.f211a);
        C0660c0.m320a(m323b, "ad_session_id", this.f220j);
        C0660c0.m327b(m323b, "container_x", this.f212b + x);
        C0660c0.m327b(m323b, "container_y", this.f213c + y);
        C0660c0.m327b(m323b, "view_x", x);
        C0660c0.m327b(m323b, "view_y", y);
        C0660c0.m327b(m323b, "id", this.f222l.getId());
        if (action == 0) {
            new C0675h0("AdContainer.on_touch_began", this.f222l.m300k(), m323b).m541c();
            return true;
        }
        if (action == 1) {
            if (!this.f222l.m305p()) {
                m159b.m637a(m647c.m409d().get(this.f220j));
            }
            if (x <= 0 || x >= this.f214d || y <= 0 || y >= this.f215e) {
                new C0675h0("AdContainer.on_touch_cancelled", this.f222l.m300k(), m323b).m541c();
                return true;
            }
            new C0675h0("AdContainer.on_touch_ended", this.f222l.m300k(), m323b).m541c();
            return true;
        }
        if (action == 2) {
            new C0675h0("AdContainer.on_touch_moved", this.f222l.m300k(), m323b).m541c();
            return true;
        }
        if (action == 3) {
            new C0675h0("AdContainer.on_touch_cancelled", this.f222l.m300k(), m323b).m541c();
            return true;
        }
        if (action == 5) {
            int action2 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            C0660c0.m327b(m323b, "container_x", ((int) motionEvent.getX(action2)) + this.f212b);
            C0660c0.m327b(m323b, "container_y", ((int) motionEvent.getY(action2)) + this.f213c);
            C0660c0.m327b(m323b, "view_x", (int) motionEvent.getX(action2));
            C0660c0.m327b(m323b, "view_y", (int) motionEvent.getY(action2));
            new C0675h0("AdContainer.on_touch_began", this.f222l.m300k(), m323b).m541c();
            return true;
        }
        if (action != 6) {
            return true;
        }
        int action3 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
        int x2 = (int) motionEvent.getX(action3);
        int y2 = (int) motionEvent.getY(action3);
        C0660c0.m327b(m323b, "container_x", ((int) motionEvent.getX(action3)) + this.f212b);
        C0660c0.m327b(m323b, "container_y", ((int) motionEvent.getY(action3)) + this.f213c);
        C0660c0.m327b(m323b, "view_x", (int) motionEvent.getX(action3));
        C0660c0.m327b(m323b, "view_y", (int) motionEvent.getY(action3));
        if (!this.f222l.m305p()) {
            m159b.m637a(m647c.m409d().get(this.f220j));
        }
        if (x2 <= 0 || x2 >= this.f214d || y2 <= 0 || y2 >= this.f215e) {
            new C0675h0("AdContainer.on_touch_cancelled", this.f222l.m300k(), m323b).m541c();
            return true;
        }
        new C0675h0("AdContainer.on_touch_ended", this.f222l.m300k(), m323b).m541c();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m166a(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        return C0660c0.m333d(m537a, "id") == this.f211a && C0660c0.m333d(m537a, "container_id") == this.f222l.m281c() && C0660c0.m337h(m537a, "ad_session_id").equals(this.f222l.m272a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m168b(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        this.f212b = C0660c0.m333d(m537a, "x");
        this.f213c = C0660c0.m333d(m537a, "y");
        this.f214d = C0660c0.m333d(m537a, "width");
        this.f215e = C0660c0.m333d(m537a, "height");
        if (this.f216f) {
            float m846s = (this.f215e * C0653a.m159b().m663n().m846s()) / getDrawable().getIntrinsicHeight();
            this.f215e = (int) (getDrawable().getIntrinsicHeight() * m846s);
            int intrinsicWidth = (int) (getDrawable().getIntrinsicWidth() * m846s);
            this.f214d = intrinsicWidth;
            this.f212b -= intrinsicWidth;
            this.f213c -= this.f215e;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.f212b, this.f213c, 0, 0);
        layoutParams.width = this.f214d;
        layoutParams.height = this.f215e;
        setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m170c(C0675h0 c0675h0) {
        this.f219i = C0660c0.m337h(c0675h0.m537a(), "filepath");
        setImageURI(Uri.fromFile(new File(this.f219i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m172d(C0675h0 c0675h0) {
        if (C0660c0.m326b(c0675h0.m537a(), "visible")) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
    }

    /* renamed from: a */
    void m173a() {
        FrameLayout.LayoutParams layoutParams;
        int i2;
        C0670f1 m537a = this.f221k.m537a();
        this.f220j = C0660c0.m337h(m537a, "ad_session_id");
        this.f212b = C0660c0.m333d(m537a, "x");
        this.f213c = C0660c0.m333d(m537a, "y");
        this.f214d = C0660c0.m333d(m537a, "width");
        this.f215e = C0660c0.m333d(m537a, "height");
        this.f219i = C0660c0.m337h(m537a, "filepath");
        this.f216f = C0660c0.m326b(m537a, "dpi");
        this.f217g = C0660c0.m326b(m537a, "invert_y");
        this.f218h = C0660c0.m326b(m537a, "wrap_content");
        setImageURI(Uri.fromFile(new File(this.f219i)));
        if (this.f216f) {
            float m846s = (this.f215e * C0653a.m159b().m663n().m846s()) / getDrawable().getIntrinsicHeight();
            this.f215e = (int) (getDrawable().getIntrinsicHeight() * m846s);
            int intrinsicWidth = (int) (getDrawable().getIntrinsicWidth() * m846s);
            this.f214d = intrinsicWidth;
            this.f212b -= intrinsicWidth;
            if (this.f217g) {
                i2 = this.f213c + this.f215e;
            } else {
                i2 = this.f213c - this.f215e;
            }
            this.f213c = i2;
        }
        setVisibility(4);
        if (this.f218h) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f214d, this.f215e);
        }
        layoutParams.setMargins(this.f212b, this.f213c, 0, 0);
        layoutParams.gravity = 0;
        this.f222l.addView(this, layoutParams);
        this.f222l.m296i().add(C0653a.m153a("ImageView.set_visible", (InterfaceC0679j0) new a(), true));
        this.f222l.m296i().add(C0653a.m153a("ImageView.set_bounds", (InterfaceC0679j0) new b(), true));
        this.f222l.m296i().add(C0653a.m153a("ImageView.set_image", (InterfaceC0679j0) new c(), true));
        this.f222l.m298j().add("ImageView.set_visible");
        this.f222l.m298j().add("ImageView.set_bounds");
        this.f222l.m298j().add("ImageView.set_image");
    }
}
