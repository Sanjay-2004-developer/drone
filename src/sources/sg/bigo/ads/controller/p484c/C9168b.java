package sg.bigo.ads.controller.p484c;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.core.C9006b;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9012h;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.api.p454a.InterfaceC9000j;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.controller.p483b.C9165h;
import sg.bigo.ads.core.p498d.C9252a;

/* renamed from: sg.bigo.ads.controller.c.b */
/* loaded from: classes4.dex */
public class C9168b implements InterfaceC9007c {

    /* renamed from: A */
    int f26768A;

    /* renamed from: B */
    private JSONObject f26769B;

    /* renamed from: C */
    private final long f26770C;

    /* renamed from: E */
    private final long f26772E;

    /* renamed from: F */
    private final InterfaceC9012h f26773F;

    /* renamed from: G */
    private long f26774G;

    /* renamed from: H */
    private int f26775H;

    /* renamed from: I */
    private int f26776I;

    /* renamed from: K */
    private boolean f26778K;

    /* renamed from: L */
    private long f26779L;

    /* renamed from: M */
    private final String f26780M;

    /* renamed from: N */
    private String f26781N;

    /* renamed from: O */
    private boolean f26782O;

    /* renamed from: P */
    private boolean f26783P;

    /* renamed from: Q */
    private String f26784Q;

    /* renamed from: S */
    private final double f26786S;

    /* renamed from: T */
    private String f26787T;

    /* renamed from: U */
    private final boolean f26788U;

    /* renamed from: V */
    private String f26789V;

    /* renamed from: W */
    private String f26790W;

    /* renamed from: X */
    private String f26791X;

    /* renamed from: Y */
    private InterfaceC9007c.d f26792Y;

    /* renamed from: a */
    List<InterfaceC9007c> f26793a;

    /* renamed from: b */
    protected final InterfaceC8999i f26794b;

    /* renamed from: c */
    protected String f26795c;

    /* renamed from: d */
    protected String f26796d;

    /* renamed from: e */
    protected String f26797e;

    /* renamed from: f */
    protected String f26798f;

    /* renamed from: g */
    protected final String f26799g;

    /* renamed from: h */
    protected int f26800h;

    /* renamed from: i */
    protected int f26801i;

    /* renamed from: j */
    protected long f26802j;

    /* renamed from: k */
    protected String f26803k;

    /* renamed from: l */
    protected String f26804l;

    /* renamed from: m */
    protected InterfaceC9007c.e f26805m;

    /* renamed from: n */
    protected InterfaceC9007c.f[] f26806n;

    /* renamed from: o */
    protected InterfaceC9007c.f[] f26807o;

    /* renamed from: p */
    protected InterfaceC9007c.f[] f26808p;

    /* renamed from: q */
    protected InterfaceC9007c.f[] f26809q;

    /* renamed from: r */
    protected List<InterfaceC9007c.c> f26810r;

    /* renamed from: s */
    protected String f26811s;

    /* renamed from: t */
    protected long f26812t;

    /* renamed from: u */
    protected String f26813u;

    /* renamed from: v */
    protected String f26814v;

    /* renamed from: w */
    protected InterfaceC9007c.b f26815w;

    /* renamed from: x */
    protected InterfaceC9007c.a f26816x;

    /* renamed from: y */
    InterfaceC9000j f26817y;

    /* renamed from: z */
    public String f26818z;

    /* renamed from: J */
    private int f26777J = 0;

    /* renamed from: R */
    private int f26785R = 2;

    /* renamed from: D */
    private final long f26771D = SystemClock.elapsedRealtime();

