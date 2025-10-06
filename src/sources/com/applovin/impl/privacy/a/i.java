package com.applovin.impl.privacy.a;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.applovin.impl.privacy.a.c;
import com.applovin.impl.privacy.a.d;
import com.applovin.impl.privacy.a.e;
import com.applovin.impl.privacy.a.g;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.u;
import com.applovin.impl.sdk.x;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.applovin.sdk.R;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class i {
    private final com.applovin.impl.sdk.utils.a aiO = new com.applovin.impl.sdk.utils.a() { // from class: com.applovin.impl.privacy.a.i.1
        @Override // com.applovin.impl.sdk.utils.a, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            super.onActivityResumed(activity);
            if ((activity instanceof AppLovinWebViewActivity) || i.this.ayp == null) {
                return;
            }
            if (i.this.ayq != null) {
                i.this.ayq.dismiss();
                i.this.ayq = null;
            }
            e eVar = i.this.ayp;
            i.this.ayp = null;
            i.this.a(eVar, activity);
        }
    };
    private final int aym;
    private List<e> ayn;
    private c.a ayo;
    private e ayp;
    private Dialog ayq;
    private final n sdk;

    public i(n nVar) {
        this.sdk = nVar;
        this.aym = ((Integer) nVar.a(com.applovin.impl.sdk.c.b.aQX)).intValue();
    }

    public void a(List<e> list, Activity activity, c.a aVar) {
        if (this.ayn != null) {
            this.sdk.BN();
            if (x.Fn()) {
                this.sdk.BN().f("AppLovinSdk", "Unable to start states: " + list);
            }
            this.sdk.BN();
            if (x.Fn()) {
                this.sdk.BN().f("AppLovinSdk", "Consent flow already in progress for states: " + this.ayn);
            }
            aVar.onFlowCompleted(new a(a.axJ, "Consent flow is already in progress."));
            return;
        }
        this.ayn = list;
        this.ayo = aVar;
        n.E(activity).a(this.aiO);
        a(Al(), activity);
    }

    public boolean zY() {
        return this.ayn != null;
    }

    public void aI(boolean z) {
        if (this.sdk.Cl().zX() == d.a.TERMS) {
            return;
        }
        com.applovin.impl.privacy.a.b(z, n.getApplicationContext());
    }

    public void Ak() {
        this.sdk.BN();
        if (x.Fn()) {
            this.sdk.BN().f("AppLovinSdk", "Reinitializing SDK and ending consent flow");
        }
        this.ayn = null;
        this.sdk.BM().b(this.aiO);
        c.a aVar = this.ayo;
        if (aVar != null) {
            aVar.onFlowCompleted(null);
            this.ayo = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final e eVar, final Activity activity) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.privacy.a.i$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                i.this.c(eVar, activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(final e eVar, final Activity activity) {
        SpannableString spannableString;
        this.sdk.BN();
        if (x.Fn()) {
            this.sdk.BN().f("AppLovinSdk", "Transitioning to state: " + eVar);
        }
        if (eVar.Ac() == e.b.ALERT) {
            if (com.applovin.impl.sdk.utils.b.i(activity)) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.privacy.a.i.2
                    @Override // java.lang.Runnable
                    public void run() {
                        i iVar = i.this;
                        iVar.a(eVar, iVar.sdk.CF());
                    }
                }, TimeUnit.SECONDS.toMillis(1L));
                return;
            }
            f fVar = (f) eVar;
            this.ayp = fVar;
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setCancelable(false);
            for (final g gVar : fVar.Af()) {
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.applovin.impl.privacy.a.i.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        i.this.ayp = null;
                        i.this.ayq = null;
                        e cm = i.this.cm(gVar.Ah());
                        if (cm == null) {
                            i.this.sdk.BN();
                            if (x.Fn()) {
                                i.this.sdk.BN().i("AppLovinSdk", "Consent flow failed to get destination state for TOS/PP alert. Finishing flow...");
                            }
                            i.this.Ak();
                            return;
                        }
                        i.this.a(cm, activity);
                        if (cm.Ac() != e.b.ALERT) {
                            dialogInterface.dismiss();
                        }
                    }
                };
                if (gVar.Ag() == g.a.POSITIVE) {
                    builder.setPositiveButton(gVar.getTitle(), onClickListener);
                } else if (gVar.Ag() == g.a.NEGATIVE) {
                    builder.setNegativeButton(gVar.getTitle(), onClickListener);
                } else {
                    builder.setNeutralButton(gVar.getTitle(), onClickListener);
                }
            }
            String title = fVar.getTitle();
            if (StringUtils.isValidString(title)) {
                spannableString = new SpannableString(title);
                String gA = n.gA(R.string.applovin_terms_of_service_text);
                String gA2 = n.gA(R.string.applovin_privacy_policy_text);
                if (StringUtils.containsAtLeastOneSubstring(title, Arrays.asList(gA, gA2))) {
                    final Uri termsOfServiceUri = this.sdk.Cl().getTermsOfServiceUri();
                    if (termsOfServiceUri != null) {
                        StringUtils.addLinks(spannableString, Pattern.compile(gA), new ClickableSpan() { // from class: com.applovin.impl.privacy.a.i.4
                            @Override // android.text.style.ClickableSpan
                            public void onClick(View view) {
                                u.a(termsOfServiceUri, activity, i.this.sdk);
                            }
                        }, true);
                    }
                    final Uri privacyPolicyUri = this.sdk.Cl().getPrivacyPolicyUri();
                    StringUtils.addLinks(spannableString, Pattern.compile(gA2), new ClickableSpan() { // from class: com.applovin.impl.privacy.a.i.5
                        @Override // android.text.style.ClickableSpan
                        public void onClick(View view) {
                            u.a(privacyPolicyUri, activity, i.this.sdk);
                        }
                    }, true);
                }
            } else {
                spannableString = null;
            }
            final AlertDialog create = builder.setTitle(spannableString).setMessage(fVar.getMessage()).create();
            create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.applovin.impl.privacy.a.i$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    i.this.a(create, dialogInterface);
                }
            });
            this.ayq = create;
            create.show();
            return;
        }
        if (eVar.Ac() == e.b.EVENT) {
            h hVar = (h) eVar;
            String name = hVar.getName();
            Map<String, String> Aj = hVar.Aj();
            if (Aj == null) {
                Aj = new HashMap<>(1);
            }
            Aj.put("flow_type", this.sdk.Cl().zX().getType());
            this.sdk.BF().trackEvent(name, Aj);
            b(hVar, activity);
            return;
        }
        if (eVar.Ac() == e.b.HAS_USER_CONSENT) {
            aI(true);
            b(eVar, activity);
            return;
        }
        if (eVar.Ac() == e.b.CMP_LOAD) {
            if (com.applovin.impl.sdk.utils.b.i(activity)) {
                a(eVar);
                return;
            } else {
                this.sdk.Cn().loadCmp(activity, new CmpServiceImpl.a() { // from class: com.applovin.impl.privacy.a.i.6
                    @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.a
                    public void c(AppLovinCmpError appLovinCmpError) {
                        i.this.a(eVar, activity, Boolean.valueOf(appLovinCmpError == null));
                    }
                });
                return;
            }
        }
        if (eVar.Ac() == e.b.CMP_SHOW) {
            if (com.applovin.impl.sdk.utils.b.i(activity)) {
                a(eVar);
                return;
            } else {
                this.sdk.BF().trackEvent("cf_start");
                this.sdk.Cn().showCmp(activity, new CmpServiceImpl.b() { // from class: com.applovin.impl.privacy.a.i.7
                    @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.b
                    public void d(AppLovinCmpError appLovinCmpError) {
                        i.this.b(eVar, activity);
                    }
                });
                return;
            }
        }
        if (eVar.Ac() == e.b.DECISION) {
            e.a Ad = eVar.Ad();
            if (Ad == e.a.IS_AL_GDPR) {
                a(eVar, activity, Boolean.valueOf(this.sdk.getConfiguration().getConsentFlowUserGeography() == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR || (this.sdk.Cl().getDebugUserGeography() == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR && u.b(n.getApplicationContext(), this.sdk))));
                return;
            }
            throw new IllegalStateException("Unsupported decision type: " + Ad);
        }
        if (eVar.Ac() == e.b.TERMS_FLOW) {
            List<e> i2 = b.i(this.sdk);
            if (i2 != null && i2.size() > 0) {
                this.sdk.BF().trackEvent("cf_start");
                this.ayn = i2;
                a(Al(), activity);
                return;
            }
            Ak();
            return;
        }
        if (eVar.Ac() == e.b.REINIT) {
            Ak();
            return;
        }
        throw new IllegalStateException("No destination consent flow state found!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AlertDialog alertDialog, DialogInterface dialogInterface) {
        TextView textView = (TextView) alertDialog.findViewById(alertDialog.getContext().getResources().getIdentifier("android:id/alertTitle", null, null));
        textView.setLinkTextColor(textView.getCurrentTextColor());
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setMaxLines(this.aym);
    }

    private void a(final e eVar) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.privacy.a.i.8
            @Override // java.lang.Runnable
            public void run() {
                i iVar = i.this;
                iVar.a(eVar, iVar.sdk.CF());
            }
        }, TimeUnit.SECONDS.toMillis(1L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(e eVar, Activity activity) {
        a(eVar, activity, (Boolean) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e eVar, Activity activity, Boolean bool) {
        a(cm(eVar.b(bool)), activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e cm(String str) {
        List<e> list = this.ayn;
        if (list == null) {
            return null;
        }
        for (e eVar : list) {
            if (str.equalsIgnoreCase(eVar.mQ())) {
                return eVar;
            }
        }
        return null;
    }

    private e Al() {
        for (e eVar : this.ayn) {
            if (eVar.Ae()) {
                return eVar;
            }
        }
        return null;
    }
}
