package com.applovin.impl.privacy.p098a;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.privacy.p098a.C1649d;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1810s;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.ads.AdError;
import com.ironsource.sdk.constants.C7199b;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.privacy.a.c */
/* loaded from: classes.dex */
public class C1648c implements AppLovinCommunicatorPublisher, AppLovinCommunicatorSubscriber {
    private final C1654i axK;
    private List<C1650e> axL;
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.privacy.a.c$a */
    public interface a {
        void onFlowCompleted(C1646a c1646a);
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "consent_flow_manager";
    }

    public C1648c(C1760n c1760n) {
        this.sdk = c1760n;
        this.axK = new C1654i(c1760n);
    }

    /* renamed from: zW */
    public C1649d m8274zW() {
        return (C1649d) this.sdk.m9148Ck();
    }

    public boolean isEnabled() {
        Map<String, String> extraParameters = this.sdk.getSettings().getExtraParameters();
        if (extraParameters.containsKey("consent_flow_enabled")) {
            return Boolean.parseBoolean(extraParameters.get("consent_flow_enabled"));
        }
        return m8274zW().isEnabled();
    }

    /* renamed from: zX */
    public C1649d.a m8275zX() {
        return m8274zW().m8278zX();
    }

    public Uri getPrivacyPolicyUri() {
        return m8274zW().getPrivacyPolicyUri();
    }

    public Uri getTermsOfServiceUri() {
        return m8274zW().getTermsOfServiceUri();
    }

    public AppLovinSdkConfiguration.ConsentFlowUserGeography getDebugUserGeography() {
        return m8274zW().getDebugUserGeography();
    }

    /* renamed from: A */
    private static C1649d.a m8257A(JSONObject jSONObject) {
        return jSONObject.has("consent_flow_settings") ? C1649d.a.UNIFIED : C1649d.a.TERMS;
    }

    /* renamed from: D */
    public static C1649d m8260D(Context context) {
        if (context == null) {
            C1820x.m10024H("AppLovinSdk", "Failed to get default terms flow settings.");
            return new C1649d(false, AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN, C1649d.a.TERMS, null, null);
        }
        String m9904a = AbstractC1812u.m9904a(context.getResources().getIdentifier("applovin_settings", "raw", context.getPackageName()), context, (C1760n) null);
        JSONObject jsonObjectFromJsonString = StringUtils.isValidString(m9904a) ? JsonUtils.jsonObjectFromJsonString(m9904a, new JSONObject()) : new JSONObject();
        C1649d.a m8257A = m8257A(jsonObjectFromJsonString);
        int i2 = AnonymousClass1.axM[m8257A.ordinal()];
        if (i2 == 1) {
            return m8258B(JsonUtils.getJSONObject(jsonObjectFromJsonString, "consent_flow_settings", new JSONObject()));
        }
        if (i2 == 2) {
            return m8259C(JsonUtils.getJSONObject(jsonObjectFromJsonString, "terms_flow_settings", new JSONObject()));
        }
        throw new IllegalStateException("Unknown consent flow type: " + m8257A);
    }

    /* renamed from: com.applovin.impl.privacy.a.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] axM;

        static {
            int[] iArr = new int[C1649d.a.values().length];
            axM = iArr;
            try {
                iArr[C1649d.a.UNIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                axM[C1649d.a.TERMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: B */
    public static C1649d m8258B(JSONObject jSONObject) {
        Boolean bool = JsonUtils.getBoolean(jSONObject, "consent_flow_enabled", false);
        String string = JsonUtils.getString(jSONObject, "consent_flow_debug_user_geography", "");
        String string2 = JsonUtils.getString(jSONObject, "consent_flow_terms_of_service", null);
        Uri parse = StringUtils.isValidString(string2) ? Uri.parse(string2) : null;
        String string3 = JsonUtils.getString(jSONObject, "consent_flow_privacy_policy", null);
        return new C1649d(bool.booleanValue(), m8267ci(string), C1649d.a.UNIFIED, StringUtils.isValidString(string3) ? Uri.parse(string3) : null, parse);
    }

