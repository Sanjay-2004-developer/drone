package com.applovin.impl.privacy.cmp;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.privacy.cmp.C1666b;
import com.applovin.impl.privacy.p098a.C1649d;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinCmpService;
import com.applovin.sdk.AppLovinSdkUtils;

/* loaded from: classes.dex */
public class CmpServiceImpl implements C1666b.a, AppLovinCmpService {
    private final C1665a axw;
    private C1666b axx = m8355zR();
    private InterfaceC1663a axy;
    private InterfaceC1664b axz;
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$a */
    public interface InterfaceC1663a {
        /* renamed from: c */
        void mo8315c(AppLovinCmpError appLovinCmpError);
    }

    /* renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$b */
    public interface InterfaceC1664b {
        /* renamed from: d */
        void mo8316d(AppLovinCmpError appLovinCmpError);
    }

    public String toString() {
        return "[CmpService]";
    }

    public CmpServiceImpl(C1760n c1760n) {
        this.sdk = c1760n;
        this.axw = new C1665a(c1760n.m9149Cl().getDebugUserGeography());
    }

    @Override // com.applovin.sdk.AppLovinCmpService
    public void showCmpForExistingUser(final Activity activity, final AppLovinCmpService.OnCompletedListener onCompletedListener) {
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("AppLovinCmpService", "showCmpForExistingUser(activity=" + activity + ", completedListener=" + onCompletedListener + ")");
        }
        if (!hasSupportedCmp()) {
            onCompletedListener.onCompleted(new CmpErrorImpl(AppLovinCmpError.Code.INTEGRATION_ERROR, "A supported CMP is not integrated"));
        } else {
            m8356zS();
            loadCmp(activity, new InterfaceC1663a() { // from class: com.applovin.impl.privacy.cmp.CmpServiceImpl.1
                @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.InterfaceC1663a
                /* renamed from: c */
                public void mo8315c(AppLovinCmpError appLovinCmpError) {
                    if (appLovinCmpError != null) {
                        onCompletedListener.onCompleted(appLovinCmpError);
                    } else {
                        CmpServiceImpl.this.showCmp(activity, new InterfaceC1664b() { // from class: com.applovin.impl.privacy.cmp.CmpServiceImpl.1.1
                            @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.InterfaceC1664b
                            /* renamed from: d */
                            public void mo8316d(AppLovinCmpError appLovinCmpError2) {
                                onCompletedListener.onCompleted(appLovinCmpError2);
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // com.applovin.sdk.AppLovinCmpService
    public boolean hasSupportedCmp() {
        return this.axx != null;
    }

    public void loadCmp(final Activity activity, InterfaceC1663a interfaceC1663a) {
        if (!hasSupportedCmp()) {
            interfaceC1663a.mo8315c(new CmpErrorImpl(AppLovinCmpError.Code.INTEGRATION_ERROR, "A supported CMP is not integrated"));
            return;
        }
        this.axy = interfaceC1663a;
        Runnable runnable = new Runnable() { // from class: com.applovin.impl.privacy.cmp.CmpServiceImpl.2
            @Override // java.lang.Runnable
            public void run() {
                CmpServiceImpl.this.axx.m8365a(activity, CmpServiceImpl.this.axw, CmpServiceImpl.this);
            }
        };
        if (this.axx.m8368zU()) {
            AppLovinSdkUtils.runOnUiThread(runnable);
        } else {
            runnable.run();
        }
    }

    public void showCmp(final Activity activity, InterfaceC1664b interfaceC1664b) {
        Runnable runnable = new Runnable() { // from class: com.applovin.impl.privacy.cmp.CmpServiceImpl.3
            @Override // java.lang.Runnable
            public void run() {
                CmpServiceImpl.this.axx.m8366b(activity, CmpServiceImpl.this.axw, CmpServiceImpl.this);
            }
        };
        this.axz = interfaceC1664b;
        if (this.axx.m8369zV()) {
            AppLovinSdkUtils.runOnUiThread(runnable);
        } else {
            runnable.run();
        }
    }

    @Override // com.applovin.impl.privacy.cmp.C1666b.a
    public void onFlowLoaded(Bundle bundle) {
        m8352a((AppLovinCmpError) null);
    }

    @Override // com.applovin.impl.privacy.cmp.C1666b.a
    public void onFlowLoadFailed(CmpErrorImpl cmpErrorImpl) {
        m8352a(cmpErrorImpl);
        m8357zT();
    }

    @Override // com.applovin.impl.privacy.cmp.C1666b.a
    public void onFlowShowFailed(CmpErrorImpl cmpErrorImpl) {
        m8354b(cmpErrorImpl);
        m8357zT();
    }

    @Override // com.applovin.impl.privacy.cmp.C1666b.a
    public void onFlowHidden(Bundle bundle) {
        m8354b((AppLovinCmpError) null);
        m8357zT();
    }

    /* renamed from: a */
    private void m8352a(AppLovinCmpError appLovinCmpError) {
        InterfaceC1663a interfaceC1663a = this.axy;
        if (interfaceC1663a == null) {
            return;
        }
        interfaceC1663a.mo8315c(appLovinCmpError);
        this.axy = null;
    }

    /* renamed from: b */
    private void m8354b(AppLovinCmpError appLovinCmpError) {
        InterfaceC1664b interfaceC1664b = this.axz;
        if (interfaceC1664b == null) {
            return;
        }
        interfaceC1664b.mo8316d(appLovinCmpError);
        this.axz = null;
    }

    /* renamed from: zR */
    private C1666b m8355zR() {
        if (AbstractC1812u.m9959dE("com.google.android.ump.ConsentForm")) {
            return new C1666b(this.sdk);
        }
        if (!this.sdk.m9149Cl().isEnabled() || this.sdk.m9149Cl().m8275zX() != C1649d.a.UNIFIED) {
            return null;
        }
        C1820x.m10024H("AppLovinSdk", "Could not load Google UMP. Please add the Google User Messaging Platform SDK into your application. Instructions can be found here: https://dash.applovin.com/documentation/mediation/android/getting-started/terms-and-privacy-policy-flow#enabling-google-ump");
        return null;
    }

    /* renamed from: zS */
    private void m8356zS() {
        if (hasSupportedCmp()) {
            this.axx.m8367zS();
        }
    }

    /* renamed from: zT */
    private void m8357zT() {
        C1666b c1666b = this.axx;
        if (c1666b == null) {
            return;
        }
        c1666b.destroy();
    }
}
