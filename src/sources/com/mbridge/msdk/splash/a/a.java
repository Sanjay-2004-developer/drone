package com.mbridge.msdk.splash.a;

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
    public String f15522e;

    /* renamed from: f, reason: collision with root package name */
    public String f15523f;

    /* renamed from: g, reason: collision with root package name */
    public String f15524g;

    /* renamed from: h, reason: collision with root package name */
    public String f15525h;

    /* renamed from: i, reason: collision with root package name */
    public String f15526i;

    /* renamed from: j, reason: collision with root package name */
    public String f15527j;

    /* renamed from: k, reason: collision with root package name */
    public String f15528k;

    /* renamed from: l, reason: collision with root package name */
    public String f15529l;

    /* renamed from: m, reason: collision with root package name */
    public String f15530m;

    /* renamed from: n, reason: collision with root package name */
    public String f15531n;

    /* renamed from: o, reason: collision with root package name */
    public String f15532o;

    /* renamed from: p, reason: collision with root package name */
    public int f15533p;

    /* renamed from: q, reason: collision with root package name */
    public int f15534q;

    /* renamed from: c, reason: collision with root package name */
    public String f15520c = DtbConstants.NATIVE_OS_NAME;

    /* renamed from: a, reason: collision with root package name */
    public String f15518a = w.j();

    /* renamed from: b, reason: collision with root package name */
    public String f15519b = w.n();

    /* renamed from: d, reason: collision with root package name */
    public String f15521d = w.a();

    public a(Context context) {
        int r2 = w.r(context);
        this.f15522e = String.valueOf(r2);
        this.f15523f = w.a(context, r2);
        this.f15524g = w.q(context);
        this.f15525h = com.mbridge.msdk.foundation.controller.b.d().j();
        this.f15526i = com.mbridge.msdk.foundation.controller.b.d().h();
        this.f15527j = String.valueOf(af.i(context));
        this.f15528k = String.valueOf(af.h(context));
        this.f15530m = String.valueOf(af.e(context));
        if (context.getResources().getConfiguration().orientation == 2) {
            this.f15529l = "landscape";
        } else {
            this.f15529l = "portrait";
        }
        this.f15531n = w.s();
        this.f15532o = w.e();
        this.f15533p = w.b();
        this.f15534q = com.mbridge.msdk.foundation.controller.authoritycontroller.a.h() ? 1 : 0;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put(a.h.G, this.f15518a);
                jSONObject.put("system_version", this.f15519b);
                jSONObject.put("network_type", this.f15522e);
                jSONObject.put("network_type_str", this.f15523f);
                jSONObject.put("device_ua", this.f15524g);
                jSONObject.put("has_wx", w.f(com.mbridge.msdk.foundation.controller.b.d().g()));
                jSONObject.put("integrated_wx", w.g());
                jSONObject.put("mnc", w.e(com.mbridge.msdk.foundation.controller.b.d().g()));
                jSONObject.put("mcc", w.d(com.mbridge.msdk.foundation.controller.b.d().g()));
                jSONObject.put("adid_limit", this.f15533p);
                jSONObject.put("adid_limit_dev", this.f15534q);
            }
            jSONObject.put("plantform", this.f15520c);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("google_ad_id", this.f15521d);
                jSONObject.put("az_aid_info", this.f15532o);
            }
            jSONObject.put(DTBAdLoader.APS_VIDEO_APP_KEY, this.f15525h);
            jSONObject.put("appId", this.f15526i);
            jSONObject.put("screen_width", this.f15527j);
            jSONObject.put("screen_height", this.f15528k);
            jSONObject.put("orientation", this.f15529l);
            jSONObject.put("scale", this.f15530m);
            if (w.y() != 0) {
                jSONObject.put("tun", w.y());
            }
            jSONObject.put(f.f12324a, this.f15531n);
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
