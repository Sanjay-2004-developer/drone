package com.applovin.impl.sdk.p105e;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1784o;
import com.applovin.impl.sdk.C1785p;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1777c;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.C1807p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.e.e */
/* loaded from: classes.dex */
class C1730e extends AbstractRunnableC1729d {
    C1730e(C1760n c1760n) {
        super("TaskApiSubmitData", c1760n);
    }

    @Override // java.lang.Runnable
    public void run() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10034g(this.tag, "Submitting user data...");
        }
        Map<String, String> m9675F = C1800i.m9675F(this.sdk);
        JSONObject jSONObject = new JSONObject();
        m8837O(jSONObject);
        m8838P(jSONObject);
        if (((Boolean) this.sdk.m9165a(C1709b.aQe)).booleanValue() || ((Boolean) this.sdk.m9165a(C1709b.aPY)).booleanValue()) {
            JsonUtils.putAll(jSONObject, m9675F);
            m9675F = null;
        }
        m8840a(m9675F, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m8836N(JSONObject jSONObject) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject, "results", new JSONArray()), 0, new JSONObject());
        this.sdk.m9107BP().m8716a(C1709b.aKl, JsonUtils.getString(jSONObject2, "device_id", ""));
        this.sdk.m9107BP().m8716a(C1709b.aKo, JsonUtils.getString(jSONObject2, "device_token", ""));
        this.sdk.m9107BP().m8716a(C1709b.aKp, Long.valueOf(JsonUtils.getLong(jSONObject2, "publisher_id", 0L)));
        C1800i.m9693j(jSONObject2, this.sdk);
        C1800i.m9694k(jSONObject2, this.sdk);
        String string = JsonUtils.getString(jSONObject2, "latest_version", "");
        if (StringUtils.isValidString(string) && !AppLovinSdk.VERSION.equals(string)) {
            String str = "Current SDK version (" + AppLovinSdk.VERSION + ") is outdated. Please integrate the latest version of the AppLovin SDK (" + string + "). Doing so will improve your CPMs and ensure you have access to the latest revenue earning features.";
            if (JsonUtils.valueExists(jSONObject2, "sdk_update_message")) {
                str = JsonUtils.getString(jSONObject2, "sdk_update_message", str);
            }
            C1820x.m10021F("AppLovinSdk", str);
        }
        this.sdk.m9109BR().m8780JX();
    }

    /* renamed from: O */
    private void m8837O(JSONObject jSONObject) {
        Map<String, Object> m9438CV;
        Map<String, Object> m9443Db;
        if (this.sdk.m9112BV() != null) {
            C1785p m9112BV = this.sdk.m9112BV();
            m9438CV = m9112BV.m9458CV();
            m9443Db = m9112BV.m9460DI();
        } else {
            C1784o m9110BS = this.sdk.m9110BS();
            m9438CV = m9110BS.m9438CV();
            m9443Db = m9110BS.m9443Db();
        }
        AbstractC1812u.m9921a("platform", "type", m9438CV);
        AbstractC1812u.m9921a("api_level", "sdk_version", m9438CV);
        JsonUtils.putObject(jSONObject, "device_info", new JSONObject(m9438CV));
        AbstractC1812u.m9921a("sdk_version", "applovin_sdk_version", m9443Db);
        AbstractC1812u.m9921a("ia", "installed_at", m9443Db);
        JsonUtils.putObject(jSONObject, "app_info", new JSONObject(m9443Db));
    }

    /* renamed from: P */
    private void m8838P(JSONObject jSONObject) {
        if (((Boolean) this.sdk.m9165a(C1709b.aPn)).booleanValue()) {
            JsonUtils.putJSONObjectIfValid(jSONObject, "stats", this.sdk.m9109BR().m8781JY());
        }
    }

    /* renamed from: a */
    private void m8840a(Map<String, String> map, JSONObject jSONObject) {
        AbstractC1748w<JSONObject> abstractC1748w = new AbstractC1748w<JSONObject>(C1777c.m9227D(this.sdk).mo9259cW(C1800i.m9690c("2.0/device", this.sdk)).mo9261cY(C1800i.m9691d("2.0/device", this.sdk)).mo9265k(map).mo9250K(jSONObject).mo9260cX("POST").mo9257aU(((Boolean) this.sdk.m9165a(C1709b.aQl)).booleanValue()).mo9258ad(new JSONObject()).mo9262gE(((Integer) this.sdk.m9165a(C1709b.aNS)).intValue()).mo9251a(C1807p.a.m9843gW(((Integer) this.sdk.m9165a(C1709b.aPW)).intValue())).mo9249Ig(), this.sdk) { // from class: com.applovin.impl.sdk.e.e.1
            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7545d(JSONObject jSONObject2, int i2) {
                C1730e.this.m8836N(jSONObject2);
            }

            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7542a(int i2, String str, JSONObject jSONObject2) {
                C1800i.m9688b(i2, this.sdk);
            }
        };
        abstractC1748w.m8957e(C1709b.aLw);
        abstractC1748w.m8958f(C1709b.aLx);
        this.sdk.m9106BO().m8932b(abstractC1748w);
    }
}
