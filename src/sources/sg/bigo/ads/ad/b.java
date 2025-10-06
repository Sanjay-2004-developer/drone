package sg.bigo.ads.ad;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Point;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import sg.bigo.ads.ad.a;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdActivity;
import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.api.core.d;
import sg.bigo.ads.api.core.e;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.api.core.l;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.b.c;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.controller.g.a;
import sg.bigo.ads.core.a.f;
import sg.bigo.ads.core.a.m;
import sg.bigo.ads.core.a.n;

/* loaded from: classes4.dex */
public abstract class b<T extends Ad> implements Ad, l, c.a {

    /* renamed from: a, reason: collision with root package name */
    protected AdInteractionListener f17601a;

    /* renamed from: b, reason: collision with root package name */
    public g f17602b;

    /* renamed from: c, reason: collision with root package name */
    protected View f17603c;

    /* renamed from: d, reason: collision with root package name */
    public sg.bigo.ads.core.e.a.a f17604d;

    /* renamed from: e, reason: collision with root package name */
    protected b f17605e;

    /* renamed from: j, reason: collision with root package name */
    public sg.bigo.ads.controller.g.a f17610j;

    /* renamed from: o, reason: collision with root package name */
    private long f17615o;

    /* renamed from: p, reason: collision with root package name */
    private long f17616p;

    /* renamed from: q, reason: collision with root package name */
    private long f17617q;

    /* renamed from: r, reason: collision with root package name */
    private AdBid f17618r;

    /* renamed from: f, reason: collision with root package name */
    public boolean f17606f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f17607g = false;

    /* renamed from: l, reason: collision with root package name */
    private boolean f17612l = false;

    /* renamed from: m, reason: collision with root package name */
    private boolean f17613m = false;

    /* renamed from: n, reason: collision with root package name */
    private boolean f17614n = false;

    /* renamed from: h, reason: collision with root package name */
    boolean f17608h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f17609i = false;

    /* renamed from: k, reason: collision with root package name */
    public int f17611k = -1;

    /* renamed from: s, reason: collision with root package name */
    private final Map<String, Object> f17619s = new HashMap();
    private boolean t = false;

    public interface a<T extends Ad> {
        void a(T t);

        void a(T t, int i2, int i3, String str);

        void a(T t, int i2, int i3, String str, boolean z);
    }

    /* renamed from: sg.bigo.ads.ad.b$b, reason: collision with other inner class name */
    public interface InterfaceC0327b {
        void a();

        void a(d dVar);
    }

    public b(g gVar) {
        this.f17602b = gVar;
        q();
    }

    private m a(String str, int i2, int i3) {
        sg.bigo.ads.api.core.c cVar = this.f17602b.f18298a;
        m mVar = new m(str, i2, i3);
        mVar.f19364e = System.currentTimeMillis();
        mVar.f19369j = cVar.v();
        mVar.f19370k = cVar.o();
        mVar.f19371l = cVar.s();
        return mVar;
    }

    private void a(String str) {
        g gVar = this.f17602b;
        Map<String, Object> a2 = sg.bigo.ads.core.b.a.a(str, gVar, Integer.valueOf(gVar.f18298a.Y()), (String) null, (String) null);
        str.hashCode();
        if (str.equals("impression") || str.equals("clicked")) {
            a2.put("ad_size", e());
            a2.put("show_proportion", b("show_proportion", ""));
            a2.put("render_style", b("render_style", 0));
        }
        sg.bigo.ads.core.b.b.a().a(str, a2);
    }

