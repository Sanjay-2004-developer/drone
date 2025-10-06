package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.amazon.device.ads.DTBAdLoader;
import com.amazon.device.ads.DtbConstants;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DomainDeviceInfo.java */
/* loaded from: classes3.dex */
public class f {

    /* renamed from: e, reason: collision with root package name */
    public String f14235e;

    /* renamed from: f, reason: collision with root package name */
    public String f14236f;

    /* renamed from: g, reason: collision with root package name */
    public String f14237g;

    /* renamed from: h, reason: collision with root package name */
    public String f14238h;

    /* renamed from: i, reason: collision with root package name */
    public String f14239i;

    /* renamed from: j, reason: collision with root package name */
    public String f14240j;

    /* renamed from: k, reason: collision with root package name */
    public String f14241k;

    /* renamed from: l, reason: collision with root package name */
    public String f14242l;

    /* renamed from: m, reason: collision with root package name */
    public String f14243m;

    /* renamed from: n, reason: collision with root package name */
    public String f14244n;

    /* renamed from: o, reason: collision with root package name */
    public String f14245o;

    /* renamed from: p, reason: collision with root package name */
    public String f14246p;

    /* renamed from: q, reason: collision with root package name */
    public String f14247q;

    /* renamed from: r, reason: collision with root package name */
    public String f14248r;

    /* renamed from: s, reason: collision with root package name */
    public int f14249s;
    public int t;
    public int u;
    public String v;
    public int w;
    public int x;

    /* renamed from: c, reason: collision with root package name */
    public String f14233c = DtbConstants.NATIVE_OS_NAME;

    /* renamed from: a, reason: collision with root package name */
    public String f14231a = w.j();

    /* renamed from: b, reason: collision with root package name */
    public String f14232b = w.n();

    /* renamed from: d, reason: collision with root package name */
    public String f14234d = w.a();

    public f(Context context) {
        int r2 = w.r(context);
        this.f14235e = String.valueOf(r2);
        this.f14236f = w.a(context, r2);
        this.f14237g = w.q(context);
        this.f14238h = com.mbridge.msdk.foundation.controller.b.d().j();
        this.f14239i = com.mbridge.msdk.foundation.controller.b.d().h();
        this.f14240j = String.valueOf(af.i(context));
        this.f14241k = String.valueOf(af.h(context));
        this.f14245o = String.valueOf(af.e(context));
        this.f14246p = com.mbridge.msdk.foundation.controller.b.d().l().toString();
        this.f14248r = w.k();
        this.f14249s = af.f();
        if (context.getResources().getConfiguration().orientation == 2) {
            this.f14242l = "landscape";
        } else {
            this.f14242l = "portrait";
        }
        this.f14243m = com.mbridge.msdk.foundation.same.a.f13632l;
        this.f14244n = com.mbridge.msdk.foundation.same.a.f13633m;
        this.f14247q = w.s();
        this.t = w.v();
        this.u = w.t();
        this.v = w.e();
        this.w = w.b();
        this.x = com.mbridge.msdk.foundation.controller.authoritycontroller.a.h() ? 1 : 0;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put(a.h.G, this.f14231a);
                jSONObject.put("system_version", this.f14232b);
                jSONObject.put("network_type", this.f14235e);
                jSONObject.put("network_type_str", this.f14236f);
                jSONObject.put("device_ua", this.f14237g);
                jSONObject.put("has_wx", w.f(com.mbridge.msdk.foundation.controller.b.d().g()));
                jSONObject.put("integrated_wx", w.g());
                jSONObject.put("opensdk_ver", w.h() + "");
                jSONObject.put("wx_api_ver", w.c(com.mbridge.msdk.foundation.controller.b.d().i()) + "");
                jSONObject.put("brand", this.f14248r);
                jSONObject.put("mnc", w.e(com.mbridge.msdk.foundation.controller.b.d().g()));
                jSONObject.put("mcc", w.d(com.mbridge.msdk.foundation.controller.b.d().g()));
                jSONObject.put("adid_limit", this.w);
                jSONObject.put("adid_limit_dev", this.x);
            }
            jSONObject.put("plantform", this.f14233c);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("google_ad_id", this.f14234d);
                jSONObject.put("az_aid_info", this.v);
            }
            jSONObject.put(DTBAdLoader.APS_VIDEO_APP_KEY, this.f14238h);
            jSONObject.put("appId", this.f14239i);
            jSONObject.put("screen_width", this.f14240j);
            jSONObject.put("screen_height", this.f14241k);
            jSONObject.put("orientation", this.f14242l);
            jSONObject.put("scale", this.f14245o);
            jSONObject.put("b", this.f14243m);
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, this.f14244n);
            jSONObject.put("web_env", this.f14246p);
            jSONObject.put(com.mbridge.msdk.c.f.f12324a, this.f14247q);
            jSONObject.put("misk_spt", this.f14249s);
            if (w.y() != 0) {
                jSONObject.put("tun", w.y());
            }
            jSONObject.put(com.mbridge.msdk.foundation.same.net.h.d.f13893h, com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().e() + "");
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("dmt", this.t + "");
                jSONObject2.put("dmf", this.u);
                jSONObject2.put("adid_limit", this.w);
                jSONObject2.put("adid_limit_dev", this.x);
                jSONObject.put("dvi", u.a(jSONObject2.toString()));
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.g()) {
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
