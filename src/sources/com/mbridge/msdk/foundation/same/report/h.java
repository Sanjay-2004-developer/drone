package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.w;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: EventLibraryCommon.java */
/* loaded from: classes3.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static final String f14047a = "h";

    public static com.mbridge.msdk.e.f a() {
        return new com.mbridge.msdk.e.f() { // from class: com.mbridge.msdk.foundation.same.report.h.1
            @Override // com.mbridge.msdk.e.f
            public final boolean a(com.mbridge.msdk.e.e eVar) throws Exception {
                return h.a(eVar);
            }
        };
    }

    public static com.mbridge.msdk.e.h b() {
        return new com.mbridge.msdk.e.h() { // from class: com.mbridge.msdk.foundation.same.report.h.2
            @Override // com.mbridge.msdk.e.h
            public final JSONObject a(com.mbridge.msdk.e.e eVar) {
                if (eVar == null) {
                    return null;
                }
                JSONObject d2 = eVar.d();
                if (d2 == null) {
                    d2 = new JSONObject();
                }
                try {
                    d2.put(a.h.W, eVar.a());
                    Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
                    int r2 = w.r(g2);
                    if (!d2.has("network_type")) {
                        d2.put("network_type", r2);
                        d2.put("network_str", w.a(g2, r2));
                    }
                    if (!d2.has(ApsMetricsDataMap.APSMETRICS_FIELD_STARTTIME)) {
                        d2.put(ApsMetricsDataMap.APSMETRICS_FIELD_STARTTIME, System.currentTimeMillis());
                    }
                    String optString = d2.optString(MBridgeConstans.PROPERTIES_UNIT_ID, "");
                    if (!TextUtils.isEmpty(optString)) {
                        String str = com.mbridge.msdk.foundation.controller.b.f13362c.get(optString);
                        d2.put("u_stid", str != null ? str : "");
                    }
                    if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13632l) && !d2.has("b")) {
                        d2.put("b", com.mbridge.msdk.foundation.same.a.f13632l);
                    }
                    if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13633m) && !d2.has(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM)) {
                        d2.put(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, com.mbridge.msdk.foundation.same.a.f13633m);
                    }
                } catch (Exception e2) {
                    aa.d(h.f14047a, e2.getMessage());
                }
                return d2;
            }
        };
    }

    public static JSONObject c() {
        return a.a();
    }

    public static void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            jSONObject.remove("model");
            jSONObject.remove("brand");
            jSONObject.remove("screen_size");
            jSONObject.remove("sub_ip");
            jSONObject.remove("network_type");
            jSONObject.remove("useragent");
            jSONObject.remove(com.ironsource.environment.globaldata.a.R);
            jSONObject.remove(IjkMediaMeta.IJKM_KEY_LANGUAGE);
            jSONObject.remove("network_str");
            jSONObject.remove("mnc");
            jSONObject.remove("mcc");
            jSONObject.remove("os_version");
            jSONObject.remove("gp_version");
            jSONObject.remove("country_code");
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_OTHER)) {
            jSONObject.remove(com.mbridge.msdk.foundation.same.net.h.d.f13891f);
            jSONObject.remove(com.mbridge.msdk.foundation.same.net.h.d.f13892g);
            jSONObject.remove("power_rate");
            jSONObject.remove("charging");
            jSONObject.remove("timezone");
        }
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return;
        }
        jSONObject.remove(com.ironsource.environment.globaldata.a.v0);
        jSONObject.remove("gaid2");
        jSONObject.remove("oaid");
        jSONObject.remove("az_aid_info");
    }

    static /* synthetic */ boolean a(com.mbridge.msdk.e.e eVar) {
        if (eVar == null || TextUtils.isEmpty(eVar.a())) {
            return false;
        }
        String a2 = eVar.a();
        if (TextUtils.isEmpty(a2)) {
            return false;
        }
        com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (b2 == null) {
            return true;
        }
        return g.a(b2, a2);
    }
}
