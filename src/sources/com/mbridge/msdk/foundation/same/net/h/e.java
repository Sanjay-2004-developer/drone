package com.mbridge.msdk.foundation.same.net.h;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.foundation.tools.w;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: CommonRequestParamsForAdd.java */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private static String f13897a = "";

    /* renamed from: b, reason: collision with root package name */
    private static String f13898b = "";

    public static void a(d dVar, Context context) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            dVar.a("withGP", w.x() + "");
            dVar.a("has_wx", w.f(context) + "");
            dVar.a("integrated_wx", w.g() + "");
            dVar.a("opensdk_ver", w.h() + "");
            dVar.a("wx_api_ver", w.c(com.mbridge.msdk.foundation.controller.b.d().i()) + "");
            dVar.a("mnc", w.e(com.mbridge.msdk.foundation.controller.b.d().g()));
            dVar.a("mcc", w.d(com.mbridge.msdk.foundation.controller.b.d().g()));
            String u = w.u();
            if (!TextUtils.isEmpty(u)) {
                dVar.a("hardware", u);
            }
            com.mbridge.msdk.foundation.controller.authoritycontroller.a.a();
            if (com.mbridge.msdk.foundation.a.a.a.a().b(MBridgeConstans.AUTHORITY_DNT, 0) == 1) {
                dVar.a("dnt", "1");
            }
            dVar.a(d.f13893h, com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().e() + "");
            dVar.a("adid_limit", w.b() + "");
            dVar.a("adid_limit_dev", com.mbridge.msdk.foundation.controller.authoritycontroller.a.h() ? "1" : "0");
        }
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_OTHER)) {
            dVar.a(d.f13891f, ad.b() + "");
            dVar.a(d.f13892g, ad.a() + "");
            dVar.a(d.f13889d, w.s());
        }
        dVar.a("pkg_source", w.a(w.o(context), context));
        if (com.mbridge.msdk.foundation.controller.b.d().l() != null) {
            dVar.a("web_env", com.mbridge.msdk.foundation.controller.b.d().l().toString());
        }
        dVar.a("http_req", "2");
        a(dVar, true);
        g(dVar);
        f(dVar);
        com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (b2 == null) {
            b2 = com.mbridge.msdk.c.f.a().b();
        }
        if (b2.aG() == 1) {
            dVar.a("gdpr_consent", com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().f() + "");
        } else if (b2.aB()) {
            dVar.a("gdpr_consent", com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().f() + "");
        }
        String i2 = com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().i();
        if (!TextUtils.isEmpty(i2)) {
            dVar.a("tc_string", i2);
        }
        h(dVar);
        i(dVar);
    }

    public static void a(d dVar) {
        dVar.a("api_version", com.mbridge.msdk.foundation.same.a.f13621a);
    }

    public static void b(d dVar) {
        dVar.a("dyview_type", com.mbridge.msdk.foundation.same.a.f13622b);
    }

    public static void c(d dVar) {
        if (w.y() == 0) {
            return;
        }
        dVar.a("tun", w.y() + "");
    }

    public static void d(d dVar) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            dVar.a("withGP", w.x() + "");
            dVar.a("has_wx", w.f(com.mbridge.msdk.foundation.controller.b.d().g()) + "");
            dVar.a("integrated_wx", w.g() + "");
            dVar.a("opensdk_ver", w.h() + "");
            dVar.a("wx_api_ver", w.c(com.mbridge.msdk.foundation.controller.b.d().i()) + "");
            dVar.a("mnc", w.e(com.mbridge.msdk.foundation.controller.b.d().g()));
            dVar.a("mcc", w.d(com.mbridge.msdk.foundation.controller.b.d().g()));
            String u = w.u();
            if (!TextUtils.isEmpty(u)) {
                dVar.a("hardware", u);
            }
            dVar.a("adid_limit", w.b() + "");
            dVar.a("adid_limit_dev", com.mbridge.msdk.foundation.controller.authoritycontroller.a.h() ? "1" : "0");
        }
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_OTHER)) {
            dVar.a(d.f13889d, w.s());
        }
        a(dVar, false);
        g(dVar);
        f(dVar);
        h(dVar);
        i(dVar);
    }

    private static void f(d dVar) {
        try {
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13632l)) {
                com.mbridge.msdk.foundation.same.a.f13632l = com.mbridge.msdk.foundation.a.a.a.a().b("b");
            }
            if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13632l)) {
                dVar.a("b", com.mbridge.msdk.foundation.same.a.f13632l);
            }
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13633m)) {
                com.mbridge.msdk.foundation.same.a.f13633m = com.mbridge.msdk.foundation.a.a.a.a().b(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM);
            }
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13633m)) {
                return;
            }
            dVar.a(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, com.mbridge.msdk.foundation.same.a.f13633m);
        } catch (Exception e2) {
            aa.d("CommonRequestParamsForAdd", e2.getMessage());
        }
    }

    private static void g(d dVar) {
        int w = w.w();
        if (w != -1) {
            dVar.a("unknown_source", w + "");
        }
    }

    private static void a(d dVar, boolean z) {
        com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (b2 != null) {
            if (!TextUtils.isEmpty(b2.c()) && z) {
                dVar.a("a_stid", b2.c());
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("dmt", w.v() + "");
                    jSONObject.put("dmf", w.t());
                    jSONObject.put("adid_limit", w.b() + "");
                    jSONObject.put("adid_limit_dev", com.mbridge.msdk.foundation.controller.authoritycontroller.a.h() ? "1" : "0");
                }
                if (b2.I() == 1 && !TextUtils.isEmpty(w.e()) && com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                    jSONObject.put("az_aid_info", w.e());
                }
                if (TextUtils.isEmpty(jSONObject.toString())) {
                    return;
                }
                if (!jSONObject.equals(f13897a)) {
                    f13898b = u.a(jSONObject.toString());
                }
                if (TextUtils.isEmpty(f13898b)) {
                    return;
                }
                dVar.a("dvi", f13898b);
            } catch (Exception e2) {
                aa.d("CommonRequestParamsForAdd", e2.getMessage());
            }
        }
    }

    private static void h(d dVar) {
        String d2 = w.d();
        if (TextUtils.isEmpty(d2)) {
            return;
        }
        dVar.a("az_aid_info", d2);
    }

    private static void i(d dVar) {
        String str = com.mbridge.msdk.f.b.f13274a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        dVar.a("cronet_env", str);
    }

    public static void e(d dVar) {
        if (dVar != null) {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                dVar.a("model");
                dVar.a("brand");
                dVar.a("screen_size");
                dVar.a("sub_ip");
                dVar.a("network_type");
                dVar.a("useragent");
                dVar.a(com.ironsource.environment.globaldata.a.R);
                dVar.a(IjkMediaMeta.IJKM_KEY_LANGUAGE);
                dVar.a("network_str");
                dVar.a("os_version");
                dVar.a("country_code");
                dVar.a("cronet_env");
                dVar.a("adid_limit");
                dVar.a("adid_limit_dev");
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_OTHER)) {
                dVar.a(d.f13891f);
                dVar.a(d.f13892g);
                dVar.a("power_rate");
                dVar.a("charging");
                dVar.a("timezone");
            }
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                return;
            }
            dVar.a(com.ironsource.environment.globaldata.a.v0);
            dVar.a("gaid2");
            dVar.a("az_aid_info");
        }
    }
}
