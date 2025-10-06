package com.bytedance.sdk.openadsdk.b;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: WebviewTimeTrack.java */
/* loaded from: classes2.dex */
public class o implements com.bytedance.sdk.openadsdk.b.c.e {

    /* renamed from: a, reason: collision with root package name */
    private String f4883a;

    /* renamed from: b, reason: collision with root package name */
    private q f4884b;

    /* renamed from: c, reason: collision with root package name */
    private Boolean f4885c;

    /* renamed from: d, reason: collision with root package name */
    private Boolean f4886d;

    /* renamed from: e, reason: collision with root package name */
    private Boolean f4887e;

    /* renamed from: f, reason: collision with root package name */
    private JSONObject f4888f;

    /* renamed from: g, reason: collision with root package name */
    private JSONArray f4889g;

    /* renamed from: h, reason: collision with root package name */
    private JSONArray f4890h;

    public o(int i2, String str, q qVar) {
        this.f4883a = "embeded_ad";
        this.f4885c = false;
        this.f4886d = false;
        this.f4887e = false;
        this.f4883a = str;
        this.f4884b = qVar;
        this.f4888f = new JSONObject();
        this.f4889g = new JSONArray();
        this.f4890h = new JSONArray();
        a(this.f4888f, "webview_source", Integer.valueOf(i2));
    }

