package com.mbridge.msdk.foundation.same.net.g;

import android.net.Uri;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.e.a.a.g;
import com.mbridge.msdk.e.o;
import com.mbridge.msdk.e.w;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.report.h;
import com.mbridge.msdk.foundation.same.report.i;
import com.mbridge.msdk.foundation.same.report.t;
import com.mbridge.msdk.foundation.same.report.u;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;

/* compiled from: RequestUrlUtil.java */
/* loaded from: classes3.dex */
public final class d {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;
    public String J;
    public int K;
    public int L;
    public boolean M;
    public ArrayList<String> N;
    public ArrayList<String> O;
    private final String P;
    private boolean Q;
    private int R;
    private String S;
    private String T;
    private String U;
    private String V;
    private String W;
    private String X;
    private String Y;
    private String Z;

    /* renamed from: a, reason: collision with root package name */
    public String f13865a;
    private String aa;
    private String ab;
    private String ac;
    private String ad;
    private String ae;
    private String af;

    /* renamed from: b, reason: collision with root package name */
    public String f13866b;

    /* renamed from: c, reason: collision with root package name */
    public String f13867c;

    /* renamed from: d, reason: collision with root package name */
    public String f13868d;

    /* renamed from: e, reason: collision with root package name */
    public String f13869e;

    /* renamed from: f, reason: collision with root package name */
    public String f13870f;

    /* renamed from: g, reason: collision with root package name */
    public String f13871g;

    /* renamed from: h, reason: collision with root package name */
    public String f13872h;

    /* renamed from: i, reason: collision with root package name */
    public String f13873i;

    /* renamed from: j, reason: collision with root package name */
    public String f13874j;

    /* renamed from: k, reason: collision with root package name */
    public String f13875k;

    /* renamed from: l, reason: collision with root package name */
    public int f13876l;

    /* renamed from: m, reason: collision with root package name */
    public int f13877m;

    /* renamed from: n, reason: collision with root package name */
    public int f13878n;

    /* renamed from: o, reason: collision with root package name */
    public int f13879o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f13880p;

    /* renamed from: q, reason: collision with root package name */
    public int f13881q;

    /* renamed from: r, reason: collision with root package name */
    public String f13882r;

    /* renamed from: s, reason: collision with root package name */
    public String f13883s;
    public String t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;

