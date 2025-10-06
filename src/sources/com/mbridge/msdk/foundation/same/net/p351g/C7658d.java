package com.mbridge.msdk.foundation.same.net.p351g;

import android.net.Uri;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.report.C7692h;
import com.mbridge.msdk.foundation.same.report.C7693i;
import com.mbridge.msdk.foundation.same.report.C7704t;
import com.mbridge.msdk.foundation.same.report.C7705u;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import com.mbridge.msdk.p312c.C7344a;
import com.mbridge.msdk.p312c.C7348b;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p327e.C7510o;
import com.mbridge.msdk.p327e.C7515t;
import com.mbridge.msdk.p327e.C7518w;
import com.mbridge.msdk.p327e.p328a.p329a.C7470g;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;

/* compiled from: RequestUrlUtil.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.g.d */
/* loaded from: classes3.dex */
public final class C7658d {

    /* renamed from: A */
    public String f20728A;

    /* renamed from: B */
    public String f20729B;

    /* renamed from: C */
    public String f20730C;

    /* renamed from: D */
    public String f20731D;

    /* renamed from: E */
    public String f20732E;

    /* renamed from: F */
    public String f20733F;

    /* renamed from: G */
    public String f20734G;

    /* renamed from: H */
    public String f20735H;

    /* renamed from: I */
    public String f20736I;

    /* renamed from: J */
    public String f20737J;

    /* renamed from: K */
    public int f20738K;

    /* renamed from: L */
    public int f20739L;

    /* renamed from: M */
    public boolean f20740M;

    /* renamed from: N */
    public ArrayList<String> f20741N;

    /* renamed from: O */
    public ArrayList<String> f20742O;

    /* renamed from: P */
    private final String f20743P;

    /* renamed from: Q */
    private boolean f20744Q;

    /* renamed from: R */
    private int f20745R;

    /* renamed from: S */
    private String f20746S;

    /* renamed from: T */
    private String f20747T;

    /* renamed from: U */
    private String f20748U;

    /* renamed from: V */
    private String f20749V;

    /* renamed from: W */
    private String f20750W;

    /* renamed from: X */
    private String f20751X;

    /* renamed from: Y */
    private String f20752Y;

    /* renamed from: Z */
    private String f20753Z;

    /* renamed from: a */
    public String f20754a;

    /* renamed from: aa */
    private String f20755aa;

    /* renamed from: ab */
    private String f20756ab;

    /* renamed from: ac */
    private String f20757ac;

    /* renamed from: ad */
    private String f20758ad;

    /* renamed from: ae */
    private String f20759ae;

    /* renamed from: af */
    private String f20760af;

    /* renamed from: b */
    public String f20761b;

    /* renamed from: c */
    public String f20762c;

    /* renamed from: d */
    public String f20763d;

    /* renamed from: e */
    public String f20764e;

    /* renamed from: f */
    public String f20765f;

    /* renamed from: g */
    public String f20766g;

    /* renamed from: h */
    public String f20767h;

    /* renamed from: i */
    public String f20768i;

    /* renamed from: j */
    public String f20769j;

    /* renamed from: k */
    public String f20770k;

    /* renamed from: l */
    public int f20771l;

    /* renamed from: m */
    public int f20772m;

    /* renamed from: n */
    public int f20773n;

    /* renamed from: o */
    public int f20774o;

    /* renamed from: p */
    public boolean f20775p;

    /* renamed from: q */
    public int f20776q;

    /* renamed from: r */
    public String f20777r;

    /* renamed from: s */
    public String f20778s;

    /* renamed from: t */
    public String f20779t;

    /* renamed from: u */
    public String f20780u;

    /* renamed from: v */
    public String f20781v;

    /* renamed from: w */
    public String f20782w;

    /* renamed from: x */
    public String f20783x;

    /* renamed from: y */
    public String f20784y;

    /* renamed from: z */
    public String f20785z;

