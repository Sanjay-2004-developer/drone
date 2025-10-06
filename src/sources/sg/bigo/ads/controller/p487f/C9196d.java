package sg.bigo.ads.controller.p487f;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.ironsource.network.C7167b;
import sg.bigo.ads.api.AdConfig;
import sg.bigo.ads.common.C9022a;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p455a.C9023a;
import sg.bigo.ads.common.p469j.C9079b;
import sg.bigo.ads.common.p477o.C9108a;
import sg.bigo.ads.common.p479q.C9113b;
import sg.bigo.ads.common.p479q.C9114c;
import sg.bigo.ads.common.utils.C9118c;
import sg.bigo.ads.common.utils.C9131p;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.utils.C9133r;
import sg.bigo.ads.controller.p483b.C9160c;

/* renamed from: sg.bigo.ads.controller.f.d */
/* loaded from: classes4.dex */
public final class C9196d implements InterfaceC9053e {

    /* renamed from: a */
    public AdConfig f26975a;

    /* renamed from: b */
    final Context f26976b;

    /* renamed from: c */
    final C9160c f26977c;

    /* renamed from: d */
    String f26978d;

    /* renamed from: e */
    String f26979e;

    /* renamed from: f */
    int f26980f;

    /* renamed from: g */
    String f26981g;

    /* renamed from: h */
    String f26982h;

    /* renamed from: i */
    String f26983i;

    /* renamed from: j */
    String f26984j;

    /* renamed from: k */
    String f26985k;

    /* renamed from: l */
    public int f26986l;

    /* renamed from: m */
    String f26987m;

    /* renamed from: n */
    String f26988n;

    /* renamed from: o */
    int f26989o;

    /* renamed from: p */
    long f26990p;

    /* renamed from: q */
    long f26991q;

    /* renamed from: r */
    String f26992r;

    /* renamed from: s */
    private long f26993s = 0;

    /* renamed from: t */
    private long f26994t = 0;