    /* renamed from: C */
    public static C1649d m8259C(JSONObject jSONObject) {
        Boolean bool = JsonUtils.getBoolean(jSONObject, "terms_flow_enabled", false);
        String string = JsonUtils.getString(jSONObject, "terms_flow_terms_of_service", null);
        Uri parse = StringUtils.isValidString(string) ? Uri.parse(string) : null;
        String string2 = JsonUtils.getString(jSONObject, "terms_flow_privacy_policy", null);
        return new C1649d(bool.booleanValue(), AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN, C1649d.a.TERMS, StringUtils.isValidString(string2) ? Uri.parse(string2) : null, parse);
    }

    /* renamed from: ci */
    private static AppLovinSdkConfiguration.ConsentFlowUserGeography m8267ci(String str) {
        if ("gdpr".equalsIgnoreCase(str)) {
            return AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
        }
        if ("other".equalsIgnoreCase(str)) {
            return AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER;
        }
        return AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN;
    }

    /* renamed from: a */
    public void m8272a(final Activity activity, final a aVar) {
        if (!isEnabled()) {
            aVar.onFlowCompleted(new C1646a(C1646a.axI, "Failed to start consent flow. Please make sure that the consent flow is enabled."));
            return;
        }
        List<C1650e> list = this.axL;
        if (list == null || list.size() == 0) {
            this.sdk.m9169a((C1711d<C1711d<Boolean>>) C1711d.aRt, (C1711d<Boolean>) false);
            aVar.onFlowCompleted(new C1646a(C1646a.ERROR_CODE_UNSPECIFIED, "User may not be eligible for flow."));
        } else {
            m8261a(activity, new Runnable() { // from class: com.applovin.impl.privacy.a.c$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    C1648c.this.m8265b(activity, aVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m8265b(Activity activity, final a aVar) {
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("ConsentFlowManager", "Starting consent flow with states: " + this.axL);
        }
        if (!this.sdk.m9103BL()) {
            this.sdk.m9169a((C1711d<C1711d<Boolean>>) C1711d.aRt, (C1711d<Boolean>) true);
        }
        this.axK.m8312a(this.axL, activity, new a() { // from class: com.applovin.impl.privacy.a.c$$ExternalSyntheticLambda4
            @Override // com.applovin.impl.privacy.p098a.C1648c.a
            public final void onFlowCompleted(C1646a c1646a) {
                C1648c.this.m8264a(aVar, c1646a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m8264a(a aVar, C1646a c1646a) {
        if (c1646a == null) {
            this.sdk.m9169a((C1711d<C1711d<Boolean>>) C1711d.aRt, (C1711d<Boolean>) false);
            this.axL = null;
        }
        aVar.onFlowCompleted(c1646a);
    }

    /* renamed from: a */
    private void m8261a(final Activity activity, Runnable runnable) {
        if (m8274zW().getPrivacyPolicyUri() != null) {
            runnable.run();
        } else {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.privacy.a.c$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1648c.this.m8268g(activity);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ void m8268g(Activity activity) {
        final Uri m8269zZ = m8269zZ();
        new AlertDialog.Builder(activity).setTitle("Missing Privacy Policy URL").setMessage("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL").setNeutralButton("Go To Documentation", new DialogInterface.OnClickListener() { // from class: com.applovin.impl.privacy.a.c$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                C1648c.this.m8266b(m8269zZ, dialogInterface, i2);
            }
        }).setNegativeButton("DISMISS", new DialogInterface.OnClickListener() { // from class: com.applovin.impl.privacy.a.c$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                C1648c.m8262a(m8269zZ, dialogInterface, i2);
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m8266b(Uri uri, DialogInterface dialogInterface, int i2) {
        C1810s.m9858a(uri, C1760n.getApplicationContext(), this.sdk);
        throw new IllegalStateException("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL Please refer to " + uri.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m8262a(Uri uri, DialogInterface dialogInterface, int i2) {
        throw new IllegalStateException("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL Please refer to " + uri.toString());
    }

    /* renamed from: zY */
    public boolean m8276zY() {
        C1760n c1760n = C1760n.aAC;
        if (!c1760n.m9121Br()) {
            return false;
        }
        C1648c m9149Cl = c1760n.m9149Cl();
        List<C1650e> list = m9149Cl.axL;
        return m9149Cl.axK.m8314zY() || (list != null && list.size() > 0);
    }

    /* renamed from: zZ */
    private Uri m8269zZ() {
        return Uri.parse((String) this.sdk.m9165a(this.sdk.m9122Bs() ? C1709b.aQW : C1709b.aQV));
    }

    /* renamed from: Aa */
    public void m8270Aa() {
        if (!this.sdk.m9120Bq() && isEnabled()) {
            if (m8274zW().m8278zX() == C1649d.a.UNIFIED) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10033f("AppLovinSdk", "Generating Unified Consent Flow...");
                }
                this.axL = C1647b.m8254h(this.sdk);
            } else {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10033f("AppLovinSdk", "Generating Terms Flow...");
                }
                this.axL = C1647b.m8255i(this.sdk);
            }
        }
        if (AbstractC1812u.m9935aj(C1760n.getApplicationContext())) {
            AppLovinCommunicator.getInstance(C1760n.getApplicationContext()).subscribe(this, "start_sdk_consent_flow");
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if (getTermsOfServiceUri() != null && appLovinCommunicatorMessage.getMessageData().getBoolean("include_tos")) {
            this.axL = C1655j.m8319l(this.sdk);
        } else {
            this.axL = C1655j.m8318k(this.sdk);
        }
        if (this.axL.size() == 0) {
            AbstractC1812u.m9920a("No Consent Flow Available", (String) null, this.sdk.m9134CF());
        } else {
            m8272a(this.sdk.m9134CF(), new a() { // from class: com.applovin.impl.privacy.a.c$$ExternalSyntheticLambda5
                @Override // com.applovin.impl.privacy.p098a.C1648c.a
                public final void onFlowCompleted(C1646a c1646a) {
                    C1648c.this.m8263a(c1646a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m8263a(C1646a c1646a) {
        AppLovinCommunicator.getInstance(C1760n.getApplicationContext()).getMessagingService().publish(new AppLovinCommunicatorMessage(new Bundle(), "sdk_consent_flow_finished", this));
    }

    /* renamed from: Ab */
    public JSONObject m8271Ab() {
        C1649d m8274zW = m8274zW();
        Uri privacyPolicyUri = m8274zW.getPrivacyPolicyUri();
        Uri termsOfServiceUri = m8274zW.getTermsOfServiceUri();
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, C7199b.f17741r, String.valueOf(isEnabled()));
        JsonUtils.putString(jSONObject, "privacy_policy_url", privacyPolicyUri != null ? privacyPolicyUri.toString() : "");
        JsonUtils.putString(jSONObject, "terms_of_service_url", termsOfServiceUri != null ? termsOfServiceUri.toString() : "");
        return jSONObject;
    }

    /* renamed from: uI */
    public String m8273uI() {
        m8274zW();
        Object privacyPolicyUri = getPrivacyPolicyUri();
        Object termsOfServiceUri = getTermsOfServiceUri();
        StringBuilder sb = new StringBuilder("\nConsent Flow Enabled - ");
        sb.append(isEnabled());
        sb.append("\nPrivacy Policy - ");
        if (privacyPolicyUri == null) {
            privacyPolicyUri = AdError.UNDEFINED_DOMAIN;
        }
        sb.append(privacyPolicyUri);
        sb.append("\nTerms of Service - ");
        if (termsOfServiceUri == null) {
            termsOfServiceUri = AdError.UNDEFINED_DOMAIN;
        }
        sb.append(termsOfServiceUri);
        return sb.toString();
    }
}
