package com.bytedance.sdk.openadsdk.p221b.p222a;

import com.bytedance.sdk.openadsdk.multipro.p277d.C3141a;
import com.bytedance.sdk.openadsdk.p264j.C3095b;

/* compiled from: ADEventMonitor.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.a.a */
/* loaded from: classes2.dex */
public class C2687a {

    /* renamed from: a */
    public static final C2688b f9424a = new C2688b(0);

    /* renamed from: b */
    public static final C2688b f9425b = new C2688b(1);

    /* renamed from: c */
    public static final C2688b f9426c = new C2688b(2);

    /* renamed from: d */
    public static final C2688b f9427d = new C2688b(0);

    /* renamed from: e */
    public static final C2688b f9428e = new C2688b(1);

    /* renamed from: f */
    public static final C2688b f9429f = new C2688b(2);

    /* renamed from: a */
    public static void m14124a(C2688b c2688b, boolean z, int i2, long j2) {
        try {
            c2688b.f9457g.getAndSet(true);
            if (z) {
                c2688b.f9451a.incrementAndGet();
                c2688b.f9453c.addAndGet(j2);
            } else {
                c2688b.f9452b.incrementAndGet();
                if (c2688b.f9456f.containsKey(Integer.valueOf(i2))) {
                    c2688b.f9456f.put(Integer.valueOf(i2), c2688b.f9456f.get(Integer.valueOf(i2)));
                } else {
                    c2688b.f9456f.put(Integer.valueOf(i2), 1);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m14123a(C2688b c2688b, boolean z) {
        try {
            c2688b.f9457g.getAndSet(true);
            if (z) {
                c2688b.f9451a.incrementAndGet();
            } else {
                c2688b.f9452b.incrementAndGet();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m14122a(C2688b c2688b) {
        try {
            c2688b.f9457g.getAndSet(true);
            c2688b.f9455e.incrementAndGet();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m14121a() {
        try {
            C2688b c2688b = f9424a;
            if (c2688b.f9457g.get()) {
                C3141a.m18106a("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", c2688b.m14153a().toString());
            }
            C2688b c2688b2 = f9425b;
            if (c2688b2.f9457g.get()) {
                C3141a.m18106a("tt_sdk_event_net_state", "tt_sdk_event_net_state", c2688b2.m14153a().toString());
            }
            C2688b c2688b3 = f9426c;
            if (c2688b3.f9457g.get()) {
                C3141a.m18106a("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", c2688b3.m14153a().toString());
            }
            C2688b c2688b4 = f9427d;
            if (c2688b4.f9457g.get()) {
                C3141a.m18106a("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", c2688b4.m14154b().toString());
            }
            C2688b c2688b5 = f9428e;
            if (c2688b5.f9457g.get()) {
                C3141a.m18106a("tt_sdk_event_db_state", "tt_sdk_event_db_state", c2688b5.m14154b().toString());
            }
            C2688b c2688b6 = f9429f;
            if (c2688b6.f9457g.get()) {
                C3141a.m18106a("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", c2688b6.m14154b().toString());
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static void m14125b() {
        try {
            C3095b.m17791b("net_upload_monitor", C3141a.m18112b("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", ""));
            C3141a.m18101a("tt_sdk_event_net_ad");
            C3095b.m17791b("net_upload_monitor", C3141a.m18112b("tt_sdk_event_net_state", "tt_sdk_event_net_state", ""));
            C3141a.m18101a("tt_sdk_event_net_state");
            C3095b.m17791b("net_upload_monitor", C3141a.m18112b("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", ""));
            C3141a.m18101a("tt_sdk_event_net_trail");
            C3095b.m17791b("db_upload_monitor", C3141a.m18112b("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", ""));
            C3141a.m18101a("tt_sdk_event_db_ad");
            C3095b.m17791b("db_upload_monitor", C3141a.m18112b("tt_sdk_event_db_state", "tt_sdk_event_db_state", ""));
            C3141a.m18101a("tt_sdk_event_db_state");
            C3095b.m17791b("db_upload_monitor", C3141a.m18112b("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", ""));
            C3141a.m18101a("tt_sdk_event_db_trail");
        } catch (Throwable unused) {
        }
    }
}
