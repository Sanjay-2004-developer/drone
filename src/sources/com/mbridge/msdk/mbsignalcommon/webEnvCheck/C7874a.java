package com.mbridge.msdk.mbsignalcommon.webEnvCheck;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;

/* compiled from: MBWebViewChecker.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.webEnvCheck.a */
/* loaded from: classes3.dex */
public final class C7874a {

    /* renamed from: a */
    private static volatile Boolean f21895a;

    /* renamed from: b */
    private static volatile Handler f21896b;

    /* renamed from: c */
    private static Boolean f21897c;

    /* renamed from: a */
    public static boolean m27063a(final Context context) {
        C7353e c7353e;
        try {
            c7353e = C7354f.m24384a().m24403g(C7535b.m25216d().m25239h());
        } catch (Exception unused) {
            c7353e = null;
        }
        if (c7353e != null) {
            f21897c = Boolean.valueOf(c7353e.m24352p());
        } else {
            f21897c = false;
        }
        Boolean bool = f21897c;
        if (bool == null || !bool.booleanValue()) {
            return true;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f21895a == null) {
                try {
                    f21895a = Boolean.valueOf(m27065c(context));
                } catch (Exception unused2) {
                    f21895a = false;
                }
            }
            if (f21895a == null) {
                f21895a = new Boolean(false);
            }
            return f21895a.booleanValue();
        }
        if (f21895a == null && f21896b == null) {
            f21896b = new Handler(Looper.getMainLooper());
            f21896b.post(new Runnable() { // from class: com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (C7874a.f21895a == null) {
                        try {
                            Boolean unused3 = C7874a.f21895a = Boolean.valueOf(C7874a.m27065c(context));
                        } catch (Exception unused4) {
                            Boolean unused5 = C7874a.f21895a = false;
                        }
                    }
                }
            });
        }
        if (f21895a == null) {
            return true;
        }
        return f21895a.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static boolean m27065c(Context context) {
        WebView webView;
        try {
            webView = new WebView(context);
        } catch (Exception unused) {
            webView = null;
        }
        if (webView == null) {
            return false;
        }
        try {
            webView.destroy();
            return true;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return true;
            }
            C7712aa.m26196b("MBWebViewChecker", "destroy webview error", e2);
            return true;
        }
    }
}
