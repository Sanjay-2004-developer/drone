package com.adcolony.sdk;

import android.content.Context;
import android.util.Log;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.sdk.constants.C7198a;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AdColonyAppOptions {
    public static final String ADMARVEL = "AdMarvel";
    public static final String ADMOB = "AdMob";
    public static final String ADOBEAIR = "Adobe AIR";
    public static final String AERSERVE = "AerServe";

    @Deprecated
    public static final int ALL = 2;
    public static final String APPODEAL = "Appodeal";
    public static final String CCPA = "CCPA";
    public static final String COCOS2DX = "Cocos2d-x";
    public static final String COPPA = "COPPA";
    public static final String CORONA = "Corona";
    public static final String FUSEPOWERED = "Fuse Powered";
    public static final String FYBER = "Fyber";
    public static final String GDPR = "GDPR";
    public static final String IRONSOURCE = "ironSource";

    @Deprecated
    public static final int LANDSCAPE = 1;
    public static final String MOPUB = "MoPub";

    @Deprecated
    public static final int PORTRAIT = 0;

    @Deprecated
    public static final int SENSOR = 2;
    public static final String UNITY = "Unity";

    /* renamed from: a */
    private String f147a = "";

    /* renamed from: b */
    private C0670f1 f148b = new C0670f1();

    /* renamed from: c */
    private AdColonyUserMetadata f149c;

    public AdColonyAppOptions() {
        setOriginStore("google");
    }

    /* renamed from: a */
    AdColonyAppOptions m89a(String str) {
        if (str == null) {
            return this;
        }
        this.f147a = str;
        C0660c0.m320a(this.f148b, "app_id", str);
        return this;
    }

    /* renamed from: b */
    C0670f1 m91b() {
        return this.f148b;
    }

    public int getAppOrientation() {
        return C0660c0.m307a(this.f148b, "app_orientation", -1);
    }

    public String getAppVersion() {
        return C0660c0.m337h(this.f148b, "app_version");
    }

    @Deprecated
    public String getGDPRConsentString() {
        return C0660c0.m337h(this.f148b, "consent_string");
    }

    @Deprecated
    public boolean getGDPRRequired() {
        return C0660c0.m326b(this.f148b, "gdpr_required");
    }

    public boolean getIsChildDirectedApp() {
        return C0660c0.m326b(this.f148b, C7069a.f16123b);
    }

    public boolean getKeepScreenOn() {
        return C0660c0.m326b(this.f148b, "keep_screen_on");
    }

    public JSONObject getMediationInfo() {
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "name", C0660c0.m337h(this.f148b, "mediation_network"));
        C0660c0.m320a(m323b, "version", C0660c0.m337h(this.f148b, "mediation_network_version"));
        return m323b.m464a();
    }

    public boolean getMultiWindowEnabled() {
        return C0660c0.m326b(this.f148b, "multi_window_enabled");
    }

    public Object getOption(String str) {
        return C0660c0.m336g(this.f148b, str);
    }

    public String getOriginStore() {
        return C0660c0.m337h(this.f148b, "origin_store");
    }

    public JSONObject getPluginInfo() {
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "name", C0660c0.m337h(this.f148b, C6894a.f14601B));
        C0660c0.m320a(m323b, "version", C0660c0.m337h(this.f148b, "plugin_version"));
        return m323b.m464a();
    }

    public String getPrivacyConsentString(String str) {
        return C0660c0.m337h(this.f148b, str.toLowerCase(Locale.ENGLISH) + "_consent_string");
    }

    public boolean getPrivacyFrameworkRequired(String str) {
        return C0660c0.m326b(this.f148b, str.toLowerCase(Locale.ENGLISH) + "_required");
    }

    @Deprecated
    public int getRequestedAdOrientation() {
        return C0660c0.m307a(this.f148b, "orientation", -1);
    }

    public boolean getTestModeEnabled() {
        return C0660c0.m326b(this.f148b, "test_mode");
    }

    public String getUserID() {
        return C0660c0.m337h(this.f148b, "user_id");
    }

    @Deprecated
    public AdColonyUserMetadata getUserMetadata() {
        return this.f149c;
    }

    public boolean isPrivacyFrameworkRequiredSet(String str) {
        return this.f148b.m468a(str.toLowerCase(Locale.ENGLISH) + "_required");
    }

    public AdColonyAppOptions setAppOrientation(int i2) {
        setOption("app_orientation", i2);
        return this;
    }

    public AdColonyAppOptions setAppVersion(String str) {
        setOption("app_version", str);
        return this;
    }

    @Deprecated
    public AdColonyAppOptions setGDPRConsentString(String str) {
        C0660c0.m320a(this.f148b, "consent_string", str);
        return this;
    }

    @Deprecated
    public AdColonyAppOptions setGDPRRequired(boolean z) {
        setOption("gdpr_required", z);
        return this;
    }

    public AdColonyAppOptions setIsChildDirectedApp(boolean z) {
        setOption(C7069a.f16123b, z);
        return this;
    }

    public AdColonyAppOptions setKeepScreenOn(boolean z) {
        C0660c0.m329b(this.f148b, "keep_screen_on", z);
        return this;
    }

    public AdColonyAppOptions setMediationNetwork(String str, String str2) {
        C0660c0.m320a(this.f148b, "mediation_network", str);
        C0660c0.m320a(this.f148b, "mediation_network_version", str2);
        return this;
    }

    public AdColonyAppOptions setMultiWindowEnabled(boolean z) {
        C0660c0.m329b(this.f148b, "multi_window_enabled", z);
        return this;
    }

    public AdColonyAppOptions setOption(String str, boolean z) {
        C0660c0.m329b(this.f148b, str, z);
        return this;
    }

    public AdColonyAppOptions setOriginStore(String str) {
        setOption("origin_store", str);
        return this;
    }

    public AdColonyAppOptions setPlugin(String str, String str2) {
        C0660c0.m320a(this.f148b, C6894a.f14601B, str);
        C0660c0.m320a(this.f148b, "plugin_version", str2);
        return this;
    }

    public AdColonyAppOptions setPrivacyConsentString(String str, String str2) {
        C0660c0.m320a(this.f148b, str.toLowerCase(Locale.ENGLISH) + "_consent_string", str2);
        return this;
    }

    public AdColonyAppOptions setPrivacyFrameworkRequired(String str, boolean z) {
        setOption(str.toLowerCase(Locale.ENGLISH) + "_required", z);
        return this;
    }

    @Deprecated
    public AdColonyAppOptions setRequestedAdOrientation(int i2) {
        setOption("orientation", i2);
        return this;
    }

    public AdColonyAppOptions setTestModeEnabled(boolean z) {
        C0660c0.m329b(this.f148b, "test_mode", z);
        return this;
    }

    public AdColonyAppOptions setUserID(String str) {
        setOption("user_id", str);
        return this;
    }

    @Deprecated
    public AdColonyAppOptions setUserMetadata(AdColonyUserMetadata adColonyUserMetadata) {
        this.f149c = adColonyUserMetadata;
        C0660c0.m319a(this.f148b, "user_metadata", adColonyUserMetadata.f193b);
        return this;
    }

    /* renamed from: b */
    void m92b(Context context) {
        m88a(context);
        Boolean m484g = this.f148b.m484g("use_forced_controller");
        if (m484g != null) {
            C0682l.f620H = m484g.booleanValue();
        }
        if (this.f148b.m483f("use_staging_launch_server")) {
            C0680k.f536Z = "https://adc3-launch-staging.adcolony.com/v4/launch";
        }
        String m1065b = C0711z0.m1065b(context, "IABUSPrivacy_String");
        String m1065b2 = C0711z0.m1065b(context, "IABTCF_TCString");
        int m1040a = C0711z0.m1040a(context, "IABTCF_gdprApplies");
        if (m1065b != null) {
            C0660c0.m320a(this.f148b, "ccpa_consent_string", m1065b);
        }
        if (m1065b2 != null) {
            C0660c0.m320a(this.f148b, "gdpr_consent_string", m1065b2);
        }
        if (m1040a == 0 || m1040a == 1) {
            C0660c0.m329b(this.f148b, "gdpr_required", m1040a == 1);
        }
    }

    public AdColonyAppOptions setOption(String str, double d2) {
        C0660c0.m317a(this.f148b, str, d2);
        return this;
    }

    /* renamed from: a */
    String m90a() {
        return this.f147a;
    }

    public AdColonyAppOptions setOption(String str, String str2) {
        C0660c0.m320a(this.f148b, str, str2);
        return this;
    }

    /* renamed from: a */
    private void m88a(Context context) {
        setOption("bundle_id", C0711z0.m1079d(context));
    }

    public static AdColonyAppOptions getMoPubAppOptions(String str) {
        AdColonyAppOptions mediationNetwork = new AdColonyAppOptions().setMediationNetwork(MOPUB, "unknown");
        if (str != null && !str.isEmpty()) {
            for (String str2 : str.split(",")) {
                String[] split = str2.split(":");
                if (split.length == 2) {
                    String str3 = split[0];
                    str3.hashCode();
                    if (!str3.equals(C7198a.h.f17578U)) {
                        if (!str3.equals("version")) {
                            Log.e("AdColonyMoPub", "AdColony client options in wrong format - please check your MoPub dashboard");
                            return mediationNetwork;
                        }
                        mediationNetwork.setAppVersion(split[1]);
                    } else {
                        mediationNetwork.setOriginStore(split[1]);
                    }
                } else {
                    Log.e("AdColonyMoPub", "AdColony client options not recognized - please check your MoPub dashboard");
                    return null;
                }
            }
        }
        return mediationNetwork;
    }
}