    protected C9168b(long j2, InterfaceC9012h interfaceC9012h, InterfaceC8999i interfaceC8999i, JSONObject jSONObject) {
        this.f26772E = j2;
        this.f26773F = interfaceC9012h;
        this.f26794b = interfaceC8999i;
        this.f26795c = jSONObject.optString("ad_id", "");
        this.f26796d = jSONObject.optString("title", "");
        this.f26797e = jSONObject.optString("description", "");
        this.f26798f = jSONObject.optString(C7198a.h.f17560G0, "");
        String optString = jSONObject.optString("dsp_name", "");
        this.f26799g = optString;
        this.f26788U = "BigoDsp".equalsIgnoreCase(optString);
        this.f26800h = jSONObject.optInt("adx_type", 0);
        this.f26801i = jSONObject.optInt("ad_type", -1);
        this.f26802j = jSONObject.optLong(C6894a.f14606D0);
        this.f26803k = jSONObject.optString(CampaignEx.JSON_KEY_CREATIVE_ID, "");
        this.f26804l = jSONObject.optString("series_id", "");
        JSONObject optJSONObject = jSONObject.optJSONObject("privacy");
        if (optJSONObject != null) {
            this.f26805m = new C9181o(optJSONObject);
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("track_clicks_third");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i2);
                if (optJSONObject2 != null) {
                    arrayList.add(new C9182p(optJSONObject2));
                }
            }
            InterfaceC9007c.f[] fVarArr = new InterfaceC9007c.f[arrayList.size()];
            this.f26807o = fVarArr;
            this.f26807o = (InterfaceC9007c.f[]) arrayList.toArray(fVarArr);
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray("track_impls_third");
        if (optJSONArray2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                JSONObject optJSONObject3 = optJSONArray2.optJSONObject(i3);
                if (optJSONObject3 != null) {
                    arrayList2.add(new C9182p(optJSONObject3));
                }
            }
            InterfaceC9007c.f[] fVarArr2 = new InterfaceC9007c.f[arrayList2.size()];
            this.f26806n = fVarArr2;
            this.f26806n = (InterfaceC9007c.f[]) arrayList2.toArray(fVarArr2);
        }
        JSONArray optJSONArray3 = jSONObject.optJSONArray("ad_nurls");
        if (optJSONArray3 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (int i4 = 0; i4 < optJSONArray3.length(); i4++) {
                JSONObject optJSONObject4 = optJSONArray3.optJSONObject(i4);
                if (optJSONObject4 != null) {
                    arrayList3.add(new C9182p(optJSONObject4));
                }
            }
            InterfaceC9007c.f[] fVarArr3 = new InterfaceC9007c.f[arrayList3.size()];
            this.f26808p = fVarArr3;
            this.f26808p = (InterfaceC9007c.f[]) arrayList3.toArray(fVarArr3);
        }
        JSONArray optJSONArray4 = jSONObject.optJSONArray("ad_lurls");
        if (optJSONArray4 != null) {
            ArrayList arrayList4 = new ArrayList();
            for (int i5 = 0; i5 < optJSONArray4.length(); i5++) {
                JSONObject optJSONObject5 = optJSONArray4.optJSONObject(i5);
                if (optJSONObject5 != null) {
                    arrayList4.add(new C9182p(optJSONObject5));
                }
            }
            InterfaceC9007c.f[] fVarArr4 = new InterfaceC9007c.f[arrayList4.size()];
            this.f26809q = fVarArr4;
            this.f26809q = (InterfaceC9007c.f[]) arrayList4.toArray(fVarArr4);
        }
        this.f26810r = new ArrayList();
        JSONArray optJSONArray5 = jSONObject.optJSONArray("om_data");
        if (optJSONArray5 != null) {
            this.f26810r = new ArrayList();
            for (int i6 = 0; i6 < optJSONArray5.length(); i6++) {
                this.f26810r.add(new C9179m(optJSONArray5.optJSONObject(i6)));
            }
        }
        this.f26811s = jSONObject.optString("enc_price", "");
        this.f26815w = new C9177k(jSONObject);
        this.f26816x = new C9172f(jSONObject);
        this.f26812t = jSONObject.optLong("switch_bit_map", 0L);
        this.f26813u = jSONObject.optString("abflags", "");
        this.f26770C = jSONObject.optLong("expired_interval", 0L);
        this.f26814v = jSONObject.optString("mapping_slot", "");
        this.f26774G = jSONObject.optLong("probe_interval");
        this.f26775H = jSONObject.optInt("playable_ad_switch", 0);
        this.f26818z = jSONObject.optString("req_slot");
        String optString2 = jSONObject.optString("interstitial_style_getad_config");
        if (!TextUtils.isEmpty(optString2)) {
            try {
                this.f26817y = new C9165h(new JSONObject(optString2));
            } catch (JSONException unused) {
            }
        }
        this.f26781N = jSONObject.optString(C7198a.h.f17558F0);
        this.f26780M = jSONObject.optString("sdk_style_id");
        this.f26782O = jSONObject.optInt("banner_show_ad", 0) == 1;
        this.f26783P = jSONObject.optInt("banner_show_domain", 0) == 1;
        this.f26784Q = jSONObject.optString("ru_ad_marker");
        this.f26786S = (jSONObject.optLong("bid_price", 0L) * 1.0d) / 1.0E8d;
        this.f26787T = jSONObject.optString("adx_country");
        if (C9006b.m30068d(this.f26801i)) {
            this.f26769B = jSONObject;
        }
        this.f26789V = jSONObject.optString("ad_bundle_id", "");
        this.f26790W = jSONObject.optString("pop_h5");
        this.f26791X = jSONObject.optString("pop_img");
        JSONObject optJSONObject6 = jSONObject.optJSONObject("pop_page");
        if (optJSONObject6 != null) {
            this.f26792Y = new C9180n(optJSONObject6);
        }
        int optInt = jSONObject.optInt("ad_resp_type");
        this.f26768A = optInt;
        if (optInt == 1) {
            m30898a(jSONObject, j2, interfaceC9012h, interfaceC8999i);
        }
    }

    /* renamed from: a */
    public static C9168b m30896a(long j2, InterfaceC9012h interfaceC9012h, InterfaceC8999i interfaceC8999i, String str) {
        try {
            return m30897a(j2, interfaceC9012h, interfaceC8999i, new JSONObject(str));
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static C9168b m30897a(long j2, InterfaceC9012h interfaceC9012h, InterfaceC8999i interfaceC8999i, JSONObject jSONObject) {
        int optInt = jSONObject.optInt("adx_type", 0);
        if (optInt == 1 || optInt == 2) {
            return new C9178l(j2, interfaceC9012h, interfaceC8999i, jSONObject);
        }
        if (optInt != 3) {
            return null;
        }
        return new C9170d(j2, interfaceC9012h, interfaceC8999i, jSONObject);
    }

    /* renamed from: a */
    private void m30898a(JSONObject jSONObject, long j2, InterfaceC9012h interfaceC9012h, InterfaceC8999i interfaceC8999i) {
        JSONArray optJSONArray = jSONObject.optJSONArray(CampaignUnit.JSON_KEY_ADS);
        ArrayList arrayList = null;
        if (optJSONArray != null && optJSONArray.length() > 0) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                if (optJSONObject != null) {
                    C9168b m30897a = m30897a(j2, interfaceC9012h, interfaceC8999i, optJSONObject);
                    if (m30897a != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        m30897a.f26768A = this.f26768A;
                        arrayList.add(m30897a);
                    } else {
                        C9252a.m31116a(1005, 10205, "Error ad in ads");
                    }
                }
            }
        }
        this.f26793a = arrayList;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: A */
    public final InterfaceC9007c.f[] mo30070A() {
        return this.f26807o;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: B */
    public final InterfaceC9007c.f[] mo30071B() {
        return this.f26808p;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: C */
    public final InterfaceC9007c.f[] mo30072C() {
        return this.f26809q;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: D */
    public final List<InterfaceC9007c.c> mo30073D() {
        return this.f26810r;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: E */
    public final String mo30074E() {
        return this.f26811s;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: F */
    public final String mo30075F() {
        return this.f26813u;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: G */
    public final boolean mo30076G() {
        return (!this.f26778K || this.f26779L <= 0) ? SystemClock.elapsedRealtime() - this.f26771D >= this.f26770C * 1000 : System.currentTimeMillis() > this.f26779L;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c A[RETURN] */
    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long mo30077H() {
        /*
            r9 = this;
            boolean r0 = r9.f26778K
            r1 = 0
            if (r0 == 0) goto L1f
            long r3 = r9.f26779L
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L1f
            long r5 = r9.f26770C
            r7 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 * r7
            long r3 = r3 - r5
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L1d
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r3
            goto L27
        L1d:
            r5 = r1
            goto L27
        L1f:
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r5 = r9.f26771D
            long r5 = r3 - r5
        L27:
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L2c
            return r5
        L2c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.p484c.C9168b.mo30077H():long");
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: I */
    public final long mo30078I() {
        return this.f26770C;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: J */
    public final String mo30079J() {
        return this.f26814v;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: K */
    public final InterfaceC9007c.b mo30080K() {
        return this.f26815w;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: L */
    public final InterfaceC9007c.a mo30081L() {
        return this.f26816x;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: M */
    public final int mo30082M() {
        return this.f26768A;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: N */
    public final long mo30083N() {
        return this.f26772E;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: O */
    public final InterfaceC9012h mo30084O() {
        return this.f26773F;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: P */
    public final long mo30085P() {
        return this.f26774G;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: Q */
    public final String mo30086Q() {
        return (this.f26801i == 3 && this.f26800h == 3) ? "1999999" : !C9132q.m30789a((CharSequence) this.f26780M) ? this.f26780M : this.f26794b.mo30019o();
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: R */
    public final boolean mo30087R() {
        return this.f26775H == 1;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: S */
    public final int mo30088S() {
        return this.f26776I;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: T */
    public final int mo30089T() {
        return this.f26777J;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: U */
    public final JSONObject mo30090U() {
        return this.f26769B;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: V */
    public final void mo30091V() {
        this.f26778K = true;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: W */
    public final boolean mo30092W() {
        return this.f26778K;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: X */
    public final double mo30093X() {
        return this.f26786S;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: Y */
    public final int mo30094Y() {
        return this.f26794b.mo30025u();
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: Z */
    public final boolean mo30095Z() {
        return this.f26794b.mo30025u() == 2;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: a */
    public final String mo30096a() {
        return this.f26794b.mo30015k();
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: a */
    public final void mo30097a(long j2) {
        this.f26779L = j2;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: a */
    public final void mo30098a(boolean z) {
        this.f26785R = z ? 1 : 2;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: a */
    public final boolean mo30099a(int i2) {
        return (this.f26812t & ((long) i2)) > 0;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: aa */
    public final boolean mo30100aa() {
        return this.f26788U;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: ab */
    public final List<InterfaceC9007c> mo30101ab() {
        return this.f26793a;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: b */
    public final InterfaceC8999i mo30102b() {
        return this.f26794b;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: b */
    public final void mo30103b(int i2) {
        this.f26776I = i2;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: c */
    public final InterfaceC9000j mo30104c() {
        return this.f26817y;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: c */
    public final void mo30105c(int i2) {
        this.f26777J = i2;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: d */
    public final int mo30106d() {
        return this.f26785R;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: e */
    public final boolean mo30107e() {
        InterfaceC9000j interfaceC9000j = this.f26817y;
        return interfaceC9000j != null && interfaceC9000j.mo30028a("endpage.ad_component_layout") == 5;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: f */
    public final String mo30108f() {
        return this.f26781N;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: g */
    public final boolean mo30109g() {
        return this.f26782O;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: h */
    public final boolean mo30110h() {
        return this.f26783P;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: i */
    public final String mo30111i() {
        return this.f26784Q;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: j */
    public final String mo30112j() {
        return this.f26787T;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: k */
    public final String mo30113k() {
        return this.f26789V;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: l */
    public final String mo30114l() {
        return this.f26790W;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: m */
    public final String mo30115m() {
        return this.f26791X;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: n */
    public final InterfaceC9007c.d mo30116n() {
        return this.f26792Y;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: o */
    public final String mo30117o() {
        return this.f26795c;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: p */
    public String mo30118p() {
        if (!C9132q.m30789a((CharSequence) this.f26796d)) {
            return this.f26796d;
        }
        InterfaceC9007c.d dVar = this.f26792Y;
        return (dVar == null || C9132q.m30789a((CharSequence) dVar.mo30146b())) ? this.f26796d : this.f26792Y.mo30146b();
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: q */
    public String mo30119q() {
        if (!C9132q.m30789a((CharSequence) this.f26797e)) {
            return this.f26797e;
        }
        InterfaceC9007c.d dVar = this.f26792Y;
        return (dVar == null || C9132q.m30789a((CharSequence) dVar.mo30147c())) ? this.f26797e : this.f26792Y.mo30147c();
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: r */
    public final String mo30120r() {
        return this.f26798f;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: s */
    public final String mo30121s() {
        return this.f26799g;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: t */
    public final int mo30122t() {
        return this.f26800h;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: u */
    public final int mo30123u() {
        return this.f26801i;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: v */
    public final long mo30124v() {
        return this.f26802j;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: w */
    public final String mo30125w() {
        return this.f26803k;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: x */
    public final String mo30126x() {
        return this.f26804l;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: y */
    public final InterfaceC9007c.e mo30127y() {
        return this.f26805m;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: z */
    public final InterfaceC9007c.f[] mo30128z() {
        return this.f26806n;
    }
}
