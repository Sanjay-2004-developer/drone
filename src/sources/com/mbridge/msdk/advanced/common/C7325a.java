package com.mbridge.msdk.advanced.common;

import android.content.Context;
import com.amazon.device.ads.DTBAdLoader;
import com.amazon.device.ads.DtbConstants;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.p312c.C7354f;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DeviceInfo.java */
/* renamed from: com.mbridge.msdk.advanced.common.a */
/* loaded from: classes3.dex */
public final class C7325a {

    /* renamed from: e */
    public String f18822e;

    /* renamed from: f */
    public String f18823f;

    /* renamed from: g */
    public String f18824g;

    /* renamed from: h */
    public String f18825h;

    /* renamed from: i */
    public String f18826i;

    /* renamed from: j */
    public String f18827j;

    /* renamed from: k */
    public String f18828k;

    /* renamed from: l */
    public String f18829l;

    /* renamed from: m */
    public String f18830m;

    /* renamed from: n */
    public String f18831n;

    /* renamed from: o */
    public String f18832o;

    /* renamed from: p */
    public int f18833p;

    /* renamed from: q */
    public int f18834q;

    /* renamed from: c */
    public String f18820c = DtbConstants.NATIVE_OS_NAME;

    /* renamed from: a */
    public String f18818a = C7748w.m26440j();

    /* renamed from: b */
    public String f18819b = C7748w.m26448n();

    /* renamed from: d */
    public String f18821d = C7748w.m26348a();

    public C7325a(Context context) {
        int m26456r = C7748w.m26456r(context);
        this.f18822e = String.valueOf(m26456r);
        this.f18823f = C7748w.m26421a(context, m26456r);
        this.f18824g = C7748w.m26455q(context);
        this.f18825h = C7535b.m25216d().m25241j();
        this.f18826i = C7535b.m25216d().m25239h();
        this.f18827j = String.valueOf(C7717af.m26299i(context));
        this.f18828k = String.valueOf(C7717af.m26296h(context));
        this.f18830m = String.valueOf(C7717af.m26287e(context));
        if (context.getResources().getConfiguration().orientation == 2) {
            this.f18829l = "landscape";
        } else {
            this.f18829l = "portrait";
        }
        this.f18831n = C7748w.m26458s();
        this.f18832o = C7748w.m26358e();
        this.f18833p = C7748w.m26353b();
        this.f18834q = C7534a.m25200h() ? 1 : 0;
    }

    /* renamed from: a */
    public final JSONObject m24135a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put(C7198a.h.f17559G, this.f18818a);
                jSONObject.put("system_version", this.f18819b);
                jSONObject.put("network_type", this.f18822e);
                jSONObject.put("network_type_str", this.f18823f);
                jSONObject.put("device_ua", this.f18824g);
                jSONObject.put("has_wx", C7748w.m26433f(C7535b.m25216d().m25238g()));
                jSONObject.put("integrated_wx", C7748w.m26434g());
                jSONObject.put("opensdk_ver", C7748w.m26436h() + "");
                jSONObject.put("wx_api_ver", C7748w.m26425c(C7535b.m25216d().m25240i()) + "");
                jSONObject.put("mnc", C7748w.m26431e(C7535b.m25216d().m25238g()));
                jSONObject.put("mcc", C7748w.m26427d(C7535b.m25216d().m25238g()));
                jSONObject.put("adid_limit", this.f18833p);
                jSONObject.put("adid_limit_dev", this.f18834q);
            }
            jSONObject.put("plantform", this.f18820c);
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("google_ad_id", this.f18821d);
                jSONObject.put("az_aid_info", this.f18832o);
            }
            jSONObject.put(DTBAdLoader.APS_VIDEO_APP_KEY, this.f18825h);
            jSONObject.put("appId", this.f18826i);
            jSONObject.put("screen_width", this.f18827j);
            jSONObject.put("screen_height", this.f18828k);
            jSONObject.put("orientation", this.f18829l);
            jSONObject.put("scale", this.f18830m);
            if (C7748w.m26470y() != 0) {
                jSONObject.put("tun", C7748w.m26470y());
            }
            jSONObject.put(C7354f.f19060a, this.f18831n);
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
