package sg.bigo.ads.core.e.a;

import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.core.e.a;

/* loaded from: classes4.dex */
public abstract class b {

    /* renamed from: e, reason: collision with root package name */
    protected o f19529e;

    /* renamed from: f, reason: collision with root package name */
    protected e f19530f;

    /* renamed from: g, reason: collision with root package name */
    final Map<String, String> f19531g;

    /* renamed from: l, reason: collision with root package name */
    public CopyOnWriteArrayList<d> f19536l;

    /* renamed from: m, reason: collision with root package name */
    public CopyOnWriteArrayList<d> f19537m;

    /* renamed from: n, reason: collision with root package name */
    public CopyOnWriteArrayList<d> f19538n;

    /* renamed from: o, reason: collision with root package name */
    public CopyOnWriteArrayList<d> f19539o;

    /* renamed from: h, reason: collision with root package name */
    public long f19532h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f19533i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f19534j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f19535k = 0;

    /* renamed from: a, reason: collision with root package name */
    public CopyOnWriteArrayList<d> f19525a = new CopyOnWriteArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    public CopyOnWriteArrayList<d> f19526b = new CopyOnWriteArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    public CopyOnWriteArrayList<d> f19527c = new CopyOnWriteArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    public CopyOnWriteArrayList<d> f19528d = new CopyOnWriteArrayList<>();

    public b(o oVar) {
        this.f19529e = oVar;
        HashMap hashMap = new HashMap();
        this.f19531g = hashMap;
        this.f19530f = new e(this.f19529e, hashMap);
    }

    private void a(final String str, final d dVar, final boolean z) {
        String str2 = dVar.f19567b;
        String d2 = dVar.d();
        dVar.a();
        sg.bigo.ads.core.e.a.a(str, d2, str2, this.f19531g, new a.InterfaceC0365a() { // from class: sg.bigo.ads.core.e.a.b.5
            @Override // sg.bigo.ads.core.e.a.InterfaceC0365a
            public final void a() {
                c.a().b(b.this.f19530f);
            }

            @Override // sg.bigo.ads.core.e.a.InterfaceC0365a
            public final boolean a(int i2) {
                return b.this.f19529e.a(i2);
            }

            @Override // sg.bigo.ads.core.e.a.InterfaceC0365a
            public final void b() {
                CopyOnWriteArrayList<d> copyOnWriteArrayList;
                if ("impl_track".equals(str)) {
                    if (z && b.this.f19536l != null) {
                        copyOnWriteArrayList = b.this.f19536l;
                        copyOnWriteArrayList.remove(dVar);
                    }
                } else if ("click_track".equals(str)) {
                    if (z && b.this.f19537m != null) {
                        copyOnWriteArrayList = b.this.f19537m;
                        copyOnWriteArrayList.remove(dVar);
                    }
                } else if ("nurl_track".equals(str)) {
                    if (z && b.this.f19538n != null) {
                        copyOnWriteArrayList = b.this.f19538n;
                        copyOnWriteArrayList.remove(dVar);
                    }
                } else if ("lurl_track".equals(str) && z && b.this.f19539o != null) {
                    copyOnWriteArrayList = b.this.f19539o;
                    copyOnWriteArrayList.remove(dVar);
                }
                c.a().b(b.this.f19530f);
            }
        });
    }