    /* compiled from: RequestUrlUtil.java */
    /* renamed from: com.mbridge.msdk.foundation.same.net.g.d$a */
    private static class a {

        /* renamed from: a */
        private static final C7658d f20786a = new C7658d();
    }

    private C7658d() {
        this.f20743P = "RequestUrlUtil";
        this.f20744Q = true;
        this.f20745R = 0;
        this.f20746S = DomainNameUtils.getInstance().DEFAULT_HB_HOST;
        this.f20754a = DomainNameUtils.getInstance().DEFAULT_HOST_ANALYTICS;
        this.f20761b = DomainNameUtils.getInstance().DEFAULT_HOST_REVENUE_DEFAULT;
        this.f20762c = DomainNameUtils.getInstance().DEFAULT_HOST_MONITOR_DEFAULT;
        this.f20763d = DomainNameUtils.getInstance().DEFAULT_HOST_API;
        this.f20764e = DomainNameUtils.getInstance().DEFAULT_HOST_SETTING;
        this.f20765f = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_SETTING;
        this.f20766g = DomainNameUtils.getInstance().DEFAULT_HOST_APPLETS;
        this.f20767h = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_ANALYTICS;
        this.f20768i = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_REVENUE;
        this.f20769j = DomainNameUtils.getInstance().DEFAULT_HOST_PRIVACY;
        this.f20770k = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_MONITOR;
        this.f20771l = 9377;
        this.f20772m = 9988;
        this.f20773n = 9377;
        this.f20774o = 9377;
        this.f20775p = false;
        this.f20776q = 1;
        this.f20747T = "/bid";
        this.f20748U = "/load";
        this.f20749V = "/openapi/ad/v3";
        this.f20750W = "/openapi/ad/v4";
        this.f20751X = "/openapi/ad/v5";
        this.f20752Y = "/image";
        this.f20753Z = "/mapping";
        this.f20755aa = "/setting";
        this.f20756ab = "/sdk/customid";
        this.f20757ac = "/rewardsetting";
        this.f20758ad = "/appwall/setting";
        this.f20759ae = "/batchPaidEvent";
        this.f20760af = "";
        this.f20777r = this.f20746S + this.f20747T;
        this.f20778s = this.f20746S + this.f20748U;
        this.f20779t = this.f20763d + this.f20749V;
        this.f20780u = this.f20763d + this.f20750W;
        this.f20781v = this.f20763d + this.f20751X;
        this.f20782w = this.f20763d + this.f20752Y;
        this.f20783x = this.f20764e + this.f20755aa;
        this.f20784y = this.f20764e + this.f20756ab;
        this.f20785z = this.f20764e + this.f20757ac;
        this.f20728A = this.f20764e + this.f20753Z;
        this.f20729B = this.f20764e + this.f20758ad;
        this.f20730C = this.f20765f + this.f20755aa;
        this.f20731D = this.f20765f + this.f20756ab;
        this.f20732E = this.f20765f + this.f20757ac;
        this.f20733F = this.f20765f + this.f20753Z;
        this.f20734G = this.f20765f + this.f20758ad;
        this.f20735H = this.f20761b + this.f20759ae;
        this.f20736I = this.f20761b + this.f20760af;
        this.f20737J = DomainNameUtils.getInstance().DEFAULT_CDN_SPARE_SETTING_URL;
        this.f20738K = 0;
        this.f20739L = 0;
        this.f20740M = false;
        this.f20741N = DomainNameUtils.getInstance().SPARE_SETTING_HOST;
        this.f20742O = DomainNameUtils.getInstance().SPARE_TCP_SETTING_HOST;
    }

    /* renamed from: a */
    public static C7658d m25828a() {
        return a.f20786a;
    }

    /* renamed from: b */
    public final int m25834b() {
        return this.f20745R;
    }

    /* renamed from: a */
    public final void m25833a(int i2) {
        this.f20745R = i2;
    }

