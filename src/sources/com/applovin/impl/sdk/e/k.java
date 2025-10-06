package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.p;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class k extends d {
    private final String aUd;
    protected final com.applovin.impl.sdk.ad.d azA;

    protected abstract d I(JSONObject jSONObject);

    protected abstract String zC();

    protected abstract String zD();

    public k(com.applovin.impl.sdk.ad.d dVar, String str, com.applovin.impl.sdk.n nVar) {
        super(str, nVar);
        this.azA = dVar;
        this.aUd = nVar.BI();
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, Object> a2;
        p.a aVar;
        Map<String, String> map;
        Map<String, Object> a3;
        com.applovin.impl.sdk.x xVar = this.logger;
        if (com.applovin.impl.sdk.x.Fn()) {
            this.logger.f(this.tag, "Fetching next ad of zone: " + this.azA);
        }
        if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aOJ)).booleanValue() && com.applovin.impl.sdk.utils.u.Lz()) {
            com.applovin.impl.sdk.x xVar2 = this.logger;
            if (com.applovin.impl.sdk.x.Fn()) {
                this.logger.f(this.tag, "User is connected to a VPN");
            }
        }
        com.applovin.impl.sdk.d.g BR = this.sdk.BR();
        BR.a(com.applovin.impl.sdk.d.f.aSS);
        if (BR.b(com.applovin.impl.sdk.d.f.aSV) == 0) {
            BR.b(com.applovin.impl.sdk.d.f.aSV, System.currentTimeMillis());
        }
        try {
            JSONObject andResetCustomPostBody = this.sdk.BD().getAndResetCustomPostBody();
            String str = "POST";
            if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aOa)).booleanValue()) {
                aVar = p.a.gW(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.aPT)).intValue());
                if (this.sdk.BV() != null) {
                    a3 = this.sdk.BV().a(HI(), false, true);
                } else {
                    a3 = this.sdk.BS().a(HI(), false, true);
                }
                JSONObject jSONObject = new JSONObject(a3);
                map = new HashMap<>();
                if (!((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aQc)).booleanValue() && !((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aPY)).booleanValue()) {
                    map.put("rid", UUID.randomUUID().toString());
                }
                if (!((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aPL)).booleanValue()) {
                    map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.sdk.getSdkKey());
                }
                JsonUtils.putAll(jSONObject, andResetCustomPostBody);
                andResetCustomPostBody = jSONObject;
            } else {
                p.a gW = p.a.gW(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.aPU)).intValue());
                if (this.sdk.BV() != null) {
                    a2 = this.sdk.BV().a(HI(), false, false);
                } else {
                    a2 = this.sdk.BS().a(HI(), false, false);
                }
                Map<String, String> s2 = com.applovin.impl.sdk.utils.u.s(a2);
                if (andResetCustomPostBody == null) {
                    andResetCustomPostBody = null;
                    str = "GET";
                }
                aVar = gW;
                map = s2;
            }
            if (com.applovin.impl.sdk.utils.u.ak(rQ())) {
                map.putAll(this.sdk.BD().getAndResetCustomQueryParams());
            }
            if (StringUtils.isValidString(this.aUd)) {
                map.put("sts", this.aUd);
            }
            a(BR);
            c.a aT = com.applovin.impl.sdk.network.c.D(this.sdk).cW(zC()).cY(zD()).k(map).cX(str).l(zE()).ad(new JSONObject()).gE(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.aNP)).intValue()).aP(((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aNQ)).booleanValue()).aQ(((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aNR)).booleanValue()).gF(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.aNO)).intValue()).a(aVar).aT(true);
            if (andResetCustomPostBody != null) {
                aT.K(andResetCustomPostBody);
                aT.aU(((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aQm)).booleanValue());
            }
            final com.applovin.impl.sdk.network.c Ig = aT.Ig();
            w<JSONObject> wVar = new w<JSONObject>(Ig, this.sdk) { // from class: com.applovin.impl.sdk.e.k.1
                @Override // com.applovin.impl.sdk.e.w, com.applovin.impl.sdk.network.b.d
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void d(JSONObject jSONObject2, int i2) {
                    if (i2 == 200) {
                        JsonUtils.putLong(jSONObject2, "ad_fetch_latency_millis", this.aHv.getLatencyMillis());
                        JsonUtils.putLong(jSONObject2, "ad_fetch_response_size", this.aHv.HL());
                        k.this.q(jSONObject2);
                    } else {
                        k.this.e(i2, MaxAdapterError.NO_FILL.getErrorMessage());
                        this.sdk.Cs().b(Ig.zL(), "fetchAd", i2);
                    }
                }

                @Override // com.applovin.impl.sdk.e.w, com.applovin.impl.sdk.network.b.d
                public void a(int i2, String str2, JSONObject jSONObject2) {
                    k.this.e(i2, str2);
                    this.sdk.Cs().b(Ig.zL(), "fetchAd", i2);
                }
            };
            wVar.e(com.applovin.impl.sdk.c.b.aLu);
            wVar.f(com.applovin.impl.sdk.c.b.aLv);
            this.sdk.BO().b(wVar);
        } catch (Throwable th) {
            com.applovin.impl.sdk.x xVar3 = this.logger;
            if (com.applovin.impl.sdk.x.Fn()) {
                this.logger.c(this.tag, "Unable to fetch ad " + this.azA, th);
            }
            e(0, th.getMessage());
        }
    }

    protected com.applovin.impl.sdk.ad.b getSource() {
        return this.azA.FS() ? com.applovin.impl.sdk.ad.b.APPLOVIN_PRIMARY_ZONE : com.applovin.impl.sdk.ad.b.APPLOVIN_CUSTOM_ZONE;
    }

    private Map<String, String> zE() {
        HashMap hashMap = new HashMap(3);
        hashMap.put("AppLovin-Zone-Id", this.azA.mQ());
        if (this.azA.getSize() != null) {
            hashMap.put("AppLovin-Ad-Size", this.azA.getSize().getLabel());
        }
        if (this.azA.getType() != null) {
            hashMap.put("AppLovin-Ad-Type", this.azA.getType().getLabel());
        }
        return hashMap;
    }

    protected Map<String, String> HI() {
        HashMap hashMap = new HashMap(4);
        hashMap.put(AdColonyAdapterUtils.KEY_ZONE_ID, this.azA.mQ());
        if (this.azA.getSize() != null) {
            hashMap.put("size", this.azA.getSize().getLabel());
        }
        if (this.azA.getType() != null) {
            hashMap.put("require", this.azA.getType().getLabel());
        }
        return hashMap;
    }

    protected void q(JSONObject jSONObject) {
        com.applovin.impl.sdk.utils.i.j(jSONObject, this.sdk);
        com.applovin.impl.sdk.utils.i.i(jSONObject, this.sdk);
        com.applovin.impl.sdk.utils.i.k(jSONObject, this.sdk);
        com.applovin.impl.sdk.ad.d.H(jSONObject);
        this.sdk.BO().b(I(jSONObject));
    }

    protected void e(int i2, String str) {
        com.applovin.impl.sdk.x xVar = this.logger;
        if (com.applovin.impl.sdk.x.Fn()) {
            this.logger.i(this.tag, "Unable to fetch " + this.azA + " ad: server returned " + i2);
        }
        if (i2 == -800) {
            this.sdk.BR().a(com.applovin.impl.sdk.d.f.aTb);
        }
    }

    private void a(com.applovin.impl.sdk.d.g gVar) {
        long b2 = gVar.b(com.applovin.impl.sdk.d.f.aSV);
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - b2 > TimeUnit.MINUTES.toMillis(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.aOk)).intValue())) {
            gVar.b(com.applovin.impl.sdk.d.f.aSV, currentTimeMillis);
            gVar.c(com.applovin.impl.sdk.d.f.aSW);
            gVar.c(com.applovin.impl.sdk.d.f.aSX);
        }
    }
}
