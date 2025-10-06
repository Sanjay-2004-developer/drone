package com.applovin.impl.sdk.p105e;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1777c;
import com.applovin.impl.sdk.p101ad.C1693d;
import com.applovin.impl.sdk.p101ad.EnumC1691b;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1719f;
import com.applovin.impl.sdk.p104d.C1720g;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.C1807p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.e.k */
/* loaded from: classes.dex */
public abstract class AbstractC1736k extends AbstractRunnableC1729d {
    private final String aUd;
    protected final C1693d azA;

    /* renamed from: I */
    protected abstract AbstractRunnableC1729d mo8895I(JSONObject jSONObject);

    /* renamed from: zC */
    protected abstract String mo8898zC();

    /* renamed from: zD */
    protected abstract String mo8899zD();

    public AbstractC1736k(C1693d c1693d, String str, C1760n c1760n) {
        super(str, c1760n);
        this.azA = c1693d;
        this.aUd = c1760n.m9101BI();
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, Object> m9449a;
        C1807p.a aVar;
        Map<String, String> map;
        Map<String, Object> m9449a2;
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Fetching next ad of zone: " + this.azA);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOJ)).booleanValue() && AbstractC1812u.m9884Lz()) {
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "User is connected to a VPN");
            }
        }
        C1720g m9109BR = this.sdk.m9109BR();
        m9109BR.m8783a(C1719f.aSS);
        if (m9109BR.m8785b(C1719f.aSV) == 0) {
            m9109BR.m8786b(C1719f.aSV, System.currentTimeMillis());
        }
        try {
            JSONObject andResetCustomPostBody = this.sdk.m9096BD().getAndResetCustomPostBody();
            String str = "POST";
            if (((Boolean) this.sdk.m9165a(C1709b.aOa)).booleanValue()) {
                aVar = C1807p.a.m9843gW(((Integer) this.sdk.m9165a(C1709b.aPT)).intValue());
                if (this.sdk.m9112BV() != null) {
                    m9449a2 = this.sdk.m9112BV().m9463a(mo8894HI(), false, true);
                } else {
                    m9449a2 = this.sdk.m9110BS().m9449a(mo8894HI(), false, true);
                }
                JSONObject jSONObject = new JSONObject(m9449a2);
                map = new HashMap<>();
                if (!((Boolean) this.sdk.m9165a(C1709b.aQc)).booleanValue() && !((Boolean) this.sdk.m9165a(C1709b.aPY)).booleanValue()) {
                    map.put("rid", UUID.randomUUID().toString());
                }
                if (!((Boolean) this.sdk.m9165a(C1709b.aPL)).booleanValue()) {
                    map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.sdk.getSdkKey());
                }
                JsonUtils.putAll(jSONObject, andResetCustomPostBody);
                andResetCustomPostBody = jSONObject;
            } else {
                C1807p.a m9843gW = C1807p.a.m9843gW(((Integer) this.sdk.m9165a(C1709b.aPU)).intValue());
                if (this.sdk.m9112BV() != null) {
                    m9449a = this.sdk.m9112BV().m9463a(mo8894HI(), false, false);
                } else {
                    m9449a = this.sdk.m9110BS().m9449a(mo8894HI(), false, false);
                }
                Map<String, String> m9971s = AbstractC1812u.m9971s(m9449a);
                if (andResetCustomPostBody == null) {
                    andResetCustomPostBody = null;
                    str = "GET";
                }
                aVar = m9843gW;
                map = m9971s;
            }
            if (AbstractC1812u.m9936ak(m8835rQ())) {
                map.putAll(this.sdk.m9096BD().getAndResetCustomQueryParams());
            }
            if (StringUtils.isValidString(this.aUd)) {
                map.put("sts", this.aUd);
            }
            m8892a(m9109BR);
            C1777c.a m9256aT = C1777c.m9227D(this.sdk).mo9259cW(mo8898zC()).mo9261cY(mo8899zD()).mo9265k(map).mo9260cX(str).mo9266l(m8893zE()).mo9258ad(new JSONObject()).mo9262gE(((Integer) this.sdk.m9165a(C1709b.aNP)).intValue()).m9252aP(((Boolean) this.sdk.m9165a(C1709b.aNQ)).booleanValue()).m9253aQ(((Boolean) this.sdk.m9165a(C1709b.aNR)).booleanValue()).mo9263gF(((Integer) this.sdk.m9165a(C1709b.aNO)).intValue()).mo9251a(aVar).m9256aT(true);
            if (andResetCustomPostBody != null) {
                m9256aT.mo9250K(andResetCustomPostBody);
                m9256aT.mo9257aU(((Boolean) this.sdk.m9165a(C1709b.aQm)).booleanValue());
            }
            final C1777c mo9249Ig = m9256aT.mo9249Ig();
            AbstractC1748w<JSONObject> abstractC1748w = new AbstractC1748w<JSONObject>(mo9249Ig, this.sdk) { // from class: com.applovin.impl.sdk.e.k.1
                @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void mo7545d(JSONObject jSONObject2, int i2) {
                    if (i2 == 200) {
                        JsonUtils.putLong(jSONObject2, "ad_fetch_latency_millis", this.aHv.getLatencyMillis());
                        JsonUtils.putLong(jSONObject2, "ad_fetch_response_size", this.aHv.m9221HL());
                        AbstractC1736k.this.m8897q(jSONObject2);
                    } else {
                        AbstractC1736k.this.mo8896e(i2, MaxAdapterError.NO_FILL.getErrorMessage());
                        this.sdk.m9156Cs().m9561b(mo9249Ig.m9248zL(), "fetchAd", i2);
                    }
                }

                @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void mo7542a(int i2, String str2, JSONObject jSONObject2) {
                    AbstractC1736k.this.mo8896e(i2, str2);
                    this.sdk.m9156Cs().m9561b(mo9249Ig.m9248zL(), "fetchAd", i2);
                }
            };
            abstractC1748w.m8957e(C1709b.aLu);
            abstractC1748w.m8958f(C1709b.aLv);
            this.sdk.m9106BO().m8932b(abstractC1748w);
        } catch (Throwable th) {
            C1820x c1820x3 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10032c(this.tag, "Unable to fetch ad " + this.azA, th);
            }
            mo8896e(0, th.getMessage());
        }
    }

    protected EnumC1691b getSource() {
        return this.azA.m8538FS() ? EnumC1691b.APPLOVIN_PRIMARY_ZONE : EnumC1691b.APPLOVIN_CUSTOM_ZONE;
    }

    /* renamed from: zE */
    private Map<String, String> m8893zE() {
        HashMap hashMap = new HashMap(3);
        hashMap.put("AppLovin-Zone-Id", this.azA.m8539mQ());
        if (this.azA.getSize() != null) {
            hashMap.put("AppLovin-Ad-Size", this.azA.getSize().getLabel());
        }
        if (this.azA.getType() != null) {
            hashMap.put("AppLovin-Ad-Type", this.azA.getType().getLabel());
        }
        return hashMap;
    }

    /* renamed from: HI */
    protected Map<String, String> mo8894HI() {
        HashMap hashMap = new HashMap(4);
        hashMap.put(AdColonyAdapterUtils.KEY_ZONE_ID, this.azA.m8539mQ());
        if (this.azA.getSize() != null) {
            hashMap.put("size", this.azA.getSize().getLabel());
        }
        if (this.azA.getType() != null) {
            hashMap.put("require", this.azA.getType().getLabel());
        }
        return hashMap;
    }

    /* renamed from: q */
    protected void m8897q(JSONObject jSONObject) {
        C1800i.m9693j(jSONObject, this.sdk);
        C1800i.m9692i(jSONObject, this.sdk);
        C1800i.m9694k(jSONObject, this.sdk);
        C1693d.m8532H(jSONObject);
        this.sdk.m9106BO().m8932b(mo8895I(jSONObject));
    }

    /* renamed from: e */
    protected void mo8896e(int i2, String str) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10036i(this.tag, "Unable to fetch " + this.azA + " ad: server returned " + i2);
        }
        if (i2 == -800) {
            this.sdk.m9109BR().m8783a(C1719f.aTb);
        }
    }

    /* renamed from: a */
    private void m8892a(C1720g c1720g) {
        long m8785b = c1720g.m8785b(C1719f.aSV);
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - m8785b > TimeUnit.MINUTES.toMillis(((Integer) this.sdk.m9165a(C1709b.aOk)).intValue())) {
            c1720g.m8786b(C1719f.aSV, currentTimeMillis);
            c1720g.m8787c(C1719f.aSW);
            c1720g.m8787c(C1719f.aSX);
        }
    }
}
