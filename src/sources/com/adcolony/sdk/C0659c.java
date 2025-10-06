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
import com.adcolony.sdk.C0666e0;
import com.iab.omid.library.adcolony.adsession.AdSession;
import com.iab.omid.library.adcolony.adsession.FriendlyObstructionPurpose;
import com.ironsource.sdk.constants.C7198a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.adcolony.sdk.c */
/* loaded from: classes.dex */
class C0659c extends FrameLayout {

    /* renamed from: a */
    private HashMap<Integer, TextureViewSurfaceTextureListenerC0655a1> f335a;

    /* renamed from: b */
    private HashMap<Integer, C0709y0> f336b;

    /* renamed from: c */
    private HashMap<Integer, C0658b1> f337c;

    /* renamed from: d */
    private HashMap<Integer, C0700u> f338d;

    /* renamed from: e */
    private HashMap<Integer, C0654a0> f339e;

    /* renamed from: f */
    private HashMap<Integer, Boolean> f340f;

    /* renamed from: g */
    private HashMap<Integer, View> f341g;

    /* renamed from: h */
    private int f342h;

    /* renamed from: i */
    private int f343i;

    /* renamed from: j */
    private int f344j;

    /* renamed from: k */
    private int f345k;

    /* renamed from: l */
    private String f346l;

    /* renamed from: m */
    boolean f347m;

    /* renamed from: n */
    boolean f348n;

    /* renamed from: o */
    private float f349o;

    /* renamed from: p */
    private double f350p;

    /* renamed from: q */
    private int f351q;

    /* renamed from: r */
    private int f352r;

    /* renamed from: s */
    private ArrayList<InterfaceC0679j0> f353s;

    /* renamed from: t */
    private ArrayList<String> f354t;

    /* renamed from: u */
    private boolean f355u;

    /* renamed from: v */
    private boolean f356v;

    /* renamed from: w */
    private boolean f357w;

    /* renamed from: x */
    private AdSession f358x;

    /* renamed from: y */
    Context f359y;

    /* renamed from: z */
    VideoView f360z;

