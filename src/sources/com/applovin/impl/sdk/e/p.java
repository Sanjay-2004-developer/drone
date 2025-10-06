package com.applovin.impl.sdk.e;

import android.app.Activity;
import com.applovin.impl.privacy.a.d;
import com.applovin.impl.sdk.af;
import com.applovin.impl.sdk.e.q;
import com.applovin.sdk.AppLovinSdk;
import com.cooingdv.rcufo.tools.IConstants;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class p extends d {
    private final com.applovin.impl.sdk.n sdk;

    public p(com.applovin.impl.sdk.n nVar) {
        super("TaskInitializeSdk", nVar, true);
        this.sdk = nVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x01a3, code lost:
    
        if (r13.sdk.isEnabled() != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0236, code lost:
    
        r2 = com.ironsource.sdk.constants.a.h.t;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0237, code lost:
    
        r10.append(r2);
        r10.append(" in ");
        r10.append(java.lang.System.currentTimeMillis() - r6);
        r10.append("ms");
        r8.f(r9, r10.toString());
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
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.e.p.run():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zJ() {
        af.z(this.sdk);
    }

    private void KF() {
        if (this.sdk.Cx().isInitialized()) {
            return;
        }
        Activity CF = this.sdk.CF();
        if (CF != null) {
            this.sdk.Cx().b(CF);
        } else {
            this.sdk.BO().a(new ab(this.sdk, true, "initializeAdapters", new Runnable() { // from class: com.applovin.impl.sdk.e.p$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    p.this.KH();
                }
            }), q.b.MAIN, TimeUnit.SECONDS.toMillis(1L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void KH() {
        this.sdk.Cx().b(this.sdk.BM().Az());
    }

    private void KG() {
        Map<String, Object> CV;
        Map<String, Object> CU;
        if (this.sdk.Bq()) {
            return;
        }
        boolean isVerboseLoggingEnabled = this.sdk.BP().isVerboseLoggingEnabled();
        String str = "<Enable verbose logging to see the GAID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        if (this.sdk.BV() != null) {
            if (isVerboseLoggingEnabled) {
                str = this.sdk.BU().DM().KR() + " (use this for test devices)";
            }
            CV = this.sdk.BV().CV();
            CU = this.sdk.BV().CU();
        } else {
            if (isVerboseLoggingEnabled) {
                str = this.sdk.BS().Di().KR() + " (use this for test devices)";
            }
            CV = this.sdk.BS().CV();
            CU = this.sdk.BS().CU();
        }
        com.applovin.impl.sdk.utils.n nVar = new com.applovin.impl.sdk.utils.n();
        nVar.Lo().dz("=====AppLovin SDK=====");
        nVar.dz("===SDK Versions===").e(IConstants.VERSION, AppLovinSdk.VERSION).e("Plugin Version", this.sdk.a(com.applovin.impl.sdk.c.b.aOD)).e("Ad Review Version", com.applovin.impl.sdk.f.getVersion()).e("OM SDK Version", this.sdk.Cp().getSdkVersion());
        nVar.dz("===Device Info===").e("OS", com.applovin.impl.sdk.utils.u.LB()).e(IronSourceConstants.TYPE_GAID, str).e("Model", CV.get("model")).e("Locale", CV.get("locale")).e("Emulator", CV.get("sim")).e("Tablet", CV.get("is_tablet"));
        nVar.dz("===App Info===").e("Application ID", CU.get("package_name")).e("Target SDK", CU.get("target_sdk")).e("ExoPlayer Version", Integer.valueOf(com.applovin.impl.sdk.utils.u.LC()));
        nVar.dz("===SDK Settings===").e("SDK Key", this.sdk.getSdkKey()).e("Mediation Provider", this.sdk.getMediationProvider()).e("TG", com.applovin.impl.sdk.utils.t.M(this.sdk)).e("AEI", this.sdk.a(com.applovin.impl.sdk.c.b.aKC)).e("MEI", this.sdk.a(com.applovin.impl.sdk.c.b.aKD)).e("Test Mode On", Boolean.valueOf(this.sdk.CE().isEnabled())).e("Verbose Logging On", Boolean.valueOf(isVerboseLoggingEnabled));
        nVar.dz("===Privacy States===\nPlease review AppLovin MAX documentation to be compliant with regional privacy policies.").dz(com.applovin.impl.privacy.a.A(rQ()));
        com.applovin.impl.privacy.a.c Cl = this.sdk.Cl();
        nVar.dz("===MAX Terms Flow===").e("Enabled", Boolean.valueOf(Cl.isEnabled()));
        if (Cl.isEnabled()) {
            nVar.e("Flow Type", Cl.zX() == d.a.TERMS ? "MAX Terms Flow" : "MAX Terms and Privacy Policy Flow");
        }
        nVar.e("Privacy Policy URI", Cl.getPrivacyPolicyUri()).e("Terms of Service URI", Cl.getTermsOfServiceUri());
        this.sdk.Cm();
        nVar.dz("===CMP (CONSENT MANAGEMENT PLATFORM)===").dz(this.sdk.Cm().uI());
        nVar.Lo();
        com.applovin.impl.sdk.x.D("AppLovinSdk", nVar.toString());
    }
}
