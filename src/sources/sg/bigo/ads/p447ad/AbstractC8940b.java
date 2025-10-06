package sg.bigo.ads.p447ad;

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
import sg.bigo.ads.api.AdActivity;
import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.InterfaceC8983Ad;
import sg.bigo.ads.api.core.C9008d;
import sg.bigo.ads.api.core.C9009e;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.core.C9019o;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9016l;
import sg.bigo.ads.api.p454a.C8996f;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p456b.C9027c;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.controller.p488g.C9201a;
import sg.bigo.ads.core.landing.C9309a;
import sg.bigo.ads.core.p492a.C9225f;
import sg.bigo.ads.core.p492a.C9232m;
import sg.bigo.ads.core.p492a.RunnableC9233n;
import sg.bigo.ads.core.p493b.C9242a;
import sg.bigo.ads.core.p493b.C9244b;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.core.p502e.p503a.C9261a;
import sg.bigo.ads.core.p502e.p503a.C9264d;
import sg.bigo.ads.p445a.C8930c;
import sg.bigo.ads.p447ad.C8931a;

/* renamed from: sg.bigo.ads.ad.b */
/* loaded from: classes4.dex */
public abstract class AbstractC8940b<T extends InterfaceC8983Ad> implements InterfaceC8983Ad, InterfaceC9016l, C9027c.a {

    /* renamed from: a */
    protected AdInteractionListener f25307a;

    /* renamed from: b */
    public C9011g f25308b;

    /* renamed from: c */
    protected View f25309c;

    /* renamed from: d */
    public C9261a f25310d;

    /* renamed from: e */
    protected AbstractC8940b f25311e;

    /* renamed from: j */
    public C9201a f25316j;

    /* renamed from: o */
    private long f25321o;

    /* renamed from: p */
    private long f25322p;

    /* renamed from: q */
    private long f25323q;

    /* renamed from: r */
    private AdBid f25324r;

    /* renamed from: f */
    public boolean f25312f = false;

    /* renamed from: g */
    public boolean f25313g = false;

    /* renamed from: l */
    private boolean f25318l = false;

    /* renamed from: m */
    private boolean f25319m = false;

    /* renamed from: n */
    private boolean f25320n = false;

    /* renamed from: h */
    boolean f25314h = false;

    /* renamed from: i */
    public boolean f25315i = false;

    /* renamed from: k */
    public int f25317k = -1;

    /* renamed from: s */
    private final Map<String, Object> f25325s = new HashMap();

    /* renamed from: t */
    private boolean f25326t = false;

    /* renamed from: sg.bigo.ads.ad.b$a */
    public interface a<T extends InterfaceC8983Ad> {
        /* renamed from: a */
        void mo29497a(T t);

        /* renamed from: a */
        void mo29498a(T t, int i2, int i3, String str);

        /* renamed from: a */
        void mo29499a(T t, int i2, int i3, String str, boolean z);
    }

    /* renamed from: sg.bigo.ads.ad.b$b */
    public interface b {
        /* renamed from: a */
        void mo29574a();

        /* renamed from: a */
        void mo29575a(C9008d c9008d);
    }

    public AbstractC8940b(C9011g c9011g) {
        this.f25308b = c9011g;
        m29545q();
    }

    /* renamed from: a */
    private C9232m m29541a(String str, int i2, int i3) {
        InterfaceC9007c interfaceC9007c = this.f25308b.f26070a;
        C9232m c9232m = new C9232m(str, i2, i3);
        c9232m.f27228e = System.currentTimeMillis();
        c9232m.f27233j = interfaceC9007c.mo30124v();
        c9232m.f27234k = interfaceC9007c.mo30117o();
        c9232m.f27235l = interfaceC9007c.mo30121s();
        return c9232m;
    }

    /* renamed from: a */
    private void m29542a(String str) {
        C9011g c9011g = this.f25308b;
        Map<String, Object> m31070a = C9242a.m31070a(str, c9011g, Integer.valueOf(c9011g.f26070a.mo30094Y()), (String) null, (String) null);
        str.hashCode();
        if (str.equals("impression") || str.equals("clicked")) {
            m31070a.put("ad_size", m29558e());
            m31070a.put("show_proportion", mo29555b("show_proportion", ""));
            m31070a.put("render_style", mo29555b("render_style", 0));
        }
        C9244b.m31074a().m31075a(str, m31070a);
    }

