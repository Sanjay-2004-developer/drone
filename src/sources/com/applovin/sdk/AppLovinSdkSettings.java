package com.applovin.sdk;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.privacy.p098a.C1648c;
import com.applovin.impl.privacy.p098a.C1649d;
import com.applovin.impl.sdk.AppLovinSdkSettingsBase;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkConfiguration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AppLovinSdkSettings extends AppLovinSdkSettingsBase {
    private boolean aZr;
    private String aZw;
    private String abm;

    /* renamed from: it */
    private boolean f5795it;
    private C1760n sdk;
    private boolean aZv = true;
    private final Map<String, Object> localSettings = new HashMap();
    private final Map<String, String> metaData = new HashMap();
    private List<String> aZx = Collections.emptyList();
    private List<String> aZy = Collections.emptyList();
    private final Map<String, String> extraParameters = new HashMap();
    private final Object aZz = new Object();
    private boolean aZs = true;
    private boolean aZt = true;
    private boolean aZu = true;

    public interface TermsAndPrivacyPolicyFlowSettings extends TermsFlowSettings {
        AppLovinSdkConfiguration.ConsentFlowUserGeography getDebugUserGeography();

        void setDebugUserGeography(AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography);
    }

    public interface TermsFlowSettings {
        Uri getPrivacyPolicyUri();

        Uri getTermsOfServiceUri();

        boolean isEnabled();

        void setEnabled(boolean z);

        void setPrivacyPolicyUri(Uri uri);

        void setTermsOfServiceUri(Uri uri);
    }

    public AppLovinSdkSettings(Context context) {
        this.abm = "";
        if (context == null) {
            C1820x.m10024H("AppLovinSdkSettings", "context cannot be null. Please provide a valid context.");
        }
        Context m9939an = AbstractC1812u.m9939an(context);
        this.aZr = AbstractC1812u.m9929ae(m9939an);
        this.backingConsentFlowSettings = C1648c.m8260D(m9939an);
        this.abm = m9939an.getPackageName();
        m10096ap(m9939an);
    }

    public TermsAndPrivacyPolicyFlowSettings getTermsAndPrivacyPolicyFlowSettings() {
        ((C1649d) this.backingConsentFlowSettings).m8277a(C1649d.a.UNIFIED);
        return this.backingConsentFlowSettings;
    }

    public void setTestDeviceAdvertisingIds(List<String> list) {
        C1820x.logApiCall("AppLovinSdkSettings", "setTestDeviceAdvertisingIds(testDeviceAdvertisingIds=" + list + ")");
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            for (String str : list) {
                if (str != null && str.length() == 36) {
                    arrayList.add(str);
                } else {
                    C1820x.m10024H("AppLovinSdkSettings", "Unable to set test device advertising id (" + str + ") - please make sure it is in the format of xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx");
                }
            }
            this.aZx = arrayList;
            return;
        }
        this.aZx = Collections.emptyList();
    }

    public List<String> getTestDeviceAdvertisingIds() {
        return this.aZx;
    }

    public void setInitializationAdUnitIds(List<String> list) {
        C1820x.logApiCall("AppLovinSdkSettings", "setInitializationAdUnitIds(initializationAdUnitIds=" + list + ")");
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            for (String str : list) {
                if (StringUtils.isValidString(str) && str.length() > 0) {
                    if (str.length() == 16) {
                        arrayList.add(str);
                    } else {
                        C1820x.m10024H("AppLovinSdkSettings", "Unable to set initialization ad unit id (" + str + ") - please make sure it is in the format of XXXXXXXXXXXXXXXX");
                    }
                }
            }
            this.aZy = arrayList;
            return;
        }
        this.aZy = Collections.emptyList();
    }

    public List<String> getInitializationAdUnitIds() {
        return this.aZy;
    }

    public void setVerboseLogging(boolean z) {
        C1820x.logApiCall("AppLovinSdkSettings", "setVerboseLogging(isVerboseLoggingEnabled=" + z + ")");
        if (AbstractC1812u.m9881Lw()) {
            C1820x.m10024H("AppLovinSdkSettings", "Ignoring setting of verbose logging - it is configured from Android manifest already.");
            if (AbstractC1812u.m9929ae(null) != z) {
                C1820x.m10024H("AppLovinSdkSettings", "Attempted to programmatically set verbose logging flag to value different from value configured in Android Manifest.");
                return;
            }
            return;
        }
        this.aZr = z;
    }

    public boolean isVerboseLoggingEnabled() {
        return this.aZr;
    }

    public boolean isMuted() {
        return this.f5795it;
    }

    public void setMuted(boolean z) {
        C1820x.logApiCall("AppLovinSdkSettings", "setMuted(muted=" + z + ")");
        this.f5795it = z;
    }

    public void setCreativeDebuggerEnabled(boolean z) {
        C1820x.logApiCall("AppLovinSdkSettings", "setCreativeDebuggerEnabled(creativeDebuggerEnabled=" + z + ")");
        if (this.aZs == z) {
            return;
        }
        this.aZs = z;
        C1760n c1760n = this.sdk;
        if (c1760n == null) {
            return;
        }
        if (z) {
            c1760n.m9152Co().m6737tv();
        } else {
            c1760n.m9152Co().m6738tw();
        }
    }

    public boolean isCreativeDebuggerEnabled() {
        return this.aZs;
    }

    public void setExceptionHandlerEnabled(boolean z) {
        C1820x.logApiCall("AppLovinSdkSettings", "setExceptionHandlerEnabled(exceptionHandlerEnabled=" + z + ")");
        this.aZt = z;
    }

    public boolean isExceptionHandlerEnabled() {
        return this.aZt;
    }

    public void setLocationCollectionEnabled(boolean z) {
        C1820x.logApiCall("AppLovinSdkSettings", "setLocationCollectionEnabled(locationCollectionEnabled=" + z + ")");
        this.aZu = z;
    }

    public boolean isLocationCollectionEnabled() {
        return this.aZu;
    }

    public Map<String, String> getExtraParameters() {
        Map<String, String> map;
        synchronized (this.aZz) {
            map = CollectionUtils.map(this.extraParameters);
        }
        return map;
    }

    public void setExtraParameter(String str, String str2) {
        C1820x.logApiCall("AppLovinSdkSettings", "setExtraParameter(key=" + str + ", value=" + str2 + ")");
        if (TextUtils.isEmpty(str)) {
            C1820x.m10024H("AppLovinSdkSettings", "Failed to set extra parameter for null or empty key: " + str);
            return;
        }
        String trim = str2 != null ? str2.trim() : null;
        if ("test_mode_network".equalsIgnoreCase(str)) {
            if (this.sdk != null) {
                if (StringUtils.isValidString(trim)) {
                    this.sdk.m9133CE().m8088C(Arrays.asList(trim.split(",")));
                } else {
                    this.sdk.m9133CE().m8089bT(null);
                }
            } else {
                this.aZw = trim;
            }
        } else if ((AppLovinSdkExtraParameterKey.FILTER_AD_NETWORK.equals(str) || AppLovinSdkExtraParameterKey.ENABLE_SEQUENTIAL_CACHING.equals(str)) && !this.abm.startsWith("com.unity.")) {
            return;
        }
        synchronized (this.aZz) {
            this.extraParameters.put(str, trim);
        }
    }

    public void setShouldFailAdDisplayIfDontKeepActivitiesIsEnabled(boolean z) {
        C1820x.logApiCall("AppLovinSdkSettings", "setShouldFailAdDisplayIfDontKeepActivitiesIsEnabled(shouldFailAdDisplayIfDontKeepActivitiesIsEnabled=" + z + ")");
        this.aZv = z;
    }

    public boolean shouldFailAdDisplayIfDontKeepActivitiesIsEnabled() {
        return this.aZv;
    }

    protected void attachAppLovinSdk(C1760n c1760n) {
        this.sdk = c1760n;
        if (StringUtils.isValidString(this.aZw)) {
            c1760n.m9133CE().m8088C(Arrays.asList(this.aZw.split(",")));
            this.aZw = null;
        }
    }

    /* renamed from: ap */
    private void m10096ap(Context context) {
        int identifier = context.getResources().getIdentifier("applovin_settings", "raw", context.getPackageName());
        if (identifier == 0) {
            return;
        }
        String m9904a = AbstractC1812u.m9904a(identifier, context, (C1760n) null);
        Map<String, String> tryToStringMap = JsonUtils.tryToStringMap(StringUtils.isValidString(m9904a) ? JsonUtils.jsonObjectFromJsonString(m9904a, new JSONObject()) : new JSONObject());
        synchronized (this.aZz) {
            this.extraParameters.putAll(tryToStringMap);
        }
    }

    @Deprecated
    public TermsFlowSettings getTermsFlowSettings() {
        ((C1649d) this.backingConsentFlowSettings).m8277a(C1649d.a.TERMS);
        return this.backingConsentFlowSettings;
    }

    public String toString() {
        return "AppLovinSdkSettings{isVerboseLoggingEnabled=" + this.aZr + ", muted=" + this.f5795it + ", testDeviceAdvertisingIds=" + this.aZx.toString() + ", initializationAdUnitIds=" + this.aZy.toString() + ", creativeDebuggerEnabled=" + this.aZs + ", exceptionHandlerEnabled=" + this.aZt + ", locationCollectionEnabled=" + this.aZu + AbstractJsonLexerKt.END_OBJ;
    }
}
