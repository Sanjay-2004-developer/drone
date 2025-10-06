package com.ironsource.sdk.ISNAdView;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.sdk.Events.f;
import com.ironsource.sdk.Events.h;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private com.ironsource.sdk.ISNAdView.b f10889a;

    /* renamed from: c, reason: collision with root package name */
    private WebView f10891c;

    /* renamed from: d, reason: collision with root package name */
    private String f10892d;

    /* renamed from: e, reason: collision with root package name */
    private String f10893e = ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM;

    /* renamed from: f, reason: collision with root package name */
    private String[] f10894f = {"handleGetViewVisibility"};

    /* renamed from: g, reason: collision with root package name */
    private final String[] f10895g = {com.ironsource.sdk.ISNAdView.a.f10877h, com.ironsource.sdk.ISNAdView.a.f10878i, com.ironsource.sdk.ISNAdView.a.f10876g, "handleGetViewVisibility", com.ironsource.sdk.ISNAdView.a.f10879j};

    /* renamed from: b, reason: collision with root package name */
    private e f10890b = new e();

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10896a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10897b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f10898c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ JSONObject f10899d;

        a(String str, String str2, String str3, JSONObject jSONObject) {
            this.f10896a = str;
            this.f10897b = str2;
            this.f10898c = str3;
            this.f10899d = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!c.this.b(this.f10896a)) {
                    String str = "ISNAdViewLogic | handleMessageFromController | cannot handle command: " + this.f10896a;
                    Log.e(c.this.f10893e, str);
                    c.this.a(this.f10897b, str);
                    return;
                }
                if (this.f10896a.equalsIgnoreCase("handleGetViewVisibility")) {
                    c.this.e(this.f10898c);
                } else if (this.f10896a.equalsIgnoreCase(com.ironsource.sdk.ISNAdView.a.f10879j) || this.f10896a.equalsIgnoreCase(com.ironsource.sdk.ISNAdView.a.f10878i)) {
                    c.this.a(this.f10899d.getString("params"), this.f10898c, this.f10897b);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                String str2 = "ISNAdViewLogic | handleMessageFromController | Error while trying handle message: " + this.f10896a;
                Log.e(c.this.f10893e, str2);
                c.this.a(this.f10897b, str2);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10901a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10902b;

        b(String str, String str2) {
            this.f10901a = str;
            this.f10902b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.f10891c.evaluateJavascript(this.f10901a, null);
            } catch (Throwable unused) {
                Log.e(c.this.f10893e, "injectJavaScriptIntoWebView | Error while trying inject JS into external adUnit: " + this.f10902b + "Android API level: " + Build.VERSION.SDK_INT);
            }
        }
    }

    private String a(String str) {
        return String.format(com.ironsource.sdk.ISNAdView.a.u, str);
    }

    private JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("id", jSONObject.getString("id"));
            jSONObject2.put("data", this.f10890b.a());
        } catch (Exception e2) {
            Log.e(this.f10893e, "Error while trying execute method buildVisibilityMessageForAdUnit | params: " + jSONObject);
            e2.printStackTrace();
        }
        return jSONObject2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        for (String str2 : this.f10895g) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    private void d() {
        if (this.f10889a == null || this.f10890b == null) {
            return;
        }
        a(com.ironsource.sdk.ISNAdView.a.f10870a, a());
    }

    private void d(String str) {
        com.ironsource.environment.thread.b.f9009a.c(new b("javascript:try{" + str + "}catch(e){console.log(\"JS exception: \" + JSON.stringify(e));}", str));
    }

    private boolean h(String str) {
        for (String str2 : this.f10894f) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    private boolean i(String str) {
        return str.equalsIgnoreCase(Build.VERSION.SDK_INT <= 22 ? com.ironsource.sdk.ISNAdView.a.f10881l : com.ironsource.sdk.ISNAdView.a.f10880k);
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(com.ironsource.sdk.ISNAdView.a.f10888s, this.f10890b.a());
            jSONObject.put(com.ironsource.sdk.ISNAdView.a.f10885p, jSONObject2);
            jSONObject.put("adViewId", c());
            return jSONObject;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return new JSONObject();
        }
    }

    public void a(WebView webView) {
        this.f10891c = webView;
    }

    public void a(com.ironsource.sdk.ISNAdView.b bVar) {
        this.f10889a = bVar;
    }

    public void a(String str, int i2, boolean z) {
        this.f10890b.a(str, i2, z);
        if (i(str)) {
            d();
        }
    }

    public void a(String str, String str2) {
        com.ironsource.sdk.ISNAdView.b bVar = this.f10889a;
        if (bVar != null) {
            bVar.a(str, str2, this.f10892d);
        }
    }

    public void a(String str, String str2, String str3) throws JSONException {
        if (this.f10891c == null) {
            String str4 = "No external adUnit attached to ISNAdView while trying to send message: " + str;
            Log.e(this.f10893e, str4);
            this.f10889a.a(str3, str4, this.f10892d);
            return;
        }
        try {
            new JSONObject(str);
        } catch (JSONException unused) {
            str = "\"" + str + "\"";
        }
        d(a(str));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("adViewId", this.f10892d);
        a(str2, jSONObject);
    }

    public void a(String str, JSONObject jSONObject) {
        com.ironsource.sdk.ISNAdView.b bVar = this.f10889a;
        if (bVar != null) {
            bVar.a(str, jSONObject);
        }
    }

    void a(String str, JSONObject jSONObject, String str2, String str3) {
        if (this.f10889a == null) {
            f.a(h.t, new com.ironsource.sdk.Events.a().a(com.ironsource.sdk.constants.b.x, "mDelegate is null").a());
        } else {
            com.ironsource.environment.thread.b.f9009a.c(new a(str, str3, str2, jSONObject));
        }
    }

    public void a(JSONObject jSONObject, String str, String str2) throws JSONException {
        a(a(jSONObject).toString(), str, str2);
    }

    public void b() {
        this.f10889a = null;
        this.f10890b = null;
    }

    public String c() {
        return this.f10892d;
    }

    public void c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("method");
            if (TextUtils.isEmpty(optString) || !h(optString)) {
                a(jSONObject.optString(com.ironsource.sdk.ISNAdView.a.v, com.ironsource.sdk.ISNAdView.a.f10872c), jSONObject);
            } else if (optString.equalsIgnoreCase("handleGetViewVisibility")) {
                a(jSONObject, (String) null, (String) null);
            }
        } catch (JSONException e2) {
            Log.e(this.f10893e, "ISNAdViewLogic | receiveMessageFromExternal | Error while trying handle message: " + str);
            e2.printStackTrace();
        }
    }

    public void e() {
        if (this.f10889a == null || this.f10890b == null) {
            return;
        }
        a(com.ironsource.sdk.ISNAdView.a.f10871b, a());
    }

    public void e(String str) throws JSONException {
        JSONObject a2 = this.f10890b.a();
        a2.put("adViewId", this.f10892d);
        a(str, a2);
    }

    public void f(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adViewId", this.f10892d);
            a(str, jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void g(String str) {
        this.f10892d = str;
    }
}
