package com.applovin.impl.sdk.p105e;

import android.app.Activity;
import com.applovin.impl.privacy.C1645a;
import com.applovin.impl.privacy.p098a.C1648c;
import com.applovin.impl.privacy.p098a.C1649d;
import com.applovin.impl.sdk.C1700af;
import com.applovin.impl.sdk.C1752f;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1805n;
import com.applovin.impl.sdk.utils.C1811t;
import com.applovin.sdk.AppLovinSdk;
import com.cooingdv.rcufo.tools.IConstants;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.sdk.e.p */
/* loaded from: classes.dex */
public class C1741p extends AbstractRunnableC1729d {
    private final C1760n sdk;

    public C1741p(C1760n c1760n) {
        super("TaskInitializeSdk", c1760n, true);
        this.sdk = c1760n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x01a3, code lost:
    
        if (r13.sdk.isEnabled() != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0236, code lost:
    
        r2 = com.ironsource.sdk.constants.C7198a.h.f17621t;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0237, code lost:
    
        r10.append(r2);
        r10.append(" in ");
        r10.append(java.lang.System.currentTimeMillis() - r6);
        r10.append("ms");
        r8.m10033f(r9, r10.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x024f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0233, code lost:
    
        if (r13.sdk.isEnabled() != false) goto L53;
     */
    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.p105e.C1741p.run():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zJ */
    public /* synthetic */ void m8916zJ() {
        C1700af.m8653z(this.sdk);
    }

    /* renamed from: KF */
    private void m8913KF() {
        if (this.sdk.m9161Cx().isInitialized()) {
            return;
        }
        Activity m9134CF = this.sdk.m9134CF();
        if (m9134CF != null) {
            this.sdk.m9161Cx().m8099b(m9134CF);
        } else {
            this.sdk.m9106BO().m8930a(new C1724ab(this.sdk, true, "initializeAdapters", new Runnable() { // from class: com.applovin.impl.sdk.e.p$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    C1741p.this.m8915KH();
                }
            }), C1742q.b.MAIN, TimeUnit.SECONDS.toMillis(1L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: KH */
    public /* synthetic */ void m8915KH() {
        this.sdk.m9161Cx().m8099b(this.sdk.m9104BM().m8419Az());
    }

    /* renamed from: KG */
    private void m8914KG() {
        Map<String, Object> m9438CV;
        Map<String, Object> m9437CU;
        if (this.sdk.m9120Bq()) {
            return;
        }
        boolean isVerboseLoggingEnabled = this.sdk.m9107BP().isVerboseLoggingEnabled();
        String str = "<Enable verbose logging to see the GAID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        if (this.sdk.m9112BV() != null) {
            if (isVerboseLoggingEnabled) {
                str = this.sdk.m9111BU().m9487DM().m9633KR() + " (use this for test devices)";
            }
            m9438CV = this.sdk.m9112BV().m9458CV();
            m9437CU = this.sdk.m9112BV().m9457CU();
        } else {
            if (isVerboseLoggingEnabled) {
                str = this.sdk.m9110BS().m9447Di().m9633KR() + " (use this for test devices)";
            }
            m9438CV = this.sdk.m9110BS().m9438CV();
            m9437CU = this.sdk.m9110BS().m9437CU();
        }
        C1805n c1805n = new C1805n();
        c1805n.m9808Lo().m9813dz("=====AppLovin SDK=====");
        c1805n.m9813dz("===SDK Versions===").m9814e(IConstants.VERSION, AppLovinSdk.VERSION).m9814e("Plugin Version", this.sdk.m9165a(C1709b.aOD)).m9814e("Ad Review Version", C1752f.getVersion()).m9814e("OM SDK Version", this.sdk.m9153Cp().getSdkVersion());
        c1805n.m9813dz("===Device Info===").m9814e("OS", AbstractC1812u.m9875LB()).m9814e(IronSourceConstants.TYPE_GAID, str).m9814e("Model", m9438CV.get("model")).m9814e("Locale", m9438CV.get("locale")).m9814e("Emulator", m9438CV.get("sim")).m9814e("Tablet", m9438CV.get("is_tablet"));
        c1805n.m9813dz("===App Info===").m9814e("Application ID", m9437CU.get("package_name")).m9814e("Target SDK", m9437CU.get("target_sdk")).m9814e("ExoPlayer Version", Integer.valueOf(AbstractC1812u.m9876LC()));
        c1805n.m9813dz("===SDK Settings===").m9814e("SDK Key", this.sdk.getSdkKey()).m9814e("Mediation Provider", this.sdk.getMediationProvider()).m9814e("TG", C1811t.m9863M(this.sdk)).m9814e("AEI", this.sdk.m9165a(C1709b.aKC)).m9814e("MEI", this.sdk.m9165a(C1709b.aKD)).m9814e("Test Mode On", Boolean.valueOf(this.sdk.m9133CE().isEnabled())).m9814e("Verbose Logging On", Boolean.valueOf(isVerboseLoggingEnabled));
        c1805n.m9813dz("===Privacy States===\nPlease review AppLovin MAX documentation to be compliant with regional privacy policies.").m9813dz(C1645a.m8242A(m8835rQ()));
        C1648c m9149Cl = this.sdk.m9149Cl();
        c1805n.m9813dz("===MAX Terms Flow===").m9814e("Enabled", Boolean.valueOf(m9149Cl.isEnabled()));
        if (m9149Cl.isEnabled()) {
            c1805n.m9814e("Flow Type", m9149Cl.m8275zX() == C1649d.a.TERMS ? "MAX Terms Flow" : "MAX Terms and Privacy Policy Flow");
        }
        c1805n.m9814e("Privacy Policy URI", m9149Cl.getPrivacyPolicyUri()).m9814e("Terms of Service URI", m9149Cl.getTermsOfServiceUri());
        this.sdk.m9150Cm();
        c1805n.m9813dz("===CMP (CONSENT MANAGEMENT PLATFORM)===").m9813dz(this.sdk.m9150Cm().m8337uI());
        c1805n.m9808Lo();
        C1820x.m10019D("AppLovinSdk", c1805n.toString());
    }
}
