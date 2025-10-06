package com.bytedance.sdk.openadsdk.b.a;

import androidx.core.app.NotificationCompat;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: GetAdEventMonitor.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public static AtomicInteger f4642a = new AtomicInteger(0);

    /* renamed from: b, reason: collision with root package name */
    public static AtomicInteger f4643b = new AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    public static AtomicInteger f4644c = new AtomicInteger(0);

    /* renamed from: d, reason: collision with root package name */
    public static AtomicInteger f4645d = new AtomicInteger(0);

    /* renamed from: e, reason: collision with root package name */
    public static AtomicInteger f4646e = new AtomicInteger(0);

    /* renamed from: f, reason: collision with root package name */
    public static AtomicInteger f4647f = new AtomicInteger(0);

    /* renamed from: g, reason: collision with root package name */
    public static AtomicInteger f4648g = new AtomicInteger(0);

    /* renamed from: h, reason: collision with root package name */
    public static AtomicInteger f4649h = new AtomicInteger(0);

    public static void a() {
        try {
            long a2 = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_get_ad", "get_ad_event_time_key", 0L);
            if (a2 > 0 && System.currentTimeMillis() - a2 >= 86400000) {
                b();
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
                return;
            }
            if (a2 <= 0 || a2 > System.currentTimeMillis()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
            }
            JSONObject jSONObject = new JSONObject(com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            f4642a.addAndGet(jSONObject.optInt("load_times"));
            f4643b.addAndGet(jSONObject.optInt("load_success"));
            f4644c.addAndGet(jSONObject.optInt("load_fail"));
            f4645d.addAndGet(jSONObject.optInt("load_success_and_parse_success"));
            f4646e.addAndGet(jSONObject.optInt("load_success_and_parse_fail"));
            f4647f.addAndGet(jSONObject.optInt("load_success_and_no_ad"));
            f4648g.addAndGet(jSONObject.optInt("load_fail_by_no_net"));
            f4649h.addAndGet(jSONObject.optInt("load_fail_by_io"));
        } catch (Throwable unused) {
        }
    }

    public static void b() {
        try {
            com.bytedance.sdk.openadsdk.j.b.a().a("pangle_sdk_get_ad_track", com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_get_ad");
        } catch (Throwable unused) {
        }
    }

    public static void c() {
        try {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_get_ad", "get_ad_event_key", d().toString());
        } catch (Throwable unused) {
        }
    }

    public static JSONObject d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("load_times", f4642a.get());
            jSONObject.put("load_success", f4643b.get());
            jSONObject.put("load_fail", f4644c.get());
            jSONObject.put("load_success_and_parse_success", f4645d.get());
            jSONObject.put("load_success_and_parse_fail", f4646e.get());
            jSONObject.put("load_success_and_no_ad", f4647f.get());
            jSONObject.put("load_fail_by_no_net", f4648g.get());
            jSONObject.put("load_fail_by_io", f4649h.get());
            return jSONObject;
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    public static void a(int i2, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str);
            com.bytedance.sdk.openadsdk.j.b.a().a("pangle_sdk_client_load_error", jSONObject);
        } catch (Throwable unused) {
        }
    }
}
