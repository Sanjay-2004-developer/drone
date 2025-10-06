package com.applovin.impl.sdk.p105e;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1776b;
import com.applovin.impl.sdk.p102b.C1706c;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Collections;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.e.ad */
/* loaded from: classes.dex */
public abstract class AbstractC1726ad extends AbstractC1723aa {
    /* renamed from: b */
    protected abstract void mo7748b(C1706c c1706c);

    /* renamed from: zN */
    protected abstract boolean mo7749zN();

    protected AbstractC1726ad(String str, C1760n c1760n) {
        super(str, c1760n);
    }

    @Override // java.lang.Runnable
    public void run() {
        m8807a(m8806KO(), new C1776b.d<JSONObject>() { // from class: com.applovin.impl.sdk.e.ad.1
            @Override // com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7545d(JSONObject jSONObject, int i2) {
                if (AbstractC1726ad.this.mo7749zN()) {
                    C1820x c1820x = AbstractC1726ad.this.logger;
                    if (C1820x.m10022Fn()) {
                        AbstractC1726ad.this.logger.m10036i(AbstractC1726ad.this.tag, "Reward validation succeeded with code " + i2 + " but task was cancelled already");
                    }
                    C1820x c1820x2 = AbstractC1726ad.this.logger;
                    if (C1820x.m10022Fn()) {
                        AbstractC1726ad.this.logger.m10036i(AbstractC1726ad.this.tag, "Response: " + jSONObject);
                        return;
                    }
                    return;
                }
                C1820x c1820x3 = AbstractC1726ad.this.logger;
                if (C1820x.m10022Fn()) {
                    AbstractC1726ad.this.logger.m10033f(AbstractC1726ad.this.tag, "Reward validation succeeded with code " + i2 + " and response: " + jSONObject);
                }
                AbstractC1726ad.this.m8810S(jSONObject);
            }

            @Override // com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7542a(int i2, String str, JSONObject jSONObject) {
                if (AbstractC1726ad.this.mo7749zN()) {
                    C1820x c1820x = AbstractC1726ad.this.logger;
                    if (C1820x.m10022Fn()) {
                        AbstractC1726ad.this.logger.m10036i(AbstractC1726ad.this.tag, "Reward validation failed with error code " + i2 + " but task was cancelled already");
                        return;
                    }
                    return;
                }
                C1820x c1820x2 = AbstractC1726ad.this.logger;
                if (C1820x.m10022Fn()) {
                    AbstractC1726ad.this.logger.m10036i(AbstractC1726ad.this.tag, "Reward validation failed with code " + i2 + " and error: " + str);
                }
                AbstractC1726ad.this.mo7742gu(i2);
            }
        });
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1723aa
    /* renamed from: KN */
    protected int mo8805KN() {
        return ((Integer) this.sdk.m9165a(C1709b.aMf)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public void m8810S(JSONObject jSONObject) {
        C1706c m8811T = m8811T(jSONObject);
        mo7748b(m8811T);
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Pending reward handled: " + m8811T);
        }
    }

    /* renamed from: T */
    private C1706c m8811T(JSONObject jSONObject) {
        Map<String, String> emptyMap;
        String str;
        JSONObject jSONObject2 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject, "results", new JSONArray()), 0, new JSONObject());
        C1800i.m9693j(jSONObject2, this.sdk);
        C1800i.m9692i(jSONObject, this.sdk);
        C1800i.m9694k(jSONObject, this.sdk);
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
        return C1706c.m8695e(str, emptyMap);
    }
}
