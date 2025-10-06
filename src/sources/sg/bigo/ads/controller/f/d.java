package sg.bigo.ads.controller.f;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import sg.bigo.ads.api.AdConfig;
import sg.bigo.ads.common.utils.p;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.r;

/* loaded from: classes4.dex */
public final class d implements sg.bigo.ads.common.e {

    /* renamed from: a, reason: collision with root package name */
    public AdConfig f19112a;

    /* renamed from: b, reason: collision with root package name */
    final Context f19113b;

    /* renamed from: c, reason: collision with root package name */
    final sg.bigo.ads.controller.b.c f19114c;

    /* renamed from: d, reason: collision with root package name */
    String f19115d;

    /* renamed from: e, reason: collision with root package name */
    String f19116e;

    /* renamed from: f, reason: collision with root package name */
    int f19117f;

    /* renamed from: g, reason: collision with root package name */
    String f19118g;

    /* renamed from: h, reason: collision with root package name */
    String f19119h;

    /* renamed from: i, reason: collision with root package name */
    String f19120i;

    /* renamed from: j, reason: collision with root package name */
    String f19121j;

    /* renamed from: k, reason: collision with root package name */
    String f19122k;

    /* renamed from: l, reason: collision with root package name */
    public int f19123l;

    /* renamed from: m, reason: collision with root package name */
    String f19124m;

    /* renamed from: n, reason: collision with root package name */
    String f19125n;

    /* renamed from: o, reason: collision with root package name */
    int f19126o;

    /* renamed from: p, reason: collision with root package name */
    long f19127p;

    /* renamed from: q, reason: collision with root package name */
    long f19128q;

    /* renamed from: r, reason: collision with root package name */
    String f19129r;

    /* renamed from: s, reason: collision with root package name */
    private long f19130s = 0;
    private long t = 0;

    d(Context context, AdConfig adConfig, sg.bigo.ads.controller.b.c cVar) {
        this.f19113b = context;
        this.f19112a = adConfig;
        this.f19114c = cVar;
    }

    @Override // sg.bigo.ads.common.e
    public final String A() {
        return "4.1.2";
    }

    @Override // sg.bigo.ads.common.e
    public final boolean B() {
        sg.bigo.ads.common.a B = this.f19114c.B();
        if (B != null) {
            return B.f18325c;
        }
        return true;
    }

    @Override // sg.bigo.ads.common.e
    public final String C() {
        sg.bigo.ads.common.a B = this.f19114c.B();
        return B != null ? B.f18324b : "";
    }

    @Override // sg.bigo.ads.common.e
    public final String D() {
        return sg.bigo.ads.common.a.a.a(this.f19113b);
    }

    @Override // sg.bigo.ads.common.e
    public final String E() {
        return this.f19114c.v();
    }

    @Override // sg.bigo.ads.common.e
    public final int F() {
        return (int) (r.b() / 1000);
    }

    @Override // sg.bigo.ads.common.e
    public final String G() {
        return this.f19114c.d();
    }

    @Override // sg.bigo.ads.common.e
    public final boolean H() {
        sg.bigo.ads.common.a A = this.f19114c.A();
        if (A != null) {
            return A.f18325c;
        }
        return true;
    }

    @Override // sg.bigo.ads.common.e
    public final String I() {
        sg.bigo.ads.common.a A = this.f19114c.A();
        return A != null ? A.f18324b : "";
    }

    @Override // sg.bigo.ads.common.e
    public final String J() {
        return this.f19124m;
    }

    @Override // sg.bigo.ads.common.e
    public final String K() {
        return this.f19125n;
    }

    @Override // sg.bigo.ads.common.e
    public final int L() {
        return this.f19126o;
    }

    @Override // sg.bigo.ads.common.e
    public final long M() {
        return this.f19127p;
    }

    @Override // sg.bigo.ads.common.e
    public final long N() {
        return this.f19128q;
    }

    @Override // sg.bigo.ads.common.e
    public final long O() {
        return p.a(this.f19113b);
    }

    @Override // sg.bigo.ads.common.e
    public final long P() {
        return p.c();
    }

    @Override // sg.bigo.ads.common.e
    public final long Q() {
        return p.a();
    }

    @Override // sg.bigo.ads.common.e
    public final String R() {
        return this.f19114c.g();
    }

    @Override // sg.bigo.ads.common.e
    public final String S() {
        sg.bigo.ads.common.j.b C = this.f19114c.C();
        return q.e(C != null ? C.f18582e : "");
    }

    @Override // sg.bigo.ads.common.e
    public final String T() {
        return q.e(sg.bigo.ads.common.q.b.d(this.f19113b));
    }

    @Override // sg.bigo.ads.common.e
    public final String U() {
        return q.e(sg.bigo.ads.common.q.b.b(this.f19113b));
    }

    @Override // sg.bigo.ads.common.e
    public final String V() {
        return this.f19129r;
    }

