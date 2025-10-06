package com.applovin.sdk;

import android.content.Context;
import com.applovin.impl.privacy.C1645a;
import com.applovin.impl.sdk.C1820x;

/* loaded from: classes.dex */
public class AppLovinPrivacySettings {
    public static void setHasUserConsent(boolean z, Context context) {
        C1820x.m10019D("AppLovinPrivacySettings", "setHasUserConsent()");
        if (C1645a.m8246b(z, context)) {
            AppLovinSdk.reinitializeAll(Boolean.valueOf(z), null, null);
        }
    }

    public static boolean hasUserConsent(Context context) {
        C1820x.m10019D("AppLovinPrivacySettings", "hasUserConsent()");
        Boolean m8252B = C1645a.m8249zP().m8252B(context);
        if (m8252B != null) {
            return m8252B.booleanValue();
        }
        return false;
    }

    public static boolean isUserConsentSet(Context context) {
        C1820x.m10019D("AppLovinPrivacySettings", "isUserConsentSet()");
        return C1645a.m8249zP().m8252B(context) != null;
    }

    public static void setIsAgeRestrictedUser(boolean z, Context context) {
        C1820x.m10019D("AppLovinPrivacySettings", "setIsAgeRestrictedUser()");
        if (C1645a.m8245a(z, context)) {
            AppLovinSdk.reinitializeAll(null, Boolean.valueOf(z), null);
        }
    }

    public static boolean isAgeRestrictedUser(Context context) {
        C1820x.m10019D("AppLovinPrivacySettings", "isAgeRestrictedUser()");
        Boolean m8252B = C1645a.m8248zO().m8252B(context);
        if (m8252B != null) {
            return m8252B.booleanValue();
        }
        return false;
    }

    public static boolean isAgeRestrictedUserSet(Context context) {
        C1820x.m10019D("AppLovinPrivacySettings", "isAgeRestrictedUserSet()");
        return C1645a.m8248zO().m8252B(context) != null;
    }

    public static void setDoNotSell(boolean z, Context context) {
        C1820x.m10019D("AppLovinPrivacySettings", "setDoNotSell()");
        if (C1645a.m8247c(z, context)) {
            AppLovinSdk.reinitializeAll(null, null, Boolean.valueOf(z));
        }
    }

    public static boolean isDoNotSell(Context context) {
        C1820x.m10019D("AppLovinPrivacySettings", "isDoNotSell()");
        Boolean m8252B = C1645a.m8250zQ().m8252B(context);
        if (m8252B != null) {
            return m8252B.booleanValue();
        }
        return false;
    }

    public static boolean isDoNotSellSet(Context context) {
        C1820x.m10019D("AppLovinPrivacySettings", "isDoNotSellSet()");
        return C1645a.m8250zQ().m8252B(context) != null;
    }
}
