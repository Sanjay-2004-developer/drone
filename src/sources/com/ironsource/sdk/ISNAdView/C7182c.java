package com.ironsource.sdk.ISNAdView;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.environment.thread.C6911b;
import com.ironsource.sdk.Events.C7172a;
import com.ironsource.sdk.Events.C7177f;
import com.ironsource.sdk.Events.C7179h;
import com.ironsource.sdk.constants.C7199b;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.ISNAdView.c */
/* loaded from: classes3.dex */
public class C7182c {

    /* renamed from: a */
    private InterfaceC7181b f17218a;

    /* renamed from: c */
    private WebView f17220c;

    /* renamed from: d */
    private String f17221d;

    /* renamed from: e */
    private String f17222e = ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM;

    /* renamed from: f */
    private String[] f17223f = {"handleGetViewVisibility"};

    /* renamed from: g */
    private final String[] f17224g = {C7180a.f17200h, C7180a.f17201i, C7180a.f17199g, "handleGetViewVisibility", C7180a.f17202j};

    /* renamed from: b */
    private C7184e f17219b = new C7184e();

    /* renamed from: com.ironsource.sdk.ISNAdView.c$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f17225a;

        /* renamed from: b */
        final /* synthetic */ String f17226b;

        /* renamed from: c */
        final /* synthetic */ String f17227c;

        /* renamed from: d */
        final /* synthetic */ JSONObject f17228d;