    /* renamed from: a */
    private void m29543a(String str, int i2) {
        C9225f c9225f;
        InterfaceC9007c interfaceC9007c = this.f25308b.f26070a;
        String mo30137f = interfaceC9007c.mo30080K().mo30137f();
        if (TextUtils.isEmpty(mo30137f)) {
            return;
        }
        boolean z = true;
        if (!this.f25326t) {
            this.f25326t = true;
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                C9232m m29541a = m29541a(mo30137f, 1, 2);
                m29541a.f27227d = 2;
                m29541a.f27229f = i2 == 1 ? 1 : 0;
                arrayList.add(m29541a);
            }
            if (i2 != 1 && interfaceC9007c.mo30099a(2)) {
                C9232m m29541a2 = m29541a(mo30137f, 1, 3);
                m29541a2.f27227d = 3;
                m29541a2.f27229f = i2 == 4 ? 1 : 0;
                arrayList.add(m29541a2);
            }
            if (!arrayList.isEmpty()) {
                RunnableC9233n.m31048a().m31053a(arrayList);
            }
        }
        if ((i2 != 1 || C9309a.m31380a(str)) && i2 != 4) {
            z = false;
        }
        long mo30085P = interfaceC9007c.mo30085P();
        if (z || mo30085P <= 0) {
            return;
        }
        C9232m m29541a3 = m29541a(mo30137f, 0, 4);
        c9225f = C9225f.a.f27177a;
        c9225f.m31015a(m29541a3, mo30085P);
    }

    /* renamed from: c */
    private void m29544c(Point point, int i2, int i3, C9009e c9009e) {
        if (!this.f25319m && !this.f25315i) {
            this.f25319m = true;
            mo29527b(point, i2, i3, c9009e);
        }
        AdInteractionListener adInteractionListener = this.f25307a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
        m29543a(c9009e.f26060d, c9009e.f26057a);
    }

    /* renamed from: q */
    private void m29545q() {
        InterfaceC9007c interfaceC9007c = this.f25308b.f26070a;
        C9019o mo29994h = C8996f.f26026a.mo29994h();
        InterfaceC9007c.f[] mo30128z = interfaceC9007c.mo30128z();
        C9264d[] c9264dArr = new C9264d[0];
        if (mo30128z != null && mo30128z.length > 0) {
            c9264dArr = new C9264d[mo30128z.length];
            for (int i2 = 0; i2 < mo30128z.length; i2++) {
                c9264dArr[i2] = new C9264d(mo30128z[i2].mo30154a(), this.f25308b.f26073d);
            }
        }
        InterfaceC9007c.f[] mo30070A = interfaceC9007c.mo30070A();
        C9264d[] c9264dArr2 = new C9264d[0];
        if (mo30070A != null && mo30070A.length > 0) {
            c9264dArr2 = new C9264d[mo30070A.length];
            for (int i3 = 0; i3 < mo30070A.length; i3++) {
                c9264dArr2[i3] = new C9264d(mo30070A[i3].mo30154a(), this.f25308b.f26073d);
            }
        }
        InterfaceC9007c.f[] mo30071B = interfaceC9007c.mo30071B();
        C9264d[] c9264dArr3 = new C9264d[0];
        if (mo30071B != null && mo30071B.length > 0) {
            c9264dArr3 = new C9264d[mo30071B.length];
            for (int i4 = 0; i4 < mo30071B.length; i4++) {
                c9264dArr3[i4] = new C9264d(mo30071B[i4].mo30154a(), this.f25308b.f26073d);
            }
        }
        InterfaceC9007c.f[] mo30072C = interfaceC9007c.mo30072C();
        C9264d[] c9264dArr4 = new C9264d[0];
        if (mo30072C != null && mo30072C.length > 0) {
            c9264dArr4 = new C9264d[mo30072C.length];
            for (int i5 = 0; i5 < mo30072C.length; i5++) {
                c9264dArr4[i5] = new C9264d(mo30072C[i5].mo30154a(), this.f25308b.f26073d);
            }
        }
        C9261a c9261a = new C9261a(mo29994h, c9264dArr, c9264dArr2, c9264dArr3, c9264dArr4, C9252a.m31166c(this.f25308b.f26070a));
        this.f25310d = c9261a;
        c9261a.m31210a("express_id", interfaceC9007c.mo30086Q());
    }

    /* renamed from: r */
    private int m29546r() {
        InterfaceC9007c.a mo30081L = this.f25308b.f26070a.mo30081L();
        if (mo30081L != null) {
            return mo30081L.mo30129a();
        }
        return 0;
    }

    /* renamed from: s */
    private long m29547s() {
        if (this.f25308b.f26070a.mo30081L() != null) {
            return r0.mo30130b();
        }
        return 0L;
    }

    /* renamed from: a */
    public final void m29548a() {
        if (this.f25312f) {
            return;
        }
        this.f25312f = true;
        this.f25308b.f26072c.f26033g.f26046m = System.currentTimeMillis();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f25322p = elapsedRealtime;
        AbstractC8940b abstractC8940b = this.f25311e;
        if (abstractC8940b != null) {
            abstractC8940b.f25322p = elapsedRealtime;
        }
        if (this.f25308b.f26070a.mo30092W()) {
            return;
        }
        m29542a("filled");
        C9252a.m31157a(this.f25308b.f26070a, ((Boolean) mo29555b("is_cache", Boolean.FALSE)).booleanValue());
        if (this.f25308b.f26070a.mo30080K().mo30141j() == 1) {
            mo29567n();
        }
        if (this.f25308b.f26070a.mo30080K().mo30134c() == 2) {
            C8930c.m29469a(C9025a.f26104a);
        }
        C9027c.m30253a(this);
    }

    /* renamed from: a */
    public final void m29549a(int i2, int i3, String str) {
        if (this.f25313g) {
            return;
        }
        this.f25313g = true;
        this.f25308b.f26072c.f26033g.f26046m = System.currentTimeMillis();
        if (this.f25308b.f26070a.mo30092W()) {
            return;
        }
        C9252a.m31133a(this.f25308b.f26070a, i2, i3, str);
    }

    /* renamed from: a */
    public final void m29550a(int i2, String str) {
        C9080a.m30531a(2, 5, "", "onAdError: (" + i2 + ") " + str);
        AdError adError = new AdError(i2, str);
        C9252a.m31155a(this.f25308b.f26070a, adError, mo29562i());
        AdInteractionListener adInteractionListener = this.f25307a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdError(adError);
        }
    }

    @Override // sg.bigo.ads.common.p456b.C9027c.a
    /* renamed from: a */
    public final void mo29551a(Activity activity) {
        Intent intent;
        if (activity != null && (activity instanceof AdActivity) && (intent = activity.getIntent()) != null && intent.getIntExtra("ad_identifier", -1) == hashCode() && intent.getBooleanExtra("create_error_flag", false)) {
            String stringExtra = intent.getStringExtra("create_error_msg");
            m29550a(2005, "Activity create error");
            C9252a.m31164b(mo29513o(), PathInterpolatorCompat.MAX_NUM_POINTS, 10117, stringExtra);
        }
    }

    /* renamed from: a */
    public final void m29552a(Point point, int i2, int i3, C9009e c9009e) {
        if (isExpired() || this.f25315i) {
            return;
        }
        if (m29546r() != 2 || (mo29562i() && SystemClock.elapsedRealtime() - this.f25321o >= m29547s())) {
            m29544c(point, i2, i3, c9009e);
        }
    }

    /* renamed from: a */
    public final void m29553a(Point point, C9009e c9009e) {
        m29552a(point, 0, 1, c9009e);
    }

    /* renamed from: a */
    public final synchronized void m29554a(String str, Object obj) {
        this.f25325s.put(str, obj);
    }

    /* renamed from: a */
    public void mo29510a(a<T> aVar) {
    }

    /* renamed from: a */
    public void mo29488a(AbstractC8940b abstractC8940b) {
        this.f25311e = abstractC8940b;
    }

    /* renamed from: b */
    public <ValueType> ValueType mo29555b(String str, ValueType valuetype) {
        ValueType valuetype2 = (ValueType) this.f25325s.get(str);
        return valuetype2 != null ? valuetype2 : valuetype;
    }

    /* renamed from: b */
    protected void mo29556b() {
        this.f25320n = false;
        this.f25319m = false;
    }

    /* renamed from: b */
    protected void mo29527b(Point point, int i2, int i3, C9009e c9009e) {
        int i4;
        int i5;
        int i6;
        int i7;
        long j2;
        float f2;
        String str;
        long elapsedRealtime = this.f25321o > 0 ? SystemClock.elapsedRealtime() - this.f25321o : 0L;
        mo29561h();
        this.f25310d.m31210a("action_type", String.valueOf(c9009e.f26057a));
        C9261a c9261a = this.f25310d;
        if (point != null) {
            i4 = point.x;
            i5 = point.y;
        } else {
            i4 = 0;
            i5 = 0;
        }
        View view = this.f25309c;
        if (view != null) {
            i6 = view.getWidth();
            i7 = this.f25309c.getHeight();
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
        c9261a.m31210a("click_prop", C9132q.m30796f(C9132q.m30787a("{'x':%d,'y':%d,'ad_w':%d,'ad_h':%d,'x_r':%s,'y_r':%s,'mode':'%s'}", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Float.valueOf(f2), Float.valueOf(i7 > 0 ? new BigDecimal(i5 / i7).setScale(3, 4).floatValue() : 0.0f), (i3 == 1 || i3 == 2) ? "direct" : i3 == 3 ? "confirm" : "unknown")));
        this.f25310d.m31210a("click_source", String.valueOf(i3));
        this.f25310d.m31210a("click_module", String.valueOf(i2));
        int i8 = c9009e.f26057a;
        final boolean mo30099a = i8 != 1 ? i8 != 4 ? false : this.f25308b.f26070a.mo30099a(8) : this.f25308b.f26070a.mo30099a(4);
        final C9261a c9261a2 = this.f25310d;
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.a.1

            /* renamed from: a */
            final /* synthetic */ boolean f27381a;

            public AnonymousClass1(final boolean mo30099a2) {
                r2 = mo30099a2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C9261a.this.m31214b(r2);
            }
        });
        if (point != null) {
            str = point.x + "," + point.y;
        } else {
            str = "";
        }
        C9252a.m31152a(this.f25308b.f26070a, m29558e(), str, i2, i3, c9009e.f26057a, j2);
        C9252a.m31144a(this.f25308b.f26070a, 1, c9009e);
    }

    /* renamed from: c */
    protected final void m29557c() {
        if (isExpired() || this.f25315i || this.f25320n) {
            return;
        }
        this.f25320n = true;
        this.f25321o = SystemClock.elapsedRealtime();
        mo29512d();
        AdInteractionListener adInteractionListener = this.f25307a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdImpression();
        }
    }

    /* renamed from: d */
    protected void mo29512d() {
        mo29560g();
        final C9261a c9261a = this.f25310d;
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.a.2

            /* renamed from: a */
            final /* synthetic */ boolean f27383a = false;

            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C9261a.this.m31213a(this.f27383a);
            }
        });
        C9252a.m31153a(this.f25308b.f26070a, (String) mo29555b("show_proportion", ""), m29558e(), ((Integer) mo29555b("render_style", 0)).intValue(), this.f25323q == 0 ? 0L : SystemClock.elapsedRealtime() - this.f25323q, ((Long) mo29555b("attach_render_cost", -1L)).longValue(), SystemClock.elapsedRealtime() - this.f25322p);
        if (this.f25308b.f26070a.mo30080K().mo30141j() == 0) {
            mo29567n();
        }
    }

    @Override // sg.bigo.ads.api.InterfaceC8983Ad
    public void destroy() {
        this.f25315i = true;
        C9201a c9201a = this.f25316j;
        if (c9201a != null) {
            c9201a.m30935a();
        }
        setAdInteractionListener(null);
        C9027c.m30255b(this);
        C9080a.m30531a(0, 3, "Ad", "Ad was destroyed.");
    }

    /* renamed from: e */
    public final String m29558e() {
        if (this.f25309c == null) {
            return "";
        }
        return this.f25309c.getWidth() + "x" + this.f25309c.getHeight();
    }

    /* renamed from: f */
    protected void mo29559f() {
        AdInteractionListener adInteractionListener = this.f25307a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClosed();
        }
        this.f25314h = true;
    }

    /* renamed from: g */
    protected void mo29560g() {
        m29542a("impression");
    }

    @Override // sg.bigo.ads.api.InterfaceC8983Ad
    public AdBid getBid() {
        if (this.f25324r == null) {
            C9011g c9011g = this.f25308b;
            InterfaceC9007c interfaceC9007c = c9011g.f26070a;
            this.f25324r = interfaceC9007c.mo30095Z() ? new C8931a.a(c9011g, interfaceC9007c, this.f25310d) : null;
        }
        return this.f25324r;
    }

    /* renamed from: h */
    protected void mo29561h() {
        m29542a("clicked");
    }

    /* renamed from: i */
    public boolean mo29562i() {
        return this.f25320n;
    }

    @Override // sg.bigo.ads.api.InterfaceC8983Ad
    public boolean isExpired() {
        return this.f25308b.f26070a.mo30076G();
    }

    /* renamed from: j */
    protected final int m29563j() {
        return this.f25308b.f26071b.mo30006b();
    }

    /* renamed from: k */
    protected final int m29564k() {
        return this.f25308b.f26070a.mo30122t();
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9016l
    /* renamed from: l */
    public final void mo29565l() {
        this.f25317k++;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9016l
    /* renamed from: m */
    public final void mo29566m() {
        this.f25317k = -1;
    }

    /* renamed from: n */
    public void mo29567n() {
        if (this.f25308b.f26070a.mo30080K().mo30136e() > 0) {
            final C9201a c9201a = new C9201a(this.f25308b.f26070a);
            this.f25316j = c9201a;
            final String mo30131a = c9201a.f27039b.mo30131a();
            final String mo30140i = c9201a.f27039b.mo30140i();
            final int mo30134c = c9201a.f27039b.mo30134c();
            if (((c9201a.f27040c == 4 || c9201a.f27040c == 5) && TextUtils.isEmpty(mo30140i)) || C9309a.m31380a(mo30131a) || TextUtils.isEmpty(mo30131a) || !mo30131a.startsWith("http")) {
                return;
            }
            if (mo30134c == 0 || mo30134c == 2) {
                final C9201a.a aVar = new C9201a.a() { // from class: sg.bigo.ads.controller.g.a.3
                    @Override // sg.bigo.ads.controller.p488g.C9201a.a
                    /* renamed from: a */
                    public final void mo30938a(String str) {
                        C9080a.m30531a(0, 3, "Preload", "preloadWebView onStart preloadType = " + C9201a.this.f27040c + ", url = " + str);
                    }

                    @Override // sg.bigo.ads.controller.p488g.C9201a.a
                    /* renamed from: a */
                    public final void mo30939a(String str, long j2, boolean z, int i2) {
                        C9201a.this.f27041d = z;
                        HashMap hashMap = new HashMap();
                        hashMap.put("land_way", String.valueOf(i2));
                        C9252a.m31150a(C9201a.this.f27038a, "preload_cost", j2, z ? 1 : 0, hashMap);
                        C9080a.m30531a(0, 3, "Preload", "preload landing page onComplete preloadType=" + C9201a.this.f27040c + ", success = " + z + ", cost = " + j2 + ", url = " + str);
                        if (z) {
                            return;
                        }
                        C9201a.this.m30935a();
                    }
                };
                C9060c.m30439a(2, new Runnable() { // from class: sg.bigo.ads.controller.g.a.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i2 = C9201a.this.f27040c;
                        if (i2 != 1) {
                            if (i2 == 4 || i2 == 5) {
                                C9201a.m30934a(C9201a.this, mo30140i, mo30134c, aVar);
                                return;
                            }
                            return;
                        }
                        Uri parse = Uri.parse(mo30131a);
                        C9201a.m30934a(C9201a.this, parse.getScheme() + "://" + parse.getHost(), mo30134c, aVar);
                    }
                });
            }
        }
    }

    /* renamed from: o */
    public InterfaceC9007c mo29513o() {
        return this.f25308b.f26070a;
    }

    /* renamed from: p */
    protected final void m29568p() {
        if (this.f25318l) {
            return;
        }
        this.f25318l = true;
        this.f25323q = SystemClock.elapsedRealtime();
    }

    @Override // sg.bigo.ads.api.InterfaceC8983Ad
    public void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        this.f25307a = adInteractionListener;
    }
}
