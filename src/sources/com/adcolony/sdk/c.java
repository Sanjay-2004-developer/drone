package com.adcolony.sdk;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.VideoView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.adcolony.sdk.e0;
import com.iab.omid.library.adcolony.adsession.AdSession;
import com.iab.omid.library.adcolony.adsession.FriendlyObstructionPurpose;
import com.ironsource.sdk.constants.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
class c extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<Integer, a1> f256a;

    /* renamed from: b, reason: collision with root package name */
    private HashMap<Integer, y0> f257b;

    /* renamed from: c, reason: collision with root package name */
    private HashMap<Integer, b1> f258c;

    /* renamed from: d, reason: collision with root package name */
    private HashMap<Integer, u> f259d;

    /* renamed from: e, reason: collision with root package name */
    private HashMap<Integer, a0> f260e;

    /* renamed from: f, reason: collision with root package name */
    private HashMap<Integer, Boolean> f261f;

    /* renamed from: g, reason: collision with root package name */
    private HashMap<Integer, View> f262g;

    /* renamed from: h, reason: collision with root package name */
    private int f263h;

    /* renamed from: i, reason: collision with root package name */
    private int f264i;

    /* renamed from: j, reason: collision with root package name */
    private int f265j;

    /* renamed from: k, reason: collision with root package name */
    private int f266k;

    /* renamed from: l, reason: collision with root package name */
    private String f267l;

    /* renamed from: m, reason: collision with root package name */
    boolean f268m;

    /* renamed from: n, reason: collision with root package name */
    boolean f269n;

    /* renamed from: o, reason: collision with root package name */
    private float f270o;

    /* renamed from: p, reason: collision with root package name */
    private double f271p;

    /* renamed from: q, reason: collision with root package name */
    private int f272q;

    /* renamed from: r, reason: collision with root package name */
    private int f273r;

    /* renamed from: s, reason: collision with root package name */
    private ArrayList<j0> f274s;
    private ArrayList<String> t;
    private boolean u;
    private boolean v;
    private boolean w;
    private AdSession x;
    Context y;
    VideoView z;

    class a implements j0 {
        a() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (c.this.i(h0Var)) {
                c cVar = c.this;
                cVar.a(cVar.c(h0Var), FriendlyObstructionPurpose.OTHER);
            }
        }
    }

    class b implements j0 {
        b() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (c.this.i(h0Var)) {
                c.this.g(h0Var);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.c$c, reason: collision with other inner class name */
    class C0007c implements j0 {

        /* renamed from: com.adcolony.sdk.c$c$a */
        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0 f278a;

            a(h0 h0Var) {
                this.f278a = h0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                c cVar = c.this;
                cVar.a(cVar.d(this.f278a), FriendlyObstructionPurpose.OTHER);
            }
        }

        C0007c() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (c.this.i(h0Var)) {
                z0.b(new a(h0Var));
            }
        }
    }

    class d implements j0 {

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0 f281a;

            a(h0 h0Var) {
                this.f281a = h0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.h(this.f281a);
            }
        }

        d() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (c.this.i(h0Var)) {
                z0.b(new a(h0Var));
            }
        }
    }

    class e implements j0 {
        e() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (c.this.i(h0Var)) {
                c cVar = c.this;
                cVar.a(cVar.b(h0Var), FriendlyObstructionPurpose.OTHER);
            }
        }
    }

    class f implements j0 {
        f() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (c.this.i(h0Var)) {
                c.this.f(h0Var);
            }
        }
    }

    class g implements j0 {
        g() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (c.this.i(h0Var)) {
                c cVar = c.this;
                cVar.a(cVar.a(h0Var), FriendlyObstructionPurpose.OTHER);
            }
        }
    }

    class h implements j0 {
        h() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (c.this.i(h0Var)) {
                c.this.e(h0Var);
            }
        }
    }

    class i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f287a;

        i(boolean z) {
            this.f287a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = c.this;
            if (cVar.f268m) {
                return;
            }
            cVar.a(this.f287a);
            c.this.b(this.f287a);
        }
    }

    c(Context context, String str) {
        super(context);
        this.f270o = 0.0f;
        this.f271p = 0.0d;
        this.f272q = 0;
        this.f273r = 0;
        this.y = context;
        this.f267l = str;
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
    }

    a1 c(h0 h0Var) {
        int d2 = c0.d(h0Var.a(), "id");
        a1 a1Var = new a1(this.y, h0Var, d2, this);
        a1Var.d();
        this.f256a.put(Integer.valueOf(d2), a1Var);
        this.f262g.put(Integer.valueOf(d2), a1Var);
        return a1Var;
    }

    b1 d(h0 h0Var) {
        c1 a2;
        f1 a3 = h0Var.a();
        int d2 = c0.d(a3, "id");
        boolean b2 = c0.b(a3, "is_module");
        k b3 = com.adcolony.sdk.a.b();
        if (b2) {
            a2 = b3.B().get(Integer.valueOf(c0.d(a3, "module_id")));
            if (a2 == null) {
                new e0.a().a("Module WebView created with invalid id").a(e0.f365h);
                return null;
            }
            a2.b(h0Var, d2, this);
        } else {
            try {
                a2 = b1.a(this.y, h0Var, d2, this);
            } catch (RuntimeException e2) {
                new e0.a().a(e2.toString() + ": during WebView initialization.").a(" Disabling AdColony.").a(e0.f365h);
                AdColony.disable();
                return null;
            }
        }
        this.f258c.put(Integer.valueOf(d2), a2);
        this.f262g.put(Integer.valueOf(d2), a2);
        f1 b4 = c0.b();
        c0.b(b4, "module_id", a2.getWebViewModuleId());
        if (a2 instanceof l0) {
            c0.b(b4, "mraid_module_id", ((l0) a2).getAdcModuleId());
        }
        h0Var.a(b4).c();
        return a2;
    }

    boolean e(h0 h0Var) {
        int d2 = c0.d(h0Var.a(), "id");
        View remove = this.f262g.remove(Integer.valueOf(d2));
        a0 remove2 = this.f260e.remove(Integer.valueOf(d2));
        if (remove != null && remove2 != null) {
            removeView(remove2);
            return true;
        }
        com.adcolony.sdk.a.b().c().a(h0Var.b(), "" + d2);
        return false;
    }

    boolean f(h0 h0Var) {
        int d2 = c0.d(h0Var.a(), "id");
        View remove = this.f262g.remove(Integer.valueOf(d2));
        y0 remove2 = this.f261f.remove(Integer.valueOf(d2)).booleanValue() ? this.f259d.remove(Integer.valueOf(d2)) : this.f257b.remove(Integer.valueOf(d2));
        if (remove != null && remove2 != null) {
            removeView(remove2);
            return true;
        }
        com.adcolony.sdk.a.b().c().a(h0Var.b(), "" + d2);
        return false;
    }

    boolean g(h0 h0Var) {
        int d2 = c0.d(h0Var.a(), "id");
        View remove = this.f262g.remove(Integer.valueOf(d2));
        a1 remove2 = this.f256a.remove(Integer.valueOf(d2));
        if (remove != null && remove2 != null) {
            if (remove2.c()) {
                remove2.j();
            }
            remove2.a();
            removeView(remove2);
            return true;
        }
        com.adcolony.sdk.a.b().c().a(h0Var.b(), "" + d2);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean h(h0 h0Var) {
        int d2 = c0.d(h0Var.a(), "id");
        k b2 = com.adcolony.sdk.a.b();
        View remove = this.f262g.remove(Integer.valueOf(d2));
        b1 remove2 = this.f258c.remove(Integer.valueOf(d2));
        if (remove2 != 0 && remove != null) {
            if (remove2 instanceof k0) {
                b2.r().b((k0) remove2);
            }
            removeView(remove2);
            return true;
        }
        b2.c().a(h0Var.b(), "" + d2);
        return false;
    }

    boolean i(h0 h0Var) {
        f1 a2 = h0Var.a();
        return c0.d(a2, "container_id") == this.f265j && c0.h(a2, "ad_session_id").equals(this.f267l);
    }

    void j(h0 h0Var) {
        this.f256a = new HashMap<>();
        this.f257b = new HashMap<>();
        this.f258c = new HashMap<>();
        this.f259d = new HashMap<>();
        this.f260e = new HashMap<>();
        this.f261f = new HashMap<>();
        this.f262g = new HashMap<>();
        this.f274s = new ArrayList<>();
        this.t = new ArrayList<>();
        f1 a2 = h0Var.a();
        if (c0.b(a2, a.h.T)) {
            setBackgroundColor(0);
        }
        this.f265j = c0.d(a2, "id");
        this.f263h = c0.d(a2, "width");
        this.f264i = c0.d(a2, "height");
        this.f266k = c0.d(a2, "module_id");
        this.f269n = c0.b(a2, "viewability_enabled");
        this.u = this.f265j == 1;
        k b2 = com.adcolony.sdk.a.b();
        if (this.f263h == 0 && this.f264i == 0) {
            Rect x = this.w ? b2.n().x() : b2.n().w();
            this.f263h = x.width();
            this.f264i = x.height();
        } else {
            setLayoutParams(new FrameLayout.LayoutParams(this.f263h, this.f264i));
        }
        this.f274s.add(com.adcolony.sdk.a.a("VideoView.create", (j0) new a(), true));
        this.f274s.add(com.adcolony.sdk.a.a("VideoView.destroy", (j0) new b(), true));
        this.f274s.add(com.adcolony.sdk.a.a("WebView.create", (j0) new C0007c(), true));
        this.f274s.add(com.adcolony.sdk.a.a("WebView.destroy", (j0) new d(), true));
        this.f274s.add(com.adcolony.sdk.a.a("TextView.create", (j0) new e(), true));
        this.f274s.add(com.adcolony.sdk.a.a("TextView.destroy", (j0) new f(), true));
        this.f274s.add(com.adcolony.sdk.a.a("ImageView.create", (j0) new g(), true));
        this.f274s.add(com.adcolony.sdk.a.a("ImageView.destroy", (j0) new h(), true));
        this.t.add("VideoView.create");
        this.t.add("VideoView.destroy");
        this.t.add("WebView.create");
        this.t.add("WebView.destroy");
        this.t.add("TextView.create");
        this.t.add("TextView.destroy");
        this.t.add("ImageView.create");
        this.t.add("ImageView.destroy");
        VideoView videoView = new VideoView(this.y);
        this.z = videoView;
        videoView.setVisibility(8);
        addView(this.z);
        setClipToPadding(false);
        if (this.f269n) {
            b(c0.b(h0Var.a(), "advanced_viewability"));
        }
    }

    int k() {
        return this.f266k;
    }

    HashMap<Integer, y0> l() {
        return this.f257b;
    }

    HashMap<Integer, a1> m() {
        return this.f256a;
    }

    HashMap<Integer, b1> n() {
        return this.f258c;
    }

    boolean o() {
        return this.v;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 0 && action != 1 && action != 3 && action != 2 && action != 5 && action != 6) {
            return false;
        }
        k b2 = com.adcolony.sdk.a.b();
        com.adcolony.sdk.d c2 = b2.c();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        f1 b3 = c0.b();
        c0.b(b3, "view_id", -1);
        c0.a(b3, "ad_session_id", this.f267l);
        c0.b(b3, "container_x", x);
        c0.b(b3, "container_y", y);
        c0.b(b3, "view_x", x);
        c0.b(b3, "view_y", y);
        c0.b(b3, "id", this.f265j);
        if (action == 0) {
            new h0("AdContainer.on_touch_began", this.f266k, b3).c();
        } else if (action == 1) {
            if (!this.u) {
                b2.a(c2.d().get(this.f267l));
            }
            new h0("AdContainer.on_touch_ended", this.f266k, b3).c();
        } else if (action == 2) {
            new h0("AdContainer.on_touch_moved", this.f266k, b3).c();
        } else if (action == 3) {
            new h0("AdContainer.on_touch_cancelled", this.f266k, b3).c();
        } else if (action == 5) {
            int action2 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            c0.b(b3, "container_x", (int) motionEvent.getX(action2));
            c0.b(b3, "container_y", (int) motionEvent.getY(action2));
            c0.b(b3, "view_x", (int) motionEvent.getX(action2));
            c0.b(b3, "view_y", (int) motionEvent.getY(action2));
            new h0("AdContainer.on_touch_began", this.f266k, b3).c();
        } else if (action == 6) {
            int action3 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            c0.b(b3, "container_x", (int) motionEvent.getX(action3));
            c0.b(b3, "container_y", (int) motionEvent.getY(action3));
            c0.b(b3, "view_x", (int) motionEvent.getX(action3));
            c0.b(b3, "view_y", (int) motionEvent.getY(action3));
            c0.b(b3, "x", (int) motionEvent.getX(action3));
            c0.b(b3, "y", (int) motionEvent.getY(action3));
            if (!this.u) {
                b2.a(c2.d().get(this.f267l));
            }
            new h0("AdContainer.on_touch_ended", this.f266k, b3).c();
        }
        return true;
    }

    boolean p() {
        return this.u;
    }

    boolean q() {
        return this.w;
    }

    a0 a(h0 h0Var) {
        int d2 = c0.d(h0Var.a(), "id");
        a0 a0Var = new a0(this.y, h0Var, d2, this);
        a0Var.a();
        this.f260e.put(Integer.valueOf(d2), a0Var);
        this.f262g.put(Integer.valueOf(d2), a0Var);
        return a0Var;
    }

    View b(h0 h0Var) {
        f1 a2 = h0Var.a();
        int d2 = c0.d(a2, "id");
        if (c0.b(a2, "editable")) {
            u uVar = new u(this.y, h0Var, d2, this);
            uVar.a();
            this.f259d.put(Integer.valueOf(d2), uVar);
            this.f262g.put(Integer.valueOf(d2), uVar);
            this.f261f.put(Integer.valueOf(d2), Boolean.TRUE);
            return uVar;
        }
        if (c0.b(a2, "button")) {
            y0 y0Var = new y0(this.y, R.style.Widget.DeviceDefault.Button, h0Var, d2, this);
            y0Var.a();
            this.f257b.put(Integer.valueOf(d2), y0Var);
            this.f262g.put(Integer.valueOf(d2), y0Var);
            this.f261f.put(Integer.valueOf(d2), Boolean.FALSE);
            return y0Var;
        }
        y0 y0Var2 = new y0(this.y, h0Var, d2, this);
        y0Var2.a();
        this.f257b.put(Integer.valueOf(d2), y0Var2);
        this.f262g.put(Integer.valueOf(d2), y0Var2);
        this.f261f.put(Integer.valueOf(d2), Boolean.FALSE);
        return y0Var2;
    }

    ArrayList<j0> i() {
        return this.f274s;
    }

    int c() {
        return this.f265j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        View view = (View) getParent();
        AdColonyAdView adColonyAdView = com.adcolony.sdk.a.b().c().d().get(this.f267l);
        b1 webView = adColonyAdView == null ? null : adColonyAdView.getWebView();
        Context a2 = com.adcolony.sdk.a.a();
        boolean z2 = true;
        float a3 = g1.a(view, a2, true, z, true, adColonyAdView != null);
        double a4 = a2 == null ? 0.0d : z0.a(z0.a(a2));
        int a5 = z0.a(webView);
        int b2 = z0.b(webView);
        if (a5 == this.f272q && b2 == this.f273r) {
            z2 = false;
        }
        if (z2) {
            this.f272q = a5;
            this.f273r = b2;
            a(a5, b2, webView);
        }
        if (this.f270o != a3 || this.f271p != a4 || z2) {
            a(a3, a4);
        }
        this.f270o = a3;
        this.f271p = a4;
    }

    void c(boolean z) {
        this.u = z;
    }

    HashMap<Integer, View> e() {
        return this.f262g;
    }

    void e(boolean z) {
        this.v = z;
    }

    HashMap<Integer, Boolean> g() {
        return this.f261f;
    }

    HashMap<Integer, a0> h() {
        return this.f260e;
    }

    HashMap<Integer, u> f() {
        return this.f259d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        z0.a(new i(z), 200L);
    }

    int b() {
        return this.f264i;
    }

    void b(int i2) {
        this.f263h = i2;
    }

    private void a(int i2, int i3, b1 b1Var) {
        float s2 = com.adcolony.sdk.a.b().n().s();
        if (b1Var != null) {
            f1 b2 = c0.b();
            c0.b(b2, "app_orientation", z0.d(z0.f()));
            c0.b(b2, "width", (int) (b1Var.getCurrentWidth() / s2));
            c0.b(b2, "height", (int) (b1Var.getCurrentHeight() / s2));
            c0.b(b2, "x", i2);
            c0.b(b2, "y", i3);
            c0.a(b2, "ad_session_id", this.f267l);
            new h0("MRAID.on_size_change", this.f266k, b2).c();
        }
    }

    int d() {
        return this.f263h;
    }

    void d(boolean z) {
        this.w = z;
    }

    private void a(float f2, double d2) {
        f1 b2 = c0.b();
        c0.b(b2, "id", this.f265j);
        c0.a(b2, "ad_session_id", this.f267l);
        c0.a(b2, "exposure", f2);
        c0.a(b2, "volume", d2);
        new h0("AdContainer.on_exposure_change", this.f266k, b2).c();
    }

    String a() {
        return this.f267l;
    }

    void a(int i2) {
        this.f264i = i2;
    }

    void a(AdSession adSession) {
        this.x = adSession;
        a(this.f262g);
    }

    void a(Map map) {
        if (this.x == null || map == null) {
            return;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            a((View) ((Map.Entry) it.next()).getValue(), FriendlyObstructionPurpose.OTHER);
        }
    }

    void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.x;
        if (adSession == null || view == null) {
            return;
        }
        try {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
        } catch (RuntimeException unused) {
        }
    }

    void a(View view) {
        AdSession adSession = this.x;
        if (adSession == null || view == null) {
            return;
        }
        try {
            adSession.removeFriendlyObstruction(view);
        } catch (RuntimeException unused) {
        }
    }

    ArrayList<String> j() {
        return this.t;
    }
}
