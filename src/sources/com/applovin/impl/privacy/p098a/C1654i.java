package com.applovin.impl.privacy.p098a;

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
import com.applovin.impl.privacy.C1645a;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.privacy.p098a.C1648c;
import com.applovin.impl.privacy.p098a.C1649d;
import com.applovin.impl.privacy.p098a.C1650e;
import com.applovin.impl.privacy.p098a.C1652g;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.AbstractC1792a;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1793b;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.applovin.sdk.C1872R;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: com.applovin.impl.privacy.a.i */
/* loaded from: classes.dex */
public class C1654i {
    private final AbstractC1792a aiO = new AbstractC1792a() { // from class: com.applovin.impl.privacy.a.i.1
        @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            super.onActivityResumed(activity);
            if ((activity instanceof AppLovinWebViewActivity) || C1654i.this.ayp == null) {
                return;
            }
            if (C1654i.this.ayq != null) {
                C1654i.this.ayq.dismiss();
                C1654i.this.ayq = null;
            }
            C1650e c1650e = C1654i.this.ayp;
            C1654i.this.ayp = null;
            C1654i.this.m8301a(c1650e, activity);
        }
    };
    private final int aym;
    private List<C1650e> ayn;
    private C1648c.a ayo;
    private C1650e ayp;
    private Dialog ayq;
    private final C1760n sdk;

    public C1654i(C1760n c1760n) {
        this.sdk = c1760n;
        this.aym = ((Integer) c1760n.m9165a(C1709b.aQX)).intValue();
    }

    /* renamed from: a */
    public void m8312a(List<C1650e> list, Activity activity, C1648c.a aVar) {
        if (this.ayn != null) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("AppLovinSdk", "Unable to start states: " + list);
            }
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("AppLovinSdk", "Consent flow already in progress for states: " + this.ayn);
            }
            aVar.onFlowCompleted(new C1646a(C1646a.axJ, "Consent flow is already in progress."));
            return;
        }
        this.ayn = list;
        this.ayo = aVar;
        C1760n.m9067E(activity).m8420a(this.aiO);
        m8301a(m8294Al(), activity);
    }

    /* renamed from: zY */
    public boolean m8314zY() {
        return this.ayn != null;
    }

    /* renamed from: aI */
    public void m8313aI(boolean z) {
        if (this.sdk.m9149Cl().m8275zX() == C1649d.a.TERMS) {
            return;
        }
        C1645a.m8246b(z, C1760n.getApplicationContext());
    }

    /* renamed from: Ak */
    public void m8311Ak() {
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("AppLovinSdk", "Reinitializing SDK and ending consent flow");
        }
        this.ayn = null;
        this.sdk.m9104BM().m8421b(this.aiO);
        C1648c.a aVar = this.ayo;
        if (aVar != null) {
            aVar.onFlowCompleted(null);
            this.ayo = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8301a(final C1650e c1650e, final Activity activity) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.privacy.a.i$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C1654i.this.m8309c(c1650e, activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m8309c(final C1650e c1650e, final Activity activity) {
        SpannableString spannableString;
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("AppLovinSdk", "Transitioning to state: " + c1650e);
        }
        if (c1650e.m8282Ac() == C1650e.b.ALERT) {
            if (C1793b.m9620i(activity)) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.privacy.a.i.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C1654i c1654i = C1654i.this;
                        c1654i.m8301a(c1650e, c1654i.sdk.m9134CF());
                    }
                }, TimeUnit.SECONDS.toMillis(1L));
                return;
            }
            C1651f c1651f = (C1651f) c1650e;
            this.ayp = c1651f;
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setCancelable(false);
            for (final C1652g c1652g : c1651f.m8288Af()) {
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.applovin.impl.privacy.a.i.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        C1654i.this.ayp = null;
                        C1654i.this.ayq = null;
                        C1650e m8310cm = C1654i.this.m8310cm(c1652g.m8291Ah());
                        if (m8310cm == null) {
                            C1654i.this.sdk.m9105BN();
                            if (C1820x.m10022Fn()) {
                                C1654i.this.sdk.m9105BN().m10036i("AppLovinSdk", "Consent flow failed to get destination state for TOS/PP alert. Finishing flow...");
                            }
                            C1654i.this.m8311Ak();
                            return;
                        }
                        C1654i.this.m8301a(m8310cm, activity);
                        if (m8310cm.m8282Ac() != C1650e.b.ALERT) {
                            dialogInterface.dismiss();
                        }
                    }
                };
                if (c1652g.m8290Ag() == C1652g.a.POSITIVE) {
                    builder.setPositiveButton(c1652g.getTitle(), onClickListener);
                } else if (c1652g.m8290Ag() == C1652g.a.NEGATIVE) {
                    builder.setNegativeButton(c1652g.getTitle(), onClickListener);
                } else {
                    builder.setNeutralButton(c1652g.getTitle(), onClickListener);
                }
            }
            String title = c1651f.getTitle();
            if (StringUtils.isValidString(title)) {
                spannableString = new SpannableString(title);
                String m9086gA = C1760n.m9086gA(C1872R.string.applovin_terms_of_service_text);
                String m9086gA2 = C1760n.m9086gA(C1872R.string.applovin_privacy_policy_text);
                if (StringUtils.containsAtLeastOneSubstring(title, Arrays.asList(m9086gA, m9086gA2))) {
                    final Uri termsOfServiceUri = this.sdk.m9149Cl().getTermsOfServiceUri();
                    if (termsOfServiceUri != null) {
                        StringUtils.addLinks(spannableString, Pattern.compile(m9086gA), new ClickableSpan() { // from class: com.applovin.impl.privacy.a.i.4
                            @Override // android.text.style.ClickableSpan
                            public void onClick(View view) {
                                AbstractC1812u.m9914a(termsOfServiceUri, activity, C1654i.this.sdk);
                            }
                        }, true);
                    }
                    final Uri privacyPolicyUri = this.sdk.m9149Cl().getPrivacyPolicyUri();
                    StringUtils.addLinks(spannableString, Pattern.compile(m9086gA2), new ClickableSpan() { // from class: com.applovin.impl.privacy.a.i.5
                        @Override // android.text.style.ClickableSpan
                        public void onClick(View view) {
                            AbstractC1812u.m9914a(privacyPolicyUri, activity, C1654i.this.sdk);
                        }
                    }, true);
                }
            } else {
                spannableString = null;
            }
            final AlertDialog create = builder.setTitle(spannableString).setMessage(c1651f.getMessage()).create();
            create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.applovin.impl.privacy.a.i$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    C1654i.this.m8299a(create, dialogInterface);
                }
            });
            this.ayq = create;
            create.show();
            return;
        }
        if (c1650e.m8282Ac() == C1650e.b.EVENT) {
            C1653h c1653h = (C1653h) c1650e;
            String name = c1653h.getName();
            Map<String, String> m8293Aj = c1653h.m8293Aj();
            if (m8293Aj == null) {
                m8293Aj = new HashMap<>(1);
            }
            m8293Aj.put("flow_type", this.sdk.m9149Cl().m8275zX().getType());
            this.sdk.m9098BF().trackEvent(name, m8293Aj);
            m8306b(c1653h, activity);
            return;
        }
        if (c1650e.m8282Ac() == C1650e.b.HAS_USER_CONSENT) {
            m8313aI(true);
            m8306b(c1650e, activity);
            return;
        }
        if (c1650e.m8282Ac() == C1650e.b.CMP_LOAD) {
            if (C1793b.m9620i(activity)) {
                m8300a(c1650e);
                return;
            } else {
                this.sdk.m9151Cn().loadCmp(activity, new CmpServiceImpl.InterfaceC1663a() { // from class: com.applovin.impl.privacy.a.i.6
                    @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.InterfaceC1663a
                    /* renamed from: c */
                    public void mo8315c(AppLovinCmpError appLovinCmpError) {
                        C1654i.this.m8302a(c1650e, activity, Boolean.valueOf(appLovinCmpError == null));
                    }
                });
                return;
            }
        }
        if (c1650e.m8282Ac() == C1650e.b.CMP_SHOW) {
            if (C1793b.m9620i(activity)) {
                m8300a(c1650e);
                return;
            } else {
                this.sdk.m9098BF().trackEvent("cf_start");
                this.sdk.m9151Cn().showCmp(activity, new CmpServiceImpl.InterfaceC1664b() { // from class: com.applovin.impl.privacy.a.i.7
                    @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.InterfaceC1664b
                    /* renamed from: d */
                    public void mo8316d(AppLovinCmpError appLovinCmpError) {
                        C1654i.this.m8306b(c1650e, activity);
                    }
                });
                return;
            }
        }
        if (c1650e.m8282Ac() == C1650e.b.DECISION) {
            C1650e.a m8283Ad = c1650e.m8283Ad();
            if (m8283Ad == C1650e.a.IS_AL_GDPR) {
                m8302a(c1650e, activity, Boolean.valueOf(this.sdk.getConfiguration().getConsentFlowUserGeography() == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR || (this.sdk.m9149Cl().getDebugUserGeography() == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR && AbstractC1812u.m9946b(C1760n.getApplicationContext(), this.sdk))));
                return;
            }
            throw new IllegalStateException("Unsupported decision type: " + m8283Ad);
        }
        if (c1650e.m8282Ac() == C1650e.b.TERMS_FLOW) {
            List<C1650e> m8255i = C1647b.m8255i(this.sdk);
            if (m8255i != null && m8255i.size() > 0) {
                this.sdk.m9098BF().trackEvent("cf_start");
                this.ayn = m8255i;
                m8301a(m8294Al(), activity);
                return;
            }
            m8311Ak();
            return;
        }
        if (c1650e.m8282Ac() == C1650e.b.REINIT) {
            m8311Ak();
            return;
        }
        throw new IllegalStateException("No destination consent flow state found!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m8299a(AlertDialog alertDialog, DialogInterface dialogInterface) {
        TextView textView = (TextView) alertDialog.findViewById(alertDialog.getContext().getResources().getIdentifier("android:id/alertTitle", null, null));
        textView.setLinkTextColor(textView.getCurrentTextColor());
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setMaxLines(this.aym);
    }

    /* renamed from: a */
    private void m8300a(final C1650e c1650e) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.privacy.a.i.8
            @Override // java.lang.Runnable
            public void run() {
                C1654i c1654i = C1654i.this;
                c1654i.m8301a(c1650e, c1654i.sdk.m9134CF());
            }
        }, TimeUnit.SECONDS.toMillis(1L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m8306b(C1650e c1650e, Activity activity) {
        m8302a(c1650e, activity, (Boolean) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8302a(C1650e c1650e, Activity activity, Boolean bool) {
        m8301a(m8310cm(c1650e.m8285b(bool)), activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cm */
    public C1650e m8310cm(String str) {
        List<C1650e> list = this.ayn;
        if (list == null) {
            return null;
        }
        for (C1650e c1650e : list) {
            if (str.equalsIgnoreCase(c1650e.m8287mQ())) {
                return c1650e;
            }
        }
        return null;
    }

    /* renamed from: Al */
    private C1650e m8294Al() {
        for (C1650e c1650e : this.ayn) {
            if (c1650e.m8284Ae()) {
                return c1650e;
            }
        }
        return null;
    }
}