    C9196d(Context context, AdConfig adConfig, C9160c c9160c) {
        this.f26976b = context;
        this.f26975a = adConfig;
        this.f26977c = c9160c;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: A */
    public final String mo30376A() {
        return "4.1.2";
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: B */
    public final boolean mo30377B() {
        C9022a B = this.f26977c.m30877B();
        if (B != null) {
            return B.f26097c;
        }
        return true;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: C */
    public final String mo30378C() {
        C9022a B = this.f26977c.m30877B();
        return B != null ? B.f26096b : "";
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: D */
    public final String mo30379D() {
        return C9023a.m30244a(this.f26976b);
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: E */
    public final String mo30380E() {
        return this.f26977c.m30884v();
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: F */
    public final int mo30381F() {
        return (int) (C9133r.m30800b() / 1000);
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: G */
    public final String mo30382G() {
        return this.f26977c.mo29990d();
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: H */
    public final boolean mo30383H() {
        C9022a A = this.f26977c.m30876A();
        if (A != null) {
            return A.f26097c;
        }
        return true;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: I */
    public final String mo30384I() {
        C9022a A = this.f26977c.m30876A();
        return A != null ? A.f26096b : "";
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: J */
    public final String mo30385J() {
        return this.f26987m;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: K */
    public final String mo30386K() {
        return this.f26988n;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: L */
    public final int mo30387L() {
        return this.f26989o;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: M */
    public final long mo30388M() {
        return this.f26990p;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: N */
    public final long mo30389N() {
        return this.f26991q;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: O */
    public final long mo30390O() {
        return C9131p.m30771a(this.f26976b);
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: P */
    public final long mo30391P() {
        return C9131p.m30776c();
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: Q */
    public final long mo30392Q() {
        return C9131p.m30770a();
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: R */
    public final String mo30393R() {
        return this.f26977c.mo29993g();
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: S */
    public final String mo30394S() {
        C9079b C = this.f26977c.m30878C();
        return C9132q.m30795e(C != null ? C.f26354e : "");
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: T */
    public final String mo30395T() {
        return C9132q.m30795e(C9113b.m30680d(this.f26976b));
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: U */
    public final String mo30396U() {
        return C9132q.m30795e(C9113b.m30675b(this.f26976b));
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: V */
    public final String mo30397V() {
        return this.f26992r;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: W */
    public final String mo30398W() {
        C9160c c9160c = this.f26977c;
        return c9160c != null ? c9160c.m30885w() : "";
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: X */
    public final long mo30399X() {
        return C9200h.m30930a().f27029e.f27034a;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: Y */
    public final long mo30400Y() {
        return C9200h.m30930a().f27029e.f27035b;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: Z */
    public final String mo30401Z() {
        return C9108a.m30653q();
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: a */
    public final String mo30402a() {
        return this.f26975a.getAppKey();
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: aa */
    public final long mo30403aa() {
        if (this.f26993s == 0) {
            try {
                Context context = this.f26976b;
                this.f26993s = C9118c.m30713e(context, context.getPackageName());
            } catch (Exception unused) {
                this.f26993s = -1L;
            }
        }
        return this.f26993s;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: ab */
    public final long mo30404ab() {
        if (this.f26994t == 0) {
            try {
                Context context = this.f26976b;
                this.f26994t = C9118c.m30714f(context, context.getPackageName());
            } catch (Exception unused) {
                this.f26994t = -1L;
            }
        }
        return this.f26994t;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: ac */
    public final String mo30405ac() {
        return "official";
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: b */
    public final String mo30406b() {
        return this.f26978d;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: c */
    public final String mo30407c() {
        return this.f26979e;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: d */
    public final int mo30408d() {
        return this.f26980f;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: e */
    public final String mo30409e() {
        return this.f26975a.getChannel();
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: f */
    public final int mo30410f() {
        return this.f26975a.getAge();
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: g */
    public final int mo30411g() {
        return this.f26975a.getGender();
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: h */
    public final long mo30412h() {
        return this.f26975a.getActivatedTime();
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: i */
    public final String mo30413i() {
        return DtbConstants.NATIVE_OS_NAME;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: j */
    public final String mo30414j() {
        return Build.VERSION.RELEASE;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: k */
    public final String mo30415k() {
        return this.f26981g;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: l */
    public final String mo30416l() {
        return this.f26982h;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: m */
    public final String mo30417m() {
        return this.f26983i;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: n */
    public final String mo30418n() {
        return this.f26984j;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: o */
    public final String mo30419o() {
        return this.f26985k;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: p */
    public final int mo30420p() {
        return this.f26986l;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: q */
    public final String mo30421q() {
        int m30687a = C9114c.m30687a(this.f26976b);
        return m30687a != 1 ? m30687a != 2 ? m30687a != 3 ? m30687a != 4 ? m30687a != 5 ? "unknown" : "5g" : "4g" : C7167b.f17126b : C7167b.f17125a : "2g";
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: r */
    public final String mo30422r() {
        return C9132q.m30795e(C9118c.m30706a());
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: s */
    public final boolean mo30423s() {
        return this.f26977c.m30888z().mo30036a();
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: t */
    public final int mo30424t() {
        if (this.f26977c.m30878C() != null) {
            return (int) (r0.f26353d * 1000000.0d);
        }
        return 0;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: u */
    public final int mo30425u() {
        if (this.f26977c.m30878C() != null) {
            return (int) (r0.f26352c * 1000000.0d);
        }
        return 0;
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: v */
    public final String mo30426v() {
        String e2 = this.f26977c.mo29991e();
        return !TextUtils.isEmpty(e2) ? e2 : mo30428x();
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: w */
    public final String mo30427w() {
        return this.f26977c.mo29991e();
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: x */
    public final String mo30428x() {
        String mo30394S = mo30394S();
        if (!TextUtils.isEmpty(mo30394S)) {
            return mo30394S;
        }
        String mo30395T = mo30395T();
        return !TextUtils.isEmpty(mo30395T) ? mo30395T : mo30396U();
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: y */
    public final String mo30429y() {
        C9079b C = this.f26977c.m30878C();
        return C != null ? C.f26355f : "";
    }

    @Override // sg.bigo.ads.common.InterfaceC9053e
    /* renamed from: z */
    public final String mo30430z() {
        C9079b C = this.f26977c.m30878C();
        return C != null ? C.f26356g : "";
    }
}
