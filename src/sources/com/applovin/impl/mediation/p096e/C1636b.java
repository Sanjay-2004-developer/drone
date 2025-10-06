package com.applovin.impl.mediation.p096e;

import com.applovin.impl.mediation.p081d.C1581b;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.mediationsdk.C7043g;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.e.b */
/* loaded from: classes.dex */
public class C1636b extends C1800i {
    private static final String[] axg = {CampaignUnit.JSON_KEY_ADS, C7043g.f15803f, "auto_init_adapters", "test_mode_idfas", "test_mode_auto_init_adapters", "ad_unit_signal_providers"};
    private static final String[] axh = {CampaignUnit.JSON_KEY_ADS, C7043g.f15803f, "signal_providers", "ad_unit_signal_providers"};

    /* renamed from: z */
    public static void m8110z(JSONObject jSONObject) {
    }

    /* renamed from: d */
    public static void m8106d(JSONObject jSONObject, C1760n c1760n) {
        if (JsonUtils.valueExists(jSONObject, "signal_providers")) {
            JSONObject shallowCopy = JsonUtils.shallowCopy(jSONObject);
            JsonUtils.removeObjectsForKeys(shallowCopy, axg);
            c1760n.m9169a((C1711d<C1711d<String>>) C1711d.aRK, (C1711d<String>) shallowCopy.toString());
            C1581b.m7634p(shallowCopy);
        }
    }

    /* renamed from: e */
    public static void m8108e(JSONObject jSONObject, C1760n c1760n) {
        if (JsonUtils.valueExists(jSONObject, "ad_unit_signal_providers")) {
            C1581b.m7632c(jSONObject, c1760n);
        }
    }

    /* renamed from: f */
    public static void m8109f(JSONObject jSONObject, C1760n c1760n) {
        if (jSONObject.length() == 0) {
            return;
        }
        if (JsonUtils.valueExists(jSONObject, "auto_init_adapters") || JsonUtils.valueExists(jSONObject, "test_mode_auto_init_adapters")) {
            JSONObject shallowCopy = JsonUtils.shallowCopy(jSONObject);
            JsonUtils.removeObjectsForKeys(shallowCopy, axh);
            c1760n.m9169a((C1711d<C1711d<String>>) C1711d.aRL, (C1711d<String>) shallowCopy.toString());
            return;
        }
        c1760n.m9179b(C1711d.aRL);
    }

    /* renamed from: b */
    public static String m8103b(C1760n c1760n) {
        return C1800i.m9681a((String) c1760n.m9165a(C1708a.aJg), "1.0/mediate", c1760n);
    }

    /* renamed from: c */
    public static String m8104c(C1760n c1760n) {
        return C1800i.m9681a((String) c1760n.m9165a(C1708a.aJh), "1.0/mediate", c1760n);
    }

    /* renamed from: d */
    public static String m8105d(C1760n c1760n) {
        return C1800i.m9681a((String) c1760n.m9165a(C1708a.aJg), "1.0/mediate_debug", c1760n);
    }

    /* renamed from: e */
    public static String m8107e(C1760n c1760n) {
        return C1800i.m9681a((String) c1760n.m9165a(C1708a.aJh), "1.0/mediate_debug", c1760n);
    }
}
