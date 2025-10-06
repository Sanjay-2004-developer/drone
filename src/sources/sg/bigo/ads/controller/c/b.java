package sg.bigo.ads.controller.c;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.core.c;

/* loaded from: classes4.dex */
public class b implements sg.bigo.ads.api.core.c {
    int A;
    private JSONObject B;
    private final long C;
    private final long E;
    private final sg.bigo.ads.api.core.h F;
    private long G;
    private int H;
    private int I;
    private boolean K;
    private long L;
    private final String M;
    private String N;
    private boolean O;
    private boolean P;
    private String Q;
    private final double S;
    private String T;
    private final boolean U;
    private String V;
    private String W;
    private String X;
    private c.d Y;

    /* renamed from: a, reason: collision with root package name */
    List<sg.bigo.ads.api.core.c> f18970a;

    /* renamed from: b, reason: collision with root package name */
    protected final sg.bigo.ads.api.a.i f18971b;

    /* renamed from: c, reason: collision with root package name */
    protected String f18972c;

    /* renamed from: d, reason: collision with root package name */
    protected String f18973d;

    /* renamed from: e, reason: collision with root package name */
    protected String f18974e;

    /* renamed from: f, reason: collision with root package name */
    protected String f18975f;

    /* renamed from: g, reason: collision with root package name */
    protected final String f18976g;

    /* renamed from: h, reason: collision with root package name */
    protected int f18977h;

    /* renamed from: i, reason: collision with root package name */
    protected int f18978i;

    /* renamed from: j, reason: collision with root package name */
    protected long f18979j;

    /* renamed from: k, reason: collision with root package name */
    protected String f18980k;

    /* renamed from: l, reason: collision with root package name */
    protected String f18981l;

    /* renamed from: m, reason: collision with root package name */
    protected c.e f18982m;

    /* renamed from: n, reason: collision with root package name */
    protected c.f[] f18983n;

    /* renamed from: o, reason: collision with root package name */
    protected c.f[] f18984o;

    /* renamed from: p, reason: collision with root package name */
    protected c.f[] f18985p;

    /* renamed from: q, reason: collision with root package name */
    protected c.f[] f18986q;

    /* renamed from: r, reason: collision with root package name */
    protected List<c.InterfaceC0339c> f18987r;

    /* renamed from: s, reason: collision with root package name */
    protected String f18988s;
    protected long t;
    protected String u;
    protected String v;
    protected c.b w;
    protected c.a x;
    sg.bigo.ads.api.a.j y;
    public String z;
    private int J = 0;
    private int R = 2;
    private final long D = SystemClock.elapsedRealtime();

