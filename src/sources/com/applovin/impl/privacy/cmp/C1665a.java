package com.applovin.impl.privacy.cmp;

import com.applovin.sdk.AppLovinSdkConfiguration;

/* renamed from: com.applovin.impl.privacy.cmp.a */
/* loaded from: classes.dex */
public class C1665a {
    private final AppLovinSdkConfiguration.ConsentFlowUserGeography axr;

    protected boolean canEqual(Object obj) {
        return obj instanceof C1665a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1665a)) {
            return false;
        }
        C1665a c1665a = (C1665a) obj;
        if (!c1665a.canEqual(this)) {
            return false;
        }
        AppLovinSdkConfiguration.ConsentFlowUserGeography debugUserGeography = getDebugUserGeography();
        AppLovinSdkConfiguration.ConsentFlowUserGeography debugUserGeography2 = c1665a.getDebugUserGeography();
        return debugUserGeography != null ? debugUserGeography.equals(debugUserGeography2) : debugUserGeography2 == null;
    }

    public int hashCode() {
        AppLovinSdkConfiguration.ConsentFlowUserGeography debugUserGeography = getDebugUserGeography();
        return 59 + (debugUserGeography == null ? 43 : debugUserGeography.hashCode());
    }

    public String toString() {
        return "CmpAdapterParameters(debugUserGeography=" + getDebugUserGeography() + ")";
    }

    public AppLovinSdkConfiguration.ConsentFlowUserGeography getDebugUserGeography() {
        return this.axr;
    }

    public C1665a(AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography) {
        this.axr = consentFlowUserGeography;
    }
}
