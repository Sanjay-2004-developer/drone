package com.mbridge.msdk.foundation.same.net.p352h;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.environment.globaldata.C6894a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.p332a.p333a.C7525a;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7715ad;
import com.mbridge.msdk.foundation.tools.C7746u;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p330f.C7524b;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: CommonRequestParamsForAdd.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.h.e */
/* loaded from: classes3.dex */
public final class C7664e {

    /* renamed from: a */
    private static String f20799a = "";

    /* renamed from: b */
    private static String f20800b = "";

    /* renamed from: a */
    public static void m25847a(C7663d c7663d, Context context) {
        if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            c7663d.m25843a("withGP", C7748w.m26468x() + "");
            c7663d.m25843a("has_wx", C7748w.m26433f(context) + "");
            c7663d.m25843a("integrated_wx", C7748w.m26434g() + "");
            c7663d.m25843a("opensdk_ver", C7748w.m26436h() + "");
            c7663d.m25843a("wx_api_ver", C7748w.m26425c(C7535b.m25216d().m25240i()) + "");
            c7663d.m25843a("mnc", C7748w.m26431e(C7535b.m25216d().m25238g()));
            c7663d.m25843a("mcc", C7748w.m26427d(C7535b.m25216d().m25238g()));
            String m26462u = C7748w.m26462u();
            if (!TextUtils.isEmpty(m26462u)) {
                c7663d.m25843a("hardware", m26462u);
            }
            C7534a.m25189a();
            if (C7525a.m25066a().m25071b(MBridgeConstans.AUTHORITY_DNT, 0) == 1) {
                c7663d.m25843a("dnt", "1");
            }
            c7663d.m25843a(C7663d.f20795h, C7534a.m25189a().m25210e() + "");
            c7663d.m25843a("adid_limit", C7748w.m26353b() + "");
            c7663d.m25843a("adid_limit_dev", C7534a.m25200h() ? "1" : "0");
        }
        if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_OTHER)) {
            c7663d.m25843a(C7663d.f20793f, C7715ad.m26220b() + "");
            c7663d.m25843a(C7663d.f20794g, C7715ad.m26217a() + "");
            c7663d.m25843a(C7663d.f20791d, C7748w.m26458s());
        }
        c7663d.m25843a("pkg_source", C7748w.m26422a(C7748w.m26451o(context), context));
        if (C7535b.m25216d().m25243l() != null) {
            c7663d.m25843a("web_env", C7535b.m25216d().m25243l().toString());
        }
        c7663d.m25843a("http_req", "2");
        m25848a(c7663d, true);
        m25854g(c7663d);
        m25853f(c7663d);
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        if (m24393b == null) {
            m24393b = C7354f.m24384a().m24392b();
        }
        if (m24393b.m24278aG() == 1) {
            c7663d.m25843a("gdpr_consent", C7534a.m25189a().m25211f() + "");
        } else if (m24393b.m24273aB()) {
            c7663d.m25843a("gdpr_consent", C7534a.m25189a().m25211f() + "");
        }
        String m25212i = C7534a.m25189a().m25212i();
        if (!TextUtils.isEmpty(m25212i)) {
            c7663d.m25843a("tc_string", m25212i);
        }
        m25855h(c7663d);
        m25856i(c7663d);
    }

    /* renamed from: a */
    public static void m25846a(C7663d c7663d) {
        c7663d.m25843a("api_version", C7604a.f20477a);
    }

    /* renamed from: b */
    public static void m25849b(C7663d c7663d) {
        c7663d.m25843a("dyview_type", C7604a.f20478b);
    }

    /* renamed from: c */
    public static void m25850c(C7663d c7663d) {
        if (C7748w.m26470y() == 0) {
            return;
        }
        c7663d.m25843a("tun", C7748w.m26470y() + "");
    }

    /* renamed from: d */
    public static void m25851d(C7663d c7663d) {
        if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            c7663d.m25843a("withGP", C7748w.m26468x() + "");
            c7663d.m25843a("has_wx", C7748w.m26433f(C7535b.m25216d().m25238g()) + "");
            c7663d.m25843a("integrated_wx", C7748w.m26434g() + "");
            c7663d.m25843a("opensdk_ver", C7748w.m26436h() + "");
            c7663d.m25843a("wx_api_ver", C7748w.m26425c(C7535b.m25216d().m25240i()) + "");
            c7663d.m25843a("mnc", C7748w.m26431e(C7535b.m25216d().m25238g()));
            c7663d.m25843a("mcc", C7748w.m26427d(C7535b.m25216d().m25238g()));
            String m26462u = C7748w.m26462u();
            if (!TextUtils.isEmpty(m26462u)) {
                c7663d.m25843a("hardware", m26462u);
            }
            c7663d.m25843a("adid_limit", C7748w.m26353b() + "");
            c7663d.m25843a("adid_limit_dev", C7534a.m25200h() ? "1" : "0");
        }
        if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_OTHER)) {
            c7663d.m25843a(C7663d.f20791d, C7748w.m26458s());
        }
        m25848a(c7663d, false);
        m25854g(c7663d);
        m25853f(c7663d);
        m25855h(c7663d);
        m25856i(c7663d);
    }

    /* renamed from: f */
    private static void m25853f(C7663d c7663d) {
        try {
            if (TextUtils.isEmpty(C7604a.f20488l)) {
                C7604a.f20488l = C7525a.m25066a().m25072b("b");
            }
            if (!TextUtils.isEmpty(C7604a.f20488l)) {
                c7663d.m25843a("b", C7604a.f20488l);
            }
            if (TextUtils.isEmpty(C7604a.f20489m)) {
                C7604a.f20489m = C7525a.m25066a().m25072b(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM);
            }
            if (TextUtils.isEmpty(C7604a.f20489m)) {
                return;
            }
            c7663d.m25843a(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, C7604a.f20489m);
        } catch (Exception e2) {
            C7712aa.m26198d("CommonRequestParamsForAdd", e2.getMessage());
        }
    }

    /* renamed from: g */
    private static void m25854g(C7663d c7663d) {
        int m26466w = C7748w.m26466w();
        if (m26466w != -1) {
            c7663d.m25843a("unknown_source", m26466w + "");
        }
    }

    /* renamed from: a */
    private static void m25848a(C7663d c7663d, boolean z) {
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        if (m24393b != null) {
            if (!TextUtils.isEmpty(m24393b.m24316c()) && z) {
                c7663d.m25843a("a_stid", m24393b.m24316c());
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("dmt", C7748w.m26464v() + "");
                    jSONObject.put("dmf", C7748w.m26460t());
                    jSONObject.put("adid_limit", C7748w.m26353b() + "");
                    jSONObject.put("adid_limit_dev", C7534a.m25200h() ? "1" : "0");
                }
                if (m24393b.m24249I() == 1 && !TextUtils.isEmpty(C7748w.m26358e()) && C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                    jSONObject.put("az_aid_info", C7748w.m26358e());
                }
                if (TextUtils.isEmpty(jSONObject.toString())) {
                    return;
                }
                if (!jSONObject.equals(f20799a)) {
                    f20800b = C7746u.m26414a(jSONObject.toString());
                }
                if (TextUtils.isEmpty(f20800b)) {
                    return;
                }
                c7663d.m25843a("dvi", f20800b);
            } catch (Exception e2) {
                C7712aa.m26198d("CommonRequestParamsForAdd", e2.getMessage());
            }
        }
    }

    /* renamed from: h */
    private static void m25855h(C7663d c7663d) {
        String d2 = C7748w.m26357d();
        if (TextUtils.isEmpty(d2)) {
            return;
        }
        c7663d.m25843a("az_aid_info", d2);
    }

    /* renamed from: i */
    private static void m25856i(C7663d c7663d) {
        String str = C7524b.f20083a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c7663d.m25843a("cronet_env", str);
    }

    /* renamed from: e */
    public static void m25852e(C7663d c7663d) {
        if (c7663d != null) {
            if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                c7663d.m25842a("model");
                c7663d.m25842a("brand");
                c7663d.m25842a("screen_size");
                c7663d.m25842a("sub_ip");
                c7663d.m25842a("network_type");
                c7663d.m25842a("useragent");
                c7663d.m25842a(C6894a.f14633R);
                c7663d.m25842a(IjkMediaMeta.IJKM_KEY_LANGUAGE);
                c7663d.m25842a("network_str");
                c7663d.m25842a("os_version");
                c7663d.m25842a("country_code");
                c7663d.m25842a("cronet_env");
                c7663d.m25842a("adid_limit");
                c7663d.m25842a("adid_limit_dev");
            }
            if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_OTHER)) {
                c7663d.m25842a(C7663d.f20793f);
                c7663d.m25842a(C7663d.f20794g);
                c7663d.m25842a("power_rate");
                c7663d.m25842a("charging");
                c7663d.m25842a("timezone");
            }
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                return;
            }
            c7663d.m25842a(C6894a.f14692v0);
            c7663d.m25842a("gaid2");
            c7663d.m25842a("az_aid_info");
        }
    }
}
