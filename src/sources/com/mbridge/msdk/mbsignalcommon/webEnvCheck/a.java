package com.mbridge.msdk.mbsignalcommon.webEnvCheck;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.tools.aa;

/* compiled from: MBWebViewChecker.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile Boolean f14909a;

    /* renamed from: b, reason: collision with root package name */
    private static volatile Handler f14910b;

    /* renamed from: c, reason: collision with root package name */
    private static Boolean f14911c;

    public static boolean a(final Context context) {
        e eVar;
        try {
            eVar = f.a().g(b.d().h());
        } catch (Exception unused) {
            eVar = null;
        }
        if (eVar != null) {
            f14911c = Boolean.valueOf(eVar.p());
        } else {
            f14911c = false;
        }
        Boolean bool = f14911c;
        if (bool == null || !bool.booleanValue()) {
            return true;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f14909a == null) {
                try {
                    f14909a = Boolean.valueOf(c(context));
                } catch (Exception unused2) {
                    f14909a = false;
                }
            }
            if (f14909a == null) {
                f14909a = new Boolean(false);
            }
            return f14909a.booleanValue();
        }
        if (f14909a == null && f14910b == null) {
            f14910b = new Handler(Looper.getMainLooper());
            f14910b.post(new Runnable() { // from class: com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (a.f14909a == null) {
                        try {
                            Boolean unused3 = a.f14909a = Boolean.valueOf(a.c(context));
                        } catch (Exception unused4) {
                            Boolean unused5 = a.f14909a = false;
                        }
                    }
                }
            });
        }
        if (f14909a == null) {
            return true;
        }
        return f14909a.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(Context context) {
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
            aa.b("MBWebViewChecker", "destroy webview error", e2);
            return true;
        }
    }
}