    /* renamed from: com.adcolony.sdk.c$a */
    class a implements InterfaceC0679j0 {
        a() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0659c.this.m297i(c0675h0)) {
                C0659c c0659c = C0659c.this;
                c0659c.m275a(c0659c.m282c(c0675h0), FriendlyObstructionPurpose.OTHER);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.c$b */
    class b implements InterfaceC0679j0 {
        b() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0659c.this.m297i(c0675h0)) {
                C0659c.this.m293g(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.c$c */
    class c implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.c$c$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f364a;

            a(C0675h0 c0675h0) {
                this.f364a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0659c c0659c = C0659c.this;
                c0659c.m275a(c0659c.m285d(this.f364a), FriendlyObstructionPurpose.OTHER);
            }
        }

        c() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0659c.this.m297i(c0675h0)) {
                C0711z0.m1071b(new a(c0675h0));
            }
        }
    }

    /* renamed from: com.adcolony.sdk.c$d */
    class d implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.c$d$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f367a;

            a(C0675h0 c0675h0) {
                this.f367a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0659c.this.m295h(this.f367a);
            }
        }

        d() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0659c.this.m297i(c0675h0)) {
                C0711z0.m1071b(new a(c0675h0));
            }
        }
    }

    /* renamed from: com.adcolony.sdk.c$e */
    class e implements InterfaceC0679j0 {
        e() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0659c.this.m297i(c0675h0)) {
                C0659c c0659c = C0659c.this;
                c0659c.m275a(c0659c.m279b(c0675h0), FriendlyObstructionPurpose.OTHER);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.c$f */
    class f implements InterfaceC0679j0 {
        f() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0659c.this.m297i(c0675h0)) {
                C0659c.this.m291f(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.c$g */
    class g implements InterfaceC0679j0 {
        g() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0659c.this.m297i(c0675h0)) {
                C0659c c0659c = C0659c.this;
                c0659c.m275a(c0659c.m271a(c0675h0), FriendlyObstructionPurpose.OTHER);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.c$h */
    class h implements InterfaceC0679j0 {
        h() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0659c.this.m297i(c0675h0)) {
                C0659c.this.m289e(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.c$i */
    class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f373a;

        i(boolean z) {
            this.f373a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0659c c0659c = C0659c.this;
            if (c0659c.f347m) {
                return;
            }
            c0659c.m268a(this.f373a);
            C0659c.this.m270b(this.f373a);
        }
    }

    C0659c(Context context, String str) {
        super(context);
        this.f349o = 0.0f;
        this.f350p = 0.0d;
        this.f351q = 0;
        this.f352r = 0;
        this.f359y = context;
        this.f346l = str;
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
    }

    /* renamed from: c */
    TextureViewSurfaceTextureListenerC0655a1 m282c(C0675h0 c0675h0) {
        int m333d = C0660c0.m333d(c0675h0.m537a(), "id");
        TextureViewSurfaceTextureListenerC0655a1 textureViewSurfaceTextureListenerC0655a1 = new TextureViewSurfaceTextureListenerC0655a1(this.f359y, c0675h0, m333d, this);
        textureViewSurfaceTextureListenerC0655a1.m223d();
        this.f335a.put(Integer.valueOf(m333d), textureViewSurfaceTextureListenerC0655a1);
        this.f341g.put(Integer.valueOf(m333d), textureViewSurfaceTextureListenerC0655a1);
        return textureViewSurfaceTextureListenerC0655a1;
    }

    /* renamed from: d */
    C0658b1 m285d(C0675h0 c0675h0) {
        C0661c1 m237a;
        C0670f1 m537a = c0675h0.m537a();
        int m333d = C0660c0.m333d(m537a, "id");
        boolean m326b = C0660c0.m326b(m537a, "is_module");
        C0680k m159b = C0653a.m159b();
        if (m326b) {
            m237a = m159b.m622B().get(Integer.valueOf(C0660c0.m333d(m537a, "module_id")));
            if (m237a == null) {
                new C0666e0.a().m427a("Module WebView created with invalid id").m428a(C0666e0.f463h);
                return null;
            }
            m237a.m252b(c0675h0, m333d, this);
        } else {
            try {
                m237a = C0658b1.m237a(this.f359y, c0675h0, m333d, this);
            } catch (RuntimeException e2) {
                new C0666e0.a().m427a(e2.toString() + ": during WebView initialization.").m427a(" Disabling AdColony.").m428a(C0666e0.f463h);
                AdColony.disable();
                return null;
            }
        }
        this.f337c.put(Integer.valueOf(m333d), m237a);
        this.f341g.put(Integer.valueOf(m333d), m237a);
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m327b(m323b, "module_id", m237a.getWebViewModuleId());
        if (m237a instanceof C0683l0) {
            C0660c0.m327b(m323b, "mraid_module_id", ((C0683l0) m237a).getAdcModuleId());
        }
        c0675h0.m538a(m323b).m541c();
        return m237a;
    }

    /* renamed from: e */
    boolean m289e(C0675h0 c0675h0) {
        int m333d = C0660c0.m333d(c0675h0.m537a(), "id");
        View remove = this.f341g.remove(Integer.valueOf(m333d));
        C0654a0 remove2 = this.f339e.remove(Integer.valueOf(m333d));
        if (remove != null && remove2 != null) {
            removeView(remove2);
            return true;
        }
        C0653a.m159b().m647c().m403a(c0675h0.m539b(), "" + m333d);
        return false;
    }

    /* renamed from: f */
    boolean m291f(C0675h0 c0675h0) {
        int m333d = C0660c0.m333d(c0675h0.m537a(), "id");
        View remove = this.f341g.remove(Integer.valueOf(m333d));
        C0709y0 remove2 = this.f340f.remove(Integer.valueOf(m333d)).booleanValue() ? this.f338d.remove(Integer.valueOf(m333d)) : this.f336b.remove(Integer.valueOf(m333d));
        if (remove != null && remove2 != null) {
            removeView(remove2);
            return true;
        }
        C0653a.m159b().m647c().m403a(c0675h0.m539b(), "" + m333d);
        return false;
    }

    /* renamed from: g */
    boolean m293g(C0675h0 c0675h0) {
        int m333d = C0660c0.m333d(c0675h0.m537a(), "id");
        View remove = this.f341g.remove(Integer.valueOf(m333d));
        TextureViewSurfaceTextureListenerC0655a1 remove2 = this.f335a.remove(Integer.valueOf(m333d));
        if (remove != null && remove2 != null) {
            if (remove2.m222c()) {
                remove2.m228j();
            }
            remove2.m220a();
            removeView(remove2);
            return true;
        }
        C0653a.m159b().m647c().m403a(c0675h0.m539b(), "" + m333d);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    boolean m295h(C0675h0 c0675h0) {
        int m333d = C0660c0.m333d(c0675h0.m537a(), "id");
        C0680k m159b = C0653a.m159b();
        View remove = this.f341g.remove(Integer.valueOf(m333d));
        C0658b1 remove2 = this.f337c.remove(Integer.valueOf(m333d));
        if (remove2 != 0 && remove != null) {
            if (remove2 instanceof InterfaceC0681k0) {
                m159b.m667r().m559b((InterfaceC0681k0) remove2);
            }
            removeView(remove2);
            return true;
        }
        m159b.m647c().m403a(c0675h0.m539b(), "" + m333d);
        return false;
    }

    /* renamed from: i */
    boolean m297i(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        return C0660c0.m333d(m537a, "container_id") == this.f344j && C0660c0.m337h(m537a, "ad_session_id").equals(this.f346l);
    }

    /* renamed from: j */
    void m299j(C0675h0 c0675h0) {
        this.f335a = new HashMap<>();
        this.f336b = new HashMap<>();
        this.f337c = new HashMap<>();
        this.f338d = new HashMap<>();
        this.f339e = new HashMap<>();
        this.f340f = new HashMap<>();
        this.f341g = new HashMap<>();
        this.f353s = new ArrayList<>();
        this.f354t = new ArrayList<>();
        C0670f1 m537a = c0675h0.m537a();
        if (C0660c0.m326b(m537a, C7198a.h.f17577T)) {
            setBackgroundColor(0);
        }
        this.f344j = C0660c0.m333d(m537a, "id");
        this.f342h = C0660c0.m333d(m537a, "width");
        this.f343i = C0660c0.m333d(m537a, "height");
        this.f345k = C0660c0.m333d(m537a, "module_id");
        this.f348n = C0660c0.m326b(m537a, "viewability_enabled");
        this.f355u = this.f344j == 1;
        C0680k m159b = C0653a.m159b();
        if (this.f342h == 0 && this.f343i == 0) {
            Rect m851x = this.f357w ? m159b.m663n().m851x() : m159b.m663n().m850w();
            this.f342h = m851x.width();
            this.f343i = m851x.height();
        } else {
            setLayoutParams(new FrameLayout.LayoutParams(this.f342h, this.f343i));
        }
        this.f353s.add(C0653a.m153a("VideoView.create", (InterfaceC0679j0) new a(), true));
        this.f353s.add(C0653a.m153a("VideoView.destroy", (InterfaceC0679j0) new b(), true));
        this.f353s.add(C0653a.m153a("WebView.create", (InterfaceC0679j0) new c(), true));
        this.f353s.add(C0653a.m153a("WebView.destroy", (InterfaceC0679j0) new d(), true));
        this.f353s.add(C0653a.m153a("TextView.create", (InterfaceC0679j0) new e(), true));
        this.f353s.add(C0653a.m153a("TextView.destroy", (InterfaceC0679j0) new f(), true));
        this.f353s.add(C0653a.m153a("ImageView.create", (InterfaceC0679j0) new g(), true));
        this.f353s.add(C0653a.m153a("ImageView.destroy", (InterfaceC0679j0) new h(), true));
        this.f354t.add("VideoView.create");
        this.f354t.add("VideoView.destroy");
        this.f354t.add("WebView.create");
        this.f354t.add("WebView.destroy");
        this.f354t.add("TextView.create");
        this.f354t.add("TextView.destroy");
        this.f354t.add("ImageView.create");
        this.f354t.add("ImageView.destroy");
        VideoView videoView = new VideoView(this.f359y);
        this.f360z = videoView;
        videoView.setVisibility(8);
        addView(this.f360z);
        setClipToPadding(false);
        if (this.f348n) {
            m270b(C0660c0.m326b(c0675h0.m537a(), "advanced_viewability"));
        }
    }

    /* renamed from: k */
    int m300k() {
        return this.f345k;
    }

    /* renamed from: l */
    HashMap<Integer, C0709y0> m301l() {
        return this.f336b;
    }

    /* renamed from: m */
    HashMap<Integer, TextureViewSurfaceTextureListenerC0655a1> m302m() {
        return this.f335a;
    }

    /* renamed from: n */
    HashMap<Integer, C0658b1> m303n() {
        return this.f337c;
    }

    /* renamed from: o */
    boolean m304o() {
        return this.f356v;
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
        C0680k m159b = C0653a.m159b();
        C0662d m647c = m159b.m647c();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m327b(m323b, "view_id", -1);
        C0660c0.m320a(m323b, "ad_session_id", this.f346l);
        C0660c0.m327b(m323b, "container_x", x);
        C0660c0.m327b(m323b, "container_y", y);
        C0660c0.m327b(m323b, "view_x", x);
        C0660c0.m327b(m323b, "view_y", y);
        C0660c0.m327b(m323b, "id", this.f344j);
        if (action == 0) {
            new C0675h0("AdContainer.on_touch_began", this.f345k, m323b).m541c();
        } else if (action == 1) {
            if (!this.f355u) {
                m159b.m637a(m647c.m409d().get(this.f346l));
            }
            new C0675h0("AdContainer.on_touch_ended", this.f345k, m323b).m541c();
        } else if (action == 2) {
            new C0675h0("AdContainer.on_touch_moved", this.f345k, m323b).m541c();
        } else if (action == 3) {
            new C0675h0("AdContainer.on_touch_cancelled", this.f345k, m323b).m541c();
        } else if (action == 5) {
            int action2 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            C0660c0.m327b(m323b, "container_x", (int) motionEvent.getX(action2));
            C0660c0.m327b(m323b, "container_y", (int) motionEvent.getY(action2));
            C0660c0.m327b(m323b, "view_x", (int) motionEvent.getX(action2));
            C0660c0.m327b(m323b, "view_y", (int) motionEvent.getY(action2));
            new C0675h0("AdContainer.on_touch_began", this.f345k, m323b).m541c();
        } else if (action == 6) {
            int action3 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            C0660c0.m327b(m323b, "container_x", (int) motionEvent.getX(action3));
            C0660c0.m327b(m323b, "container_y", (int) motionEvent.getY(action3));
            C0660c0.m327b(m323b, "view_x", (int) motionEvent.getX(action3));
            C0660c0.m327b(m323b, "view_y", (int) motionEvent.getY(action3));
            C0660c0.m327b(m323b, "x", (int) motionEvent.getX(action3));
            C0660c0.m327b(m323b, "y", (int) motionEvent.getY(action3));
            if (!this.f355u) {
                m159b.m637a(m647c.m409d().get(this.f346l));
            }
            new C0675h0("AdContainer.on_touch_ended", this.f345k, m323b).m541c();
        }
        return true;
    }

    /* renamed from: p */
    boolean m305p() {
        return this.f355u;
    }

    /* renamed from: q */
    boolean m306q() {
        return this.f357w;
    }

    /* renamed from: a */
    C0654a0 m271a(C0675h0 c0675h0) {
        int m333d = C0660c0.m333d(c0675h0.m537a(), "id");
        C0654a0 c0654a0 = new C0654a0(this.f359y, c0675h0, m333d, this);
        c0654a0.m173a();
        this.f339e.put(Integer.valueOf(m333d), c0654a0);
        this.f341g.put(Integer.valueOf(m333d), c0654a0);
        return c0654a0;
    }

    /* renamed from: b */
    View m279b(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        int m333d = C0660c0.m333d(m537a, "id");
        if (C0660c0.m326b(m537a, "editable")) {
            C0700u c0700u = new C0700u(this.f359y, c0675h0, m333d, this);
            c0700u.m918a();
            this.f338d.put(Integer.valueOf(m333d), c0700u);
            this.f341g.put(Integer.valueOf(m333d), c0700u);
            this.f340f.put(Integer.valueOf(m333d), Boolean.TRUE);
            return c0700u;
        }
        if (C0660c0.m326b(m537a, "button")) {
            C0709y0 c0709y0 = new C0709y0(this.f359y, R.style.Widget.DeviceDefault.Button, c0675h0, m333d, this);
            c0709y0.m1018a();
            this.f336b.put(Integer.valueOf(m333d), c0709y0);
            this.f341g.put(Integer.valueOf(m333d), c0709y0);
            this.f340f.put(Integer.valueOf(m333d), Boolean.FALSE);
            return c0709y0;
        }
        C0709y0 c0709y02 = new C0709y0(this.f359y, c0675h0, m333d, this);
        c0709y02.m1018a();
        this.f336b.put(Integer.valueOf(m333d), c0709y02);
        this.f341g.put(Integer.valueOf(m333d), c0709y02);
        this.f340f.put(Integer.valueOf(m333d), Boolean.FALSE);
        return c0709y02;
    }

    /* renamed from: i */
    ArrayList<InterfaceC0679j0> m296i() {
        return this.f353s;
    }

    /* renamed from: c */
    int m281c() {
        return this.f344j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m268a(boolean z) {
        View view = (View) getParent();
        AdColonyAdView adColonyAdView = C0653a.m159b().m647c().m409d().get(this.f346l);
        C0658b1 webView = adColonyAdView == null ? null : adColonyAdView.getWebView();
        Context m152a = C0653a.m152a();
        boolean z2 = true;
        float m526a = C0673g1.m526a(view, m152a, true, z, true, adColonyAdView != null);
        double m1039a = m152a == null ? 0.0d : C0711z0.m1039a(C0711z0.m1044a(m152a));
        int m1042a = C0711z0.m1042a(webView);
        int m1061b = C0711z0.m1061b(webView);
        if (m1042a == this.f351q && m1061b == this.f352r) {
            z2 = false;
        }
        if (z2) {
            this.f351q = m1042a;
            this.f352r = m1061b;
            m266a(m1042a, m1061b, webView);
        }
        if (this.f349o != m526a || this.f350p != m1039a || z2) {
            m265a(m526a, m1039a);
        }
        this.f349o = m526a;
        this.f350p = m1039a;
    }

    /* renamed from: c */
    void m283c(boolean z) {
        this.f355u = z;
    }

    /* renamed from: e */
    HashMap<Integer, View> m287e() {
        return this.f341g;
    }

    /* renamed from: e */
    void m288e(boolean z) {
        this.f356v = z;
    }

    /* renamed from: g */
    HashMap<Integer, Boolean> m292g() {
        return this.f340f;
    }

    /* renamed from: h */
    HashMap<Integer, C0654a0> m294h() {
        return this.f339e;
    }

    /* renamed from: f */
    HashMap<Integer, C0700u> m290f() {
        return this.f338d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m270b(boolean z) {
        C0711z0.m1056a(new i(z), 200L);
    }

    /* renamed from: b */
    int m278b() {
        return this.f343i;
    }

    /* renamed from: b */
    void m280b(int i2) {
        this.f342h = i2;
    }

    /* renamed from: a */
    private void m266a(int i2, int i3, C0658b1 c0658b1) {
        float m846s = C0653a.m159b().m663n().m846s();
        if (c0658b1 != null) {
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m327b(m323b, "app_orientation", C0711z0.m1078d(C0711z0.m1085f()));
            C0660c0.m327b(m323b, "width", (int) (c0658b1.getCurrentWidth() / m846s));
            C0660c0.m327b(m323b, "height", (int) (c0658b1.getCurrentHeight() / m846s));
            C0660c0.m327b(m323b, "x", i2);
            C0660c0.m327b(m323b, "y", i3);
            C0660c0.m320a(m323b, "ad_session_id", this.f346l);
            new C0675h0("MRAID.on_size_change", this.f345k, m323b).m541c();
        }
    }

    /* renamed from: d */
    int m284d() {
        return this.f342h;
    }

    /* renamed from: d */
    void m286d(boolean z) {
        this.f357w = z;
    }

    /* renamed from: a */
    private void m265a(float f2, double d2) {
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m327b(m323b, "id", this.f344j);
        C0660c0.m320a(m323b, "ad_session_id", this.f346l);
        C0660c0.m317a(m323b, "exposure", f2);
        C0660c0.m317a(m323b, "volume", d2);
        new C0675h0("AdContainer.on_exposure_change", this.f345k, m323b).m541c();
    }

    /* renamed from: a */
    String m272a() {
        return this.f346l;
    }

    /* renamed from: a */
    void m273a(int i2) {
        this.f343i = i2;
    }

    /* renamed from: a */
    void m276a(AdSession adSession) {
        this.f358x = adSession;
        m277a(this.f341g);
    }

    /* renamed from: a */
    void m277a(Map map) {
        if (this.f358x == null || map == null) {
            return;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            m275a((View) ((Map.Entry) it.next()).getValue(), FriendlyObstructionPurpose.OTHER);
        }
    }

    /* renamed from: a */
    void m275a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.f358x;
        if (adSession == null || view == null) {
            return;
        }
        try {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
        } catch (RuntimeException unused) {
        }
    }

    /* renamed from: a */
    void m274a(View view) {
        AdSession adSession = this.f358x;
        if (adSession == null || view == null) {
            return;
        }
        try {
            adSession.removeFriendlyObstruction(view);
        } catch (RuntimeException unused) {
        }
    }

    /* renamed from: j */
    ArrayList<String> m298j() {
        return this.f354t;
    }
}
