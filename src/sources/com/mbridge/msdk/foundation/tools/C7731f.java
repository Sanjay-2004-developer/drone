package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.amazon.device.ads.DTBAdLoader;
import com.amazon.device.ads.DtbConstants;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.p312c.C7354f;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DomainDeviceInfo.java */
/* renamed from: com.mbridge.msdk.foundation.tools.f */
/* loaded from: classes3.dex */
public class C7731f {

    /* renamed from: e */
    public String f21144e;

    /* renamed from: f */
    public String f21145f;

    /* renamed from: g */
    public String f21146g;

    /* renamed from: h */
    public String f21147h;

    /* renamed from: i */
    public String f21148i;

    /* renamed from: j */
    public String f21149j;

    /* renamed from: k */
    public String f21150k;

    /* renamed from: l */
    public String f21151l;

    /* renamed from: m */
    public String f21152m;

    /* renamed from: n */
    public String f21153n;

    /* renamed from: o */
    public String f21154o;

    /* renamed from: p */
    public String f21155p;

    /* renamed from: q */
    public String f21156q;

    /* renamed from: r */
    public String f21157r;

    /* renamed from: s */
    public int f21158s;

    /* renamed from: t */
    public int f21159t;

    /* renamed from: u */
    public int f21160u;

    /* renamed from: v */
    public String f21161v;

    /* renamed from: w */
    public int f21162w;

    /* renamed from: x */
    public int f21163x;

    /* renamed from: c */
    public String f21142c = DtbConstants.NATIVE_OS_NAME;

    /* renamed from: a */
    public String f21140a = C7748w.m26440j();

    /* renamed from: b */
    public String f21141b = C7748w.m26448n();

    /* renamed from: d */
    public String f21143d = C7748w.m26348a();

    public C7731f(Context context) {
        int m26456r = C7748w.m26456r(context);
        this.f21144e = String.valueOf(m26456r);
        this.f21145f = C7748w.m26421a(context, m26456r);
        this.f21146g = C7748w.m26455q(context);
        this.f21147h = C7535b.m25216d().m25241j();
        this.f21148i = C7535b.m25216d().m25239h();
        this.f21149j = String.valueOf(C7717af.m26299i(context));
        this.f21150k = String.valueOf(C7717af.m26296h(context));
        this.f21154o = String.valueOf(C7717af.m26287e(context));
        this.f21155p = C7535b.m25216d().m25243l().toString();
        this.f21157r = C7748w.m26443k();
        this.f21158s = C7717af.m26290f();
        if (context.getResources().getConfiguration().orientation == 2) {
            this.f21151l = "landscape";
        } else {
            this.f21151l = "portrait";
        }
        this.f21152m = C7604a.f20488l;
        this.f21153n = C7604a.f20489m;
        this.f21156q = C7748w.m26458s();
        this.f21159t = C7748w.m26464v();
        this.f21160u = C7748w.m26460t();
        this.f21161v = C7748w.m26358e();
        this.f21162w = C7748w.m26353b();
        this.f21163x = C7534a.m25200h() ? 1 : 0;
    }

    /* renamed from: a */
    public JSONObject mo26347a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put(C7198a.h.f17559G, this.f21140a);
                jSONObject.put("system_version", this.f21141b);
                jSONObject.put("network_type", this.f21144e);
                jSONObject.put("network_type_str", this.f21145f);
                jSONObject.put("device_ua", this.f21146g);
                jSONObject.put("has_wx", C7748w.m26433f(C7535b.m25216d().m25238g()));
                jSONObject.put("integrated_wx", C7748w.m26434g());
                jSONObject.put("opensdk_ver", C7748w.m26436h() + "");
                jSONObject.put("wx_api_ver", C7748w.m26425c(C7535b.m25216d().m25240i()) + "");
                jSONObject.put("brand", this.f21157r);
                jSONObject.put("mnc", C7748w.m26431e(C7535b.m25216d().m25238g()));
                jSONObject.put("mcc", C7748w.m26427d(C7535b.m25216d().m25238g()));
                jSONObject.put("adid_limit", this.f21162w);
                jSONObject.put("adid_limit_dev", this.f21163x);
            }
            jSONObject.put("plantform", this.f21142c);
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("google_ad_id", this.f21143d);
                jSONObject.put("az_aid_info", this.f21161v);
            }
            jSONObject.put(DTBAdLoader.APS_VIDEO_APP_KEY, this.f21147h);
            jSONObject.put("appId", this.f21148i);
            jSONObject.put("screen_width", this.f21149j);
            jSONObject.put("screen_height", this.f21150k);
            jSONObject.put("orientation", this.f21151l);
            jSONObject.put("scale", this.f21154o);
            jSONObject.put("b", this.f21152m);
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, this.f21153n);
            jSONObject.put("web_env", this.f21155p);
            jSONObject.put(C7354f.f19060a, this.f21156q);
            jSONObject.put("misk_spt", this.f21158s);
            if (C7748w.m26470y() != 0) {
                jSONObject.put("tun", C7748w.m26470y());
            }
            jSONObject.put(C7663d.f20795h, C7534a.m25189a().m25210e() + "");
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("dmt", this.f21159t + "");
                jSONObject2.put("dmf", this.f21160u);
                jSONObject2.put("adid_limit", this.f21162w);
                jSONObject2.put("adid_limit_dev", this.f21163x);
                jSONObject.put("dvi", C7746u.m26414a(jSONObject2.toString()));
            }
            if (!C7534a.m25199g()) {
                jSONObject.put("dev_source", "2");
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
