package com.applovin.impl.mediation.debugger.p087c;

import com.applovin.impl.mediation.p096e.C1636b;
import com.applovin.impl.mediation.p096e.C1637c;
import com.applovin.impl.privacy.C1645a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.network.C1776b;
import com.applovin.impl.sdk.network.C1777c;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p105e.AbstractC1748w;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import com.applovin.impl.sdk.utils.C1795d;
import com.applovin.impl.sdk.utils.C1807p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinWebViewActivity;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.debugger.c.c */
/* loaded from: classes.dex */
public class C1605c extends AbstractRunnableC1729d {
    private final C1776b.d<JSONObject> apS;

    public C1605c(C1776b.d<JSONObject> dVar, C1760n c1760n) {
        super("TaskFetchMediationDebuggerInfo", c1760n, true);
        this.apS = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, String> m7871vR = m7871vR();
        JSONObject m7870vS = m7870vS();
        if (((Boolean) this.sdk.m9165a(C1709b.aQb)).booleanValue() || ((Boolean) this.sdk.m9165a(C1709b.aPY)).booleanValue()) {
            JsonUtils.putAll(m7870vS, m7871vR);
            m7871vR = null;
        }
        AbstractC1748w<JSONObject> abstractC1748w = new AbstractC1748w<JSONObject>(C1777c.m9227D(this.sdk).mo9260cX("POST").mo9259cW(C1636b.m8105d(this.sdk)).mo9261cY(C1636b.m8107e(this.sdk)).mo9265k(m7871vR).mo9250K(m7870vS).mo9258ad(new JSONObject()).mo9263gF(((Long) this.sdk.m9165a(C1708a.aJk)).intValue()).mo9251a(C1807p.a.m9843gW(((Integer) this.sdk.m9165a(C1709b.aPS)).intValue())).mo9249Ig(), this.sdk, m8831Kh()) { // from class: com.applovin.impl.mediation.debugger.c.c.1
            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7545d(JSONObject jSONObject, int i2) {
                C1605c.this.apS.mo7545d(jSONObject, i2);
            }

            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7542a(int i2, String str, JSONObject jSONObject) {
                C1605c.this.apS.mo7542a(i2, str, jSONObject);
            }
        };
        abstractC1748w.m8957e(C1708a.aJg);
        abstractC1748w.m8958f(C1708a.aJh);
        this.sdk.m9106BO().m8932b(abstractC1748w);
    }

    /* renamed from: vR */
    protected Map<String, String> m7871vR() {
        Map<String, Object> m9443Db;
        Map<String, Object> m9436CT;
        HashMap hashMap = new HashMap();
        hashMap.put("sdk_version", AppLovinSdk.VERSION);
        if (!((Boolean) this.sdk.m9165a(C1709b.aPL)).booleanValue()) {
            hashMap.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.sdk.getSdkKey());
        }
        if (this.sdk.m9112BV() != null) {
            m9443Db = this.sdk.m9112BV().m9460DI();
            m9436CT = this.sdk.m9112BV().m9456CT();
        } else {
            m9443Db = this.sdk.m9110BS().m9443Db();
            m9436CT = this.sdk.m9110BS().m9436CT();
        }
        hashMap.put("package_name", String.valueOf(m9443Db.get("package_name")));
        hashMap.put("app_version", String.valueOf(m9443Db.get("app_version")));
        hashMap.put("platform", String.valueOf(m9436CT.get("platform")));
        hashMap.put("os", String.valueOf(m9436CT.get("os")));
        return hashMap;
    }

    /* renamed from: vS */
    private JSONObject m7870vS() {
        C1795d.a m9447Di;
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putJsonArrayIfValid(jSONObject, "installed_mediation_adapters", C1637c.m8117f(this.sdk));
        if (this.sdk.m9112BV() != null) {
            m9447Di = this.sdk.m9111BU().m9487DM();
        } else {
            m9447Di = this.sdk.m9110BS().m9447Di();
        }
        JsonUtils.putStringIfValid(jSONObject, "dnt_code", m9447Di.m9634KS().m9638KT());
        Boolean m8252B = C1645a.m8248zO().m8252B(m8835rQ());
        if (((Boolean) this.sdk.m9165a(C1709b.aOB)).booleanValue() && !Boolean.TRUE.equals(m8252B)) {
            JsonUtils.putStringIfValid(jSONObject, "idfa", m9447Di.m9633KR());
        }
        return jSONObject;
    }
}