    private void a(String str, int i2) {
        f fVar;
        sg.bigo.ads.api.core.c cVar = this.f17602b.f18298a;
        String f2 = cVar.K().f();
        if (TextUtils.isEmpty(f2)) {
            return;
        }
        boolean z = true;
        if (!this.t) {
            this.t = true;
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                m a2 = a(f2, 1, 2);
                a2.f19363d = 2;
                a2.f19365f = i2 == 1 ? 1 : 0;
                arrayList.add(a2);
            }
            if (i2 != 1 && cVar.a(2)) {
                m a3 = a(f2, 1, 3);
                a3.f19363d = 3;
                a3.f19365f = i2 == 4 ? 1 : 0;
                arrayList.add(a3);
            }
            if (!arrayList.isEmpty()) {
                n.a().a(arrayList);
            }
        }
        if ((i2 != 1 || sg.bigo.ads.core.landing.a.a(str)) && i2 != 4) {
            z = false;
        }
        long P = cVar.P();
        if (z || P <= 0) {
            return;
        }
        m a4 = a(f2, 0, 4);
        fVar = f.a.f19313a;
        fVar.a(a4, P);
    }

    private void c(Point point, int i2, int i3, e eVar) {
        if (!this.f17613m && !this.f17609i) {
            this.f17613m = true;
            b(point, i2, i3, eVar);
        }
        AdInteractionListener adInteractionListener = this.f17601a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
        a(eVar.f18288d, eVar.f18285a);
    }

    private void q() {
        sg.bigo.ads.api.core.c cVar = this.f17602b.f18298a;
        o h2 = sg.bigo.ads.api.a.f.f18255a.h();
        c.f[] z = cVar.z();
        sg.bigo.ads.core.e.a.d[] dVarArr = new sg.bigo.ads.core.e.a.d[0];
        if (z != null && z.length > 0) {
            dVarArr = new sg.bigo.ads.core.e.a.d[z.length];
            for (int i2 = 0; i2 < z.length; i2++) {
                dVarArr[i2] = new sg.bigo.ads.core.e.a.d(z[i2].a(), this.f17602b.f18301d);
            }
        }
        c.f[] A = cVar.A();
        sg.bigo.ads.core.e.a.d[] dVarArr2 = new sg.bigo.ads.core.e.a.d[0];
        if (A != null && A.length > 0) {
            dVarArr2 = new sg.bigo.ads.core.e.a.d[A.length];
            for (int i3 = 0; i3 < A.length; i3++) {
                dVarArr2[i3] = new sg.bigo.ads.core.e.a.d(A[i3].a(), this.f17602b.f18301d);
            }
        }
        c.f[] B = cVar.B();
        sg.bigo.ads.core.e.a.d[] dVarArr3 = new sg.bigo.ads.core.e.a.d[0];
        if (B != null && B.length > 0) {
            dVarArr3 = new sg.bigo.ads.core.e.a.d[B.length];
            for (int i4 = 0; i4 < B.length; i4++) {
                dVarArr3[i4] = new sg.bigo.ads.core.e.a.d(B[i4].a(), this.f17602b.f18301d);
            }
        }
        c.f[] C = cVar.C();
        sg.bigo.ads.core.e.a.d[] dVarArr4 = new sg.bigo.ads.core.e.a.d[0];
        if (C != null && C.length > 0) {
            dVarArr4 = new sg.bigo.ads.core.e.a.d[C.length];
            for (int i5 = 0; i5 < C.length; i5++) {
                dVarArr4[i5] = new sg.bigo.ads.core.e.a.d(C[i5].a(), this.f17602b.f18301d);
            }
        }
        sg.bigo.ads.core.e.a.a aVar = new sg.bigo.ads.core.e.a.a(h2, dVarArr, dVarArr2, dVarArr3, dVarArr4, sg.bigo.ads.core.d.a.c(this.f17602b.f18298a));
        this.f17604d = aVar;
        aVar.a("express_id", cVar.Q());
    }

    private int r() {
        c.a L = this.f17602b.f18298a.L();
        if (L != null) {
            return L.a();
        }
        return 0;
    }

    private long s() {
        if (this.f17602b.f18298a.L() != null) {
            return r0.b();
        }
        return 0L;
    }

    public final void a() {
        if (this.f17606f) {
            return;
        }
        this.f17606f = true;
        this.f17602b.f18300c.f18262g.f18275m = System.currentTimeMillis();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f17616p = elapsedRealtime;
        b bVar = this.f17605e;
        if (bVar != null) {
            bVar.f17616p = elapsedRealtime;
        }
        if (this.f17602b.f18298a.W()) {
            return;
        }
        a("filled");
        sg.bigo.ads.core.d.a.a(this.f17602b.f18298a, ((Boolean) b("is_cache", Boolean.FALSE)).booleanValue());
        if (this.f17602b.f18298a.K().j() == 1) {
            n();
        }
        if (this.f17602b.f18298a.K().c() == 2) {
            sg.bigo.ads.a.c.a(sg.bigo.ads.common.b.a.f18332a);
        }
        sg.bigo.ads.common.b.c.a(this);
    }

    public final void a(int i2, int i3, String str) {
        if (this.f17607g) {
            return;
        }
        this.f17607g = true;
        this.f17602b.f18300c.f18262g.f18275m = System.currentTimeMillis();
        if (this.f17602b.f18298a.W()) {
            return;
        }
        sg.bigo.ads.core.d.a.a(this.f17602b.f18298a, i2, i3, str);
    }

    public final void a(int i2, String str) {
        sg.bigo.ads.common.k.a.a(2, 5, "", "onAdError: (" + i2 + ") " + str);
        AdError adError = new AdError(i2, str);
        sg.bigo.ads.core.d.a.a(this.f17602b.f18298a, adError, i());
        AdInteractionListener adInteractionListener = this.f17601a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdError(adError);
        }
    }

    @Override // sg.bigo.ads.common.b.c.a
    public final void a(Activity activity) {
        Intent intent;
        if (activity != null && (activity instanceof AdActivity) && (intent = activity.getIntent()) != null && intent.getIntExtra("ad_identifier", -1) == hashCode() && intent.getBooleanExtra("create_error_flag", false)) {
            String stringExtra = intent.getStringExtra("create_error_msg");
            a(2005, "Activity create error");
            sg.bigo.ads.core.d.a.b(o(), PathInterpolatorCompat.MAX_NUM_POINTS, 10117, stringExtra);
        }
    }

    public final void a(Point point, int i2, int i3, e eVar) {
        if (isExpired() || this.f17609i) {
            return;
        }
        if (r() != 2 || (i() && SystemClock.elapsedRealtime() - this.f17615o >= s())) {
            c(point, i2, i3, eVar);
        }
    }

    public final void a(Point point, e eVar) {
        a(point, 0, 1, eVar);
    }

    public final synchronized void a(String str, Object obj) {
        this.f17619s.put(str, obj);
    }

    public void a(a<T> aVar) {
    }

    public void a(b bVar) {
        this.f17605e = bVar;
    }

    public <ValueType> ValueType b(String str, ValueType valuetype) {
        ValueType valuetype2 = (ValueType) this.f17619s.get(str);
        return valuetype2 != null ? valuetype2 : valuetype;
    }

    protected void b() {
        this.f17614n = false;
        this.f17613m = false;
    }

    protected void b(Point point, int i2, int i3, e eVar) {
        int i4;
        int i5;
        int i6;
        int i7;
        long j2;
        float f2;
        String str;
        long elapsedRealtime = this.f17615o > 0 ? SystemClock.elapsedRealtime() - this.f17615o : 0L;
        h();
        this.f17604d.a("action_type", String.valueOf(eVar.f18285a));
        sg.bigo.ads.core.e.a.a aVar = this.f17604d;
        if (point != null) {
            i4 = point.x;
            i5 = point.y;
        } else {
            i4 = 0;
            i5 = 0;
        }
        View view = this.f17603c;
        if (view != null) {
            i6 = view.getWidth();
            i7 = this.f17603c.getHeight();
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (i6 > 0) {
            j2 = elapsedRealtime;
            f2 = new BigDecimal(i4 / i6).setScale(3, 4).floatValue();
        } else {
            j2 = elapsedRealtime;
            f2 = 0.0f;
        }
        aVar.a("click_prop", q.f(q.a("{'x':%d,'y':%d,'ad_w':%d,'ad_h':%d,'x_r':%s,'y_r':%s,'mode':'%s'}", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Float.valueOf(f2), Float.valueOf(i7 > 0 ? new BigDecimal(i5 / i7).setScale(3, 4).floatValue() : 0.0f), (i3 == 1 || i3 == 2) ? "direct" : i3 == 3 ? "confirm" : "unknown")));
        this.f17604d.a("click_source", String.valueOf(i3));
        this.f17604d.a("click_module", String.valueOf(i2));
        int i8 = eVar.f18285a;
        final boolean a2 = i8 != 1 ? i8 != 4 ? false : this.f17602b.f18298a.a(8) : this.f17602b.f18298a.a(4);
        final sg.bigo.ads.core.e.a.a aVar2 = this.f17604d;
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.a.1

            /* renamed from: a */
            final /* synthetic */ boolean f19517a;

            public AnonymousClass1(final boolean a22) {
                r2 = a22;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.this.b(r2);
            }
        });
        if (point != null) {
            str = point.x + "," + point.y;
        } else {
            str = "";
        }
        sg.bigo.ads.core.d.a.a(this.f17602b.f18298a, e(), str, i2, i3, eVar.f18285a, j2);
        sg.bigo.ads.core.d.a.a(this.f17602b.f18298a, 1, eVar);
    }

    protected final void c() {
        if (isExpired() || this.f17609i || this.f17614n) {
            return;
        }
        this.f17614n = true;
        this.f17615o = SystemClock.elapsedRealtime();
        d();
        AdInteractionListener adInteractionListener = this.f17601a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdImpression();
        }
    }

    protected void d() {
        g();
        final sg.bigo.ads.core.e.a.a aVar = this.f17604d;
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.a.2

            /* renamed from: a */
            final /* synthetic */ boolean f19519a = false;

            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.this.a(this.f19519a);
            }
        });
        sg.bigo.ads.core.d.a.a(this.f17602b.f18298a, (String) b("show_proportion", ""), e(), ((Integer) b("render_style", 0)).intValue(), this.f17617q == 0 ? 0L : SystemClock.elapsedRealtime() - this.f17617q, ((Long) b("attach_render_cost", -1L)).longValue(), SystemClock.elapsedRealtime() - this.f17616p);
        if (this.f17602b.f18298a.K().j() == 0) {
            n();
        }
    }

    @Override // sg.bigo.ads.api.Ad
    public void destroy() {
        this.f17609i = true;
        sg.bigo.ads.controller.g.a aVar = this.f17610j;
        if (aVar != null) {
            aVar.a();
        }
        setAdInteractionListener(null);
        sg.bigo.ads.common.b.c.b(this);
        sg.bigo.ads.common.k.a.a(0, 3, "Ad", "Ad was destroyed.");
    }

    public final String e() {
        if (this.f17603c == null) {
            return "";
        }
        return this.f17603c.getWidth() + "x" + this.f17603c.getHeight();
    }

    protected void f() {
        AdInteractionListener adInteractionListener = this.f17601a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClosed();
        }
        this.f17608h = true;
    }

    protected void g() {
        a("impression");
    }

    @Override // sg.bigo.ads.api.Ad
    public AdBid getBid() {
        if (this.f17618r == null) {
            g gVar = this.f17602b;
            sg.bigo.ads.api.core.c cVar = gVar.f18298a;
            this.f17618r = cVar.Z() ? new a.C0322a(gVar, cVar, this.f17604d) : null;
        }
        return this.f17618r;
    }

    protected void h() {
        a("clicked");
    }

    public boolean i() {
        return this.f17614n;
    }

    @Override // sg.bigo.ads.api.Ad
    public boolean isExpired() {
        return this.f17602b.f18298a.G();
    }

    protected final int j() {
        return this.f17602b.f18299b.b();
    }

    protected final int k() {
        return this.f17602b.f18298a.t();
    }

    @Override // sg.bigo.ads.api.core.l
    public final void l() {
        this.f17611k++;
    }

    @Override // sg.bigo.ads.api.core.l
    public final void m() {
        this.f17611k = -1;
    }

    public void n() {
        if (this.f17602b.f18298a.K().e() > 0) {
            final sg.bigo.ads.controller.g.a aVar = new sg.bigo.ads.controller.g.a(this.f17602b.f18298a);
            this.f17610j = aVar;
            final String a2 = aVar.f19175b.a();
            final String i2 = aVar.f19175b.i();
            final int c2 = aVar.f19175b.c();
            if (((aVar.f19176c == 4 || aVar.f19176c == 5) && TextUtils.isEmpty(i2)) || sg.bigo.ads.core.landing.a.a(a2) || TextUtils.isEmpty(a2) || !a2.startsWith("http")) {
                return;
            }
            if (c2 == 0 || c2 == 2) {
                final a.InterfaceC0357a interfaceC0357a = new a.InterfaceC0357a() { // from class: sg.bigo.ads.controller.g.a.3
                    @Override // sg.bigo.ads.controller.g.a.InterfaceC0357a
                    public final void a(String str) {
                        sg.bigo.ads.common.k.a.a(0, 3, "Preload", "preloadWebView onStart preloadType = " + a.this.f19176c + ", url = " + str);
                    }

                    @Override // sg.bigo.ads.controller.g.a.InterfaceC0357a
                    public final void a(String str, long j2, boolean z, int i3) {
                        a.this.f19177d = z;
                        HashMap hashMap = new HashMap();
                        hashMap.put("land_way", String.valueOf(i3));
                        sg.bigo.ads.core.d.a.a(a.this.f19174a, "preload_cost", j2, z ? 1 : 0, hashMap);
                        sg.bigo.ads.common.k.a.a(0, 3, "Preload", "preload landing page onComplete preloadType=" + a.this.f19176c + ", success = " + z + ", cost = " + j2 + ", url = " + str);
                        if (z) {
                            return;
                        }
                        a.this.a();
                    }
                };
                sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.controller.g.a.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = a.this.f19176c;
                        if (i3 != 1) {
                            if (i3 == 4 || i3 == 5) {
                                a.a(a.this, i2, c2, interfaceC0357a);
                                return;
                            }
                            return;
                        }
                        Uri parse = Uri.parse(a2);
                        a.a(a.this, parse.getScheme() + "://" + parse.getHost(), c2, interfaceC0357a);
                    }
                });
            }
        }
    }

    public sg.bigo.ads.api.core.c o() {
        return this.f17602b.f18298a;
    }

    protected final void p() {
        if (this.f17612l) {
            return;
        }
        this.f17612l = true;
        this.f17617q = SystemClock.elapsedRealtime();
    }

    @Override // sg.bigo.ads.api.Ad
    public void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        this.f17601a = adInteractionListener;
    }
}
