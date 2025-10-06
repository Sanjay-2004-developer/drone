package com.applovin.impl.sdk.p101ad;

import android.os.Bundle;
import com.applovin.impl.sdk.C1760n;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.ad.f */
/* loaded from: classes.dex */
public final class C1695f extends AppLovinAdImpl {
    private AppLovinAd aGZ;
    private final C1693d aHa;

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public String getDirectDownloadToken() {
        return null;
    }

    @Override // com.applovin.impl.sdk.p100a.InterfaceC1679a
    public String getOpenMeasurementContentUrl() {
        return null;
    }

    @Override // com.applovin.impl.sdk.p100a.InterfaceC1679a
    public String getOpenMeasurementCustomReferenceData() {
        return null;
    }

    @Override // com.applovin.impl.sdk.p100a.InterfaceC1679a
    public List<VerificationScriptResource> getOpenMeasurementVerificationScriptResources() {
        return null;
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public boolean isDirectDownloadEnabled() {
        return false;
    }

    @Override // com.applovin.impl.sdk.p100a.InterfaceC1679a
    public boolean isOpenMeasurementEnabled() {
        return false;
    }

    public C1695f(C1693d c1693d, C1760n c1760n) {
        super(new JSONObject(), new JSONObject(), EnumC1691b.UNKNOWN, c1760n);
        this.aHa = c1693d;
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl
    public C1693d getAdZone() {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) m8638HC();
        return appLovinAdImpl != null ? appLovinAdImpl.getAdZone() : this.aHa;
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl
    public EnumC1691b getSource() {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) m8638HC();
        return appLovinAdImpl != null ? appLovinAdImpl.getSource() : EnumC1691b.UNKNOWN;
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl
    public boolean isExpired() {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) m8638HC();
        return appLovinAdImpl != null && appLovinAdImpl.isExpired();
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.sdk.AppLovinAd
    public long getAdIdNumber() {
        AppLovinAd m8638HC = m8638HC();
        if (m8638HC != null) {
            return m8638HC.getAdIdNumber();
        }
        return 0L;
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl, com.applovin.sdk.AppLovinAd
    public AppLovinAdSize getSize() {
        return getAdZone().getSize();
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl, com.applovin.sdk.AppLovinAd
    public AppLovinAdType getType() {
        return getAdZone().getType();
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl, com.applovin.sdk.AppLovinAd
    public String getZoneId() {
        if (this.aHa.m8538FS()) {
            return null;
        }
        return this.aHa.m8539mQ();
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl, com.applovin.sdk.AppLovinAd
    public boolean isVideoAd() {
        AppLovinAd m8638HC = m8638HC();
        return m8638HC != null && m8638HC.isVideoAd();
    }

    /* renamed from: HB */
    public AppLovinAd m8637HB() {
        return this.aGZ;
    }

    /* renamed from: e */
    public void m8639e(AppLovinAd appLovinAd) {
        this.aGZ = appLovinAd;
    }

    /* renamed from: HC */
    public AppLovinAd m8638HC() {
        AppLovinAd appLovinAd = this.aGZ;
        return appLovinAd != null ? appLovinAd : m8635HD();
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase
    public long getCreatedAtMillis() {
        AppLovinAd m8638HC = m8638HC();
        if (m8638HC instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl) m8638HC).getCreatedAtMillis();
        }
        return 0L;
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl
    public JSONObject getOriginalFullResponse() {
        AppLovinAd m8638HC = m8638HC();
        if (m8638HC instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl) m8638HC).getOriginalFullResponse();
        }
        return null;
    }

    /* renamed from: HD */
    private AppLovinAd m8635HD() {
        return (AppLovinAd) this.sdk.m9138Ca().m8743c(this.aHa);
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public Bundle getDirectDownloadParameters() {
        return new Bundle();
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl
    public String toString() {
        return "AppLovinAd{ #" + getAdIdNumber() + ", adType=" + getType() + ", adSize=" + getSize() + ", zoneId='" + m8636HE() + "'}";
    }

    /* renamed from: HE */
    private String m8636HE() {
        C1693d adZone = getAdZone();
        if (adZone == null || adZone.m8538FS()) {
            return null;
        }
        return adZone.m8539mQ();
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AppLovinAd m8638HC = m8638HC();
        if (m8638HC != null) {
            return m8638HC.equals(obj);
        }
        return super.equals(obj);
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl
    public int hashCode() {
        AppLovinAd m8638HC = m8638HC();
        if (m8638HC != null) {
            return m8638HC.hashCode();
        }
        return super.hashCode();
    }
}
