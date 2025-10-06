package com.bytedance.sdk.openadsdk.p221b;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.adexpress.p166d.C2177e;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2708e;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: WebviewTimeTrack.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.o */
/* loaded from: classes2.dex */
public class C2737o implements InterfaceC2708e {

    /* renamed from: a */
    private String f9729a;

    /* renamed from: b */
    private AbstractC2944q f9730b;

    /* renamed from: c */
    private Boolean f9731c;

    /* renamed from: d */
    private Boolean f9732d;

    /* renamed from: e */
    private Boolean f9733e;

    /* renamed from: f */
    private JSONObject f9734f;

    /* renamed from: g */
    private JSONArray f9735g;

    /* renamed from: h */
    private JSONArray f9736h;

    public C2737o(int i2, String str, AbstractC2944q abstractC2944q) {
        this.f9729a = "embeded_ad";
        this.f9731c = false;
        this.f9732d = false;
        this.f9733e = false;
        this.f9729a = str;
        this.f9730b = abstractC2944q;
        this.f9734f = new JSONObject();
        this.f9735g = new JSONArray();
        this.f9736h = new JSONArray();
        m14441a(this.f9734f, "webview_source", Integer.valueOf(i2));
    }

    protected C2737o() {
        this.f9729a = "embeded_ad";
        this.f9731c = false;
        this.f9732d = false;
        this.f9733e = false;
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2707d
    /* renamed from: a */
    public void mo14264a() {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.1
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(jSONObject, "render_sequence", Integer.valueOf(c2737o.f9730b.mo16425x()));
                C2737o.this.m14441a(jSONObject, "webview_count", Integer.valueOf(C2177e.m11596a().m11608d()));
                C2737o.this.m14441a(jSONObject, "available_cache_count", Integer.valueOf(C2177e.m11596a().m11606c()));
                C2737o c2737o2 = C2737o.this;
                c2737o2.m14441a(c2737o2.f9734f, "render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2707d
    /* renamed from: b */
    public void mo14266b() {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.12
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, "render_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2707d
    /* renamed from: a */
    public void mo14265a(final int i2, final String str) {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.20
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o.this.m14441a(jSONObject, "code", Integer.valueOf(i2));
                String str2 = str;
                if (str2 != null) {
                    C2737o.this.m14441a(jSONObject, NotificationCompat.CATEGORY_MESSAGE, str2);
                }
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, "render_error", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2705b
    /* renamed from: c */
    public void mo14256c() {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.21
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, "native_render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2706c
    /* renamed from: d */
    public void mo14259d() {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.22
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, "native_render_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2709f
    /* renamed from: e */
    public void mo14278e() {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.23
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o c2737o = C2737o.this;
                c2737o.m14442a(c2737o.f9734f, "webview_load_start", (Object) jSONObject, false);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2709f
    /* renamed from: f */
    public void mo14279f() {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.24
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, "webview_load_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2709f
    /* renamed from: a */
    public void mo14274a(final JSONObject jSONObject) {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.25
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                C2737o.this.m14441a(jSONObject2, "ts", Long.valueOf(System.currentTimeMillis()));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, "webview_load_error", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2706c
    /* renamed from: g */
    public void mo14260g() {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.26
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, "native_endcard_show", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2706c
    /* renamed from: h */
    public void mo14261h() {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.2
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, "native_endcard_close", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2706c
    /* renamed from: i */
    public void mo14262i() {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.3
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o.this.m14441a(jSONObject, "type", "native_enterBackground");
                C2737o c2737o = C2737o.this;
                c2737o.m14440a(c2737o.f9735g, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2706c
    /* renamed from: j */
    public void mo14263j() {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.4
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o.this.m14441a(jSONObject, "type", "native_enterForeground");
                C2737o c2737o = C2737o.this;
                c2737o.m14440a(c2737o.f9735g, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2709f
    /* renamed from: a */
    public void mo14273a(final String str, final long j2, final long j3, final int i2) {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.5
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str) || j3 < j2) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "start_ts", Long.valueOf(j2));
                C2737o.this.m14441a(jSONObject, "end_ts", Long.valueOf(j3));
                C2737o.this.m14441a(jSONObject, "intercept_type", Integer.valueOf(i2));
                C2737o.this.m14441a(jSONObject, "type", "intercept_html");
                C2737o.this.m14441a(jSONObject, "url", str);
                C2737o.this.m14441a(jSONObject, IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3 - j2));
                C2737o c2737o = C2737o.this;
                c2737o.m14440a(c2737o.f9736h, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2709f
    /* renamed from: b */
    public void mo14276b(final String str, final long j2, final long j3, final int i2) {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.6
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str) || j3 < j2) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "start_ts", Long.valueOf(j2));
                C2737o.this.m14441a(jSONObject, "end_ts", Long.valueOf(j3));
                C2737o.this.m14441a(jSONObject, "intercept_type", Integer.valueOf(i2));
                C2737o.this.m14441a(jSONObject, "type", "intercept_js");
                C2737o.this.m14441a(jSONObject, "url", str);
                C2737o.this.m14441a(jSONObject, IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3 - j2));
                C2737o c2737o = C2737o.this;
                c2737o.m14440a(c2737o.f9736h, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2709f
    /* renamed from: a */
    public void mo14272a(final String str) {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.7
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o.this.m14441a(jSONObject, "jsb", str);
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, "webview_jsb_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2709f
    /* renamed from: b */
    public void mo14275b(final String str) {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.8
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o.this.m14441a(jSONObject, "jsb", str);
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, "webview_jsb_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2709f
    /* renamed from: b */
    public void mo14277b(final JSONObject jSONObject) {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.9
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2;
                if (C2737o.this.f9734f == null || (jSONObject2 = jSONObject) == null) {
                    return;
                }
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    C2737o c2737o = C2737o.this;
                    c2737o.m14441a(c2737o.f9734f, next, jSONObject.opt(next));
                }
                C2737o.this.f9732d = true;
                C2737o.this.mo14270l();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2708e
    /* renamed from: k */
    public void mo14269k() {
        this.f9731c = true;
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2708e
    /* renamed from: a */
    public void mo14268a(boolean z) {
        this.f9733e = Boolean.valueOf(z);
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2708e
    /* renamed from: l */
    public void mo14270l() {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.10
            @Override // java.lang.Runnable
            public void run() {
                if (C2737o.this.m14448p()) {
                    if (C2737o.this.f9735g != null && C2737o.this.f9735g.length() != 0) {
                        try {
                            C2737o.this.f9734f.put("native_switchBackgroundAndForeground", C2737o.this.f9735g);
                        } catch (Exception unused) {
                        }
                    }
                    if (C2737o.this.f9736h != null && C2737o.this.f9736h.length() != 0) {
                        try {
                            C2737o.this.f9734f.put("intercept_source", C2737o.this.f9736h);
                        } catch (Exception unused2) {
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("webview_time_track", C2737o.this.f9734f);
                    } catch (JSONException e2) {
                        C2528l.m13483c("WebviewTimeTrack", "trySendTrackInfo json error", e2);
                    }
                    if (C2922h.m15900b().m15941q() && C2737o.this.f9734f != null) {
                        C2528l.m13477b("WebviewTimeTrack", C2737o.this.f9734f.toString());
                    }
                    C2703c.m14240b(C2737o.this.f9730b, C2737o.this.f9729a, "webview_time_track", jSONObject);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public boolean m14448p() {
        return this.f9733e.booleanValue() || (this.f9732d.booleanValue() && this.f9731c.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14442a(JSONObject jSONObject, String str, Object obj, boolean z) {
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
    /* renamed from: a */
    public void m14441a(JSONObject jSONObject, String str, Object obj) {
        m14442a(jSONObject, str, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14440a(JSONArray jSONArray, Object obj) {
        if (jSONArray == null || jSONArray.length() >= 10) {
            return;
        }
        try {
            jSONArray.put(obj);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2704a
    /* renamed from: c */
    public void mo14247c(final String str) {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.11
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2704a
    /* renamed from: b */
    public void mo14246b(final int i2, final String str) {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.13
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o.this.m14441a(jSONObject, "code", Integer.valueOf(i2));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2705b
    /* renamed from: m */
    public void mo14257m() {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.14
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, "native_render_end", jSONObject);
                long currentTimeMillis2 = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                C2737o.this.m14441a(jSONObject2, "ts", Long.valueOf(currentTimeMillis2));
                C2737o c2737o2 = C2737o.this;
                c2737o2.m14441a(c2737o2.f9734f, "render_success", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2705b
    /* renamed from: n */
    public void mo14258n() {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.15
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, "no_native_render", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2707d
    /* renamed from: o */
    public void mo14267o() {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.16
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, "render_failed", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2704a
    /* renamed from: d */
    public void mo14248d(final String str) {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.17
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2704a
    /* renamed from: e */
    public void mo14249e(final String str) {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.18
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2709f
    /* renamed from: a */
    public void mo14271a(final int i2) {
        C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.o.19
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C2737o.this.m14441a(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                C2737o.this.m14441a(jSONObject, "isWebViewCache", Integer.valueOf(i2));
                C2737o c2737o = C2737o.this;
                c2737o.m14441a(c2737o.f9734f, "before_webview_request", jSONObject);
            }
        });
    }
}
