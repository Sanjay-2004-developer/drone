package com.applovin.impl.sdk.p100a;

import android.view.View;
import android.webkit.WebView;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.AdEvents;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.ErrorType;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.applovin.impl.sdk.a.b */
/* loaded from: classes.dex */
public abstract class AbstractC1680b {
    protected AdSession aIA;
    protected AdEvents aIB;
    protected final AppLovinAdBase aIy;
    protected boolean aIz;
    protected final C1820x logger;
    protected final C1760n sdk;
    protected final String tag;

    /* renamed from: II */
    protected abstract AdSessionConfiguration mo8429II();

    /* renamed from: a */
    protected void mo8435a(AdSession adSession) {
    }

    /* renamed from: h */
    protected abstract AdSessionContext mo8438h(WebView webView);

    public AbstractC1680b(AppLovinAdBase appLovinAdBase) {
        this.aIy = appLovinAdBase;
        this.sdk = appLovinAdBase.getSdk();
        this.logger = appLovinAdBase.getSdk().m9105BN();
        String str = "AdEventTracker:" + appLovinAdBase.getAdIdNumber();
        if (StringUtils.isValidString(appLovinAdBase.getDspName())) {
            str = str + ":" + appLovinAdBase.getDspName();
        }
        this.tag = str;
    }

    /* renamed from: IJ */
    public void m8430IJ() {
        m8439i(null);
    }

    /* renamed from: i */
    public void m8439i(final WebView webView) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.a.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1680b.this.m8428j(webView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public /* synthetic */ void m8428j(WebView webView) {
        AdSessionContext mo8438h;
        if (!this.aIy.isOpenMeasurementEnabled()) {
            if (C1820x.m10022Fn()) {
                this.logger.m10034g(this.tag, "Skip starting session - Open Measurement disabled");
                return;
            }
            return;
        }
        if (this.aIA != null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10035h(this.tag, "Attempting to start session again for ad: " + this.aIy);
                return;
            }
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Starting session");
        }
        AdSessionConfiguration mo8429II = mo8429II();
        if (mo8429II == null || (mo8438h = mo8438h(webView)) == null) {
            return;
        }
        try {
            AdSession createAdSession = AdSession.createAdSession(mo8429II, mo8438h);
            this.aIA = createAdSession;
            try {
                this.aIB = AdEvents.createAdEvents(createAdSession);
                mo8435a(this.aIA);
                this.aIA.start();
                this.aIz = true;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Session started");
                }
            } catch (Throwable th) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10032c(this.tag, "Failed to create ad events", th);
                }
            }
        } catch (Throwable th2) {
            if (C1820x.m10022Fn()) {
                this.logger.m10032c(this.tag, "Failed to create session", th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: IP */
    public /* synthetic */ void m8424IP() {
        this.aIB.loaded();
    }

    /* renamed from: IK */
    public void mo8431IK() {
        m8436b("track loaded", new Runnable() { // from class: com.applovin.impl.sdk.a.b$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1680b.this.m8424IP();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: IO */
    public /* synthetic */ void m8423IO() {
        this.aIB.impressionOccurred();
    }

    /* renamed from: IL */
    public void m8432IL() {
        m8436b("track impression event", new Runnable() { // from class: com.applovin.impl.sdk.a.b$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1680b.this.m8423IO();
            }
        });
    }

    /* renamed from: x */
    public void m8440x(View view) {
        m8434a(view, Collections.emptyList());
    }

    /* renamed from: a */
    public void m8434a(final View view, final List<C1682d> list) {
        m8436b("update main view: " + view, new Runnable() { // from class: com.applovin.impl.sdk.a.b$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1680b.this.m8425b(view, list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m8425b(View view, List list) {
        this.aIA.registerAdView(view);
        this.aIA.removeAllFriendlyObstructions();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1682d c1682d = (C1682d) it.next();
            if (c1682d.m8441IQ() != null) {
                try {
                    this.aIA.addFriendlyObstruction(c1682d.m8441IQ(), c1682d.m8442IR(), c1682d.m8443IS());
                } catch (Throwable th) {
                    if (C1820x.m10022Fn()) {
                        this.logger.m10032c(this.tag, "Failed to add friendly obstruction (" + c1682d + ")", th);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dk */
    public /* synthetic */ void m8427dk(String str) {
        this.aIA.error(ErrorType.VIDEO, str);
    }

    /* renamed from: dj */
    public void m8437dj(final String str) {
        m8436b("track error", new Runnable() { // from class: com.applovin.impl.sdk.a.b$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1680b.this.m8427dk(str);
            }
        });
    }

    /* renamed from: IM */
    public void m8433IM() {
        m8436b("stop session", new Runnable() { // from class: com.applovin.impl.sdk.a.b$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1680b.this.m8422IN();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: IN */
    public /* synthetic */ void m8422IN() {
        this.aIz = false;
        this.aIA.finish();
        this.aIA = null;
        this.aIB = null;
    }

    /* renamed from: b */
    protected void m8436b(final String str, final Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.a.b$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1680b.this.m8426d(str, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m8426d(String str, Runnable runnable) {
        try {
            if (this.aIz) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Running operation: " + str);
                }
                runnable.run();
            }
        } catch (Throwable th) {
            if (C1820x.m10022Fn()) {
                this.logger.m10032c(this.tag, "Failed to run operation: " + str, th);
            }
        }
    }
}
