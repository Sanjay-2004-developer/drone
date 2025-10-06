package com.applovin.impl.sdk.p101ad;

import android.os.Bundle;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class AppLovinAdImpl extends AppLovinAdBase implements InterfaceC1696g, AppLovinAd {
    private final Bundle aGu;
    private C1695f aGv;
    private C1693d azA;
    private boolean isExpired;
    protected final EnumC1691b source;

    public abstract JSONObject getOriginalFullResponse();

    protected AppLovinAdImpl(JSONObject jSONObject, JSONObject jSONObject2, EnumC1691b enumC1691b, C1760n c1760n) {
        super(jSONObject, jSONObject2, c1760n);
        this.aGu = new Bundle();
        this.source = enumC1691b;
    }

    public String getRawFullResponse() {
        String jSONObject;
        synchronized (this.fullResponseLock) {
            jSONObject = this.fullResponse.toString();
        }
        return jSONObject;
    }

    public boolean hasVideoUrl() {
        this.sdk.m9105BN();
        if (!C1820x.m10022Fn()) {
            return false;
        }
        this.sdk.m9105BN().m10036i("AppLovinAd", "Attempting to invoke hasVideoUrl() from base ad class");
        return false;
    }

    public boolean hasShown() {
        return getBooleanFromAdObject("shown", false);
    }

    public void setHasShown(boolean z) {
        try {
            synchronized (this.adObjectLock) {
                this.adObject.put("shown", z);
            }
        } catch (Throwable unused) {
        }
    }

    public boolean shouldCancelHtmlCachingIfShown() {
        return getBooleanFromAdObject("chcis", false);
    }

    public Bundle getMAXAdValues() {
        return this.aGu;
    }

    public void setMaxAdValue(String str, Object obj) {
        BundleUtils.put(str, obj, this.aGu);
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.sdk.AppLovinAd
    public long getAdIdNumber() {
        return getLongFromAdObject("ad_id", -1L);
    }

    @Override // com.applovin.sdk.AppLovinAd
    public AppLovinAdSize getSize() {
        return AppLovinAdSize.fromString(getStringFromFullResponse("ad_size", null));
    }

    @Override // com.applovin.sdk.AppLovinAd
    public AppLovinAdType getType() {
        return AppLovinAdType.fromString(getStringFromFullResponse("ad_type", null));
    }

    @Override // com.applovin.sdk.AppLovinAd
    public String getZoneId() {
        if (getAdZone().m8538FS()) {
            return null;
        }
        return getStringFromFullResponse(AdColonyAdapterUtils.KEY_ZONE_ID, null);
    }

    @Override // com.applovin.sdk.AppLovinAd
    public boolean isVideoAd() {
        if (this.adObject.has("is_video_ad")) {
            return getBooleanFromAdObject("is_video_ad", false);
        }
        return hasVideoUrl();
    }

    @Override // com.applovin.sdk.AppLovinAd
    public String getAdValue(String str) {
        return getAdValue(str, null);
    }

    @Override // com.applovin.sdk.AppLovinAd
    public String getAdValue(String str, String str2) {
        return JsonUtils.getString(getJsonObjectFromAdObject("ad_values", new JSONObject()), str, str2);
    }

    public C1693d getAdZone() {
        C1693d c1693d = this.azA;
        if (c1693d != null) {
            if (c1693d.getSize() != null && this.azA.getType() != null) {
                return this.azA;
            }
            if (getSize() == null && getType() == null) {
                return this.azA;
            }
        }
        C1693d m8535a = C1693d.m8535a(getSize(), getType(), getStringFromFullResponse(AdColonyAdapterUtils.KEY_ZONE_ID, null), getBooleanFromFullResponse("is_bidding", false), getBooleanFromFullResponse("is_direct_sold", false));
        this.azA = m8535a;
        return m8535a;
    }

    public EnumC1691b getSource() {
        return this.source;
    }

    public C1695f getDummyAd() {
        return this.aGv;
    }

    public void setDummyAd(C1695f c1695f) {
        this.aGv = c1695f;
    }

    public boolean canExpire() {
        return getSize() == AppLovinAdSize.INTERSTITIAL && m8506yj() > 0;
    }

    @Override // com.applovin.impl.sdk.p101ad.InterfaceC1696g
    public long getTimeToLiveMillis() {
        if (!canExpire()) {
            return Long.MAX_VALUE;
        }
        return m8506yj() - (System.currentTimeMillis() - getCreatedAtMillis());
    }

    /* renamed from: yj */
    private long m8506yj() {
        return getLongFromAdObject("ad_expiration_ms", ((Long) this.sdk.m9165a(C1709b.aMd)).longValue());
    }

    public boolean isExpired() {
        return this.isExpired;
    }

    @Override // com.applovin.impl.sdk.p101ad.InterfaceC1696g
    public void setExpired() {
        this.isExpired = true;
    }

    public boolean equals(Object obj) {
        AppLovinAd m8638HC;
        if ((obj instanceof C1695f) && (m8638HC = ((C1695f) obj).m8638HC()) != null) {
            obj = m8638HC;
        }
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && getAdIdNumber() == ((AppLovinAdImpl) obj).getAdIdNumber();
    }

    public int hashCode() {
        return (int) getAdIdNumber();
    }

    public String toString() {
        return "AppLovinAd{adIdNumber=" + getAdIdNumber() + ", source=" + getSource() + ", zoneId=\"" + getZoneId() + "\"}";
    }
}