        a(String str, String str2, String str3, JSONObject jSONObject) {
            this.f17225a = str;
            this.f17226b = str2;
            this.f17227c = str3;
            this.f17228d = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!C7182c.this.m22905b(this.f17225a)) {
                    String str = "ISNAdViewLogic | handleMessageFromController | cannot handle command: " + this.f17225a;
                    Log.e(C7182c.this.f17222e, str);
                    C7182c.this.m22914a(this.f17226b, str);
                    return;
                }
                if (this.f17225a.equalsIgnoreCase("handleGetViewVisibility")) {
                    C7182c.this.m22923e(this.f17227c);
                } else if (this.f17225a.equalsIgnoreCase(C7180a.f17202j) || this.f17225a.equalsIgnoreCase(C7180a.f17201i)) {
                    C7182c.this.m22915a(this.f17228d.getString("params"), this.f17227c, this.f17226b);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                String str2 = "ISNAdViewLogic | handleMessageFromController | Error while trying handle message: " + this.f17225a;
                Log.e(C7182c.this.f17222e, str2);
                C7182c.this.m22914a(this.f17226b, str2);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.ISNAdView.c$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f17230a;

        /* renamed from: b */
        final /* synthetic */ String f17231b;

        b(String str, String str2) {
            this.f17230a = str;
            this.f17231b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C7182c.this.f17220c.evaluateJavascript(this.f17230a, null);
            } catch (Throwable unused) {
                Log.e(C7182c.this.f17222e, "injectJavaScriptIntoWebView | Error while trying inject JS into external adUnit: " + this.f17231b + "Android API level: " + Build.VERSION.SDK_INT);
            }
        }
    }

    /* renamed from: a */
    private String m22901a(String str) {
        return String.format(C7180a.f17213u, str);
    }

    /* renamed from: a */
    private JSONObject m22902a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("id", jSONObject.getString("id"));
            jSONObject2.put("data", this.f17219b.m22929a());
        } catch (Exception e2) {
            Log.e(this.f17222e, "Error while trying execute method buildVisibilityMessageForAdUnit | params: " + jSONObject);
            e2.printStackTrace();
        }
        return jSONObject2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m22905b(String str) {
        for (String str2 : this.f17224g) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    private void m22906d() {
        if (this.f17218a == null || this.f17219b == null) {
            return;
        }
        m22916a(C7180a.f17193a, m22910a());
    }

    /* renamed from: d */
    private void m22907d(String str) {
        C6911b.f14902a.m20641c(new b("javascript:try{" + str + "}catch(e){console.log(\"JS exception: \" + JSON.stringify(e));}", str));
    }

    /* renamed from: h */
    private boolean m22908h(String str) {
        for (String str2 : this.f17223f) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    private boolean m22909i(String str) {
        return str.equalsIgnoreCase(Build.VERSION.SDK_INT <= 22 ? C7180a.f17204l : C7180a.f17203k);
    }

    /* renamed from: a */
    public JSONObject m22910a() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C7180a.f17211s, this.f17219b.m22929a());
            jSONObject.put(C7180a.f17208p, jSONObject2);
            jSONObject.put("adViewId", m22920c());
            return jSONObject;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return new JSONObject();
        }
    }

    /* renamed from: a */
    public void m22911a(WebView webView) {
        this.f17220c = webView;
    }

    /* renamed from: a */
    public void m22912a(InterfaceC7181b interfaceC7181b) {
        this.f17218a = interfaceC7181b;
    }

    /* renamed from: a */
    public void m22913a(String str, int i2, boolean z) {
        this.f17219b.m22930a(str, i2, z);
        if (m22909i(str)) {
            m22906d();
        }
    }

    /* renamed from: a */
    public void m22914a(String str, String str2) {
        InterfaceC7181b interfaceC7181b = this.f17218a;
        if (interfaceC7181b != null) {
            interfaceC7181b.mo22898a(str, str2, this.f17221d);
        }
    }

    /* renamed from: a */
    public void m22915a(String str, String str2, String str3) throws JSONException {
        if (this.f17220c == null) {
            String str4 = "No external adUnit attached to ISNAdView while trying to send message: " + str;
            Log.e(this.f17222e, str4);
            this.f17218a.mo22898a(str3, str4, this.f17221d);
            return;
        }
        try {
            new JSONObject(str);
        } catch (JSONException unused) {
            str = "\"" + str + "\"";
        }
        m22907d(m22901a(str));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("adViewId", this.f17221d);
        m22916a(str2, jSONObject);
    }

    /* renamed from: a */
    public void m22916a(String str, JSONObject jSONObject) {
        InterfaceC7181b interfaceC7181b = this.f17218a;
        if (interfaceC7181b != null) {
            interfaceC7181b.mo22899a(str, jSONObject);
        }
    }

    /* renamed from: a */
    void m22917a(String str, JSONObject jSONObject, String str2, String str3) {
        if (this.f17218a == null) {
            C7177f.m22891a(C7179h.f17184t, new C7172a().m22876a(C7199b.f17747x, "mDelegate is null").m22877a());
        } else {
            C6911b.f14902a.m20641c(new a(str, str3, str2, jSONObject));
        }
    }

    /* renamed from: a */
    public void m22918a(JSONObject jSONObject, String str, String str2) throws JSONException {
        m22915a(m22902a(jSONObject).toString(), str, str2);
    }

    /* renamed from: b */
    public void m22919b() {
        this.f17218a = null;
        this.f17219b = null;
    }

    /* renamed from: c */
    public String m22920c() {
        return this.f17221d;
    }

    /* renamed from: c */
    public void m22921c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("method");
            if (TextUtils.isEmpty(optString) || !m22908h(optString)) {
                m22916a(jSONObject.optString(C7180a.f17214v, C7180a.f17195c), jSONObject);
            } else if (optString.equalsIgnoreCase("handleGetViewVisibility")) {
                m22918a(jSONObject, (String) null, (String) null);
            }
        } catch (JSONException e2) {
            Log.e(this.f17222e, "ISNAdViewLogic | receiveMessageFromExternal | Error while trying handle message: " + str);
            e2.printStackTrace();
        }
    }

    /* renamed from: e */
    public void m22922e() {
        if (this.f17218a == null || this.f17219b == null) {
            return;
        }
        m22916a(C7180a.f17194b, m22910a());
    }

    /* renamed from: e */
    public void m22923e(String str) throws JSONException {
        JSONObject m22929a = this.f17219b.m22929a();
        m22929a.put("adViewId", this.f17221d);
        m22916a(str, m22929a);
    }

    /* renamed from: f */
    public void m22924f(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adViewId", this.f17221d);
            m22916a(str, jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: g */
    public void m22925g(String str) {
        this.f17221d = str;
    }
}
