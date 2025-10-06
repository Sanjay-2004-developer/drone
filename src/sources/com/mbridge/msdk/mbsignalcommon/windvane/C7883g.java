package com.mbridge.msdk.mbsignalcommon.windvane;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.mbridge.msdk.mbsignalcommon.base.C7865e;
import org.json.JSONObject;

/* compiled from: WindVaneCallJs.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.windvane.g */
/* loaded from: classes3.dex */
public final class C7883g {

    /* renamed from: a */
    private static C7883g f21941a = new C7883g();

    private C7883g() {
    }

    /* renamed from: a */
    public static C7883g m27078a() {
        return f21941a;
    }

    /* renamed from: a */
    public final void m27082a(Object obj, String str, String str2) {
        String format;
        if (obj instanceof C7877a) {
            C7877a c7877a = (C7877a) obj;
            if (TextUtils.isEmpty(str2)) {
                format = String.format("javascript:window.WindVane.fireEvent('%s', '');", str);
            } else {
                format = String.format("javascript:window.WindVane.fireEvent('%s','%s');", str, C7886j.m27086c(str2));
            }
            if (c7877a.f21918a == null || c7877a.f21918a.isDestoryed()) {
                return;
            }
            try {
                c7877a.f21918a.loadUrl(format);
            } catch (Exception e2) {
                e2.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final void m27080a(WebView webView, String str, String str2) {
        String format;
        if (TextUtils.isEmpty(str2)) {
            format = String.format("javascript:window.WindVane.fireEvent('%s', '');", str);
        } else {
            format = String.format("javascript:window.WindVane.fireEvent('%s','%s');", str, C7886j.m27086c(str2));
        }
        if (webView != null) {
            if ((webView instanceof WindVaneWebView) && ((WindVaneWebView) webView).isDestoryed()) {
                return;
            }
            try {
                webView.loadUrl(format);
            } catch (Exception e2) {
                e2.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final void m27081a(Object obj, String str) {
        if (obj instanceof C7877a) {
            C7877a c7877a = (C7877a) obj;
            String format = TextUtils.isEmpty(str) ? String.format("javascript:window.WindVane.onSuccess(%s,'');", c7877a.f21924g) : String.format("javascript:window.WindVane.onSuccess(%s,'%s');", c7877a.f21924g, C7886j.m27086c(str));
            if (c7877a.f21918a == null || c7877a.f21918a.isDestoryed()) {
                return;
            }
            try {
                c7877a.f21918a.loadUrl(format);
            } catch (Exception e2) {
                e2.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public final void m27083b(Object obj, String str) {
        if (obj instanceof C7877a) {
            C7877a c7877a = (C7877a) obj;
            if (TextUtils.isEmpty(str)) {
                String.format("javascript:window.WindVane.onFailure(%s,'');", c7877a.f21924g);
            } else {
                str = C7886j.m27086c(str);
            }
            String format = String.format("javascript:window.WindVane.onFailure(%s,'%s');", c7877a.f21924g, str);
            if (c7877a.f21918a == null || c7877a.f21918a.isDestoryed()) {
                return;
            }
            try {
                c7877a.f21918a.loadUrl(format);
            } catch (Exception e2) {
                e2.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final void m27079a(WebView webView) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("api_version", "1.0.0");
            f21941a.m27080a(webView, C7865e.f21870j, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception unused) {
            f21941a.m27080a(webView, C7865e.f21870j, "");
        } catch (Throwable unused2) {
            f21941a.m27080a(webView, C7865e.f21870j, "");
        }
    }
}
