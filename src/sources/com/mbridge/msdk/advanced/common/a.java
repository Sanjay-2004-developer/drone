package com.mbridge.msdk.advanced.common;

import android.content.Context;
import com.amazon.device.ads.DTBAdLoader;
import com.amazon.device.ads.DtbConstants;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DeviceInfo.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public String f12171e;

    /* renamed from: f, reason: collision with root package name */
    public String f12172f;

    /* renamed from: g, reason: collision with root package name */
    public String f12173g;

    /* renamed from: h, reason: collision with root package name */
    public String f12174h;

    /* renamed from: i, reason: collision with root package name */
    public String f12175i;

    /* renamed from: j, reason: collision with root package name */
    public String f12176j;

    /* renamed from: k, reason: collision with root package name */
    public String f12177k;

    /* renamed from: l, reason: collision with root package name */
    public String f12178l;

    /* renamed from: m, reason: collision with root package name */
    public String f12179m;

    /* renamed from: n, reason: collision with root package name */
    public String f12180n;

    /* renamed from: o, reason: collision with root package name */
    public String f12181o;

    /* renamed from: p, reason: collision with root package name */
    public int f12182p;

    /* renamed from: q, reason: collision with root package name */
    public int f12183q;

    /* renamed from: c, reason: collision with root package name */
    public String f12169c = DtbConstants.NATIVE_OS_NAME;

    /* renamed from: a, reason: collision with root package name */
    public String f12167a = w.j();

    /* renamed from: b, reason: collision with root package name */
    public String f12168b = w.n();

    /* renamed from: d, reason: collision with root package name */
    public String f12170d = w.a();

    public a(Context context) {
        int r2 = w.r(context);
        this.f12171e = String.valueOf(r2);
        this.f12172f = w.a(context, r2);
        this.f12173g = w.q(context);
        this.f12174h = com.mbridge.msdk.foundation.controller.b.d().j();
        this.f12175i = com.mbridge.msdk.foundation.controller.b.d().h();
        this.f12176j = String.valueOf(af.i(context));
        this.f12177k = String.valueOf(af.h(context));
        this.f12179m = String.valueOf(af.e(context));
        if (context.getResources().getConfiguration().orientation == 2) {
            this.f12178l = "landscape";
        } else {
            this.f12178l = "portrait";
        }
        this.f12180n = w.s();
        this.f12181o = w.e();
        this.f12182p = w.b();
        this.f12183q = com.mbridge.msdk.foundation.controller.authoritycontroller.a.h() ? 1 : 0;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put(a.h.G, this.f12167a);
                jSONObject.put("system_version", this.f12168b);
                jSONObject.put("network_type", this.f12171e);
                jSONObject.put("network_type_str", this.f12172f);
                jSONObject.put("device_ua", this.f12173g);
                jSONObject.put("has_wx", w.f(com.mbridge.msdk.foundation.controller.b.d().g()));
                jSONObject.put("integrated_wx", w.g());
                jSONObject.put("opensdk_ver", w.h() + "");
                jSONObject.put("wx_api_ver", w.c(com.mbridge.msdk.foundation.controller.b.d().i()) + "");
                jSONObject.put("mnc", w.e(com.mbridge.msdk.foundation.controller.b.d().g()));
                jSONObject.put("mcc", w.d(com.mbridge.msdk.foundation.controller.b.d().g()));
                jSONObject.put("adid_limit", this.f12182p);
                jSONObject.put("adid_limit_dev", this.f12183q);
            }
            jSONObject.put("plantform", this.f12169c);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("google_ad_id", this.f12170d);
                jSONObject.put("az_aid_info", this.f12181o);
            }
            jSONObject.put(DTBAdLoader.APS_VIDEO_APP_KEY, this.f12174h);
            jSONObject.put("appId", this.f12175i);
            jSONObject.put("screen_width", this.f12176j);
            jSONObject.put("screen_height", this.f12177k);
            jSONObject.put("orientation", this.f12178l);
            jSONObject.put("scale", this.f12179m);
            if (w.y() != 0) {
                jSONObject.put("tun", w.y());
            }
            jSONObject.put(f.f12324a, this.f12180n);
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