    @Override // sg.bigo.ads.common.e
    public final String W() {
        sg.bigo.ads.controller.b.c cVar = this.f19114c;
        return cVar != null ? cVar.w() : "";
    }

    @Override // sg.bigo.ads.common.e
    public final long X() {
        return h.a().f19165e.f19170a;
    }

    @Override // sg.bigo.ads.common.e
    public final long Y() {
        return h.a().f19165e.f19171b;
    }

    @Override // sg.bigo.ads.common.e
    public final String Z() {
        return sg.bigo.ads.common.o.a.q();
    }

    @Override // sg.bigo.ads.common.e
    public final String a() {
        return this.f19112a.getAppKey();
    }

    @Override // sg.bigo.ads.common.e
    public final long aa() {
        if (this.f19130s == 0) {
            try {
                Context context = this.f19113b;
                this.f19130s = sg.bigo.ads.common.utils.c.e(context, context.getPackageName());
            } catch (Exception unused) {
                this.f19130s = -1L;
            }
        }
        return this.f19130s;
    }

    @Override // sg.bigo.ads.common.e
    public final long ab() {
        if (this.t == 0) {
            try {
                Context context = this.f19113b;
                this.t = sg.bigo.ads.common.utils.c.f(context, context.getPackageName());
            } catch (Exception unused) {
                this.t = -1L;
            }
        }
        return this.t;
    }

    @Override // sg.bigo.ads.common.e
    public final String ac() {
        return "official";
    }

    @Override // sg.bigo.ads.common.e
    public final String b() {
        return this.f19115d;
    }

    @Override // sg.bigo.ads.common.e
    public final String c() {
        return this.f19116e;
    }

    @Override // sg.bigo.ads.common.e
    public final int d() {
        return this.f19117f;
    }

    @Override // sg.bigo.ads.common.e
    public final String e() {
        return this.f19112a.getChannel();
    }

    @Override // sg.bigo.ads.common.e
    public final int f() {
        return this.f19112a.getAge();
    }

    @Override // sg.bigo.ads.common.e
    public final int g() {
        return this.f19112a.getGender();
    }

    @Override // sg.bigo.ads.common.e
    public final long h() {
        return this.f19112a.getActivatedTime();
    }

    @Override // sg.bigo.ads.common.e
    public final String i() {
        return DtbConstants.NATIVE_OS_NAME;
    }

    @Override // sg.bigo.ads.common.e
    public final String j() {
        return Build.VERSION.RELEASE;
    }

    @Override // sg.bigo.ads.common.e
    public final String k() {
        return this.f19118g;
    }

    @Override // sg.bigo.ads.common.e
    public final String l() {
        return this.f19119h;
    }

    @Override // sg.bigo.ads.common.e
    public final String m() {
        return this.f19120i;
    }

    @Override // sg.bigo.ads.common.e
    public final String n() {
        return this.f19121j;
    }

    @Override // sg.bigo.ads.common.e
    public final String o() {
        return this.f19122k;
    }

    @Override // sg.bigo.ads.common.e
    public final int p() {
        return this.f19123l;
    }

    @Override // sg.bigo.ads.common.e
    public final String q() {
        int a2 = sg.bigo.ads.common.q.c.a(this.f19113b);
        return a2 != 1 ? a2 != 2 ? a2 != 3 ? a2 != 4 ? a2 != 5 ? "unknown" : "5g" : "4g" : com.ironsource.network.b.f10810b : com.ironsource.network.b.f10809a : "2g";
    }

    @Override // sg.bigo.ads.common.e
    public final String r() {
        return q.e(sg.bigo.ads.common.utils.c.a());
    }

    @Override // sg.bigo.ads.common.e
    public final boolean s() {
        return this.f19114c.z().a();
    }

    @Override // sg.bigo.ads.common.e
    public final int t() {
        if (this.f19114c.C() != null) {
            return (int) (r0.f18581d * 1000000.0d);
        }
        return 0;
    }

    @Override // sg.bigo.ads.common.e
    public final int u() {
        if (this.f19114c.C() != null) {
            return (int) (r0.f18580c * 1000000.0d);
        }
        return 0;
    }

    @Override // sg.bigo.ads.common.e
    public final String v() {
        String e2 = this.f19114c.e();
        return !TextUtils.isEmpty(e2) ? e2 : x();
    }

    @Override // sg.bigo.ads.common.e
    public final String w() {
        return this.f19114c.e();
    }

    @Override // sg.bigo.ads.common.e
    public final String x() {
        String S = S();
        if (!TextUtils.isEmpty(S)) {
            return S;
        }
        String T = T();
        return !TextUtils.isEmpty(T) ? T : U();
    }

    @Override // sg.bigo.ads.common.e
    public final String y() {
        sg.bigo.ads.common.j.b C = this.f19114c.C();
        return C != null ? C.f18583f : "";
    }

    @Override // sg.bigo.ads.common.e
    public final String z() {
        sg.bigo.ads.common.j.b C = this.f19114c.C();
        return C != null ? C.f18584g : "";
    }
}
