package sg.bigo.ads.core.p502e.p503a;

import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import sg.bigo.ads.api.core.C9019o;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p477o.C9108a;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.core.p502e.C9260a;
import sg.bigo.ads.core.p509h.AbstractC9305d;
import sg.bigo.ads.core.p509h.C9306e;

/* renamed from: sg.bigo.ads.core.e.a.b */
/* loaded from: classes4.dex */
public abstract class AbstractC9262b {

    /* renamed from: e */
    protected C9019o f27393e;

    /* renamed from: f */
    protected C9265e f27394f;

    /* renamed from: g */
    final Map<String, String> f27395g;

    /* renamed from: l */
    public CopyOnWriteArrayList<C9264d> f27400l;

    /* renamed from: m */
    public CopyOnWriteArrayList<C9264d> f27401m;

    /* renamed from: n */
    public CopyOnWriteArrayList<C9264d> f27402n;

    /* renamed from: o */
    public CopyOnWriteArrayList<C9264d> f27403o;

    /* renamed from: h */
    public long f27396h = 0;

    /* renamed from: i */
    public long f27397i = 0;

    /* renamed from: j */
    public long f27398j = 0;

    /* renamed from: k */
    public long f27399k = 0;

    /* renamed from: a */
    public CopyOnWriteArrayList<C9264d> f27389a = new CopyOnWriteArrayList<>();

    /* renamed from: b */
    public CopyOnWriteArrayList<C9264d> f27390b = new CopyOnWriteArrayList<>();

    /* renamed from: c */
    public CopyOnWriteArrayList<C9264d> f27391c = new CopyOnWriteArrayList<>();

    /* renamed from: d */
    public CopyOnWriteArrayList<C9264d> f27392d = new CopyOnWriteArrayList<>();

    public AbstractC9262b(C9019o c9019o) {
        this.f27393e = c9019o;
        HashMap hashMap = new HashMap();
        this.f27395g = hashMap;
        this.f27394f = new C9265e(this.f27393e, hashMap);
    }

    /* renamed from: a */
    private void m31208a(final String str, final C9264d c9264d, final boolean z) {
        String str2 = c9264d.f27431b;
        String m31234d = c9264d.m31234d();
        c9264d.m31231a();
        C9260a.m31201a(str, m31234d, str2, this.f27395g, new C9260a.a() { // from class: sg.bigo.ads.core.e.a.b.5
            @Override // sg.bigo.ads.core.p502e.C9260a.a
            /* renamed from: a */
            public final void mo31205a() {
                C9263c.m31218a().m31226b(AbstractC9262b.this.f27394f);
            }

            @Override // sg.bigo.ads.core.p502e.C9260a.a
            /* renamed from: a */
            public final boolean mo31206a(int i2) {
                return AbstractC9262b.this.f27393e.m30240a(i2);
            }

            @Override // sg.bigo.ads.core.p502e.C9260a.a
            /* renamed from: b */
            public final void mo31207b() {
                CopyOnWriteArrayList<C9264d> copyOnWriteArrayList;
                if ("impl_track".equals(str)) {
                    if (z && AbstractC9262b.this.f27400l != null) {
                        copyOnWriteArrayList = AbstractC9262b.this.f27400l;
                        copyOnWriteArrayList.remove(c9264d);
                    }
                } else if ("click_track".equals(str)) {
                    if (z && AbstractC9262b.this.f27401m != null) {
                        copyOnWriteArrayList = AbstractC9262b.this.f27401m;
                        copyOnWriteArrayList.remove(c9264d);
                    }
                } else if ("nurl_track".equals(str)) {
                    if (z && AbstractC9262b.this.f27402n != null) {
                        copyOnWriteArrayList = AbstractC9262b.this.f27402n;
                        copyOnWriteArrayList.remove(c9264d);
                    }
                } else if ("lurl_track".equals(str) && z && AbstractC9262b.this.f27403o != null) {
                    copyOnWriteArrayList = AbstractC9262b.this.f27403o;
                    copyOnWriteArrayList.remove(c9264d);
                }
                C9263c.m31218a().m31226b(AbstractC9262b.this.f27394f);
            }
        });
    }

