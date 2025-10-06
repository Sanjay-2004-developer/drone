package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBConfiguration;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: ReportUtil.java */
/* loaded from: classes3.dex */
public class q extends g {

    /* renamed from: a, reason: collision with root package name */
    public static final String f14125a = "q";

    private static String c(Context context, String str) {
        String str2 = "1";
        if (context == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pf", "1");
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_OSVERSION, w.n());
            jSONObject.put("pn", w.o(context));
            jSONObject.put("vn", w.j(context));
            jSONObject.put("vc", w.i(context));
            jSONObject.put("ot", w.h(context));
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_MANUFACTURER, w.i());
            jSONObject.put("bd", w.k());
            jSONObject.put(com.ironsource.environment.globaldata.a.v0, w.a());
            jSONObject.put("mnc", w.e(context));
            jSONObject.put("mcc", w.d(context));
            int r2 = w.r(context);
            jSONObject.put("nt", r2);
            jSONObject.put("nts", w.a(context, r2));
            jSONObject.put("l", w.g(context));
            jSONObject.put("tz", w.m());
            jSONObject.put(com.ironsource.environment.globaldata.a.R, w.l());
            jSONObject.put("app_id", com.mbridge.msdk.foundation.controller.b.d().h());
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            jSONObject.put("sv", MBConfiguration.SDK_VERSION);
            jSONObject.put("ss", w.l(context) + "x" + w.m(context));
            jSONObject.put("adid_limit", w.b());
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.h()) {
                str2 = "0";
            }
            jSONObject.put("adid_limit_dev", str2);
            if (com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h()) != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        String q2 = w.q();
                        if (!TextUtils.isEmpty(q2)) {
                            jSONObject2.put("manufacturer", q2);
                        }
                        int p2 = w.p();
                        if (p2 != -1) {
                            jSONObject2.put("sdkint", p2);
                        }
                        String t = w.t(context);
                        if (!TextUtils.isEmpty(t)) {
                            jSONObject2.put("is24H", t);
                        }
                        String r3 = w.r();
                        if (!TextUtils.isEmpty(r3)) {
                            jSONObject2.put("totalram", r3);
                        }
                        String u = w.u(context);
                        if (!TextUtils.isEmpty(u)) {
                            jSONObject2.put("totalmemory", u);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (!TextUtils.isEmpty(jSONObject2.toString())) {
                        String a2 = com.mbridge.msdk.foundation.tools.u.a(jSONObject2.toString());
                        if (!TextUtils.isEmpty(a2)) {
                            jSONObject.put("dvi", URLEncoder.encode(a2, com.ironsource.sdk.constants.b.L));
                        }
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            return jSONObject.toString();
        } catch (Exception e4) {
            e4.printStackTrace();
            return "";
        }
    }

    public static String a(Campaign campaign, int i2, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("category", "adtrack");
            jSONObject.put(a.h.f11160h, str);
            jSONObject.put("label", i2);
            if (campaign != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", campaign.getId());
                jSONObject2.put("title", campaign.getAppName());
                jSONObject.put("value", jSONObject2);
            } else {
                jSONObject.put("value", "");
            }
        } catch (Exception e2) {
            aa.d(f14125a, e2.getMessage());
        }
        return jSONObject.toString();
    }

    public static com.mbridge.msdk.foundation.same.net.h.d a(String str, String str2, Context context, String str3) {
        String jSONObject;
        if (context != null) {
            context = context.getApplicationContext();
        }
        com.mbridge.msdk.foundation.same.net.h.d dVar = new com.mbridge.msdk.foundation.same.net.h.d();
        dVar.a("m_device_info", c(context, str3));
        dVar.a("m_action", str);
        try {
            if (!TextUtils.isEmpty(str2)) {
                String a2 = Aa.a();
                if (a2 == null) {
                    a2 = "";
                }
                JSONObject jSONObject2 = new JSONObject(str2);
                jSONObject2.put("channel", a2);
                String str4 = com.mbridge.msdk.foundation.controller.b.f13362c.get(str3);
                if (!TextUtils.isEmpty(str4)) {
                    jSONObject2.put("u_stid", str4 != null ? str4 : "");
                }
                jSONObject = jSONObject2.toString();
            } else {
                JSONObject jSONObject3 = new JSONObject();
                String str5 = com.mbridge.msdk.foundation.controller.b.f13362c.get(str3);
                if (!TextUtils.isEmpty(str5)) {
                    jSONObject3.put("u_stid", str5);
                }
                jSONObject = jSONObject3.toString();
            }
            str2 = jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        dVar.a("m_data", str2);
        dVar.a("m_sdk", "msdk");
        return dVar;
    }

    public static com.mbridge.msdk.foundation.same.net.h.d a(Context context) {
        String str = "1";
        com.mbridge.msdk.foundation.same.net.h.d dVar = new com.mbridge.msdk.foundation.same.net.h.d();
        try {
            dVar.a("platform", "1");
            dVar.a("package_name", URLEncoder.encode(w.o(context)));
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                dVar.a("os_version", Build.VERSION.RELEASE);
                dVar.a("brand", URLEncoder.encode(w.k()));
                dVar.a("model", URLEncoder.encode(w.i()));
                dVar.a(com.ironsource.environment.globaldata.a.v0, w.a());
                dVar.a("mnc", w.e(context));
                dVar.a("mcc", w.d(context));
                int r2 = w.r(context);
                dVar.a("network_type", r2 + "");
                dVar.a("network_str", w.a(context, r2));
                dVar.a(IjkMediaMeta.IJKM_KEY_LANGUAGE, URLEncoder.encode(w.g(context)));
                dVar.a("timezone", URLEncoder.encode(w.m()));
                dVar.a(com.ironsource.environment.globaldata.a.R, URLEncoder.encode(w.l()));
                dVar.a("adid_limit", w.b() + "");
                if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.h()) {
                    str = "0";
                }
                dVar.a("adid_limit_dev", str);
            }
            dVar.a("sdk_version", MBConfiguration.SDK_VERSION);
            dVar.a("app_version_name", URLEncoder.encode(w.j(context)));
            dVar.a("orientation", URLEncoder.encode(w.h(context) + ""));
            dVar.a("screen_size", w.l(context) + "x" + w.m(context));
            com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
            if (b2 == null) {
                b2 = com.mbridge.msdk.c.f.a().b();
            }
            if (b2 != null) {
                JSONObject a2 = a(context, b2);
                if (!TextUtils.isEmpty(a2.toString())) {
                    String a3 = com.mbridge.msdk.foundation.tools.u.a(a2.toString());
                    if (!TextUtils.isEmpty(a3)) {
                        dVar.a("dvi", a3);
                    }
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return dVar;
    }

    public static JSONObject a(Context context, com.mbridge.msdk.c.e eVar) throws Exception {
        JSONObject jSONObject = new JSONObject();
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            String q2 = w.q();
            if (!TextUtils.isEmpty(q2)) {
                jSONObject.put("manufacturer", q2);
            }
            int p2 = w.p();
            if (p2 != -1) {
                jSONObject.put("sdkint", p2);
            }
            String t = w.t(context);
            if (!TextUtils.isEmpty(t)) {
                jSONObject.put("is24H", t);
            }
            String r2 = w.r();
            if (!TextUtils.isEmpty(r2)) {
                jSONObject.put("totalram", r2);
            }
            String u = w.u(context);
            if (!TextUtils.isEmpty(u)) {
                jSONObject.put("totalmemory", u);
            }
            jSONObject.put("adid_limit", w.b() + "");
            jSONObject.put("adid_limit_dev", com.mbridge.msdk.foundation.controller.authoritycontroller.a.h() ? "1" : "0");
        }
        if (eVar.I() == 1 && !TextUtils.isEmpty(w.e()) && com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            jSONObject.put("az_aid_info", w.e());
        }
        return jSONObject;
    }

    public static com.mbridge.msdk.foundation.same.net.h.d a(Context context, String str) {
        com.mbridge.msdk.foundation.same.net.h.d a2 = a(context);
        a2.a("app_id", com.mbridge.msdk.foundation.controller.b.d().h() + "");
        if (!TextUtils.isEmpty(str)) {
            try {
                a2.a("data", URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
        }
        return a2;
    }

    public static com.mbridge.msdk.foundation.same.net.h.d a(String str, Context context, String str2) {
        com.mbridge.msdk.foundation.same.net.h.d a2 = a(context);
        StringBuilder sb = new StringBuilder();
        sb.append(com.mbridge.msdk.foundation.controller.b.d().h());
        sb.append("");
        a2.a("app_id", sb.toString());
        a2.a(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
        try {
            if (!TextUtils.isEmpty(str2)) {
                String str3 = com.mbridge.msdk.foundation.controller.b.f13362c.get(str2);
                if (!TextUtils.isEmpty(str)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append("&u_stid=");
                    sb2.append(str3 != null ? str3 : "");
                    str = sb2.toString();
                } else {
                    StringBuilder sb3 = new StringBuilder("u_stid=");
                    sb3.append(str3 != null ? str3 : "");
                    str = sb3.toString();
                }
            }
            a2.a("data", URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        a2.a("m_sdk", "msdk");
        return a2;
    }

    public static com.mbridge.msdk.foundation.same.net.h.d a(String str, Context context) {
        com.mbridge.msdk.foundation.same.net.h.d a2 = a(context);
        a2.a("app_id", com.mbridge.msdk.foundation.controller.b.d().h() + "");
        if (!TextUtils.isEmpty(str)) {
            try {
                a2.a("data", URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
        }
        a2.a("m_sdk", "msdk");
        return a2;
    }

    public static String a(String str, Map<String, Object> map) {
        StringBuilder sb = new StringBuilder();
        sb.append("key=" + str);
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                sb.append(a.i.f11174c + entry.getKey() + a.i.f11173b + entry.getValue());
            }
        }
        sb.append("\n");
        return sb.toString();
    }

    public static boolean a() {
        try {
            return System.currentTimeMillis() - 86400000 > ((Long) ai.b(com.mbridge.msdk.foundation.controller.b.d().g(), "privateAuthorityTimesTamp", 0L)).longValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static void b() {
        try {
            ai.a(com.mbridge.msdk.foundation.controller.b.d().g(), "privateAuthorityTimesTamp", Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(Context context, com.mbridge.msdk.foundation.entity.e eVar, String str, boolean z, CampaignEx campaignEx) {
        String d2;
        if (eVar != null) {
            try {
                d2 = eVar.d();
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        } else {
            d2 = "";
        }
        if (context == null || TextUtils.isEmpty(d2) || TextUtils.isEmpty(str)) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer("key=2000047&");
        if (!TextUtils.isEmpty(str)) {
            String str2 = com.mbridge.msdk.foundation.controller.b.f13362c.get(str);
            StringBuilder sb = new StringBuilder("u_stid=");
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            sb.append(a.i.f11174c);
            stringBuffer.append(sb.toString());
        }
        if (campaignEx != null) {
            stringBuffer.append("cid=" + campaignEx.getId() + a.i.f11174c);
            stringBuffer.append("adtp=" + campaignEx.getAdType() + a.i.f11174c);
            stringBuffer.append("rid=" + campaignEx.getRequestId()).append(a.i.f11174c);
            stringBuffer.append("rid_n=" + campaignEx.getRequestIdNotice() + a.i.f11174c);
        }
        stringBuffer.append("st=" + System.currentTimeMillis() + a.i.f11174c);
        stringBuffer.append("network_type=" + w.r(context) + a.i.f11174c);
        stringBuffer.append("unit_id=" + str + a.i.f11174c).append("hb=").append(z ? 1 : 0).append(a.i.f11174c);
        stringBuffer.append("reason=" + d2);
        if (k.a().c()) {
            k.a().a(stringBuffer.toString());
        } else {
            d(context, stringBuffer.toString());
        }
    }

    public static void a(Context context, String str, String str2, boolean z, String str3, String str4, String str5, String str6) {
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    return;
                }
                StringBuffer stringBuffer = new StringBuffer("key=2000104&");
                if (!TextUtils.isEmpty(str2)) {
                    String str7 = com.mbridge.msdk.foundation.controller.b.f13362c.get(str2);
                    StringBuilder sb = new StringBuilder("u_stid=");
                    if (str7 == null) {
                        str7 = "";
                    }
                    sb.append(str7);
                    sb.append(a.i.f11174c);
                    stringBuffer.append(sb.toString());
                }
                stringBuffer.append("network_type=" + w.r(context) + a.i.f11174c);
                if (!TextUtils.isEmpty(str3)) {
                    stringBuffer.append("rid=" + str3 + a.i.f11174c);
                }
                if (!TextUtils.isEmpty(str4)) {
                    stringBuffer.append("rid_n=" + str4 + a.i.f11174c);
                }
                if (!TextUtils.isEmpty(str5)) {
                    stringBuffer.append("cid=" + str5 + a.i.f11174c);
                }
                if (!TextUtils.isEmpty(str6)) {
                    stringBuffer.append("template_id=" + str6 + a.i.f11174c);
                }
                stringBuffer.append("unit_id=" + str2 + a.i.f11174c).append("hb=").append(z ? 1 : 0).append(a.i.f11174c);
                stringBuffer.append("reason=" + str);
                if (k.a().c()) {
                    k.a().a(stringBuffer.toString());
                } else {
                    d(context, stringBuffer.toString());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static void a(Context context, List<CampaignEx> list, String str, boolean z) {
        if (context == null || list == null) {
            return;
        }
        try {
            if (list.size() <= 0 || TextUtils.isEmpty(str)) {
                return;
            }
            StringBuffer append = new StringBuffer().append("key=2000048&");
            append.append("st=" + System.currentTimeMillis() + a.i.f11174c);
            append.append("network_type=" + w.r(context) + a.i.f11174c);
            append.append("unit_id=" + str + a.i.f11174c);
            CampaignEx campaignEx = list.get(0);
            StringBuffer append2 = append.append("cid=" + campaignEx.getId() + a.i.f11174c);
            if (z) {
                append2.append("hb=").append(1).append(a.i.f11174c);
            }
            String requestId = campaignEx.getRequestId();
            if (!TextUtils.isEmpty(requestId)) {
                append2.append("rid=").append(requestId).append(a.i.f11174c);
            }
            String requestIdNotice = campaignEx.getRequestIdNotice();
            if (!TextUtils.isEmpty(requestIdNotice)) {
                append2 = append2.append("rid_n=").append(requestIdNotice).append(a.i.f11174c);
            }
            StringBuilder sb = new StringBuilder("rtins_type=");
            for (int i2 = 0; i2 < list.size(); i2++) {
                CampaignEx campaignEx2 = list.get(i2);
                if (i2 < list.size() - 1) {
                    sb.append(campaignEx2.getRtinsType());
                    sb.append(",");
                } else {
                    sb.append(campaignEx2.getRtinsType());
                }
            }
            append2.append((CharSequence) sb);
            if (k.a().c()) {
                k.a().a(append2.toString());
            } else {
                a(context, append2.toString(), str);
            }
        } catch (Throwable th) {
            aa.d(f14125a, th.getMessage());
        }
    }

    public static void a(Context context, CampaignEx campaignEx, int i2, String str, String str2) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            StringBuffer stringBuffer = new StringBuffer("key=2000114&");
            stringBuffer.append("network_type=" + w.r(context) + a.i.f11174c);
            StringBuilder sb = new StringBuilder("gh_id=");
            String str3 = "";
            sb.append(TextUtils.isEmpty(campaignEx.getGhId()) ? "" : URLEncoder.encode(campaignEx.getGhId(), com.ironsource.sdk.constants.b.L));
            sb.append(a.i.f11174c);
            stringBuffer.append(sb.toString());
            StringBuilder sb2 = new StringBuilder("gh_path=");
            sb2.append(TextUtils.isEmpty(campaignEx.getGhPath()) ? "" : URLEncoder.encode(campaignEx.getGhPath(), com.ironsource.sdk.constants.b.L));
            sb2.append(a.i.f11174c);
            stringBuffer.append(sb2.toString());
            stringBuffer.append("unit_id=" + str2 + a.i.f11174c);
            stringBuffer.append("rid=").append(campaignEx.getRequestId()).append(a.i.f11174c);
            stringBuffer.append("rid_n=" + campaignEx.getRequestIdNotice() + a.i.f11174c);
            stringBuffer.append("result=" + i2 + a.i.f11174c);
            StringBuilder sb3 = new StringBuilder("reason=");
            if (!TextUtils.isEmpty(str)) {
                str3 = URLEncoder.encode(str, com.ironsource.sdk.constants.b.L);
            }
            sb3.append(str3);
            sb3.append(a.i.f11174c);
            stringBuffer.append(sb3.toString());
            stringBuffer.append("cid=" + campaignEx.getId());
            if (k.a().c()) {
                k.a().a(stringBuffer.toString());
            } else {
                a(context, stringBuffer.toString(), str2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            StringBuffer append = new StringBuffer().append("key=2000054&network_type=");
            append.append(w.r(context)).append("&unit_id=");
            append.append(str).append("&cid=");
            append.append(campaignEx.getId()).append("&reason=&result=2&");
            if (!TextUtils.isEmpty(str2)) {
                append = append.append(str2);
            }
            if (campaignEx.getAdType() == 287) {
                append.append("creative=").append(URLEncoder.encode(campaignEx.getendcard_url())).append("&ad_type=3&");
            } else if (campaignEx.getAdType() == 94) {
                append.append("creative=").append(URLEncoder.encode(campaignEx.getendcard_url())).append("&ad_type=1&");
            } else if (campaignEx.getAdType() == 296) {
                append.append("ad_type=5&creative=");
                append.append(campaignEx.getCreativeId()).append(a.i.f11174c);
            } else if (campaignEx.getAdType() == 297) {
                append.append("ad_type=6&creative=");
                append.append(campaignEx.getCreativeId()).append(a.i.f11174c);
            } else if (campaignEx.getAdType() == 298) {
                append.append("ad_type=7&creative=");
                append.append(campaignEx.getCreativeId()).append(a.i.f11174c);
            } else {
                append.append("creative=").append(URLEncoder.encode(campaignEx.getendcard_url())).append("&ad_type=1&");
            }
            append.append("devid=").append(w.a()).append(a.i.f11174c);
            if (campaignEx != null) {
                if (campaignEx.isBidCampaign()) {
                    append = append.append("hb=1&");
                }
                append.append("rid=").append(campaignEx.getRequestId()).append("&rid_n=");
                append.append(campaignEx.getRequestIdNotice()).append("&adspace_t=");
                append.append(campaignEx.getAdSpaceT());
            }
            if (k.a().c()) {
                k.a().a(append.toString());
            } else {
                a(context, append.toString(), str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void b(Context context, CampaignEx campaignEx, String str, String str2) {
        if (context != null) {
            try {
                if ((!TextUtils.isEmpty(str)) && (true ^ TextUtils.isEmpty(str2))) {
                    StringBuffer append = new StringBuffer().append("key=2000054&");
                    append.append("network_type=" + w.r(context) + a.i.f11174c);
                    append.append("unit_id=" + str + a.i.f11174c);
                    append.append("reason=" + str2 + a.i.f11174c);
                    append.append("result=1&");
                    append.append("devid=" + w.a() + a.i.f11174c);
                    if (campaignEx != null) {
                        append.append("cid=" + campaignEx.getId() + a.i.f11174c);
                        if (campaignEx.getAdType() == 287) {
                            append.append("creative=" + URLEncoder.encode(campaignEx.getendcard_url()) + a.i.f11174c);
                            append.append("ad_type=3&");
                        } else if (campaignEx.getAdType() == 94) {
                            append.append("creative=" + URLEncoder.encode(campaignEx.getendcard_url()) + a.i.f11174c);
                            append.append("ad_type=1&");
                        } else if (campaignEx.getAdType() == 296) {
                            append.append("ad_type=5&");
                            append.append("creative=" + campaignEx.getCreativeId() + a.i.f11174c);
                        } else if (campaignEx.getAdType() == 297) {
                            append.append("ad_type=6&");
                            append.append("ad_html=" + campaignEx.getAdHtml() + a.i.f11174c);
                            append.append("ad_tpl_url=" + URLEncoder.encode(campaignEx.getAdZip()) + a.i.f11174c);
                        } else if (campaignEx.getAdType() == 298) {
                            append.append("ad_type=7&");
                            append.append("ad_html=" + campaignEx.getAdHtml() + a.i.f11174c);
                            append.append("ad_tpl_url=" + URLEncoder.encode(campaignEx.getAdZip()) + a.i.f11174c);
                        } else {
                            append.append("creative=" + URLEncoder.encode(campaignEx.getendcard_url()) + a.i.f11174c);
                            append.append("ad_type=1&");
                        }
                        append = append.append("rid=").append(campaignEx.getRequestId()).append(a.i.f11174c).append("rid_n=" + campaignEx.getRequestIdNotice());
                    }
                    if (k.a().c()) {
                        k.a().a(append.toString());
                    } else {
                        a(context, append.toString(), str);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static void a(Context context, String str, int i2, String str2, String str3, CampaignEx campaignEx) {
        if (campaignEx == null || context == null) {
            return;
        }
        try {
            String campaignUnitId = campaignEx.getCampaignUnitId();
            boolean isBidCampaign = campaignEx.isBidCampaign();
            String requestId = campaignEx.getRequestId();
            String id = campaignEx.getId();
            if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(campaignUnitId)) {
                return;
            }
            StringBuffer stringBuffer = new StringBuffer("key=2000108&");
            if (!TextUtils.isEmpty(campaignUnitId)) {
                String str4 = com.mbridge.msdk.foundation.controller.b.f13362c.get(campaignUnitId);
                StringBuilder sb = new StringBuilder("u_stid=");
                if (str4 == null) {
                    str4 = "";
                }
                sb.append(str4);
                sb.append(a.i.f11174c);
                stringBuffer.append(sb.toString());
            }
            if (!TextUtils.isEmpty(requestId)) {
                stringBuffer.append("rid=" + requestId + a.i.f11174c);
            }
            if (!TextUtils.isEmpty(id)) {
                stringBuffer.append("cid=" + id + a.i.f11174c);
            }
            stringBuffer.append("template_id=" + i2 + a.i.f11174c);
            if (!TextUtils.isEmpty(str)) {
                stringBuffer.append("ad_type=" + str + a.i.f11174c);
            }
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append("process=" + str3 + a.i.f11174c);
            }
            stringBuffer.append("unit_id=" + campaignUnitId + a.i.f11174c).append("hb=").append(isBidCampaign ? 1 : 0).append(a.i.f11174c);
            stringBuffer.append("reason=" + str2);
            if (k.a().c()) {
                k.a().a(stringBuffer.toString());
            } else {
                d(context, stringBuffer.toString());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2, int i2, String str3) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(str2)) {
                StringBuffer stringBuffer = new StringBuffer("key=2000073&");
                stringBuffer.append("network_type=" + w.r(context) + a.i.f11174c);
                stringBuffer.append("unit_id=" + str2 + a.i.f11174c);
                stringBuffer.append("cid=" + campaignEx.getId() + a.i.f11174c);
                stringBuffer.append("reason=" + str3 + a.i.f11174c);
                stringBuffer.append("result=" + i2 + a.i.f11174c);
                stringBuffer.append("rid=").append(campaignEx.getRequestId()).append(a.i.f11174c);
                stringBuffer.append("rid_n=" + campaignEx.getRequestIdNotice() + a.i.f11174c);
                StringBuilder sb = new StringBuilder("url=");
                sb.append(URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
                stringBuffer.append(sb.toString());
                if (k.a().c()) {
                    k.a().a(stringBuffer.toString());
                } else {
                    a(context, stringBuffer.toString(), str2);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2, int i2) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(str2)) {
                StringBuffer stringBuffer = new StringBuffer("key=2000074&");
                stringBuffer.append("network_type=" + w.r(context) + a.i.f11174c);
                stringBuffer.append("unit_id=" + str2 + a.i.f11174c);
                stringBuffer.append("cid=" + campaignEx.getId() + a.i.f11174c);
                stringBuffer.append("type=" + i2 + a.i.f11174c);
                stringBuffer.append("rid=").append(campaignEx.getRequestId()).append(a.i.f11174c);
                stringBuffer.append("rid_n=" + campaignEx.getRequestIdNotice() + a.i.f11174c);
                StringBuilder sb = new StringBuilder("url=");
                sb.append(URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
                stringBuffer.append(sb.toString());
                if (k.a().c()) {
                    k.a().a(stringBuffer.toString());
                } else {
                    a(context, stringBuffer.toString(), str2);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2, int i2, int i3) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(str2)) {
                StringBuffer stringBuffer = new StringBuffer("key=2000075&");
                stringBuffer.append("network_type=" + w.r(context) + a.i.f11174c);
                stringBuffer.append("unit_id=" + str2 + a.i.f11174c);
                stringBuffer.append("cid=" + campaignEx.getId() + a.i.f11174c);
                stringBuffer.append("type=" + i2 + a.i.f11174c);
                stringBuffer.append("rid=").append(campaignEx.getRequestId()).append(a.i.f11174c);
                stringBuffer.append("rid_n=" + campaignEx.getRequestIdNotice() + a.i.f11174c);
                stringBuffer.append("statue=" + i3 + a.i.f11174c);
                StringBuilder sb = new StringBuilder("url=");
                sb.append(URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
                stringBuffer.append(sb.toString());
                if (k.a().c()) {
                    k.a().a(stringBuffer.toString());
                } else {
                    a(context, stringBuffer.toString(), str2);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(Context context, String str, String str2, int i2, String str3) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    StringBuffer stringBuffer = new StringBuffer("key=2000076&");
                    stringBuffer.append("network_type=" + w.r(context) + a.i.f11174c);
                    stringBuffer.append("unit_id=" + str2 + a.i.f11174c);
                    stringBuffer.append("reason=" + str3 + a.i.f11174c);
                    stringBuffer.append("result=" + i2 + a.i.f11174c);
                    StringBuilder sb = new StringBuilder("url=");
                    sb.append(URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
                    stringBuffer.append(sb.toString());
                    if (k.a().c()) {
                        k.a().a(stringBuffer.toString());
                    } else {
                        a(context, stringBuffer.toString(), str2);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private static void a(final Context context, final String str, String str2) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            new com.mbridge.msdk.foundation.same.report.d.a(context).post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, a(str, context, str2), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.q.1
                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onSuccess(String str3) {
                    aa.d(q.f14125a, str3);
                }

                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onFailed(String str3) {
                    com.mbridge.msdk.foundation.entity.l lVar = new com.mbridge.msdk.foundation.entity.l();
                    lVar.c(str);
                    lVar.a(System.currentTimeMillis());
                    lVar.a(0);
                    lVar.b("POST");
                    lVar.a(com.mbridge.msdk.foundation.same.net.g.d.a().f13865a);
                    com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.h.a(context)).a(lVar);
                    aa.d(q.f14125a, str3);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            aa.d(f14125a, e2.getMessage());
        }
    }

    private static void d(final Context context, final String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            new com.mbridge.msdk.foundation.same.report.d.a(context).post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, a(str, context), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.q.2
                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onSuccess(String str2) {
                    aa.d(q.f14125a, str2);
                }

                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onFailed(String str2) {
                    com.mbridge.msdk.foundation.entity.l lVar = new com.mbridge.msdk.foundation.entity.l();
                    lVar.c(str);
                    lVar.a(System.currentTimeMillis());
                    lVar.a(0);
                    lVar.b("POST");
                    lVar.a(com.mbridge.msdk.foundation.same.net.g.d.a().f13865a);
                    com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.h.a(context)).a(lVar);
                    aa.d(q.f14125a, str2);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            aa.d(f14125a, e2.getMessage());
        }
    }

    public static void a(String str) {
        com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(com.mbridge.msdk.foundation.controller.b.d().g());
        String str2 = "key=2000088&state=" + str;
        aa.d(f14125a, str2);
        com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (b2 == null || a(b2, str2)) {
            aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, a(str2, com.mbridge.msdk.foundation.controller.b.d().g(), ""), null);
        }
    }

    public static void a(int i2, String str, String str2) {
        try {
            new com.mbridge.msdk.foundation.same.report.d.a(com.mbridge.msdk.foundation.controller.b.d().g()).post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, a("key=2000080&reason=" + str2 + "&ad_type=" + i2 + "&url=" + URLEncoder.encode(str, com.ironsource.sdk.constants.b.L), com.mbridge.msdk.foundation.controller.b.d().g(), ""), null);
        } catch (Exception e2) {
            aa.d(f14125a, e2.getMessage());
        }
    }

    public static void b(String str) {
        try {
            com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(com.mbridge.msdk.foundation.controller.b.d().g());
            StringBuilder sb = new StringBuilder("key=2000090&reason=");
            sb.append(TextUtils.isEmpty(str) ? "" : str);
            sb.append("&result=");
            sb.append(!TextUtils.isEmpty(str));
            aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, a(sb.toString(), com.mbridge.msdk.foundation.controller.b.d().g(), ""), null);
        } catch (Exception e2) {
            aa.d(f14125a, e2.getMessage());
        }
    }

    public static void a(String str, int i2, int i3, String str2, int i4, String str3) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(a.h.W, URLEncoder.encode("m_water_mark_result", com.ironsource.sdk.constants.b.L));
            hashMap.put("water_mark_result", i3 + "");
            hashMap.put("water_mark_error_msg", URLEncoder.encode(str2, com.ironsource.sdk.constants.b.L));
            hashMap.put("render_result", i4 + "");
            hashMap.put("water_mark_str", URLEncoder.encode(str3, com.ironsource.sdk.constants.b.L));
            m.a().a("m_water_mark_result", "", str, i2 + "", hashMap);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(CampaignEx campaignEx, String str, int i2, int i3, String str2, int i4, int i5, int i6, String str3) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(a.h.W, URLEncoder.encode("2000094", com.ironsource.sdk.constants.b.L));
            if (campaignEx != null) {
                hashMap.put("rid", URLEncoder.encode(campaignEx.getRequestId(), com.ironsource.sdk.constants.b.L));
                hashMap.put("rid_n", URLEncoder.encode(campaignEx.getRequestIdNotice(), com.ironsource.sdk.constants.b.L));
                hashMap.put(BidResponsedEx.KEY_CID, URLEncoder.encode(campaignEx.getId(), com.ironsource.sdk.constants.b.L));
                hashMap.put("lrid", campaignEx.getCurrentLRid());
                ArrayList arrayList = new ArrayList();
                arrayList.add(campaignEx);
                hashMap.putAll(m.a().a(arrayList));
            }
            hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
            if (i2 == 0) {
                if (TextUtils.isEmpty(str3)) {
                    str3 = "0";
                }
                hashMap.put("video_prg", str3 + "");
            } else {
                hashMap.put("video_prg", i2 + "");
            }
            hashMap.put("phase", i3 + "");
            hashMap.put("feedback_content", URLEncoder.encode(str2, com.ironsource.sdk.constants.b.L));
            hashMap.put("feedback_close", i4 + "");
            hashMap.put("type", i6 + "");
            hashMap.put("ad_type", i5 + "");
            hashMap.put("network_type", URLEncoder.encode(String.valueOf(w.r(com.mbridge.msdk.foundation.controller.b.d().g())), com.ironsource.sdk.constants.b.L));
            m.a().a("2000094", "", str, i5 + "", hashMap);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public static void a(CampaignEx campaignEx, String str, int i2, int i3, String str2) {
        try {
            com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(com.mbridge.msdk.foundation.controller.b.d().g());
            StringBuilder sb = new StringBuilder("key=");
            sb.append(URLEncoder.encode("2000121", com.ironsource.sdk.constants.b.L));
            sb.append("&rid=");
            sb.append(URLEncoder.encode(campaignEx.getRequestId(), com.ironsource.sdk.constants.b.L));
            sb.append("&rid_n=");
            sb.append(URLEncoder.encode(campaignEx.getRequestIdNotice(), com.ironsource.sdk.constants.b.L));
            sb.append("&cid=");
            sb.append(URLEncoder.encode(campaignEx.getId(), com.ironsource.sdk.constants.b.L));
            sb.append("&unit_id=");
            sb.append(URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
            sb.append("&type=");
            sb.append(i2);
            sb.append("&result=");
            sb.append(i3);
            sb.append("&reason=");
            sb.append(URLEncoder.encode(str2, com.ironsource.sdk.constants.b.L));
            if (k.a().c()) {
                k.a().a(sb.toString());
            } else {
                aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, a(sb.toString(), com.mbridge.msdk.foundation.controller.b.d().g(), str), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.q.3
                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onFailed(String str3) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onSuccess(String str3) {
                    }
                });
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public static void b(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            new com.mbridge.msdk.foundation.same.report.d.a(context).post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, a(str, context), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.q.4
                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onSuccess(String str2) {
                    aa.d(q.f14125a, str2);
                }

                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onFailed(String str2) {
                    aa.d(q.f14125a, str2);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            aa.d(f14125a, e2.getMessage());
        }
    }

    public static void a(Context context, com.mbridge.msdk.foundation.entity.e eVar, String str, boolean z, CampaignUnit campaignUnit) {
        String d2;
        boolean z2;
        CampaignEx campaignEx;
        if (eVar != null) {
            try {
                d2 = eVar.d();
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        } else {
            d2 = "";
        }
        if (context == null || TextUtils.isEmpty(d2) || TextUtils.isEmpty(str)) {
            return;
        }
        StringBuffer append = new StringBuffer().append("key=m_campaign_filtered&");
        if (!TextUtils.isEmpty(str)) {
            String str2 = com.mbridge.msdk.foundation.controller.b.f13362c.get(str);
            StringBuilder sb = new StringBuilder("u_stid=");
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            sb.append(a.i.f11174c);
            append.append(sb.toString());
        }
        if (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0 || (campaignEx = campaignUnit.getAds().get(0)) == null) {
            z2 = z;
        } else {
            z2 = campaignEx.isBidCampaign();
            append.append("cid=" + campaignEx.getId() + a.i.f11174c);
            append.append("adtp=" + campaignEx.getAdType() + a.i.f11174c);
            append = append.append("rid=" + campaignEx.getRequestId()).append(a.i.f11174c).append("rid_n=" + campaignEx.getRequestIdNotice() + a.i.f11174c);
        }
        append.append("st=" + System.currentTimeMillis() + a.i.f11174c);
        append.append("network_type=" + w.r(context) + a.i.f11174c);
        append.append("unit_id=" + str + a.i.f11174c);
        append.append("hb=").append(z2 ? 1 : 0).append(a.i.f11174c);
        append.append("reason=" + d2);
        aa.d("CommonReport", append.toString());
        if (k.a().c()) {
            k.a().a(append.toString());
        } else {
            d(context, append.toString());
        }
    }
}
