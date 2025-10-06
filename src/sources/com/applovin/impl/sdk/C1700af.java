package com.applovin.impl.sdk;

import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.p103c.C1712e;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.impl.sdk.af */
/* loaded from: classes.dex */
public class C1700af {
    private static WebView aFY;
    private static final Object aFZ = new Object();
    private static final AtomicBoolean aGa = new AtomicBoolean();

    /* renamed from: ta */
    private static String f5613ta;

    /* renamed from: z */
    public static void m8653z(C1760n c1760n) {
    }

    static {
        if (m8652Fz()) {
            f5613ta = (String) C1712e.m8727b(C1711d.aRP, "", C1760n.getApplicationContext());
            return;
        }
        f5613ta = "";
        C1712e.m8725a(C1711d.aRP, (Object) null, C1760n.getApplicationContext());
        C1712e.m8725a(C1711d.aRQ, (Object) null, C1760n.getApplicationContext());
    }

    /* renamed from: A */
    public static void m8648A(final C1760n c1760n) {
        if (m8652Fz() || aGa.getAndSet(true)) {
            return;
        }
        if (C1799h.m9649KV()) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.af$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1700af.m8650C(C1760n.this);
                }
            });
        } else {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.af$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    C1700af.m8649B(C1760n.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public static /* synthetic */ void m8650C(C1760n c1760n) {
        try {
            synchronized (aFZ) {
                f5613ta = WebSettings.getDefaultUserAgent(C1760n.getApplicationContext());
                C1712e.m8725a(C1711d.aRP, f5613ta, C1760n.getApplicationContext());
                C1712e.m8725a(C1711d.aRQ, Build.VERSION.RELEASE, C1760n.getApplicationContext());
            }
        } catch (Throwable th) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10032c("WebViewDataCollector", "Failed to collect user agent", th);
            }
            c1760n.m9156Cs().m9562d("WebViewDataCollector", "collectUserAgent", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public static /* synthetic */ void m8649B(C1760n c1760n) {
        try {
            m8653z(c1760n);
            synchronized (aFZ) {
                f5613ta = aFY.getSettings().getUserAgentString();
                C1712e.m8725a(C1711d.aRP, f5613ta, C1760n.getApplicationContext());
                C1712e.m8725a(C1711d.aRQ, Build.VERSION.RELEASE, C1760n.getApplicationContext());
            }
        } catch (Throwable th) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10032c("WebViewDataCollector", "Failed to collect user agent", th);
            }
            c1760n.m9156Cs().m9562d("WebViewDataCollector", "collectUserAgent", th);
        }
    }

    /* renamed from: Fy */
    public static String m8651Fy() {
        String str;
        synchronized (aFZ) {
            str = f5613ta;
        }
        return str;
    }

    /* renamed from: Fz */
    public static boolean m8652Fz() {
        boolean equals;
        synchronized (aFZ) {
            equals = Build.VERSION.RELEASE.equals((String) C1712e.m8727b(C1711d.aRQ, "", C1760n.getApplicationContext()));
        }
        return equals;
    }
}