    /* renamed from: a */
    static /* synthetic */ void m31209a(AbstractC9262b abstractC9262b, final String str, C9264d c9264d) {
        String m31234d = c9264d.m31234d();
        final String str2 = c9264d.f27431b;
        if (TextUtils.isEmpty(m31234d)) {
            return;
        }
        if ("sizmek".equals(str2)) {
            m31234d = m31234d.replaceAll("\\?", "%3f");
        }
        abstractC9262b.m31212a(str, "start", m31234d, str2);
        final C9306e m31353a = C9306e.m31353a(C9025a.f26104a);
        if (m31353a != null) {
            m31353a.setWebViewClient(new AbstractC9305d() { // from class: sg.bigo.ads.core.e.a.b.6
                @Override // sg.bigo.ads.core.p509h.AbstractC9305d
                /* renamed from: a */
                public final void mo29866a(RenderProcessGoneDetail renderProcessGoneDetail) {
                    m31353a.destroy();
                }

                @Override // sg.bigo.ads.core.p509h.AbstractC9305d, android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str3) {
                    super.onPageFinished(webView, str3);
                    AbstractC9262b.this.m31212a(str, "success", str3, str2);
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView, String str3) {
                    return false;
                }
            });
            try {
                if (c9264d.f27430a == 1) {
                    m31353a.loadUrl(m31234d);
                    return;
                }
                if (c9264d.f27430a == 2) {
                    m31353a.loadData(m31234d, "text/html", C7963C.UTF8_NAME);
                }
            } catch (Exception e2) {
                C9252a.m31116a(3002, 10106, e2.getMessage());
            }
        }
    }

    /* renamed from: a */
    public final void m31210a(String str, String str2) {
        Iterator<C9264d> it = this.f27389a.iterator();
        while (it.hasNext()) {
            C9264d next = it.next();
            if (next.m31233c()) {
                next.m31230a(str, str2);
            }
        }
        Iterator<C9264d> it2 = this.f27390b.iterator();
        while (it2.hasNext()) {
            C9264d next2 = it2.next();
            if (next2.m31233c()) {
                next2.m31230a(str, str2);
            }
        }
        Iterator<C9264d> it3 = this.f27391c.iterator();
        while (it3.hasNext()) {
            C9264d next3 = it3.next();
            if (next3.m31233c()) {
                next3.m31230a(str, str2);
            }
        }
        Iterator<C9264d> it4 = this.f27392d.iterator();
        while (it4.hasNext()) {
            C9264d next4 = it4.next();
            if (next4.m31233c()) {
                next4.m31230a(str, str2);
            }
        }
    }

    /* renamed from: a */
    public final void m31211a(String str, String str2, String str3) {
        C9267g m31252a = C9267g.m31252a(this.f27395g, this.f27393e, str, str2, str3);
        m31252a.m31260a(m31252a.f27459a);
    }

    /* renamed from: a */
    final void m31212a(String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap(this.f27395g);
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        hashMap.put(C7198a.h.f17597h, str);
        hashMap.put("track_url", str3);
        hashMap.put("track_name", str4);
        hashMap.put("states", str2);
        hashMap.put("retry", "0");
        if ("impl_track".equals(str)) {
            C9252a.m31126a(hashMap);
        } else if ("click_track".equals(str)) {
            C9252a.m31161b(hashMap);
        }
    }

    /* renamed from: a */
    protected final void m31213a(boolean z) {
        if (C9108a.m30652p()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f27393e.f26087a;
        Iterator<C9264d> it = this.f27389a.iterator();
        while (it.hasNext()) {
            it.next().m31235e();
        }
        if (z2) {
            this.f27396h = currentTimeMillis;
            this.f27400l = new CopyOnWriteArrayList<>();
            Iterator<C9264d> it2 = this.f27389a.iterator();
            while (it2.hasNext()) {
                C9264d next = it2.next();
                if (!z || next.m31231a()) {
                    if (next.m31233c()) {
                        this.f27400l.add(next);
                    }
                }
            }
            if (this.f27400l.size() > 0) {
                this.f27394f.f27450r = this.f27400l;
                this.f27394f.f27442j = currentTimeMillis;
                this.f27394f.f27441i = 0;
                C9263c.m31218a().m31224a(this.f27394f);
            }
        } else {
            C9080a.m30531a(0, 3, "AdTracker", "trackThirdImpression not need retry");
        }
        Iterator<C9264d> it3 = this.f27389a.iterator();
        while (it3.hasNext()) {
            final C9264d next2 = it3.next();
            if (!z || next2.m31231a()) {
                if (next2.m31233c()) {
                    m31208a("impl_track", next2, z2);
                } else {
                    C9060c.m30439a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.b.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractC9262b.m31209a(AbstractC9262b.this, "impl_track", next2);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: b */
    protected final void m31214b(boolean z) {
        if (C9108a.m30652p()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f27393e.f26087a;
        Iterator<C9264d> it = this.f27390b.iterator();
        while (it.hasNext()) {
            it.next().m31235e();
        }
        if (z2) {
            this.f27397i = currentTimeMillis;
            this.f27401m = new CopyOnWriteArrayList<>();
            Iterator<C9264d> it2 = this.f27390b.iterator();
            while (it2.hasNext()) {
                C9264d next = it2.next();
                if (!z || next.m31231a()) {
                    if (next.m31233c()) {
                        this.f27401m.add(next);
                    }
                }
            }
            if (this.f27401m.size() > 0) {
                this.f27394f.f27451s = this.f27401m;
                this.f27394f.f27444l = currentTimeMillis;
                this.f27394f.f27443k = 0;
                C9263c.m31218a().m31224a(this.f27394f);
            }
        } else {
            C9080a.m30531a(0, 3, "AdTracker", "trackThirdClick not need retry");
        }
        Iterator<C9264d> it3 = this.f27390b.iterator();
        while (it3.hasNext()) {
            final C9264d next2 = it3.next();
            if (!z || next2.m31231a()) {
                if (next2.m31233c()) {
                    m31208a("click_track", next2, z2);
                } else {
                    C9060c.m30439a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.b.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractC9262b.m31209a(AbstractC9262b.this, "click_track", next2);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: c */
    protected final void m31215c(boolean z) {
        if (C9108a.m30652p()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f27393e.f26087a;
        Iterator<C9264d> it = this.f27391c.iterator();
        while (it.hasNext()) {
            it.next().m31235e();
        }
        if (z2) {
            this.f27398j = currentTimeMillis;
            this.f27402n = new CopyOnWriteArrayList<>();
            Iterator<C9264d> it2 = this.f27391c.iterator();
            while (it2.hasNext()) {
                C9264d next = it2.next();
                if (!z || next.m31231a()) {
                    if (next.m31233c()) {
                        this.f27402n.add(next);
                    }
                }
            }
            if (this.f27402n.size() > 0) {
                this.f27394f.f27452t = this.f27402n;
                this.f27394f.f27446n = currentTimeMillis;
                this.f27394f.f27445m = 0;
                C9263c.m31218a().m31224a(this.f27394f);
            }
        } else {
            C9080a.m30531a(0, 3, "AdTracker", "trackThirdNUrl not need retry");
        }
        Iterator<C9264d> it3 = this.f27391c.iterator();
        while (it3.hasNext()) {
            final C9264d next2 = it3.next();
            if (!z || next2.m31231a()) {
                if (next2.m31233c()) {
                    m31208a("nurl_track", next2, z2);
                } else {
                    C9060c.m30439a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.b.3
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractC9262b.m31209a(AbstractC9262b.this, "nurl_track", next2);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: d */
    protected final void m31216d(boolean z) {
        if (C9108a.m30652p()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f27393e.f26087a;
        Iterator<C9264d> it = this.f27392d.iterator();
        while (it.hasNext()) {
            it.next().m31235e();
        }
        if (z2) {
            this.f27399k = currentTimeMillis;
            this.f27403o = new CopyOnWriteArrayList<>();
            Iterator<C9264d> it2 = this.f27392d.iterator();
            while (it2.hasNext()) {
                C9264d next = it2.next();
                if (!z || next.m31231a()) {
                    if (next.m31233c()) {
                        this.f27403o.add(next);
                    }
                }
            }
            if (this.f27403o.size() > 0) {
                this.f27394f.f27453u = this.f27403o;
                this.f27394f.f27448p = currentTimeMillis;
                this.f27394f.f27447o = 0;
                C9263c.m31218a().m31224a(this.f27394f);
            }
        } else {
            C9080a.m30531a(0, 3, "AdTracker", "trackThirdLUrl not need retry");
        }
        Iterator<C9264d> it3 = this.f27392d.iterator();
        while (it3.hasNext()) {
            final C9264d next2 = it3.next();
            if (!z || next2.m31231a()) {
                if (next2.m31233c()) {
                    m31208a("lurl_track", next2, z2);
                } else {
                    C9060c.m30439a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.b.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractC9262b.m31209a(AbstractC9262b.this, "lurl_track", next2);
                        }
                    });
                }
            }
        }
    }
}
