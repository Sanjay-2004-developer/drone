package com.applovin.impl.privacy.p098a;

import android.net.Uri;
import com.applovin.impl.sdk.C1820x;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.applovin.impl.privacy.a.d */
/* loaded from: classes.dex */
public class C1649d implements AppLovinSdkSettings.TermsAndPrivacyPolicyFlowSettings {
    private boolean axN;
    private a axO;
    private Uri axP;
    private Uri axQ;
    private AppLovinSdkConfiguration.ConsentFlowUserGeography axr;

    /* renamed from: com.applovin.impl.privacy.a.d$a */
    public enum a {
        TERMS("default"),
        UNIFIED("unified");

        private final String awi;

        a(String str) {
            this.awi = str;
        }

        public String getType() {
            return this.awi;
        }
    }

    public C1649d(boolean z, AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography, a aVar, Uri uri, Uri uri2) {
        this.axN = z;
        this.axr = consentFlowUserGeography;
        this.axO = aVar;
        this.axP = uri;
        this.axQ = uri2;
        if (z) {
            C1820x.m10019D("ConsentFlowSettings", "Creating with initial values: isEnabled=" + z + ",\n\tprivacyPolicyUri=" + uri + ",\n\ttermsOfServiceUri=" + uri2);
        }
    }

    @Override // com.applovin.sdk.AppLovinSdkSettings.TermsFlowSettings
    public void setEnabled(boolean z) {
        C1820x.m10019D("ConsentFlowSettingsImpl", "Setting consent flow enabled: " + z);
        this.axN = z;
    }

    @Override // com.applovin.sdk.AppLovinSdkSettings.TermsFlowSettings
    public boolean isEnabled() {
        return this.axN;
    }

    @Override // com.applovin.sdk.AppLovinSdkSettings.TermsAndPrivacyPolicyFlowSettings
    public AppLovinSdkConfiguration.ConsentFlowUserGeography getDebugUserGeography() {
        return this.axr;
    }

    @Override // com.applovin.sdk.AppLovinSdkSettings.TermsAndPrivacyPolicyFlowSettings
    public void setDebugUserGeography(AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography) {
        C1820x.m10019D("ConsentFlowSettingsImpl", "Setting user debug geography: " + consentFlowUserGeography);
        this.axr = consentFlowUserGeography;
    }

    /* renamed from: zX */
    public a m8278zX() {
        return this.axO;
    }

    /* renamed from: a */
    public void m8277a(a aVar) {
        this.axO = aVar;
    }

    @Override // com.applovin.sdk.AppLovinSdkSettings.TermsFlowSettings
    public void setPrivacyPolicyUri(Uri uri) {
        C1820x.m10019D("ConsentFlowSettingsImpl", "Setting privacy policy: " + uri);
        this.axP = uri;
    }

    @Override // com.applovin.sdk.AppLovinSdkSettings.TermsFlowSettings
    public Uri getPrivacyPolicyUri() {
        return this.axP;
    }

    @Override // com.applovin.sdk.AppLovinSdkSettings.TermsFlowSettings
    public void setTermsOfServiceUri(Uri uri) {
        C1820x.m10019D("ConsentFlowSettingsImpl", "Setting terms of service: " + uri);
        this.axQ = uri;
    }

    @Override // com.applovin.sdk.AppLovinSdkSettings.TermsFlowSettings
    public Uri getTermsOfServiceUri() {
        return this.axQ;
    }

    public String toString() {
        return "ConsentFlowSettings{isEnabled=" + this.axN + ", privacyPolicyUri=" + this.axP + ", termsOfServiceUri=" + this.axQ + AbstractJsonLexerKt.END_OBJ;
    }
}
