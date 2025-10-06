package com.applovin.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.mediation.MaxMediatedNetworkInfoImpl;
import com.applovin.impl.mediation.p096e.C1637c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1796e;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AppLovinSdk {
    private static final String TAG = "AppLovinSdk";
    public static final String VERSION = getVersion();
    public static final int VERSION_CODE = getVersionCode();
    private static final Map<String, AppLovinSdk> sdkInstances = new HashMap(1);
    private static final Object sdkInstancesLock = new Object();
    private final C1760n coreSdk;

    public interface SdkInitializationListener {
        void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration);
    }

    private static String getVersion() {
        return "12.1.0";
    }

    private static int getVersionCode() {
        return 12010099;
    }

    public void initializeSdk() {
    }

    public String getSdkKey() {
        return this.coreSdk.getSdkKey();
    }

    public AppLovinSdkSettings getSettings() {
        return this.coreSdk.getSettings();
    }

    public void setPluginVersion(String str) {
        this.coreSdk.setPluginVersion(str);
    }

    public void setUserIdentifier(String str) {
        this.coreSdk.m9182cA(str);
    }

    public String getUserIdentifier() {
        return this.coreSdk.m9128Bz();
    }

    public AppLovinUserSegment getUserSegment() {
        return this.coreSdk.getUserSegment();
    }

    public AppLovinTargetingData getTargetingData() {
        return this.coreSdk.m9095BC();
    }

    public AppLovinAdService getAdService() {
        return this.coreSdk.m9096BD();
    }

    public AppLovinEventService getEventService() {
        return this.coreSdk.m9098BF();
    }

    public AppLovinCmpService getCmpService() {
        return this.coreSdk.m9151Cn();
    }

    public AppLovinUserService getUserService() {
        return this.coreSdk.m9099BG();
    }

    public void setMediationProvider(String str) {
        this.coreSdk.setMediationProvider(str);
    }

    public String getMediationProvider() {
        return this.coreSdk.getMediationProvider();
    }

    public List<MaxMediatedNetworkInfo> getAvailableMediatedNetworks() {
        JSONArray m8117f = C1637c.m8117f(this.coreSdk);
        ArrayList arrayList = new ArrayList(m8117f.length());
        for (int i2 = 0; i2 < m8117f.length(); i2++) {
            arrayList.add(new MaxMediatedNetworkInfoImpl(JsonUtils.getJSONObject(m8117f, i2, (JSONObject) null)));
        }
        return arrayList;
    }

    public void showMediationDebugger() {
        this.coreSdk.showMediationDebugger();
    }

    public void showMediationDebugger(Map<String, List<?>> map) {
        this.coreSdk.showMediationDebugger(map);
    }

    public void showCreativeDebugger() {
        this.coreSdk.showCreativeDebugger();
    }

    public boolean isInitialized() {
        return this.coreSdk.isEnabled();
    }

    public void initializeSdk(SdkInitializationListener sdkInitializationListener) {
        this.coreSdk.initializeSdk(sdkInitializationListener);
    }

    public static void initializeSdk(Context context) {
        initializeSdk(context, null);
    }

    public static void initializeSdk(Context context, SdkInitializationListener sdkInitializationListener) {
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        AppLovinSdk appLovinSdk = getInstance(context);
        if (appLovinSdk != null) {
            appLovinSdk.initializeSdk(sdkInitializationListener);
        } else {
            C1820x.m10024H(TAG, "Unable to initialize AppLovin SDK: SDK object not created");
        }
    }

    public AppLovinSdkConfiguration getConfiguration() {
        return this.coreSdk.getConfiguration();
    }

    public static AppLovinSdk getInstance(Context context) {
        return getInstance(new C1870a(context), context);
    }

    public static AppLovinSdk getInstance(AppLovinSdkSettings appLovinSdkSettings, Context context) {
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        return getInstance(C1796e.m9639X(context).m9640L("applovin.sdk.key", ""), appLovinSdkSettings, context);
    }

    public static AppLovinSdk getInstance(String str, AppLovinSdkSettings appLovinSdkSettings, Context context) {
        AppLovinSdk appLovinSdk;
        if (appLovinSdkSettings == null) {
            throw new IllegalArgumentException("No userSettings specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        synchronized (sdkInstancesLock) {
            Map<String, AppLovinSdk> map = sdkInstances;
            if (map.containsKey(str)) {
                appLovinSdk = map.get(str);
            } else {
                if (!TextUtils.isEmpty(str) && str.contains(File.separator)) {
                    C1820x.m10024H(TAG, "\n**************************************************\nINVALID SDK KEY: " + str + "\n**************************************************\n");
                    if (!map.isEmpty()) {
                        return map.values().iterator().next();
                    }
                    str = str.replace(File.separator, "");
                }
                C1760n c1760n = new C1760n();
                c1760n.m9172a(str, appLovinSdkSettings, context);
                AppLovinSdk appLovinSdk2 = new AppLovinSdk(c1760n);
                c1760n.m9171a(appLovinSdk2);
                appLovinSdkSettings.attachAppLovinSdk(c1760n);
                map.put(str, appLovinSdk2);
                appLovinSdk = appLovinSdk2;
            }
            return appLovinSdk;
        }
    }

    public boolean isEnabled() {
        return this.coreSdk.isEnabled();
    }

    private AppLovinSdk(C1760n c1760n) {
        this.coreSdk = c1760n;
    }

    static void reinitializeAll(Boolean bool, Boolean bool2, Boolean bool3) {
        synchronized (sdkInstancesLock) {
            for (AppLovinSdk appLovinSdk : sdkInstances.values()) {
                appLovinSdk.coreSdk.m9118Bm();
                appLovinSdk.coreSdk.m9124Bu();
                if (bool != null) {
                    appLovinSdk.coreSdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        appLovinSdk.coreSdk.m9105BN().m10034g(TAG, "Toggled 'huc' to " + bool);
                    }
                    appLovinSdk.getEventService().trackEvent(AppLovinSdkExtraParameterKey.HAS_USER_CONSENT, CollectionUtils.map("value", bool.toString()));
                }
                if (bool2 != null) {
                    appLovinSdk.coreSdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        appLovinSdk.coreSdk.m9105BN().m10034g(TAG, "Toggled 'aru' to " + bool2);
                    }
                    appLovinSdk.getEventService().trackEvent(AppLovinSdkExtraParameterKey.AGE_RESTRICTED_USER, CollectionUtils.map("value", bool2.toString()));
                }
                if (bool3 != null) {
                    appLovinSdk.coreSdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        appLovinSdk.coreSdk.m9105BN().m10034g(TAG, "Toggled 'dns' to " + bool3);
                    }
                    appLovinSdk.getEventService().trackEvent(AppLovinSdkExtraParameterKey.DO_NOT_SELL, CollectionUtils.map("value", bool3.toString()));
                }
            }
        }
    }

    /* renamed from: com.applovin.sdk.AppLovinSdk$a */
    private static class C1870a extends AppLovinSdkSettings {
        C1870a(Context context) {
            super(context);
        }
    }

    public String toString() {
        return "AppLovinSdk{sdkKey='" + getSdkKey() + "', isEnabled=" + isEnabled() + ", isFirstSession=" + this.coreSdk.m9136CK() + AbstractJsonLexerKt.END_OBJ;
    }

    /* renamed from: a */
    public C1760n m10095a() {
        return this.coreSdk;
    }

    @Deprecated
    public AppLovinPostbackService getPostbackService() {
        return this.coreSdk.m9157Ct();
    }
}