    protected o() {
        this.f4883a = "embeded_ad";
        this.f4885c = false;
        this.f4886d = false;
        this.f4887e = false;
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.d
    public void a() {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.1
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o oVar = o.this;
                oVar.a(jSONObject, "render_sequence", Integer.valueOf(oVar.f4884b.x()));
                o.this.a(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.d.e.a().d()));
                o.this.a(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.d.e.a().c()));
                o oVar2 = o.this;
                oVar2.a(oVar2.f4888f, "render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.d
    public void b() {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.12
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o oVar = o.this;
                oVar.a(oVar.f4888f, "render_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.d
    public void a(final int i2, final String str) {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.20
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o.this.a(jSONObject, "code", Integer.valueOf(i2));
                String str2 = str;
                if (str2 != null) {
                    o.this.a(jSONObject, NotificationCompat.CATEGORY_MESSAGE, str2);
                }
                o oVar = o.this;
                oVar.a(oVar.f4888f, "render_error", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.b
    public void c() {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.21
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o oVar = o.this;
                oVar.a(oVar.f4888f, "native_render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.c
    public void d() {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.22
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o oVar = o.this;
                oVar.a(oVar.f4888f, "native_render_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.f
    public void e() {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.23
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o oVar = o.this;
                oVar.a(oVar.f4888f, "webview_load_start", (Object) jSONObject, false);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.f
    public void f() {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.24
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o oVar = o.this;
                oVar.a(oVar.f4888f, "webview_load_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.f
    public void a(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.25
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                o.this.a(jSONObject2, "ts", Long.valueOf(System.currentTimeMillis()));
                o oVar = o.this;
                oVar.a(oVar.f4888f, "webview_load_error", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.c
    public void g() {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.26
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o oVar = o.this;
                oVar.a(oVar.f4888f, "native_endcard_show", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.c
    public void h() {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.2
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o oVar = o.this;
                oVar.a(oVar.f4888f, "native_endcard_close", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.c
    public void i() {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.3
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o.this.a(jSONObject, "type", "native_enterBackground");
                o oVar = o.this;
                oVar.a(oVar.f4889g, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.c
    public void j() {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.4
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o.this.a(jSONObject, "type", "native_enterForeground");
                o oVar = o.this;
                oVar.a(oVar.f4889g, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.f
    public void a(final String str, final long j2, final long j3, final int i2) {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.5
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str) || j3 < j2) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "start_ts", Long.valueOf(j2));
                o.this.a(jSONObject, "end_ts", Long.valueOf(j3));
                o.this.a(jSONObject, "intercept_type", Integer.valueOf(i2));
                o.this.a(jSONObject, "type", "intercept_html");
                o.this.a(jSONObject, "url", str);
                o.this.a(jSONObject, IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3 - j2));
                o oVar = o.this;
                oVar.a(oVar.f4890h, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.f
    public void b(final String str, final long j2, final long j3, final int i2) {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.6
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str) || j3 < j2) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "start_ts", Long.valueOf(j2));
                o.this.a(jSONObject, "end_ts", Long.valueOf(j3));
                o.this.a(jSONObject, "intercept_type", Integer.valueOf(i2));
                o.this.a(jSONObject, "type", "intercept_js");
                o.this.a(jSONObject, "url", str);
                o.this.a(jSONObject, IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3 - j2));
                o oVar = o.this;
                oVar.a(oVar.f4890h, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.f
    public void a(final String str) {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.7
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o.this.a(jSONObject, "jsb", str);
                o oVar = o.this;
                oVar.a(oVar.f4888f, "webview_jsb_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.f
    public void b(final String str) {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.8
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o.this.a(jSONObject, "jsb", str);
                o oVar = o.this;
                oVar.a(oVar.f4888f, "webview_jsb_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.f
    public void b(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.9
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2;
                if (o.this.f4888f == null || (jSONObject2 = jSONObject) == null) {
                    return;
                }
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    o oVar = o.this;
                    oVar.a(oVar.f4888f, next, jSONObject.opt(next));
                }
                o.this.f4886d = true;
                o.this.l();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.e
    public void k() {
        this.f4885c = true;
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.e
    public void a(boolean z) {
        this.f4887e = Boolean.valueOf(z);
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.e
    public void l() {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.10
            @Override // java.lang.Runnable
            public void run() {
                if (o.this.p()) {
                    if (o.this.f4889g != null && o.this.f4889g.length() != 0) {
                        try {
                            o.this.f4888f.put("native_switchBackgroundAndForeground", o.this.f4889g);
                        } catch (Exception unused) {
                        }
                    }
                    if (o.this.f4890h != null && o.this.f4890h.length() != 0) {
                        try {
                            o.this.f4888f.put("intercept_source", o.this.f4890h);
                        } catch (Exception unused2) {
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("webview_time_track", o.this.f4888f);
                    } catch (JSONException e2) {
                        com.bytedance.sdk.component.utils.l.c("WebviewTimeTrack", "trySendTrackInfo json error", e2);
                    }
                    if (com.bytedance.sdk.openadsdk.core.h.b().q() && o.this.f4888f != null) {
                        com.bytedance.sdk.component.utils.l.b("WebviewTimeTrack", o.this.f4888f.toString());
                    }
                    c.b(o.this.f4884b, o.this.f4883a, "webview_time_track", jSONObject);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p() {
        return this.f4887e.booleanValue() || (this.f4886d.booleanValue() && this.f4885c.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, String str, Object obj, boolean z) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            try {
                if (jSONObject.has(str)) {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        jSONObject.put(str, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, String str, Object obj) {
        a(jSONObject, str, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONArray jSONArray, Object obj) {
        if (jSONArray == null || jSONArray.length() >= 10) {
            return;
        }
        try {
            jSONArray.put(obj);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.a
    public void c(final String str) {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.11
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o oVar = o.this;
                oVar.a(oVar.f4888f, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.a
    public void b(final int i2, final String str) {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.13
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o.this.a(jSONObject, "code", Integer.valueOf(i2));
                o oVar = o.this;
                oVar.a(oVar.f4888f, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.b
    public void m() {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.14
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o oVar = o.this;
                oVar.a(oVar.f4888f, "native_render_end", jSONObject);
                long currentTimeMillis2 = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                o.this.a(jSONObject2, "ts", Long.valueOf(currentTimeMillis2));
                o oVar2 = o.this;
                oVar2.a(oVar2.f4888f, "render_success", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.b
    public void n() {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.15
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o oVar = o.this;
                oVar.a(oVar.f4888f, "no_native_render", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.d
    public void o() {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.16
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o oVar = o.this;
                oVar.a(oVar.f4888f, "render_failed", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.a
    public void d(final String str) {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.17
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o oVar = o.this;
                oVar.a(oVar.f4888f, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.a
    public void e(final String str) {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.18
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o oVar = o.this;
                oVar.a(oVar.f4888f, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.b.c.f
    public void a(final int i2) {
        com.bytedance.sdk.component.utils.h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.19
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                o.this.a(jSONObject, "isWebViewCache", Integer.valueOf(i2));
                o oVar = o.this;
                oVar.a(oVar.f4888f, "before_webview_request", jSONObject);
            }
        });
    }
}
