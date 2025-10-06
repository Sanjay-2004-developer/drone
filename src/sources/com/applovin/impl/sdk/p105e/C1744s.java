package com.applovin.impl.sdk.p105e;

import android.net.Uri;
import android.webkit.WebView;
import com.applovin.impl.adview.C1498d;
import com.applovin.impl.adview.C1499e;
import com.applovin.impl.mediation.C1640h;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.C1690a;
import com.applovin.impl.sdk.p101ad.EnumC1691b;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.e.s */
/* loaded from: classes.dex */
public class C1744s extends AbstractRunnableC1729d implements C1640h.a {
    private C1498d aUR;
    private AppLovinAdLoadListener agz;
    private final C1690a ahO;

    public C1744s(JSONObject jSONObject, JSONObject jSONObject2, EnumC1691b enumC1691b, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
        super("TaskProcessJavaScriptTagAd", c1760n);
        this.ahO = new C1690a(jSONObject, jSONObject2, enumC1691b, c1760n);
        this.agz = appLovinAdLoadListener;
        c1760n.m9129CA().m8218a(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Rendering AppLovin ad #" + this.ahO.getAdIdNumber());
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.e.s$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1744s.this.m8941zJ();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zJ */
    public /* synthetic */ void m8941zJ() {
        try {
            C1498d c1498d = new C1498d(new a(this.sdk), this.sdk, m8835rQ());
            this.aUR = c1498d;
            c1498d.loadDataWithBaseURL(this.ahO.m8608Hn(), this.ahO.m8508FB(), "text/html", null, "");
        } catch (Throwable th) {
            this.sdk.m9129CA().m8219b(this);
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10032c(this.tag, "Failed to initialize WebView", th);
            }
            AppLovinAdLoadListener appLovinAdLoadListener = this.agz;
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.failedToReceiveAd(-1);
                this.agz = null;
            }
        }
    }

    @Override // com.applovin.impl.mediation.C1640h.a
    /* renamed from: f */
    public void mo8221f(AbstractC1561a abstractC1561a) {
        if (abstractC1561a.m7406xA().equalsIgnoreCase(this.ahO.m8548GB())) {
            this.sdk.m9129CA().m8219b(this);
            AppLovinAdLoadListener appLovinAdLoadListener = this.agz;
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.adReceived(this.ahO);
                this.agz = null;
            }
        }
    }

    /* renamed from: com.applovin.impl.sdk.e.s$a */
    private class a extends C1499e {
        private a(C1760n c1760n) {
            super(null, c1760n);
        }

        @Override // com.applovin.impl.adview.C1499e
        /* renamed from: e */
        protected boolean mo7009e(WebView webView, String str) {
            C1820x c1820x = C1744s.this.logger;
            if (C1820x.m10022Fn()) {
                C1744s.this.logger.m10034g(C1744s.this.tag, "Processing click on ad URL \"" + str + "\"");
            }
            if (str == null || !(webView instanceof C1498d)) {
                return true;
            }
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            String host = parse.getHost();
            if (!m8942b(scheme, C1709b.aMK)) {
                return true;
            }
            if (m8942b(host, C1709b.aML)) {
                C1820x c1820x2 = C1744s.this.logger;
                if (C1820x.m10022Fn()) {
                    C1744s.this.logger.m10033f(C1744s.this.tag, "Ad load succeeded");
                }
                if (C1744s.this.agz == null) {
                    return true;
                }
                C1744s.this.agz.adReceived(C1744s.this.ahO);
                C1744s.this.agz = null;
                return true;
            }
            if (m8942b(host, C1709b.aMM)) {
                C1820x c1820x3 = C1744s.this.logger;
                if (C1820x.m10022Fn()) {
                    C1744s.this.logger.m10033f(C1744s.this.tag, "Ad load failed");
                }
                if (C1744s.this.agz == null) {
                    return true;
                }
                C1744s.this.agz.failedToReceiveAd(204);
                C1744s.this.agz = null;
                return true;
            }
            C1820x c1820x4 = C1744s.this.logger;
            if (!C1820x.m10022Fn()) {
                return true;
            }
            C1744s.this.logger.m10036i(C1744s.this.tag, "Unrecognized webview event");
            return true;
        }

        /* renamed from: b */
        private boolean m8942b(String str, C1709b<String> c1709b) {
            Iterator<String> it = C1744s.this.sdk.m9178b(c1709b).iterator();
            while (it.hasNext()) {
                if (it.next().equalsIgnoreCase(str)) {
                    return true;
                }
            }
            return false;
        }
    }
}