    static /* synthetic */ void a(b bVar, final String str, d dVar) {
        String d2 = dVar.d();
        final String str2 = dVar.f19567b;
        if (TextUtils.isEmpty(d2)) {
            return;
        }
        if ("sizmek".equals(str2)) {
            d2 = d2.replaceAll("\\?", "%3f");
        }
        bVar.a(str, "start", d2, str2);
        final sg.bigo.ads.core.h.e a2 = sg.bigo.ads.core.h.e.a(sg.bigo.ads.common.b.a.f18332a);
        if (a2 != null) {
            a2.setWebViewClient(new sg.bigo.ads.core.h.d() { // from class: sg.bigo.ads.core.e.a.b.6
                @Override // sg.bigo.ads.core.h.d
                public final void a(RenderProcessGoneDetail renderProcessGoneDetail) {
                    a2.destroy();
                }

                @Override // sg.bigo.ads.core.h.d, android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str3) {
                    super.onPageFinished(webView, str3);
                    b.this.a(str, "success", str3, str2);
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView, String str3) {
                    return false;
                }
            });
            try {
                if (dVar.f19566a == 1) {
                    a2.loadUrl(d2);
                    return;
                }
                if (dVar.f19566a == 2) {
                    a2.loadData(d2, "text/html", C.UTF8_NAME);
                }
            } catch (Exception e2) {
                sg.bigo.ads.core.d.a.a(3002, 10106, e2.getMessage());
            }
        }
    }

    public final void a(String str, String str2) {
        Iterator<d> it = this.f19525a.iterator();
        while (it.hasNext()) {
            d next = it.next();
            if (next.c()) {
                next.a(str, str2);
            }
        }
        Iterator<d> it2 = this.f19526b.iterator();
        while (it2.hasNext()) {
            d next2 = it2.next();
            if (next2.c()) {
                next2.a(str, str2);
            }
        }
        Iterator<d> it3 = this.f19527c.iterator();
        while (it3.hasNext()) {
            d next3 = it3.next();
            if (next3.c()) {
                next3.a(str, str2);
            }
        }
        Iterator<d> it4 = this.f19528d.iterator();
        while (it4.hasNext()) {
            d next4 = it4.next();
            if (next4.c()) {
                next4.a(str, str2);
            }
        }
    }

    public final void a(String str, String str2, String str3) {
        g a2 = g.a(this.f19531g, this.f19529e, str, str2, str3);
        a2.a(a2.f19593a);
    }

    final void a(String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap(this.f19531g);
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        hashMap.put(a.h.f11160h, str);
        hashMap.put("track_url", str3);
        hashMap.put("track_name", str4);
        hashMap.put("states", str2);
        hashMap.put("retry", "0");
        if ("impl_track".equals(str)) {
            sg.bigo.ads.core.d.a.a(hashMap);
        } else if ("click_track".equals(str)) {
            sg.bigo.ads.core.d.a.b(hashMap);
        }
    }

    protected final void a(boolean z) {
        if (sg.bigo.ads.common.o.a.p()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f19529e.f18315a;
        Iterator<d> it = this.f19525a.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        if (z2) {
            this.f19532h = currentTimeMillis;
            this.f19536l = new CopyOnWriteArrayList<>();
            Iterator<d> it2 = this.f19525a.iterator();
            while (it2.hasNext()) {
                d next = it2.next();
                if (!z || next.a()) {
                    if (next.c()) {
                        this.f19536l.add(next);
                    }
                }
            }
            if (this.f19536l.size() > 0) {
                this.f19530f.f19586r = this.f19536l;
                this.f19530f.f19578j = currentTimeMillis;
                this.f19530f.f19577i = 0;
                c.a().a(this.f19530f);
            }
        } else {
            sg.bigo.ads.common.k.a.a(0, 3, "AdTracker", "trackThirdImpression not need retry");
        }
        Iterator<d> it3 = this.f19525a.iterator();
        while (it3.hasNext()) {
            final d next2 = it3.next();
            if (!z || next2.a()) {
                if (next2.c()) {
                    a("impl_track", next2, z2);
                } else {
                    sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.b.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.a(b.this, "impl_track", next2);
                        }
                    });
                }
            }
        }
    }

    protected final void b(boolean z) {
        if (sg.bigo.ads.common.o.a.p()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f19529e.f18315a;
        Iterator<d> it = this.f19526b.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        if (z2) {
            this.f19533i = currentTimeMillis;
            this.f19537m = new CopyOnWriteArrayList<>();
            Iterator<d> it2 = this.f19526b.iterator();
            while (it2.hasNext()) {
                d next = it2.next();
                if (!z || next.a()) {
                    if (next.c()) {
                        this.f19537m.add(next);
                    }
                }
            }
            if (this.f19537m.size() > 0) {
                this.f19530f.f19587s = this.f19537m;
                this.f19530f.f19580l = currentTimeMillis;
                this.f19530f.f19579k = 0;
                c.a().a(this.f19530f);
            }
        } else {
            sg.bigo.ads.common.k.a.a(0, 3, "AdTracker", "trackThirdClick not need retry");
        }
        Iterator<d> it3 = this.f19526b.iterator();
        while (it3.hasNext()) {
            final d next2 = it3.next();
            if (!z || next2.a()) {
                if (next2.c()) {
                    a("click_track", next2, z2);
                } else {
                    sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.b.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.a(b.this, "click_track", next2);
                        }
                    });
                }
            }
        }
    }

    protected final void c(boolean z) {
        if (sg.bigo.ads.common.o.a.p()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f19529e.f18315a;
        Iterator<d> it = this.f19527c.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        if (z2) {
            this.f19534j = currentTimeMillis;
            this.f19538n = new CopyOnWriteArrayList<>();
            Iterator<d> it2 = this.f19527c.iterator();
            while (it2.hasNext()) {
                d next = it2.next();
                if (!z || next.a()) {
                    if (next.c()) {
                        this.f19538n.add(next);
                    }
                }
            }
            if (this.f19538n.size() > 0) {
                this.f19530f.t = this.f19538n;
                this.f19530f.f19582n = currentTimeMillis;
                this.f19530f.f19581m = 0;
                c.a().a(this.f19530f);
            }
        } else {
            sg.bigo.ads.common.k.a.a(0, 3, "AdTracker", "trackThirdNUrl not need retry");
        }
        Iterator<d> it3 = this.f19527c.iterator();
        while (it3.hasNext()) {
            final d next2 = it3.next();
            if (!z || next2.a()) {
                if (next2.c()) {
                    a("nurl_track", next2, z2);
                } else {
                    sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.b.3
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.a(b.this, "nurl_track", next2);
                        }
                    });
                }
            }
        }
    }

    protected final void d(boolean z) {
        if (sg.bigo.ads.common.o.a.p()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f19529e.f18315a;
        Iterator<d> it = this.f19528d.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        if (z2) {
            this.f19535k = currentTimeMillis;
            this.f19539o = new CopyOnWriteArrayList<>();
            Iterator<d> it2 = this.f19528d.iterator();
            while (it2.hasNext()) {
                d next = it2.next();
                if (!z || next.a()) {
                    if (next.c()) {
                        this.f19539o.add(next);
                    }
                }
            }
            if (this.f19539o.size() > 0) {
                this.f19530f.u = this.f19539o;
                this.f19530f.f19584p = currentTimeMillis;
                this.f19530f.f19583o = 0;
                c.a().a(this.f19530f);
            }
        } else {
            sg.bigo.ads.common.k.a.a(0, 3, "AdTracker", "trackThirdLUrl not need retry");
        }
        Iterator<d> it3 = this.f19528d.iterator();
        while (it3.hasNext()) {
            final d next2 = it3.next();
            if (!z || next2.a()) {
                if (next2.c()) {
                    a("lurl_track", next2, z2);
                } else {
                    sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.b.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.a(b.this, "lurl_track", next2);
                        }
                    });
                }
            }
        }
    }
}