    /* renamed from: a */
    public final String m25831a(String str, int i2) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] split = str.split("_");
                if (split.length > 1) {
                    return m25832a(true, split[1]);
                }
                return m25832a(true, "");
            }
        } catch (Exception e2) {
            C7712aa.m26198d("RequestUrlUtil", e2.getMessage());
        }
        return i2 % 2 == 0 ? this.f20781v : this.f20779t;
    }

    /* renamed from: a */
    public final String m25832a(boolean z, String str) {
        if (z) {
            if (this.f20778s.contains(JsonUtils.EMPTY_JSON) && !TextUtils.isEmpty(str)) {
                return this.f20778s.replace(JsonUtils.EMPTY_JSON, str + "-");
            }
            return this.f20778s.replace(JsonUtils.EMPTY_JSON, "");
        }
        return this.f20777r.replace(JsonUtils.EMPTY_JSON, "");
    }

    /* renamed from: c */
    public final void m25835c() {
        HashMap<String, String> m24276aE;
        C7348b m24333g;
        C7510o c7510o;
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        if (m24393b != null) {
            C7344a m24335h = m24393b.m24335h();
            if (m24335h != null) {
                this.f20768i = m24335h.m24198c();
                this.f20772m = m24335h.m24199d();
                this.f20761b = m24335h.m24197b();
                this.f20735H = this.f20761b + this.f20759ae;
            }
            C7348b m24333g2 = m24393b.m24333g();
            if (m24333g2 != null) {
                this.f20770k = m24333g2.m24206b();
                this.f20774o = m24333g2.m24207c();
                this.f20762c = m24333g2.m24205a();
                this.f20736I = this.f20762c + this.f20760af;
                if (m24393b != null && (m24333g = m24393b.m24333g()) != null && m24333g.m24209e() != 1) {
                    int m26214a = C7714ac.m26204a().m26214a("monitor", "type", C7714ac.m26204a().m26213a("t_r_t", 0));
                    if (m26214a != 0 && m26214a != 1) {
                        m26214a = 0;
                    }
                    C7518w.a m25039a = new C7518w.a().m25037a(new C7693i()).m25039a(new C7705u());
                    if (m26214a == 1) {
                        c7510o = new C7510o(new C7704t((byte) 2), a.f20786a.f20770k, a.f20786a.f20774o);
                    } else {
                        c7510o = new C7510o(new C7470g(), a.f20786a.f20736I, 0);
                    }
                    C7515t.m25014a().m25017a(C7535b.m25216d().m25238g(), m25039a.m25036a(m26214a, c7510o).m25044e(C7714ac.m26204a().m26213a("t_m_e_t", 604800000)).m25035a(C7714ac.m26204a().m26213a("t_m_e_s", 50)).m25043d(C7714ac.m26204a().m26213a("t_m_r_c", 50)).m25041b(C7714ac.m26204a().m26213a("t_m_t", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS)).m25042c(C7714ac.m26204a().m26213a("t_m_r_t_s", 2)).m25040a(), m24333g.m24208d() * 1000, C7692h.m26029c());
                }
            }
            this.f20775p = m24393b.m24282aK() == 2;
            this.f20776q = m24393b.m24282aK();
            this.f20744Q = !m24393b.m24338i(2);
            if (m24393b.m24276aE() != null && m24393b.m24276aE().size() > 0 && (m24276aE = m24393b.m24276aE()) != null && m24276aE.size() > 0) {
                if (m24276aE.containsKey(ApsMetricsDataMap.APSMETRICS_FIELD_VERSION) && !TextUtils.isEmpty(m24276aE.get(ApsMetricsDataMap.APSMETRICS_FIELD_VERSION)) && m25829a(m24276aE.get(ApsMetricsDataMap.APSMETRICS_FIELD_VERSION))) {
                    this.f20763d = m24276aE.get(ApsMetricsDataMap.APSMETRICS_FIELD_VERSION);
                    this.f20779t = this.f20763d + this.f20749V;
                    this.f20780u = this.f20763d + this.f20750W;
                    this.f20781v = this.f20763d + this.f20751X;
                    this.f20782w = this.f20763d + this.f20752Y;
                }
                if (m24276aE.containsKey(CampaignEx.JSON_KEY_HB) && !TextUtils.isEmpty(m24276aE.get(CampaignEx.JSON_KEY_HB)) && m25829a(m24276aE.get(CampaignEx.JSON_KEY_HB))) {
                    this.f20746S = m24276aE.get(CampaignEx.JSON_KEY_HB);
                    this.f20777r = this.f20746S + this.f20747T;
                    this.f20778s = this.f20746S + this.f20748U;
                }
                if (m24276aE.containsKey("lg") && !TextUtils.isEmpty(m24276aE.get("lg"))) {
                    String str = m24276aE.get("lg");
                    if (m25829a(str)) {
                        this.f20754a = str;
                    } else {
                        this.f20767h = str;
                    }
                }
                if (m24276aE.containsKey("lgt") && !TextUtils.isEmpty(m24276aE.get("lgt"))) {
                    String str2 = m24276aE.get("lgt");
                    if (m25829a(str2)) {
                        String m25830b = m25830b(str2);
                        if (!TextUtils.isEmpty(m25830b)) {
                            this.f20767h = m25830b;
                        }
                    } else {
                        this.f20767h = str2;
                    }
                }
            }
            String m24245E = m24393b.m24245E();
            if (!TextUtils.isEmpty(m24245E)) {
                this.f20764e = m24245E;
                m25837e();
                this.f20741N.add(0, m24245E);
            }
            String m24246F = m24393b.m24246F();
            if (TextUtils.isEmpty(m24246F)) {
                return;
            }
            this.f20765f = m24246F;
            m25838f();
            this.f20742O.add(0, m24246F);
        }
    }

    /* renamed from: d */
    public final boolean m25836d() {
        try {
            if (!this.f20775p) {
                ArrayList<String> arrayList = this.f20741N;
                if (arrayList != null && this.f20738K <= arrayList.size() - 1) {
                    this.f20764e = this.f20741N.get(this.f20738K);
                    m25837e();
                    return true;
                }
            } else {
                ArrayList<String> arrayList2 = this.f20742O;
                if (arrayList2 != null && this.f20739L <= arrayList2.size() - 1) {
                    if (!m25829a(this.f20742O.get(this.f20739L))) {
                        this.f20765f = this.f20742O.get(this.f20739L);
                        m25838f();
                    }
                    return true;
                }
            }
            if (this.f20740M) {
                this.f20738K = 0;
                this.f20739L = 0;
            }
            return false;
        } catch (Throwable th) {
            C7712aa.m26192a("RequestUrlUtil", th.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    private boolean m25829a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("(https|http)://[-A-Za-z0-9{}+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]").matcher(str.trim()).matches();
    }

    /* renamed from: b */
    private String m25830b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return Uri.parse(str).getHost();
        } catch (Throwable th) {
            C7712aa.m26198d("RequestUrlUtil", th.getMessage());
            return "";
        }
    }

    /* renamed from: e */
    public final void m25837e() {
        this.f20783x = this.f20764e + this.f20755aa;
        this.f20784y = this.f20764e + this.f20756ab;
        this.f20785z = this.f20764e + this.f20757ac;
        this.f20728A = this.f20764e + this.f20753Z;
        this.f20729B = this.f20764e + this.f20758ad;
    }

    /* renamed from: f */
    public final void m25838f() {
        this.f20730C = this.f20765f + this.f20755aa;
        this.f20731D = this.f20765f + this.f20756ab;
        this.f20732E = this.f20765f + this.f20757ac;
        this.f20733F = this.f20765f + this.f20753Z;
        this.f20734G = this.f20765f + this.f20758ad;
    }
}