    protected b(long j2, sg.bigo.ads.api.core.h hVar, sg.bigo.ads.api.a.i iVar, JSONObject jSONObject) {
        this.E = j2;
        this.F = hVar;
        this.f18971b = iVar;
        this.f18972c = jSONObject.optString("ad_id", "");
        this.f18973d = jSONObject.optString("title", "");
        this.f18974e = jSONObject.optString("description", "");
        this.f18975f = jSONObject.optString(a.h.G0, "");
        String optString = jSONObject.optString("dsp_name", "");
        this.f18976g = optString;
        this.U = "BigoDsp".equalsIgnoreCase(optString);
        this.f18977h = jSONObject.optInt("adx_type", 0);
        this.f18978i = jSONObject.optInt("ad_type", -1);
        this.f18979j = jSONObject.optLong(com.ironsource.environment.globaldata.a.D0);
        this.f18980k = jSONObject.optString(CampaignEx.JSON_KEY_CREATIVE_ID, "");
        this.f18981l = jSONObject.optString("series_id", "");
        JSONObject optJSONObject = jSONObject.optJSONObject("privacy");
        if (optJSONObject != null) {
            this.f18982m = new o(optJSONObject);
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("track_clicks_third");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i2);
                if (optJSONObject2 != null) {
                    arrayList.add(new p(optJSONObject2));
                }
            }
            c.f[] fVarArr = new c.f[arrayList.size()];
            this.f18984o = fVarArr;
            this.f18984o = (c.f[]) arrayList.toArray(fVarArr);
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray("track_impls_third");
        if (optJSONArray2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                JSONObject optJSONObject3 = optJSONArray2.optJSONObject(i3);
                if (optJSONObject3 != null) {
                    arrayList2.add(new p(optJSONObject3));
                }
            }
            c.f[] fVarArr2 = new c.f[arrayList2.size()];
            this.f18983n = fVarArr2;
            this.f18983n = (c.f[]) arrayList2.toArray(fVarArr2);
        }
        JSONArray optJSONArray3 = jSONObject.optJSONArray("ad_nurls");
        if (optJSONArray3 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (int i4 = 0; i4 < optJSONArray3.length(); i4++) {
                JSONObject optJSONObject4 = optJSONArray3.optJSONObject(i4);
                if (optJSONObject4 != null) {
                    arrayList3.add(new p(optJSONObject4));
                }
            }
            c.f[] fVarArr3 = new c.f[arrayList3.size()];
            this.f18985p = fVarArr3;
            this.f18985p = (c.f[]) arrayList3.toArray(fVarArr3);
        }
        JSONArray optJSONArray4 = jSONObject.optJSONArray("ad_lurls");
        if (optJSONArray4 != null) {
            ArrayList arrayList4 = new ArrayList();
            for (int i5 = 0; i5 < optJSONArray4.length(); i5++) {
                JSONObject optJSONObject5 = optJSONArray4.optJSONObject(i5);
                if (optJSONObject5 != null) {
                    arrayList4.add(new p(optJSONObject5));
                }
            }
            c.f[] fVarArr4 = new c.f[arrayList4.size()];
            this.f18986q = fVarArr4;
            this.f18986q = (c.f[]) arrayList4.toArray(fVarArr4);
        }
        this.f18987r = new ArrayList();
        JSONArray optJSONArray5 = jSONObject.optJSONArray("om_data");
        if (optJSONArray5 != null) {
            this.f18987r = new ArrayList();
            for (int i6 = 0; i6 < optJSONArray5.length(); i6++) {
                this.f18987r.add(new m(optJSONArray5.optJSONObject(i6)));
            }
        }
        this.f18988s = jSONObject.optString("enc_price", "");
        this.w = new k(jSONObject);
        this.x = new f(jSONObject);
        this.t = jSONObject.optLong("switch_bit_map", 0L);
        this.u = jSONObject.optString("abflags", "");
        this.C = jSONObject.optLong("expired_interval", 0L);
        this.v = jSONObject.optString("mapping_slot", "");
        this.G = jSONObject.optLong("probe_interval");
        this.H = jSONObject.optInt("playable_ad_switch", 0);
        this.z = jSONObject.optString("req_slot");
        String optString2 = jSONObject.optString("interstitial_style_getad_config");
        if (!TextUtils.isEmpty(optString2)) {
            try {
                this.y = new sg.bigo.ads.controller.b.h(new JSONObject(optString2));
            } catch (JSONException unused) {
            }
        }
        this.N = jSONObject.optString(a.h.F0);
        this.M = jSONObject.optString("sdk_style_id");
        this.O = jSONObject.optInt("banner_show_ad", 0) == 1;
        this.P = jSONObject.optInt("banner_show_domain", 0) == 1;
        this.Q = jSONObject.optString("ru_ad_marker");
        this.S = (jSONObject.optLong("bid_price", 0L) * 1.0d) / 1.0E8d;
        this.T = jSONObject.optString("adx_country");
        if (sg.bigo.ads.api.core.b.d(this.f18978i)) {
            this.B = jSONObject;
        }
        this.V = jSONObject.optString("ad_bundle_id", "");
        this.W = jSONObject.optString("pop_h5");
        this.X = jSONObject.optString("pop_img");
        JSONObject optJSONObject6 = jSONObject.optJSONObject("pop_page");
        if (optJSONObject6 != null) {
            this.Y = new n(optJSONObject6);
        }
        int optInt = jSONObject.optInt("ad_resp_type");
        this.A = optInt;
        if (optInt == 1) {
            a(jSONObject, j2, hVar, iVar);
        }
    }

    public static b a(long j2, sg.bigo.ads.api.core.h hVar, sg.bigo.ads.api.a.i iVar, String str) {
        try {
            return a(j2, hVar, iVar, new JSONObject(str));
        } catch (JSONException unused) {
            return null;
        }
    }

    private static b a(long j2, sg.bigo.ads.api.core.h hVar, sg.bigo.ads.api.a.i iVar, JSONObject jSONObject) {
        int optInt = jSONObject.optInt("adx_type", 0);
        if (optInt == 1 || optInt == 2) {
            return new l(j2, hVar, iVar, jSONObject);
        }
        if (optInt != 3) {
            return null;
        }
        return new d(j2, hVar, iVar, jSONObject);
    }

    private void a(JSONObject jSONObject, long j2, sg.bigo.ads.api.core.h hVar, sg.bigo.ads.api.a.i iVar) {
        JSONArray optJSONArray = jSONObject.optJSONArray(CampaignUnit.JSON_KEY_ADS);
        ArrayList arrayList = null;
        if (optJSONArray != null && optJSONArray.length() > 0) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                if (optJSONObject != null) {
                    b a2 = a(j2, hVar, iVar, optJSONObject);
                    if (a2 != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        a2.A = this.A;
                        arrayList.add(a2);
                    } else {
                        sg.bigo.ads.core.d.a.a(1005, 10205, "Error ad in ads");
                    }
                }
            }
        }
        this.f18970a = arrayList;
    }

    @Override // sg.bigo.ads.api.core.c
    public final c.f[] A() {
        return this.f18984o;
    }

    @Override // sg.bigo.ads.api.core.c
    public final c.f[] B() {
        return this.f18985p;
    }

    @Override // sg.bigo.ads.api.core.c
    public final c.f[] C() {
        return this.f18986q;
    }

    @Override // sg.bigo.ads.api.core.c
    public final List<c.InterfaceC0339c> D() {
        return this.f18987r;
    }

    @Override // sg.bigo.ads.api.core.c
    public final String E() {
        return this.f18988s;
    }

    @Override // sg.bigo.ads.api.core.c
    public final String F() {
        return this.u;
    }

    @Override // sg.bigo.ads.api.core.c
    public final boolean G() {
        return (!this.K || this.L <= 0) ? SystemClock.elapsedRealtime() - this.D >= this.C * 1000 : System.currentTimeMillis() > this.L;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c A[RETURN] */
    @Override // sg.bigo.ads.api.core.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long H() {
        /*
            r9 = this;
            boolean r0 = r9.K
            r1 = 0
            if (r0 == 0) goto L1f
            long r3 = r9.L
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L1f
            long r5 = r9.C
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
            long r5 = r9.D
            long r5 = r3 - r5
        L27:
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L2c
            return r5
        L2c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.c.b.H():long");
    }

    @Override // sg.bigo.ads.api.core.c
    public final long I() {
        return this.C;
    }

    @Override // sg.bigo.ads.api.core.c
    public final String J() {
        return this.v;
    }

    @Override // sg.bigo.ads.api.core.c
    public final c.b K() {
        return this.w;
    }

    @Override // sg.bigo.ads.api.core.c
    public final c.a L() {
        return this.x;
    }

    @Override // sg.bigo.ads.api.core.c
    public final int M() {
        return this.A;
    }

    @Override // sg.bigo.ads.api.core.c
    public final long N() {
        return this.E;
    }

    @Override // sg.bigo.ads.api.core.c
    public final sg.bigo.ads.api.core.h O() {
        return this.F;
    }

    @Override // sg.bigo.ads.api.core.c
    public final long P() {
        return this.G;
    }

    @Override // sg.bigo.ads.api.core.c
    public final String Q() {
        return (this.f18978i == 3 && this.f18977h == 3) ? "1999999" : !sg.bigo.ads.common.utils.q.a((CharSequence) this.M) ? this.M : this.f18971b.o();
    }

    @Override // sg.bigo.ads.api.core.c
    public final boolean R() {
        return this.H == 1;
    }

    @Override // sg.bigo.ads.api.core.c
    public final int S() {
        return this.I;
    }

    @Override // sg.bigo.ads.api.core.c
    public final int T() {
        return this.J;
    }

    @Override // sg.bigo.ads.api.core.c
    public final JSONObject U() {
        return this.B;
    }

    @Override // sg.bigo.ads.api.core.c
    public final void V() {
        this.K = true;
    }

    @Override // sg.bigo.ads.api.core.c
    public final boolean W() {
        return this.K;
    }

    @Override // sg.bigo.ads.api.core.c
    public final double X() {
        return this.S;
    }

    @Override // sg.bigo.ads.api.core.c
    public final int Y() {
        return this.f18971b.u();
    }

    @Override // sg.bigo.ads.api.core.c
    public final boolean Z() {
        return this.f18971b.u() == 2;
    }

    @Override // sg.bigo.ads.api.core.c
    public final String a() {
        return this.f18971b.k();
    }

    @Override // sg.bigo.ads.api.core.c
    public final void a(long j2) {
        this.L = j2;
    }

    @Override // sg.bigo.ads.api.core.c
    public final void a(boolean z) {
        this.R = z ? 1 : 2;
    }

    @Override // sg.bigo.ads.api.core.c
    public final boolean a(int i2) {
        return (this.t & ((long) i2)) > 0;
    }

    @Override // sg.bigo.ads.api.core.c
    public final boolean aa() {
        return this.U;
    }

    @Override // sg.bigo.ads.api.core.c
    public final List<sg.bigo.ads.api.core.c> ab() {
        return this.f18970a;
    }

    @Override // sg.bigo.ads.api.core.c
    public final sg.bigo.ads.api.a.i b() {
        return this.f18971b;
    }

    @Override // sg.bigo.ads.api.core.c
    public final void b(int i2) {
        this.I = i2;
    }

    @Override // sg.bigo.ads.api.core.c
    public final sg.bigo.ads.api.a.j c() {
        return this.y;
    }

    @Override // sg.bigo.ads.api.core.c
    public final void c(int i2) {
        this.J = i2;
    }

    @Override // sg.bigo.ads.api.core.c
    public final int d() {
        return this.R;
    }

    @Override // sg.bigo.ads.api.core.c
    public final boolean e() {
        sg.bigo.ads.api.a.j jVar = this.y;
        return jVar != null && jVar.a("endpage.ad_component_layout") == 5;
    }

    @Override // sg.bigo.ads.api.core.c
    public final String f() {
        return this.N;
    }

    @Override // sg.bigo.ads.api.core.c
    public final boolean g() {
        return this.O;
    }

    @Override // sg.bigo.ads.api.core.c
    public final boolean h() {
        return this.P;
    }

    @Override // sg.bigo.ads.api.core.c
    public final String i() {
        return this.Q;
    }

    @Override // sg.bigo.ads.api.core.c
    public final String j() {
        return this.T;
    }

    @Override // sg.bigo.ads.api.core.c
    public final String k() {
        return this.V;
    }

    @Override // sg.bigo.ads.api.core.c
    public final String l() {
        return this.W;
    }

    @Override // sg.bigo.ads.api.core.c
    public final String m() {
        return this.X;
    }

    @Override // sg.bigo.ads.api.core.c
    public final c.d n() {
        return this.Y;
    }

    @Override // sg.bigo.ads.api.core.c
    public final String o() {
        return this.f18972c;
    }

    @Override // sg.bigo.ads.api.core.c
    public String p() {
        if (!sg.bigo.ads.common.utils.q.a((CharSequence) this.f18973d)) {
            return this.f18973d;
        }
        c.d dVar = this.Y;
        return (dVar == null || sg.bigo.ads.common.utils.q.a((CharSequence) dVar.b())) ? this.f18973d : this.Y.b();
    }

    @Override // sg.bigo.ads.api.core.c
    public String q() {
        if (!sg.bigo.ads.common.utils.q.a((CharSequence) this.f18974e)) {
            return this.f18974e;
        }
        c.d dVar = this.Y;
        return (dVar == null || sg.bigo.ads.common.utils.q.a((CharSequence) dVar.c())) ? this.f18974e : this.Y.c();
    }

    @Override // sg.bigo.ads.api.core.c
    public final String r() {
        return this.f18975f;
    }

    @Override // sg.bigo.ads.api.core.c
    public final String s() {
        return this.f18976g;
    }

    @Override // sg.bigo.ads.api.core.c
    public final int t() {
        return this.f18977h;
    }

    @Override // sg.bigo.ads.api.core.c
    public final int u() {
        return this.f18978i;
    }

    @Override // sg.bigo.ads.api.core.c
    public final long v() {
        return this.f18979j;
    }

    @Override // sg.bigo.ads.api.core.c
    public final String w() {
        return this.f18980k;
    }

    @Override // sg.bigo.ads.api.core.c
    public final String x() {
        return this.f18981l;
    }

    @Override // sg.bigo.ads.api.core.c
    public final c.e y() {
        return this.f18982m;
    }

    @Override // sg.bigo.ads.api.core.c
    public final c.f[] z() {
        return this.f18983n;
    }
}
