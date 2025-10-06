package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.C7599l;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7552n;
import com.mbridge.msdk.foundation.same.net.C7631Aa;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7720ai;
import com.mbridge.msdk.foundation.tools.C7746u;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: ReportUtil.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.q */
/* loaded from: classes3.dex */
public class C7701q extends C7691g {

    /* renamed from: a */
    public static final String f21034a = "q";

    /* renamed from: c */
    private static String m26153c(Context context, String str) {
        String str2 = "1";
        if (context == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pf", "1");
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_OSVERSION, C7748w.m26448n());
            jSONObject.put("pn", C7748w.m26451o(context));
            jSONObject.put("vn", C7748w.m26441j(context));
            jSONObject.put("vc", C7748w.m26438i(context));
            jSONObject.put("ot", C7748w.m26437h(context));
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_MANUFACTURER, C7748w.m26439i());
            jSONObject.put("bd", C7748w.m26443k());
            jSONObject.put(C6894a.f14692v0, C7748w.m26348a());
            jSONObject.put("mnc", C7748w.m26431e(context));
            jSONObject.put("mcc", C7748w.m26427d(context));
            int m26456r = C7748w.m26456r(context);
            jSONObject.put("nt", m26456r);
            jSONObject.put("nts", C7748w.m26421a(context, m26456r));
            jSONObject.put("l", C7748w.m26435g(context));
            jSONObject.put("tz", C7748w.m26447m());
            jSONObject.put(C6894a.f14633R, C7748w.m26445l());
            jSONObject.put("app_id", C7535b.m25216d().m25239h());
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            jSONObject.put("sv", MBConfiguration.SDK_VERSION);
            jSONObject.put("ss", C7748w.m26444l(context) + "x" + C7748w.m26446m(context));
            jSONObject.put("adid_limit", C7748w.m26353b());
            if (!C7534a.m25200h()) {
                str2 = "0";
            }
            jSONObject.put("adid_limit_dev", str2);
            if (C7354f.m24384a().m24393b(C7535b.m25216d().m25239h()) != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        String m26454q = C7748w.m26454q();
                        if (!TextUtils.isEmpty(m26454q)) {
                            jSONObject2.put("manufacturer", m26454q);
                        }
                        int m26452p = C7748w.m26452p();
                        if (m26452p != -1) {
                            jSONObject2.put("sdkint", m26452p);
                        }
                        String m26461t = C7748w.m26461t(context);
                        if (!TextUtils.isEmpty(m26461t)) {
                            jSONObject2.put("is24H", m26461t);
                        }
                        String m26457r = C7748w.m26457r();
                        if (!TextUtils.isEmpty(m26457r)) {
                            jSONObject2.put("totalram", m26457r);
                        }
                        String m26463u = C7748w.m26463u(context);
                        if (!TextUtils.isEmpty(m26463u)) {
                            jSONObject2.put("totalmemory", m26463u);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (!TextUtils.isEmpty(jSONObject2.toString())) {
                        String m26414a = C7746u.m26414a(jSONObject2.toString());
                        if (!TextUtils.isEmpty(m26414a)) {
                            jSONObject.put("dvi", URLEncoder.encode(m26414a, C7199b.f17716L));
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

    /* renamed from: a */
    public static String m26128a(Campaign campaign, int i2, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("category", "adtrack");
            jSONObject.put(C7198a.h.f17597h, str);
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
            C7712aa.m26198d(f21034a, e2.getMessage());
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    public static C7663d m26127a(String str, String str2, Context context, String str3) {
        String jSONObject;
        if (context != null) {
            context = context.getApplicationContext();
        }
        C7663d c7663d = new C7663d();
        c7663d.m25843a("m_device_info", m26153c(context, str3));
        c7663d.m25843a("m_action", str);
        try {
            if (!TextUtils.isEmpty(str2)) {
                String m25759a = C7631Aa.m25759a();
                if (m25759a == null) {
                    m25759a = "";
                }
                JSONObject jSONObject2 = new JSONObject(str2);
                jSONObject2.put("channel", m25759a);
                String str4 = C7535b.f20180c.get(str3);
                if (!TextUtils.isEmpty(str4)) {
                    jSONObject2.put("u_stid", str4 != null ? str4 : "");
                }
                jSONObject = jSONObject2.toString();
            } else {
                JSONObject jSONObject3 = new JSONObject();
                String str5 = C7535b.f20180c.get(str3);
                if (!TextUtils.isEmpty(str5)) {
                    jSONObject3.put("u_stid", str5);
                }
                jSONObject = jSONObject3.toString();
            }
            str2 = jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        c7663d.m25843a("m_data", str2);
        c7663d.m25843a("m_sdk", "msdk");
        return c7663d;
    }

    /* renamed from: a */
    public static C7663d m26123a(Context context) {
        String str = "1";
        C7663d c7663d = new C7663d();
        try {
            c7663d.m25843a("platform", "1");
            c7663d.m25843a("package_name", URLEncoder.encode(C7748w.m26451o(context)));
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                c7663d.m25843a("os_version", Build.VERSION.RELEASE);
                c7663d.m25843a("brand", URLEncoder.encode(C7748w.m26443k()));
                c7663d.m25843a("model", URLEncoder.encode(C7748w.m26439i()));
                c7663d.m25843a(C6894a.f14692v0, C7748w.m26348a());
                c7663d.m25843a("mnc", C7748w.m26431e(context));
                c7663d.m25843a("mcc", C7748w.m26427d(context));
                int m26456r = C7748w.m26456r(context);
                c7663d.m25843a("network_type", m26456r + "");
                c7663d.m25843a("network_str", C7748w.m26421a(context, m26456r));
                c7663d.m25843a(IjkMediaMeta.IJKM_KEY_LANGUAGE, URLEncoder.encode(C7748w.m26435g(context)));
                c7663d.m25843a("timezone", URLEncoder.encode(C7748w.m26447m()));
                c7663d.m25843a(C6894a.f14633R, URLEncoder.encode(C7748w.m26445l()));
                c7663d.m25843a("adid_limit", C7748w.m26353b() + "");
                if (!C7534a.m25200h()) {
                    str = "0";
                }
                c7663d.m25843a("adid_limit_dev", str);
            }
            c7663d.m25843a("sdk_version", MBConfiguration.SDK_VERSION);
            c7663d.m25843a("app_version_name", URLEncoder.encode(C7748w.m26441j(context)));
            c7663d.m25843a("orientation", URLEncoder.encode(C7748w.m26437h(context) + ""));
            c7663d.m25843a("screen_size", C7748w.m26444l(context) + "x" + C7748w.m26446m(context));
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (m24393b == null) {
                m24393b = C7354f.m24384a().m24392b();
            }
            if (m24393b != null) {
                JSONObject m26130a = m26130a(context, m24393b);
                if (!TextUtils.isEmpty(m26130a.toString())) {
                    String m26414a = C7746u.m26414a(m26130a.toString());
                    if (!TextUtils.isEmpty(m26414a)) {
                        c7663d.m25843a("dvi", m26414a);
                    }
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return c7663d;
    }

    /* renamed from: a */
    public static JSONObject m26130a(Context context, C7353e c7353e) throws Exception {
        JSONObject jSONObject = new JSONObject();
        if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            String m26454q = C7748w.m26454q();
            if (!TextUtils.isEmpty(m26454q)) {
                jSONObject.put("manufacturer", m26454q);
            }
            int m26452p = C7748w.m26452p();
            if (m26452p != -1) {
                jSONObject.put("sdkint", m26452p);
            }
            String m26461t = C7748w.m26461t(context);
            if (!TextUtils.isEmpty(m26461t)) {
                jSONObject.put("is24H", m26461t);
            }
            String m26457r = C7748w.m26457r();
            if (!TextUtils.isEmpty(m26457r)) {
                jSONObject.put("totalram", m26457r);
            }
            String m26463u = C7748w.m26463u(context);
            if (!TextUtils.isEmpty(m26463u)) {
                jSONObject.put("totalmemory", m26463u);
            }
            jSONObject.put("adid_limit", C7748w.m26353b() + "");
            jSONObject.put("adid_limit_dev", C7534a.m25200h() ? "1" : "0");
        }
        if (c7353e.m24249I() == 1 && !TextUtils.isEmpty(C7748w.m26358e()) && C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            jSONObject.put("az_aid_info", C7748w.m26358e());
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static C7663d m26124a(Context context, String str) {
        C7663d m26123a = m26123a(context);
        m26123a.m25843a("app_id", C7535b.m25216d().m25239h() + "");
        if (!TextUtils.isEmpty(str)) {
            try {
                m26123a.m25843a("data", URLEncoder.encode(str, C7199b.f17716L));
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
        }
        return m26123a;
    }

    /* renamed from: a */
    public static C7663d m26126a(String str, Context context, String str2) {
        C7663d m26123a = m26123a(context);
        StringBuilder sb = new StringBuilder();
        sb.append(C7535b.m25216d().m25239h());
        sb.append("");
        m26123a.m25843a("app_id", sb.toString());
        m26123a.m25843a(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
        try {
            if (!TextUtils.isEmpty(str2)) {
                String str3 = C7535b.f20180c.get(str2);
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
            m26123a.m25843a("data", URLEncoder.encode(str, C7199b.f17716L));
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        m26123a.m25843a("m_sdk", "msdk");
        return m26123a;
    }

    /* renamed from: a */
    public static C7663d m26125a(String str, Context context) {
        C7663d m26123a = m26123a(context);
        m26123a.m25843a("app_id", C7535b.m25216d().m25239h() + "");
        if (!TextUtils.isEmpty(str)) {
            try {
                m26123a.m25843a("data", URLEncoder.encode(str, C7199b.f17716L));
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
        }
        m26123a.m25843a("m_sdk", "msdk");
        return m26123a;
    }

    /* renamed from: a */
    public static String m26129a(String str, Map<String, Object> map) {
        StringBuilder sb = new StringBuilder();
        sb.append("key=" + str);
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                sb.append(C7198a.i.f17665c + entry.getKey() + C7198a.i.f17663b + entry.getValue());
            }
        }
        sb.append("\n");
        return sb.toString();
    }

    /* renamed from: a */
    public static boolean m26148a() {
        try {
            return System.currentTimeMillis() - 86400000 > ((Long) C7720ai.m26316b(C7535b.m25216d().m25238g(), "privateAuthorityTimesTamp", 0L)).longValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static void m26149b() {
        try {
            C7720ai.m26315a(C7535b.m25216d().m25238g(), "privateAuthorityTimesTamp", Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m26137a(Context context, C7592e c7592e, String str, boolean z, CampaignEx campaignEx) {
        String m25471d;
        if (c7592e != null) {
            try {
                m25471d = c7592e.m25471d();
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        } else {
            m25471d = "";
        }
        if (context == null || TextUtils.isEmpty(m25471d) || TextUtils.isEmpty(str)) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer("key=2000047&");
        if (!TextUtils.isEmpty(str)) {
            String str2 = C7535b.f20180c.get(str);
            StringBuilder sb = new StringBuilder("u_stid=");
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            sb.append(C7198a.i.f17665c);
            stringBuffer.append(sb.toString());
        }
        if (campaignEx != null) {
            stringBuffer.append("cid=" + campaignEx.getId() + C7198a.i.f17665c);
            stringBuffer.append("adtp=" + campaignEx.getAdType() + C7198a.i.f17665c);
            stringBuffer.append("rid=" + campaignEx.getRequestId()).append(C7198a.i.f17665c);
            stringBuffer.append("rid_n=" + campaignEx.getRequestIdNotice() + C7198a.i.f17665c);
        }
        stringBuffer.append("st=" + System.currentTimeMillis() + C7198a.i.f17665c);
        stringBuffer.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
        stringBuffer.append("unit_id=" + str + C7198a.i.f17665c).append("hb=").append(z ? 1 : 0).append(C7198a.i.f17665c);
        stringBuffer.append("reason=" + m25471d);
        if (C7695k.m26035a().m26047c()) {
            C7695k.m26035a().m26045a(stringBuffer.toString());
        } else {
            m26154d(context, stringBuffer.toString());
        }
    }

    /* renamed from: a */
    public static void m26142a(Context context, String str, String str2, boolean z, String str3, String str4, String str5, String str6) {
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    return;
                }
                StringBuffer stringBuffer = new StringBuffer("key=2000104&");
                if (!TextUtils.isEmpty(str2)) {
                    String str7 = C7535b.f20180c.get(str2);
                    StringBuilder sb = new StringBuilder("u_stid=");
                    if (str7 == null) {
                        str7 = "";
                    }
                    sb.append(str7);
                    sb.append(C7198a.i.f17665c);
                    stringBuffer.append(sb.toString());
                }
                stringBuffer.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
                if (!TextUtils.isEmpty(str3)) {
                    stringBuffer.append("rid=" + str3 + C7198a.i.f17665c);
                }
                if (!TextUtils.isEmpty(str4)) {
                    stringBuffer.append("rid_n=" + str4 + C7198a.i.f17665c);
                }
                if (!TextUtils.isEmpty(str5)) {
                    stringBuffer.append("cid=" + str5 + C7198a.i.f17665c);
                }
                if (!TextUtils.isEmpty(str6)) {
                    stringBuffer.append("template_id=" + str6 + C7198a.i.f17665c);
                }
                stringBuffer.append("unit_id=" + str2 + C7198a.i.f17665c).append("hb=").append(z ? 1 : 0).append(C7198a.i.f17665c);
                stringBuffer.append("reason=" + str);
                if (C7695k.m26035a().m26047c()) {
                    C7695k.m26035a().m26045a(stringBuffer.toString());
                } else {
                    m26154d(context, stringBuffer.toString());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m26143a(Context context, List<CampaignEx> list, String str, boolean z) {
        if (context == null || list == null) {
            return;
        }
        try {
            if (list.size() <= 0 || TextUtils.isEmpty(str)) {
                return;
            }
            StringBuffer append = new StringBuffer().append("key=2000048&");
            append.append("st=" + System.currentTimeMillis() + C7198a.i.f17665c);
            append.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
            append.append("unit_id=" + str + C7198a.i.f17665c);
            CampaignEx campaignEx = list.get(0);
            StringBuffer append2 = append.append("cid=" + campaignEx.getId() + C7198a.i.f17665c);
            if (z) {
                append2.append("hb=").append(1).append(C7198a.i.f17665c);
            }
            String requestId = campaignEx.getRequestId();
            if (!TextUtils.isEmpty(requestId)) {
                append2.append("rid=").append(requestId).append(C7198a.i.f17665c);
            }
            String requestIdNotice = campaignEx.getRequestIdNotice();
            if (!TextUtils.isEmpty(requestIdNotice)) {
                append2 = append2.append("rid_n=").append(requestIdNotice).append(C7198a.i.f17665c);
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
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(append2.toString());
            } else {
                m26140a(context, append2.toString(), str);
            }
        } catch (Throwable th) {
            C7712aa.m26198d(f21034a, th.getMessage());
        }
    }

    /* renamed from: a */
    public static void m26132a(Context context, CampaignEx campaignEx, int i2, String str, String str2) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            StringBuffer stringBuffer = new StringBuffer("key=2000114&");
            stringBuffer.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
            StringBuilder sb = new StringBuilder("gh_id=");
            String str3 = "";
            sb.append(TextUtils.isEmpty(campaignEx.getGhId()) ? "" : URLEncoder.encode(campaignEx.getGhId(), C7199b.f17716L));
            sb.append(C7198a.i.f17665c);
            stringBuffer.append(sb.toString());
            StringBuilder sb2 = new StringBuilder("gh_path=");
            sb2.append(TextUtils.isEmpty(campaignEx.getGhPath()) ? "" : URLEncoder.encode(campaignEx.getGhPath(), C7199b.f17716L));
            sb2.append(C7198a.i.f17665c);
            stringBuffer.append(sb2.toString());
            stringBuffer.append("unit_id=" + str2 + C7198a.i.f17665c);
            stringBuffer.append("rid=").append(campaignEx.getRequestId()).append(C7198a.i.f17665c);
            stringBuffer.append("rid_n=" + campaignEx.getRequestIdNotice() + C7198a.i.f17665c);
            stringBuffer.append("result=" + i2 + C7198a.i.f17665c);
            StringBuilder sb3 = new StringBuilder("reason=");
            if (!TextUtils.isEmpty(str)) {
                str3 = URLEncoder.encode(str, C7199b.f17716L);
            }
            sb3.append(str3);
            sb3.append(C7198a.i.f17665c);
            stringBuffer.append(sb3.toString());
            stringBuffer.append("cid=" + campaignEx.getId());
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(stringBuffer.toString());
            } else {
                m26140a(context, stringBuffer.toString(), str2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m26133a(Context context, CampaignEx campaignEx, String str, String str2) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            StringBuffer append = new StringBuffer().append("key=2000054&network_type=");
            append.append(C7748w.m26456r(context)).append("&unit_id=");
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
                append.append(campaignEx.getCreativeId()).append(C7198a.i.f17665c);
            } else if (campaignEx.getAdType() == 297) {
                append.append("ad_type=6&creative=");
                append.append(campaignEx.getCreativeId()).append(C7198a.i.f17665c);
            } else if (campaignEx.getAdType() == 298) {
                append.append("ad_type=7&creative=");
                append.append(campaignEx.getCreativeId()).append(C7198a.i.f17665c);
            } else {
                append.append("creative=").append(URLEncoder.encode(campaignEx.getendcard_url())).append("&ad_type=1&");
            }
            append.append("devid=").append(C7748w.m26348a()).append(C7198a.i.f17665c);
            if (campaignEx != null) {
                if (campaignEx.isBidCampaign()) {
                    append = append.append("hb=1&");
                }
                append.append("rid=").append(campaignEx.getRequestId()).append("&rid_n=");
                append.append(campaignEx.getRequestIdNotice()).append("&adspace_t=");
                append.append(campaignEx.getAdSpaceT());
            }
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(append.toString());
            } else {
                m26140a(context, append.toString(), str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m26150b(Context context, CampaignEx campaignEx, String str, String str2) {
        if (context != null) {
            try {
                if ((!TextUtils.isEmpty(str)) && (true ^ TextUtils.isEmpty(str2))) {
                    StringBuffer append = new StringBuffer().append("key=2000054&");
                    append.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
                    append.append("unit_id=" + str + C7198a.i.f17665c);
                    append.append("reason=" + str2 + C7198a.i.f17665c);
                    append.append("result=1&");
                    append.append("devid=" + C7748w.m26348a() + C7198a.i.f17665c);
                    if (campaignEx != null) {
                        append.append("cid=" + campaignEx.getId() + C7198a.i.f17665c);
                        if (campaignEx.getAdType() == 287) {
                            append.append("creative=" + URLEncoder.encode(campaignEx.getendcard_url()) + C7198a.i.f17665c);
                            append.append("ad_type=3&");
                        } else if (campaignEx.getAdType() == 94) {
                            append.append("creative=" + URLEncoder.encode(campaignEx.getendcard_url()) + C7198a.i.f17665c);
                            append.append("ad_type=1&");
                        } else if (campaignEx.getAdType() == 296) {
                            append.append("ad_type=5&");
                            append.append("creative=" + campaignEx.getCreativeId() + C7198a.i.f17665c);
                        } else if (campaignEx.getAdType() == 297) {
                            append.append("ad_type=6&");
                            append.append("ad_html=" + campaignEx.getAdHtml() + C7198a.i.f17665c);
                            append.append("ad_tpl_url=" + URLEncoder.encode(campaignEx.getAdZip()) + C7198a.i.f17665c);
                        } else if (campaignEx.getAdType() == 298) {
                            append.append("ad_type=7&");
                            append.append("ad_html=" + campaignEx.getAdHtml() + C7198a.i.f17665c);
                            append.append("ad_tpl_url=" + URLEncoder.encode(campaignEx.getAdZip()) + C7198a.i.f17665c);
                        } else {
                            append.append("creative=" + URLEncoder.encode(campaignEx.getendcard_url()) + C7198a.i.f17665c);
                            append.append("ad_type=1&");
                        }
                        append = append.append("rid=").append(campaignEx.getRequestId()).append(C7198a.i.f17665c).append("rid_n=" + campaignEx.getRequestIdNotice());
                    }
                    if (C7695k.m26035a().m26047c()) {
                        C7695k.m26035a().m26045a(append.toString());
                    } else {
                        m26140a(context, append.toString(), str);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m26139a(Context context, String str, int i2, String str2, String str3, CampaignEx campaignEx) {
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
                String str4 = C7535b.f20180c.get(campaignUnitId);
                StringBuilder sb = new StringBuilder("u_stid=");
                if (str4 == null) {
                    str4 = "";
                }
                sb.append(str4);
                sb.append(C7198a.i.f17665c);
                stringBuffer.append(sb.toString());
            }
            if (!TextUtils.isEmpty(requestId)) {
                stringBuffer.append("rid=" + requestId + C7198a.i.f17665c);
            }
            if (!TextUtils.isEmpty(id)) {
                stringBuffer.append("cid=" + id + C7198a.i.f17665c);
            }
            stringBuffer.append("template_id=" + i2 + C7198a.i.f17665c);
            if (!TextUtils.isEmpty(str)) {
                stringBuffer.append("ad_type=" + str + C7198a.i.f17665c);
            }
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append("process=" + str3 + C7198a.i.f17665c);
            }
            stringBuffer.append("unit_id=" + campaignUnitId + C7198a.i.f17665c).append("hb=").append(isBidCampaign ? 1 : 0).append(C7198a.i.f17665c);
            stringBuffer.append("reason=" + str2);
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(stringBuffer.toString());
            } else {
                m26154d(context, stringBuffer.toString());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m26136a(Context context, CampaignEx campaignEx, String str, String str2, int i2, String str3) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(str2)) {
                StringBuffer stringBuffer = new StringBuffer("key=2000073&");
                stringBuffer.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
                stringBuffer.append("unit_id=" + str2 + C7198a.i.f17665c);
                stringBuffer.append("cid=" + campaignEx.getId() + C7198a.i.f17665c);
                stringBuffer.append("reason=" + str3 + C7198a.i.f17665c);
                stringBuffer.append("result=" + i2 + C7198a.i.f17665c);
                stringBuffer.append("rid=").append(campaignEx.getRequestId()).append(C7198a.i.f17665c);
                stringBuffer.append("rid_n=" + campaignEx.getRequestIdNotice() + C7198a.i.f17665c);
                StringBuilder sb = new StringBuilder("url=");
                sb.append(URLEncoder.encode(str, C7199b.f17716L));
                stringBuffer.append(sb.toString());
                if (C7695k.m26035a().m26047c()) {
                    C7695k.m26035a().m26045a(stringBuffer.toString());
                } else {
                    m26140a(context, stringBuffer.toString(), str2);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m26134a(Context context, CampaignEx campaignEx, String str, String str2, int i2) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(str2)) {
                StringBuffer stringBuffer = new StringBuffer("key=2000074&");
                stringBuffer.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
                stringBuffer.append("unit_id=" + str2 + C7198a.i.f17665c);
                stringBuffer.append("cid=" + campaignEx.getId() + C7198a.i.f17665c);
                stringBuffer.append("type=" + i2 + C7198a.i.f17665c);
                stringBuffer.append("rid=").append(campaignEx.getRequestId()).append(C7198a.i.f17665c);
                stringBuffer.append("rid_n=" + campaignEx.getRequestIdNotice() + C7198a.i.f17665c);
                StringBuilder sb = new StringBuilder("url=");
                sb.append(URLEncoder.encode(str, C7199b.f17716L));
                stringBuffer.append(sb.toString());
                if (C7695k.m26035a().m26047c()) {
                    C7695k.m26035a().m26045a(stringBuffer.toString());
                } else {
                    m26140a(context, stringBuffer.toString(), str2);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m26135a(Context context, CampaignEx campaignEx, String str, String str2, int i2, int i3) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(str2)) {
                StringBuffer stringBuffer = new StringBuffer("key=2000075&");
                stringBuffer.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
                stringBuffer.append("unit_id=" + str2 + C7198a.i.f17665c);
                stringBuffer.append("cid=" + campaignEx.getId() + C7198a.i.f17665c);
                stringBuffer.append("type=" + i2 + C7198a.i.f17665c);
                stringBuffer.append("rid=").append(campaignEx.getRequestId()).append(C7198a.i.f17665c);
                stringBuffer.append("rid_n=" + campaignEx.getRequestIdNotice() + C7198a.i.f17665c);
                stringBuffer.append("statue=" + i3 + C7198a.i.f17665c);
                StringBuilder sb = new StringBuilder("url=");
                sb.append(URLEncoder.encode(str, C7199b.f17716L));
                stringBuffer.append(sb.toString());
                if (C7695k.m26035a().m26047c()) {
                    C7695k.m26035a().m26045a(stringBuffer.toString());
                } else {
                    m26140a(context, stringBuffer.toString(), str2);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m26141a(Context context, String str, String str2, int i2, String str3) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    StringBuffer stringBuffer = new StringBuffer("key=2000076&");
                    stringBuffer.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
                    stringBuffer.append("unit_id=" + str2 + C7198a.i.f17665c);
                    stringBuffer.append("reason=" + str3 + C7198a.i.f17665c);
                    stringBuffer.append("result=" + i2 + C7198a.i.f17665c);
                    StringBuilder sb = new StringBuilder("url=");
                    sb.append(URLEncoder.encode(str, C7199b.f17716L));
                    stringBuffer.append(sb.toString());
                    if (C7695k.m26035a().m26047c()) {
                        C7695k.m26035a().m26045a(stringBuffer.toString());
                    } else {
                        m26140a(context, stringBuffer.toString(), str2);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private static void m26140a(final Context context, final String str, String str2) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            new C7687a(context).post(0, C7658d.m25828a().f20754a, m26126a(str, context, str2), new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.q.1
                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onSuccess(String str3) {
                    C7712aa.m26198d(C7701q.f21034a, str3);
                }

                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onFailed(String str3) {
                    C7599l c7599l = new C7599l();
                    c7599l.m25569c(str);
                    c7599l.m25564a(System.currentTimeMillis());
                    c7599l.m25563a(0);
                    c7599l.m25567b("POST");
                    c7599l.m25565a(C7658d.m25828a().f20754a);
                    C7552n.m25368a(C7546h.m25341a(context)).m25373a(c7599l);
                    C7712aa.m26198d(C7701q.f21034a, str3);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            C7712aa.m26198d(f21034a, e2.getMessage());
        }
    }

    /* renamed from: d */
    private static void m26154d(final Context context, final String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            new C7687a(context).post(0, C7658d.m25828a().f20754a, m26125a(str, context), new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.q.2
                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onSuccess(String str2) {
                    C7712aa.m26198d(C7701q.f21034a, str2);
                }

                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onFailed(String str2) {
                    C7599l c7599l = new C7599l();
                    c7599l.m25569c(str);
                    c7599l.m25564a(System.currentTimeMillis());
                    c7599l.m25563a(0);
                    c7599l.m25567b("POST");
                    c7599l.m25565a(C7658d.m25828a().f20754a);
                    C7552n.m25368a(C7546h.m25341a(context)).m25373a(c7599l);
                    C7712aa.m26198d(C7701q.f21034a, str2);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            C7712aa.m26198d(f21034a, e2.getMessage());
        }
    }

    /* renamed from: a */
    public static void m26146a(String str) {
        C7687a c7687a = new C7687a(C7535b.m25216d().m25238g());
        String str2 = "key=2000088&state=" + str;
        C7712aa.m26198d(f21034a, str2);
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        if (m24393b == null || m26024a(m24393b, str2)) {
            c7687a.post(0, C7658d.m25828a().f20754a, m26126a(str2, C7535b.m25216d().m25238g(), ""), null);
        }
    }

    /* renamed from: a */
    public static void m26131a(int i2, String str, String str2) {
        try {
            new C7687a(C7535b.m25216d().m25238g()).post(0, C7658d.m25828a().f20754a, m26126a("key=2000080&reason=" + str2 + "&ad_type=" + i2 + "&url=" + URLEncoder.encode(str, C7199b.f17716L), C7535b.m25216d().m25238g(), ""), null);
        } catch (Exception e2) {
            C7712aa.m26198d(f21034a, e2.getMessage());
        }
    }

    /* renamed from: b */
    public static void m26152b(String str) {
        try {
            C7687a c7687a = new C7687a(C7535b.m25216d().m25238g());
            StringBuilder sb = new StringBuilder("key=2000090&reason=");
            sb.append(TextUtils.isEmpty(str) ? "" : str);
            sb.append("&result=");
            sb.append(!TextUtils.isEmpty(str));
            c7687a.post(0, C7658d.m25828a().f20754a, m26126a(sb.toString(), C7535b.m25216d().m25238g(), ""), null);
        } catch (Exception e2) {
            C7712aa.m26198d(f21034a, e2.getMessage());
        }
    }

    /* renamed from: a */
    public static void m26147a(String str, int i2, int i3, String str2, int i4, String str3) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(C7198a.h.f17580W, URLEncoder.encode("m_water_mark_result", C7199b.f17716L));
            hashMap.put("water_mark_result", i3 + "");
            hashMap.put("water_mark_error_msg", URLEncoder.encode(str2, C7199b.f17716L));
            hashMap.put("render_result", i4 + "");
            hashMap.put("water_mark_str", URLEncoder.encode(str3, C7199b.f17716L));
            C7697m.m26065a().m26088a("m_water_mark_result", "", str, i2 + "", hashMap);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m26145a(CampaignEx campaignEx, String str, int i2, int i3, String str2, int i4, int i5, int i6, String str3) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(C7198a.h.f17580W, URLEncoder.encode("2000094", C7199b.f17716L));
            if (campaignEx != null) {
                hashMap.put("rid", URLEncoder.encode(campaignEx.getRequestId(), C7199b.f17716L));
                hashMap.put("rid_n", URLEncoder.encode(campaignEx.getRequestIdNotice(), C7199b.f17716L));
                hashMap.put(BidResponsedEx.KEY_CID, URLEncoder.encode(campaignEx.getId(), C7199b.f17716L));
                hashMap.put("lrid", campaignEx.getCurrentLRid());
                ArrayList arrayList = new ArrayList();
                arrayList.add(campaignEx);
                hashMap.putAll(C7697m.m26065a().m26078a(arrayList));
            }
            hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, URLEncoder.encode(str, C7199b.f17716L));
            if (i2 == 0) {
                if (TextUtils.isEmpty(str3)) {
                    str3 = "0";
                }
                hashMap.put("video_prg", str3 + "");
            } else {
                hashMap.put("video_prg", i2 + "");
            }
            hashMap.put("phase", i3 + "");
            hashMap.put("feedback_content", URLEncoder.encode(str2, C7199b.f17716L));
            hashMap.put("feedback_close", i4 + "");
            hashMap.put("type", i6 + "");
            hashMap.put("ad_type", i5 + "");
            hashMap.put("network_type", URLEncoder.encode(String.valueOf(C7748w.m26456r(C7535b.m25216d().m25238g())), C7199b.f17716L));
            C7697m.m26065a().m26088a("2000094", "", str, i5 + "", hashMap);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m26144a(CampaignEx campaignEx, String str, int i2, int i3, String str2) {
        try {
            C7687a c7687a = new C7687a(C7535b.m25216d().m25238g());
            StringBuilder sb = new StringBuilder("key=");
            sb.append(URLEncoder.encode("2000121", C7199b.f17716L));
            sb.append("&rid=");
            sb.append(URLEncoder.encode(campaignEx.getRequestId(), C7199b.f17716L));
            sb.append("&rid_n=");
            sb.append(URLEncoder.encode(campaignEx.getRequestIdNotice(), C7199b.f17716L));
            sb.append("&cid=");
            sb.append(URLEncoder.encode(campaignEx.getId(), C7199b.f17716L));
            sb.append("&unit_id=");
            sb.append(URLEncoder.encode(str, C7199b.f17716L));
            sb.append("&type=");
            sb.append(i2);
            sb.append("&result=");
            sb.append(i3);
            sb.append("&reason=");
            sb.append(URLEncoder.encode(str2, C7199b.f17716L));
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(sb.toString());
            } else {
                c7687a.post(0, C7658d.m25828a().f20754a, m26126a(sb.toString(), C7535b.m25216d().m25238g(), str), new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.q.3
                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onFailed(String str3) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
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

    /* renamed from: b */
    public static void m26151b(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            new C7687a(context).post(0, C7658d.m25828a().f20754a, m26125a(str, context), new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.q.4
                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onSuccess(String str2) {
                    C7712aa.m26198d(C7701q.f21034a, str2);
                }

                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onFailed(String str2) {
                    C7712aa.m26198d(C7701q.f21034a, str2);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            C7712aa.m26198d(f21034a, e2.getMessage());
        }
    }

    /* renamed from: a */
    public static void m26138a(Context context, C7592e c7592e, String str, boolean z, CampaignUnit campaignUnit) {
        String m25471d;
        boolean z2;
        CampaignEx campaignEx;
        if (c7592e != null) {
            try {
                m25471d = c7592e.m25471d();
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        } else {
            m25471d = "";
        }
        if (context == null || TextUtils.isEmpty(m25471d) || TextUtils.isEmpty(str)) {
            return;
        }
        StringBuffer append = new StringBuffer().append("key=m_campaign_filtered&");
        if (!TextUtils.isEmpty(str)) {
            String str2 = C7535b.f20180c.get(str);
            StringBuilder sb = new StringBuilder("u_stid=");
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            sb.append(C7198a.i.f17665c);
            append.append(sb.toString());
        }
        if (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0 || (campaignEx = campaignUnit.getAds().get(0)) == null) {
            z2 = z;
        } else {
            z2 = campaignEx.isBidCampaign();
            append.append("cid=" + campaignEx.getId() + C7198a.i.f17665c);
            append.append("adtp=" + campaignEx.getAdType() + C7198a.i.f17665c);
            append = append.append("rid=" + campaignEx.getRequestId()).append(C7198a.i.f17665c).append("rid_n=" + campaignEx.getRequestIdNotice() + C7198a.i.f17665c);
        }
        append.append("st=" + System.currentTimeMillis() + C7198a.i.f17665c);
        append.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
        append.append("unit_id=" + str + C7198a.i.f17665c);
        append.append("hb=").append(z2 ? 1 : 0).append(C7198a.i.f17665c);
        append.append("reason=" + m25471d);
        C7712aa.m26198d("CommonReport", append.toString());
        if (C7695k.m26035a().m26047c()) {
            C7695k.m26035a().m26045a(append.toString());
        } else {
            m26154d(context, append.toString());
        }
    }
}
