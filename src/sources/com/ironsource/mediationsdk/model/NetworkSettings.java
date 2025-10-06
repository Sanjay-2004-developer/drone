package com.ironsource.mediationsdk.model;

import android.text.TextUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NetworkSettings {

    /* renamed from: q */
    private static final String f16134q = "customNetwork";

    /* renamed from: r */
    private static final String f16135r = "customNetworkPackage";

    /* renamed from: s */
    private static final String f16136s = "customNetworkAdapterName";

    /* renamed from: a */
    private String f16137a;

    /* renamed from: b */
    private String f16138b;

    /* renamed from: c */
    private JSONObject f16139c;

    /* renamed from: d */
    private JSONObject f16140d;

    /* renamed from: e */
    private JSONObject f16141e;

    /* renamed from: f */
    private JSONObject f16142f;

    /* renamed from: g */
    private JSONObject f16143g;

    /* renamed from: h */
    private String f16144h;

    /* renamed from: i */
    private String f16145i;

    /* renamed from: j */
    private boolean f16146j;

    /* renamed from: k */
    private String f16147k;

    /* renamed from: l */
    private int f16148l;

    /* renamed from: m */
    private int f16149m;

    /* renamed from: n */
    private int f16150n;

    /* renamed from: o */
    private int f16151o;

    /* renamed from: p */
    private String f16152p;

    public NetworkSettings(NetworkSettings networkSettings) {
        this.f16137a = networkSettings.getProviderName();
        this.f16147k = networkSettings.getProviderName();
        this.f16138b = networkSettings.getProviderTypeForReflection();
        this.f16140d = networkSettings.getRewardedVideoSettings();
        this.f16141e = networkSettings.getInterstitialSettings();
        this.f16142f = networkSettings.getBannerSettings();
        this.f16143g = networkSettings.getNativeAdSettings();
        this.f16139c = networkSettings.getApplicationSettings();
        this.f16148l = networkSettings.getRewardedVideoPriority();
        this.f16149m = networkSettings.getInterstitialPriority();
        this.f16150n = networkSettings.getBannerPriority();
        this.f16151o = networkSettings.getNativeAdPriority();
        this.f16152p = networkSettings.getProviderDefaultInstance();
    }

    public NetworkSettings(String str) {
        this.f16137a = str;
        this.f16147k = str;
        this.f16138b = str;
        this.f16152p = str;
        this.f16140d = new JSONObject();
        this.f16141e = new JSONObject();
        this.f16142f = new JSONObject();
        this.f16143g = new JSONObject();
        this.f16139c = new JSONObject();
        this.f16148l = -1;
        this.f16149m = -1;
        this.f16150n = -1;
        this.f16151o = -1;
    }

    public NetworkSettings(String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5) {
        this.f16137a = str;
        this.f16147k = str;
        this.f16138b = str2;
        this.f16152p = str3;
        this.f16140d = jSONObject2;
        this.f16141e = jSONObject3;
        this.f16142f = jSONObject4;
        this.f16143g = jSONObject5;
        this.f16139c = jSONObject;
        this.f16148l = -1;
        this.f16149m = -1;
        this.f16150n = -1;
        this.f16151o = -1;
    }

    public String getAdSourceNameForEvents() {
        return this.f16145i;
    }

    public JSONObject getApplicationSettings() {
        return this.f16139c;
    }

    public int getBannerPriority() {
        return this.f16150n;
    }

    public JSONObject getBannerSettings() {
        return this.f16142f;
    }

    public String getCustomNetwork() {
        JSONObject jSONObject = this.f16139c;
        if (jSONObject != null) {
            return jSONObject.optString("customNetwork");
        }
        return null;
    }

    public String getCustomNetworkAdapterName(IronSource.AD_UNIT ad_unit) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if ((ad_unit == null && (jSONObject2 = this.f16139c) != null) || ((ad_unit.equals(IronSource.AD_UNIT.REWARDED_VIDEO) && (jSONObject2 = this.f16140d) != null) || ((ad_unit.equals(IronSource.AD_UNIT.INTERSTITIAL) && (jSONObject2 = this.f16141e) != null) || (ad_unit.equals(IronSource.AD_UNIT.BANNER) && (jSONObject2 = this.f16142f) != null)))) {
            return jSONObject2.optString(f16136s);
        }
        if (!ad_unit.equals(IronSource.AD_UNIT.NATIVE_AD) || (jSONObject = this.f16143g) == null) {
            return null;
        }
        return jSONObject.optString(f16136s);
    }

    public String getCustomNetworkPackage() {
        JSONObject jSONObject = this.f16139c;
        return jSONObject != null ? jSONObject.optString(f16135r, "") : "";
    }

    public int getInstanceType(IronSource.AD_UNIT ad_unit) {
        JSONObject nativeAdSettings;
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            nativeAdSettings = getRewardedVideoSettings();
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            nativeAdSettings = getInterstitialSettings();
        } else if (ad_unit == IronSource.AD_UNIT.BANNER) {
            nativeAdSettings = getBannerSettings();
        } else {
            if (ad_unit != IronSource.AD_UNIT.NATIVE_AD) {
                return 1;
            }
            nativeAdSettings = getNativeAdSettings();
        }
        return nativeAdSettings.optInt("instanceType");
    }

    public int getInterstitialPriority() {
        return this.f16149m;
    }

    public JSONObject getInterstitialSettings() {
        return this.f16141e;
    }

    public int getMaxAdsPerSession(IronSource.AD_UNIT ad_unit) {
        JSONObject nativeAdSettings;
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            nativeAdSettings = getRewardedVideoSettings();
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            nativeAdSettings = getInterstitialSettings();
        } else if (ad_unit == IronSource.AD_UNIT.BANNER) {
            nativeAdSettings = getBannerSettings();
        } else {
            if (ad_unit != IronSource.AD_UNIT.NATIVE_AD) {
                return 99;
            }
            nativeAdSettings = getNativeAdSettings();
        }
        return nativeAdSettings.optInt("maxAdsPerSession", 99);
    }

    public int getNativeAdPriority() {
        return this.f16151o;
    }

    public JSONObject getNativeAdSettings() {
        return this.f16143g;
    }

    public String getProviderDefaultInstance() {
        return this.f16152p;
    }

    public String getProviderInstanceName() {
        return this.f16147k;
    }

    public String getProviderName() {
        return this.f16137a;
    }

    public String getProviderTypeForReflection() {
        return this.f16138b;
    }

    public int getRewardedVideoPriority() {
        return this.f16148l;
    }

    public JSONObject getRewardedVideoSettings() {
        return this.f16140d;
    }

    public String getSubProviderId() {
        return this.f16144h;
    }

    public boolean isBidder(IronSource.AD_UNIT ad_unit) {
        return !isCustomNetwork() && getInstanceType(ad_unit) == 2;
    }

    public boolean isCustomNetwork() {
        return !TextUtils.isEmpty(getCustomNetwork());
    }

    public boolean isIronSource() {
        return getProviderTypeForReflection().equalsIgnoreCase(IronSourceConstants.SUPERSONIC_CONFIG_NAME) || getProviderTypeForReflection().equalsIgnoreCase(IronSourceConstants.IRONSOURCE_CONFIG_NAME);
    }

    public boolean isMultipleInstances() {
        return this.f16146j;
    }

    public void setAdSourceNameForEvents(String str) {
        this.f16145i = str;
    }

    public void setApplicationSettings(JSONObject jSONObject) {
        this.f16139c = jSONObject;
    }

    public void setBannerPriority(int i2) {
        this.f16150n = i2;
    }

    public void setBannerSettings(String str, Object obj) {
        try {
            this.f16142f.put(str, obj);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void setBannerSettings(JSONObject jSONObject) {
        this.f16142f = jSONObject;
    }

    public void setInterstitialPriority(int i2) {
        this.f16149m = i2;
    }

    public void setInterstitialSettings(String str, Object obj) {
        try {
            this.f16141e.put(str, obj);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void setInterstitialSettings(JSONObject jSONObject) {
        this.f16141e = jSONObject;
    }

    public void setIsMultipleInstances(boolean z) {
        this.f16146j = z;
    }

    public void setNativeAdPriority(int i2) {
        this.f16151o = i2;
    }

    public void setNativeAdSettings(String str, Object obj) {
        try {
            this.f16143g.put(str, obj);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void setNativeAdSettings(JSONObject jSONObject) {
        this.f16143g = jSONObject;
    }

    public void setRewardedVideoPriority(int i2) {
        this.f16148l = i2;
    }

    public void setRewardedVideoSettings(String str, Object obj) {
        try {
            this.f16140d.put(str, obj);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void setRewardedVideoSettings(JSONObject jSONObject) {
        this.f16140d = jSONObject;
    }

    public void setSubProviderId(String str) {
        this.f16144h = str;
    }

    public boolean shouldEarlyInit() {
        JSONObject jSONObject = this.f16139c;
        if (jSONObject != null) {
            return jSONObject.optBoolean(IronSourceConstants.EARLY_INIT_FIELD);
        }
        return false;
    }
}