    /* compiled from: RequestUrlUtil.java */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final d f13884a = new d();
    }

    private d() {
        this.P = "RequestUrlUtil";
        this.Q = true;
        this.R = 0;
        this.S = DomainNameUtils.getInstance().DEFAULT_HB_HOST;
        this.f13865a = DomainNameUtils.getInstance().DEFAULT_HOST_ANALYTICS;
        this.f13866b = DomainNameUtils.getInstance().DEFAULT_HOST_REVENUE_DEFAULT;
        this.f13867c = DomainNameUtils.getInstance().DEFAULT_HOST_MONITOR_DEFAULT;
        this.f13868d = DomainNameUtils.getInstance().DEFAULT_HOST_API;
        this.f13869e = DomainNameUtils.getInstance().DEFAULT_HOST_SETTING;
        this.f13870f = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_SETTING;
        this.f13871g = DomainNameUtils.getInstance().DEFAULT_HOST_APPLETS;
        this.f13872h = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_ANALYTICS;
        this.f13873i = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_REVENUE;
        this.f13874j = DomainNameUtils.getInstance().DEFAULT_HOST_PRIVACY;
        this.f13875k = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_MONITOR;
        this.f13876l = 9377;
        this.f13877m = 9988;
        this.f13878n = 9377;
        this.f13879o = 9377;
        this.f13880p = false;
        this.f13881q = 1;
        this.T = "/bid";
        this.U = "/load";
        this.V = "/openapi/ad/v3";
        this.W = "/openapi/ad/v4";
        this.X = "/openapi/ad/v5";
        this.Y = "/image";
        this.Z = "/mapping";
        this.aa = "/setting";
        this.ab = "/sdk/customid";
        this.ac = "/rewardsetting";
        this.ad = "/appwall/setting";
        this.ae = "/batchPaidEvent";
        this.af = "";
        this.f13882r = this.S + this.T;
        this.f13883s = this.S + this.U;
        this.t = this.f13868d + this.V;
        this.u = this.f13868d + this.W;
        this.v = this.f13868d + this.X;
        this.w = this.f13868d + this.Y;
        this.x = this.f13869e + this.aa;
        this.y = this.f13869e + this.ab;
        this.z = this.f13869e + this.ac;
        this.A = this.f13869e + this.Z;
        this.B = this.f13869e + this.ad;
        this.C = this.f13870f + this.aa;
        this.D = this.f13870f + this.ab;
        this.E = this.f13870f + this.ac;
        this.F = this.f13870f + this.Z;
        this.G = this.f13870f + this.ad;
        this.H = this.f13866b + this.ae;
        this.I = this.f13866b + this.af;
        this.J = DomainNameUtils.getInstance().DEFAULT_CDN_SPARE_SETTING_URL;
        this.K = 0;
        this.L = 0;
        this.M = false;
        this.N = DomainNameUtils.getInstance().SPARE_SETTING_HOST;
        this.O = DomainNameUtils.getInstance().SPARE_TCP_SETTING_HOST;
    }

    public static d a() {
        return a.f13884a;
    }

    public final int b() {
        return this.R;
    }

    public final void a(int i2) {
        this.R = i2;
    }

    public final String a(String str, int i2) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] split = str.split("_");
                if (split.length > 1) {
                    return a(true, split[1]);
                }
                return a(true, "");
            }
        } catch (Exception e2) {
            aa.d("RequestUrlUtil", e2.getMessage());
        }
        return i2 % 2 == 0 ? this.v : this.t;
    }

    public final String a(boolean z, String str) {
        if (z) {
            if (this.f13883s.contains(JsonUtils.EMPTY_JSON) && !TextUtils.isEmpty(str)) {
                return this.f13883s.replace(JsonUtils.EMPTY_JSON, str + "-");
            }
            return this.f13883s.replace(JsonUtils.EMPTY_JSON, "");
        }
        return this.f13882r.replace(JsonUtils.EMPTY_JSON, "");
    }

    public final void c() {
        HashMap<String, String> aE;
        com.mbridge.msdk.c.b g2;
        o oVar;
        e b2 = f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (b2 != null) {
            com.mbridge.msdk.c.a h2 = b2.h();
            if (h2 != null) {
                this.f13873i = h2.c();
                this.f13877m = h2.d();
                this.f13866b = h2.b();
                this.H = this.f13866b + this.ae;
            }
            com.mbridge.msdk.c.b g3 = b2.g();
            if (g3 != null) {
                this.f13875k = g3.b();
                this.f13879o = g3.c();
                this.f13867c = g3.a();
                this.I = this.f13867c + this.af;
                if (b2 != null && (g2 = b2.g()) != null && g2.e() != 1) {
                    int a2 = ac.a().a("monitor", "type", ac.a().a("t_r_t", 0));
                    if (a2 != 0 && a2 != 1) {
                        a2 = 0;
                    }
                    w.a a3 = new w.a().a(new i()).a(new u());
                    if (a2 == 1) {
                        oVar = new o(new t((byte) 2), a.f13884a.f13875k, a.f13884a.f13879o);
                    } else {
                        oVar = new o(new g(), a.f13884a.I, 0);
                    }
                    com.mbridge.msdk.e.t.a().a(com.mbridge.msdk.foundation.controller.b.d().g(), a3.a(a2, oVar).e(ac.a().a("t_m_e_t", 604800000)).a(ac.a().a("t_m_e_s", 50)).d(ac.a().a("t_m_r_c", 50)).b(ac.a().a("t_m_t", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS)).c(ac.a().a("t_m_r_t_s", 2)).a(), g2.d() * 1000, h.c());
                }
            }
            this.f13880p = b2.aK() == 2;
            this.f13881q = b2.aK();
            this.Q = !b2.i(2);
            if (b2.aE() != null && b2.aE().size() > 0 && (aE = b2.aE()) != null && aE.size() > 0) {
                if (aE.containsKey(ApsMetricsDataMap.APSMETRICS_FIELD_VERSION) && !TextUtils.isEmpty(aE.get(ApsMetricsDataMap.APSMETRICS_FIELD_VERSION)) && a(aE.get(ApsMetricsDataMap.APSMETRICS_FIELD_VERSION))) {
                    this.f13868d = aE.get(ApsMetricsDataMap.APSMETRICS_FIELD_VERSION);
                    this.t = this.f13868d + this.V;
                    this.u = this.f13868d + this.W;
                    this.v = this.f13868d + this.X;
                    this.w = this.f13868d + this.Y;
                }
                if (aE.containsKey(CampaignEx.JSON_KEY_HB) && !TextUtils.isEmpty(aE.get(CampaignEx.JSON_KEY_HB)) && a(aE.get(CampaignEx.JSON_KEY_HB))) {
                    this.S = aE.get(CampaignEx.JSON_KEY_HB);
                    this.f13882r = this.S + this.T;
                    this.f13883s = this.S + this.U;
                }
                if (aE.containsKey("lg") && !TextUtils.isEmpty(aE.get("lg"))) {
                    String str = aE.get("lg");
                    if (a(str)) {
                        this.f13865a = str;
                    } else {
                        this.f13872h = str;
                    }
                }
                if (aE.containsKey("lgt") && !TextUtils.isEmpty(aE.get("lgt"))) {
                    String str2 = aE.get("lgt");
                    if (a(str2)) {
                        String b3 = b(str2);
                        if (!TextUtils.isEmpty(b3)) {
                            this.f13872h = b3;
                        }
                    } else {
                        this.f13872h = str2;
                    }
                }
            }
            String E = b2.E();
            if (!TextUtils.isEmpty(E)) {
                this.f13869e = E;
                e();
                this.N.add(0, E);
            }
            String F = b2.F();
            if (TextUtils.isEmpty(F)) {
                return;
            }
            this.f13870f = F;
            f();
            this.O.add(0, F);
        }
    }

    public final boolean d() {
        try {
            if (!this.f13880p) {
                ArrayList<String> arrayList = this.N;
                if (arrayList != null && this.K <= arrayList.size() - 1) {
                    this.f13869e = this.N.get(this.K);
                    e();
                    return true;
                }
            } else {
                ArrayList<String> arrayList2 = this.O;
                if (arrayList2 != null && this.L <= arrayList2.size() - 1) {
                    if (!a(this.O.get(this.L))) {
                        this.f13870f = this.O.get(this.L);
                        f();
                    }
                    return true;
                }
            }
            if (this.M) {
                this.K = 0;
                this.L = 0;
            }
            return false;
        } catch (Throwable th) {
            aa.a("RequestUrlUtil", th.getMessage());
            return false;
        }
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("(https|http)://[-A-Za-z0-9{}+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]").matcher(str.trim()).matches();
    }

    private String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return Uri.parse(str).getHost();
        } catch (Throwable th) {
            aa.d("RequestUrlUtil", th.getMessage());
            return "";
        }
    }

    public final void e() {
        this.x = this.f13869e + this.aa;
        this.y = this.f13869e + this.ab;
        this.z = this.f13869e + this.ac;
        this.A = this.f13869e + this.Z;
        this.B = this.f13869e + this.ad;
    }

    public final void f() {
        this.C = this.f13870f + this.aa;
        this.D = this.f13870f + this.ab;
        this.E = this.f13870f + this.ac;
        this.F = this.f13870f + this.Z;
        this.G = this.f13870f + this.ad;
    }
}
