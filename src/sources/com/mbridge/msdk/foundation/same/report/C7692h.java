package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p327e.C7500e;
import com.mbridge.msdk.p327e.InterfaceC7501f;
import com.mbridge.msdk.p327e.InterfaceC7503h;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: EventLibraryCommon.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.h */
/* loaded from: classes3.dex */
public class C7692h {

    /* renamed from: a */
    private static final String f20956a = "h";

    /* renamed from: a */
    public static InterfaceC7501f m26025a() {
        return new InterfaceC7501f() { // from class: com.mbridge.msdk.foundation.same.report.h.1
            @Override // com.mbridge.msdk.p327e.InterfaceC7501f
            /* renamed from: a */
            public final boolean mo24926a(C7500e c7500e) throws Exception {
                return C7692h.m26027a(c7500e);
            }
        };
    }

    /* renamed from: b */
    public static InterfaceC7503h m26028b() {
        return new InterfaceC7503h() { // from class: com.mbridge.msdk.foundation.same.report.h.2
            @Override // com.mbridge.msdk.p327e.InterfaceC7503h
            /* renamed from: a */
            public final JSONObject mo24932a(C7500e c7500e) {
                if (c7500e == null) {
                    return null;
                }
                JSONObject m24918d = c7500e.m24918d();
                if (m24918d == null) {
                    m24918d = new JSONObject();
                }
                try {
                    m24918d.put(C7198a.h.f17580W, c7500e.m24906a());
                    Context m25238g = C7535b.m25216d().m25238g();
                    int m26456r = C7748w.m26456r(m25238g);
                    if (!m24918d.has("network_type")) {
                        m24918d.put("network_type", m26456r);
                        m24918d.put("network_str", C7748w.m26421a(m25238g, m26456r));
                    }
                    if (!m24918d.has(ApsMetricsDataMap.APSMETRICS_FIELD_STARTTIME)) {
                        m24918d.put(ApsMetricsDataMap.APSMETRICS_FIELD_STARTTIME, System.currentTimeMillis());
                    }
                    String optString = m24918d.optString(MBridgeConstans.PROPERTIES_UNIT_ID, "");
                    if (!TextUtils.isEmpty(optString)) {
                        String str = C7535b.f20180c.get(optString);
                        m24918d.put("u_stid", str != null ? str : "");
                    }
                    if (!TextUtils.isEmpty(C7604a.f20488l) && !m24918d.has("b")) {
                        m24918d.put("b", C7604a.f20488l);
                    }
                    if (!TextUtils.isEmpty(C7604a.f20489m) && !m24918d.has(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM)) {
                        m24918d.put(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, C7604a.f20489m);
                    }
                } catch (Exception e2) {
                    C7712aa.m26198d(C7692h.f20956a, e2.getMessage());
                }
                return m24918d;
            }
        };
    }

    /* renamed from: c */
    public static JSONObject m26029c() {
        return C7677a.m25915a();
    }

    /* renamed from: a */
    public static void m26026a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            jSONObject.remove("model");
            jSONObject.remove("brand");
            jSONObject.remove("screen_size");
            jSONObject.remove("sub_ip");
            jSONObject.remove("network_type");
            jSONObject.remove("useragent");
            jSONObject.remove(C6894a.f14633R);
            jSONObject.remove(IjkMediaMeta.IJKM_KEY_LANGUAGE);
            jSONObject.remove("network_str");
            jSONObject.remove("mnc");
            jSONObject.remove("mcc");
            jSONObject.remove("os_version");
            jSONObject.remove("gp_version");
            jSONObject.remove("country_code");
        }
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_OTHER)) {
            jSONObject.remove(C7663d.f20793f);
            jSONObject.remove(C7663d.f20794g);
            jSONObject.remove("power_rate");
            jSONObject.remove("charging");
            jSONObject.remove("timezone");
        }
        if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return;
        }
        jSONObject.remove(C6894a.f14692v0);
        jSONObject.remove("gaid2");
        jSONObject.remove("oaid");
        jSONObject.remove("az_aid_info");
    }

    /* renamed from: a */
    static /* synthetic */ boolean m26027a(C7500e c7500e) {
        if (c7500e == null || TextUtils.isEmpty(c7500e.m24906a())) {
            return false;
        }
        String m24906a = c7500e.m24906a();
        if (TextUtils.isEmpty(m24906a)) {
            return false;
        }
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        if (m24393b == null) {
            return true;
        }
        return C7691g.m26024a(m24393b, m24906a);
    }
}
