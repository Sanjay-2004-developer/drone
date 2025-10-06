package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.foundation.tools.aa;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CommonDeviceInfo.java */
/* loaded from: classes3.dex */
public final class a {
    public static JSONObject a() {
        JSONObject jSONObject;
        try {
            jSONObject = q.a(com.mbridge.msdk.foundation.controller.b.d().g()).b();
        } catch (Exception e2) {
            aa.b("CommonDeviceInfo", "getCommonProperty error", e2);
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13632l)) {
                com.mbridge.msdk.foundation.same.a.f13632l = com.mbridge.msdk.foundation.a.a.a.a().b("b");
            }
            if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13632l)) {
                jSONObject.put("b", com.mbridge.msdk.foundation.same.a.f13632l);
            }
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13633m)) {
                com.mbridge.msdk.foundation.same.a.f13633m = com.mbridge.msdk.foundation.a.a.a.a().b(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM);
            }
            if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13633m)) {
                jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, com.mbridge.msdk.foundation.same.a.f13633m);
            }
            jSONObject.put(MRAIDPresenter.OPEN, com.mbridge.msdk.foundation.same.a.v);
            String a2 = Aa.a();
            if (a2 == null) {
                a2 = "";
            }
            jSONObject.put("channel", a2);
            jSONObject.put("band_width", com.mbridge.msdk.foundation.same.net.a.a().e());
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.g()) {
                jSONObject.put("dev_source", "2");
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
            com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
            if (b2 == null) {
                b2 = com.mbridge.msdk.c.f.a().b();
            }
            JSONObject a3 = a(b2);
            if (a3 != null) {
                String jSONObject2 = a3.toString();
                if (!TextUtils.isEmpty(jSONObject2)) {
                    String a4 = com.mbridge.msdk.foundation.tools.u.a(jSONObject2);
                    if (!TextUtils.isEmpty(a4)) {
                        jSONObject.put("dvi", a4);
                    }
                }
            }
            jSONObject.put("app_id", com.mbridge.msdk.foundation.controller.b.d().h());
            jSONObject.put("m_sdk", "msdk");
            jSONObject.put("lqswt", String.valueOf(1));
            String str = "UNKNOWN";
            if (b2 != null) {
                str = b2.aH();
                jSONObject.put("a_stid", b2.c());
            }
            jSONObject.put("country_code", str);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private static JSONObject a(com.mbridge.msdk.c.e eVar) {
        try {
            return q.a(com.mbridge.msdk.foundation.controller.b.d().g(), eVar);
        } catch (Exception unused) {
            return null;
        }
    }
}
