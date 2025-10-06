package com.bytedance.sdk.openadsdk.p221b.p222a;

import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.multipro.p277d.C3141a;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: GetAdEventMonitor.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.a.f */
/* loaded from: classes2.dex */
public class C2692f {

    /* renamed from: a */
    public static AtomicInteger f9467a = new AtomicInteger(0);

    /* renamed from: b */
    public static AtomicInteger f9468b = new AtomicInteger(0);

    /* renamed from: c */
    public static AtomicInteger f9469c = new AtomicInteger(0);

    /* renamed from: d */
    public static AtomicInteger f9470d = new AtomicInteger(0);

    /* renamed from: e */
    public static AtomicInteger f9471e = new AtomicInteger(0);

    /* renamed from: f */
    public static AtomicInteger f9472f = new AtomicInteger(0);

    /* renamed from: g */
    public static AtomicInteger f9473g = new AtomicInteger(0);

    /* renamed from: h */
    public static AtomicInteger f9474h = new AtomicInteger(0);

    /* renamed from: a */
    public static void m14181a() {
        try {
            long m18098a = C3141a.m18098a("tt_sdk_event_get_ad", "get_ad_event_time_key", 0L);
            if (m18098a > 0 && System.currentTimeMillis() - m18098a >= 86400000) {
                m14183b();
                C3141a.m18105a("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
                return;
            }
            if (m18098a <= 0 || m18098a > System.currentTimeMillis()) {
                C3141a.m18105a("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
            }
            JSONObject jSONObject = new JSONObject(C3141a.m18112b("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            f9467a.addAndGet(jSONObject.optInt("load_times"));
            f9468b.addAndGet(jSONObject.optInt("load_success"));
            f9469c.addAndGet(jSONObject.optInt("load_fail"));
            f9470d.addAndGet(jSONObject.optInt("load_success_and_parse_success"));
            f9471e.addAndGet(jSONObject.optInt("load_success_and_parse_fail"));
            f9472f.addAndGet(jSONObject.optInt("load_success_and_no_ad"));
            f9473g.addAndGet(jSONObject.optInt("load_fail_by_no_net"));
            f9474h.addAndGet(jSONObject.optInt("load_fail_by_io"));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static void m14183b() {
        try {
            C3095b.m17787a().m17798a("pangle_sdk_get_ad_track", C3141a.m18112b("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            C3141a.m18101a("tt_sdk_event_get_ad");
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public static void m14184c() {
        try {
            C3141a.m18106a("tt_sdk_event_get_ad", "get_ad_event_key", m14185d().toString());
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    public static JSONObject m14185d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("load_times", f9467a.get());
            jSONObject.put("load_success", f9468b.get());
            jSONObject.put("load_fail", f9469c.get());
            jSONObject.put("load_success_and_parse_success", f9470d.get());
            jSONObject.put("load_success_and_parse_fail", f9471e.get());
            jSONObject.put("load_success_and_no_ad", f9472f.get());
            jSONObject.put("load_fail_by_no_net", f9473g.get());
            jSONObject.put("load_fail_by_io", f9474h.get());
            return jSONObject;
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /* renamed from: a */
    public static void m14182a(int i2, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str);
            C3095b.m17787a().m17799a("pangle_sdk_client_load_error", jSONObject);
        } catch (Throwable unused) {
        }
    }
}
