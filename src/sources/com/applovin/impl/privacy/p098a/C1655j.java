package com.applovin.impl.privacy.p098a;

import android.text.TextUtils;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.C1872R;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.privacy.a.j */
/* loaded from: classes.dex */
public class C1655j {
    /* renamed from: k */
    public static List<C1650e> m8318k(C1760n c1760n) {
        return m8317a(C1872R.raw.applovin_consent_flow_privacy_policy, c1760n);
    }

    /* renamed from: l */
    public static List<C1650e> m8319l(C1760n c1760n) {
        return m8317a(C1872R.raw.applovin_consent_flow_terms_of_service_and_privacy_policy, c1760n);
    }

    /* renamed from: m */
    public static List<C1650e> m8320m(C1760n c1760n) {
        return m8317a(C1872R.raw.applovin_consent_flow_unified_cmp, c1760n);
    }

    /* renamed from: a */
    private static List<C1650e> m8317a(int i2, C1760n c1760n) {
        String m9904a = AbstractC1812u.m9904a(i2, C1760n.getApplicationContext(), c1760n);
        if (TextUtils.isEmpty(m9904a)) {
            throw new IllegalStateException("Unable to retrieve consent flow data! Please ensure that the AppLovin SDK resources are bundled correctly!");
        }
        JSONObject jsonObjectFromJsonString = JsonUtils.jsonObjectFromJsonString(m9904a, null);
        if (jsonObjectFromJsonString == null) {
            throw new IllegalStateException("Unable to parse consent flow data! Please ensure that the AppLovin SDK resources are bundled correctly!");
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jsonObjectFromJsonString, "states", new JSONArray());
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            arrayList.add(C1650e.m8281g(JsonUtils.getJSONObject(jSONArray, i3, new JSONObject()), c1760n));
        }
        return arrayList;
    }
}
