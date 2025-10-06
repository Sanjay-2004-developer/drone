package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.p332a.p333a.C7525a;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.C7631Aa;
import com.mbridge.msdk.foundation.same.net.C7632a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7746u;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CommonDeviceInfo.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.a */
/* loaded from: classes3.dex */
public final class C7677a {
    /* renamed from: a */
    public static JSONObject m25915a() {
        JSONObject jSONObject;
        try {
            jSONObject = C7701q.m26123a(C7535b.m25216d().m25238g()).m25844b();
        } catch (Exception e2) {
            C7712aa.m26196b("CommonDeviceInfo", "getCommonProperty error", e2);
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (TextUtils.isEmpty(C7604a.f20488l)) {
                C7604a.f20488l = C7525a.m25066a().m25072b("b");
            }
            if (!TextUtils.isEmpty(C7604a.f20488l)) {
                jSONObject.put("b", C7604a.f20488l);
            }
            if (TextUtils.isEmpty(C7604a.f20489m)) {
                C7604a.f20489m = C7525a.m25066a().m25072b(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM);
            }
            if (!TextUtils.isEmpty(C7604a.f20489m)) {
                jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, C7604a.f20489m);
            }
            jSONObject.put(MRAIDPresenter.OPEN, C7604a.f20498v);
            String m25759a = C7631Aa.m25759a();
            if (m25759a == null) {
                m25759a = "";
            }
            jSONObject.put("channel", m25759a);
            jSONObject.put("band_width", C7632a.m25764a().m25768e());
            if (!C7534a.m25199g()) {
                jSONObject.put("dev_source", "2");
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (m24393b == null) {
                m24393b = C7354f.m24384a().m24392b();
            }
            JSONObject m25916a = m25916a(m24393b);
            if (m25916a != null) {
                String jSONObject2 = m25916a.toString();
                if (!TextUtils.isEmpty(jSONObject2)) {
                    String m26414a = C7746u.m26414a(jSONObject2);
                    if (!TextUtils.isEmpty(m26414a)) {
                        jSONObject.put("dvi", m26414a);
                    }
                }
            }
            jSONObject.put("app_id", C7535b.m25216d().m25239h());
            jSONObject.put("m_sdk", "msdk");
            jSONObject.put("lqswt", String.valueOf(1));
            String str = "UNKNOWN";
            if (m24393b != null) {
                str = m24393b.m24279aH();
                jSONObject.put("a_stid", m24393b.m24316c());
            }
            jSONObject.put("country_code", str);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    private static JSONObject m25916a(C7353e c7353e) {
        try {
            return C7701q.m26130a(C7535b.m25216d().m25238g(), c7353e);
        } catch (Exception unused) {
            return null;
        }
    }
}
