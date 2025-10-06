package com.mbridge.msdk.splash.p387a;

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
/* renamed from: com.mbridge.msdk.splash.a.a */
/* loaded from: classes3.dex */
public final class C8115a {

    /* renamed from: e */
    public String f22684e;

    /* renamed from: f */
    public String f22685f;

    /* renamed from: g */
    public String f22686g;

    /* renamed from: h */
    public String f22687h;

    /* renamed from: i */
    public String f22688i;

    /* renamed from: j */
    public String f22689j;

    /* renamed from: k */
    public String f22690k;

    /* renamed from: l */
    public String f22691l;

    /* renamed from: m */
    public String f22692m;

    /* renamed from: n */
    public String f22693n;

    /* renamed from: o */
    public String f22694o;

    /* renamed from: p */
    public int f22695p;

    /* renamed from: q */
    public int f22696q;

    /* renamed from: c */
    public String f22682c = DtbConstants.NATIVE_OS_NAME;

    /* renamed from: a */
    public String f22680a = C7748w.m26440j();

    /* renamed from: b */
    public String f22681b = C7748w.m26448n();

    /* renamed from: d */
    public String f22683d = C7748w.m26348a();

    public C8115a(Context context) {
        int m26456r = C7748w.m26456r(context);
        this.f22684e = String.valueOf(m26456r);
        this.f22685f = C7748w.m26421a(context, m26456r);
        this.f22686g = C7748w.m26455q(context);
        this.f22687h = C7535b.m25216d().m25241j();
        this.f22688i = C7535b.m25216d().m25239h();
        this.f22689j = String.valueOf(C7717af.m26299i(context));
        this.f22690k = String.valueOf(C7717af.m26296h(context));
        this.f22692m = String.valueOf(C7717af.m26287e(context));
        if (context.getResources().getConfiguration().orientation == 2) {
            this.f22691l = "landscape";
        } else {
            this.f22691l = "portrait";
        }
        this.f22693n = C7748w.m26458s();
        this.f22694o = C7748w.m26358e();
        this.f22695p = C7748w.m26353b();
        this.f22696q = C7534a.m25200h() ? 1 : 0;
    }

    /* renamed from: a */
    public final JSONObject m27556a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put(C7198a.h.f17559G, this.f22680a);
                jSONObject.put("system_version", this.f22681b);
                jSONObject.put("network_type", this.f22684e);
                jSONObject.put("network_type_str", this.f22685f);
                jSONObject.put("device_ua", this.f22686g);
                jSONObject.put("has_wx", C7748w.m26433f(C7535b.m25216d().m25238g()));
                jSONObject.put("integrated_wx", C7748w.m26434g());
                jSONObject.put("mnc", C7748w.m26431e(C7535b.m25216d().m25238g()));
                jSONObject.put("mcc", C7748w.m26427d(C7535b.m25216d().m25238g()));
                jSONObject.put("adid_limit", this.f22695p);
                jSONObject.put("adid_limit_dev", this.f22696q);
            }
            jSONObject.put("plantform", this.f22682c);
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("google_ad_id", this.f22683d);
                jSONObject.put("az_aid_info", this.f22694o);
            }
            jSONObject.put(DTBAdLoader.APS_VIDEO_APP_KEY, this.f22687h);
            jSONObject.put("appId", this.f22688i);
            jSONObject.put("screen_width", this.f22689j);
            jSONObject.put("screen_height", this.f22690k);
            jSONObject.put("orientation", this.f22691l);
            jSONObject.put("scale", this.f22692m);
            if (C7748w.m26470y() != 0) {
                jSONObject.put("tun", C7748w.m26470y());
            }
            jSONObject.put(C7354f.f19060a, this.f22693n);
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
