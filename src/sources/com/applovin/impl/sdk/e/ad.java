package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.network.b;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Collections;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class ad extends aa {
    protected abstract void b(com.applovin.impl.sdk.b.c cVar);

    protected abstract boolean zN();

    protected ad(String str, com.applovin.impl.sdk.n nVar) {
        super(str, nVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        a(KO(), new b.d<JSONObject>() { // from class: com.applovin.impl.sdk.e.ad.1
            @Override // com.applovin.impl.sdk.network.b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void d(JSONObject jSONObject, int i2) {
                if (ad.this.zN()) {
                    com.applovin.impl.sdk.x xVar = ad.this.logger;
                    if (com.applovin.impl.sdk.x.Fn()) {
                        ad.this.logger.i(ad.this.tag, "Reward validation succeeded with code " + i2 + " but task was cancelled already");
                    }
                    com.applovin.impl.sdk.x xVar2 = ad.this.logger;
                    if (com.applovin.impl.sdk.x.Fn()) {
                        ad.this.logger.i(ad.this.tag, "Response: " + jSONObject);
                        return;
                    }
                    return;
                }
                com.applovin.impl.sdk.x xVar3 = ad.this.logger;
                if (com.applovin.impl.sdk.x.Fn()) {
                    ad.this.logger.f(ad.this.tag, "Reward validation succeeded with code " + i2 + " and response: " + jSONObject);
                }
                ad.this.S(jSONObject);
            }

            @Override // com.applovin.impl.sdk.network.b.d
            public void a(int i2, String str, JSONObject jSONObject) {
                if (ad.this.zN()) {
                    com.applovin.impl.sdk.x xVar = ad.this.logger;
                    if (com.applovin.impl.sdk.x.Fn()) {
                        ad.this.logger.i(ad.this.tag, "Reward validation failed with error code " + i2 + " but task was cancelled already");
                        return;
                    }
                    return;
                }
                com.applovin.impl.sdk.x xVar2 = ad.this.logger;
                if (com.applovin.impl.sdk.x.Fn()) {
                    ad.this.logger.i(ad.this.tag, "Reward validation failed with code " + i2 + " and error: " + str);
                }
                ad.this.gu(i2);
            }
        });
    }

    @Override // com.applovin.impl.sdk.e.aa
    protected int KN() {
        return ((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.aMf)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(JSONObject jSONObject) {
        com.applovin.impl.sdk.b.c T = T(jSONObject);
        b(T);
        com.applovin.impl.sdk.x xVar = this.logger;
        if (com.applovin.impl.sdk.x.Fn()) {
            this.logger.f(this.tag, "Pending reward handled: " + T);
        }
    }

    private com.applovin.impl.sdk.b.c T(JSONObject jSONObject) {
        Map<String, String> emptyMap;
        String str;
        JSONObject jSONObject2 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject, "results", new JSONArray()), 0, new JSONObject());
        com.applovin.impl.sdk.utils.i.j(jSONObject2, this.sdk);
        com.applovin.impl.sdk.utils.i.i(jSONObject, this.sdk);
        com.applovin.impl.sdk.utils.i.k(jSONObject, this.sdk);
        try {
            emptyMap = JsonUtils.toStringMap((JSONObject) jSONObject2.get("params"));
        } catch (Throwable unused) {
            emptyMap = Collections.emptyMap();
        }
        try {
            str = jSONObject2.getString("result");
        } catch (Throwable unused2) {
            str = "network_timeout";
        }
        return com.applovin.impl.sdk.b.c.e(str, emptyMap);
    }
}
