package com.bytedance.sdk.openadsdk.b.a;

/* compiled from: ADEventMonitor.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final b f4599a = new b(0);

    /* renamed from: b, reason: collision with root package name */
    public static final b f4600b = new b(1);

    /* renamed from: c, reason: collision with root package name */
    public static final b f4601c = new b(2);

    /* renamed from: d, reason: collision with root package name */
    public static final b f4602d = new b(0);

    /* renamed from: e, reason: collision with root package name */
    public static final b f4603e = new b(1);

    /* renamed from: f, reason: collision with root package name */
    public static final b f4604f = new b(2);

    public static void a(b bVar, boolean z, int i2, long j2) {
        try {
            bVar.f4632g.getAndSet(true);
            if (z) {
                bVar.f4626a.incrementAndGet();
                bVar.f4628c.addAndGet(j2);
            } else {
                bVar.f4627b.incrementAndGet();
                if (bVar.f4631f.containsKey(Integer.valueOf(i2))) {
                    bVar.f4631f.put(Integer.valueOf(i2), bVar.f4631f.get(Integer.valueOf(i2)));
                } else {
                    bVar.f4631f.put(Integer.valueOf(i2), 1);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(b bVar, boolean z) {
        try {
            bVar.f4632g.getAndSet(true);
            if (z) {
                bVar.f4626a.incrementAndGet();
            } else {
                bVar.f4627b.incrementAndGet();
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(b bVar) {
        try {
            bVar.f4632g.getAndSet(true);
            bVar.f4630e.incrementAndGet();
        } catch (Throwable unused) {
        }
    }

    public static void a() {
        try {
            b bVar = f4599a;
            if (bVar.f4632g.get()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", bVar.a().toString());
            }
            b bVar2 = f4600b;
            if (bVar2.f4632g.get()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_net_state", "tt_sdk_event_net_state", bVar2.a().toString());
            }
            b bVar3 = f4601c;
            if (bVar3.f4632g.get()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", bVar3.a().toString());
            }
            b bVar4 = f4602d;
            if (bVar4.f4632g.get()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", bVar4.b().toString());
            }
            b bVar5 = f4603e;
            if (bVar5.f4632g.get()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_db_state", "tt_sdk_event_db_state", bVar5.b().toString());
            }
            b bVar6 = f4604f;
            if (bVar6.f4632g.get()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", bVar6.b().toString());
            }
        } catch (Throwable unused) {
        }
    }

    public static void b() {
        try {
            com.bytedance.sdk.openadsdk.j.b.b("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", ""));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_net_ad");
            com.bytedance.sdk.openadsdk.j.b.b("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_event_net_state", "tt_sdk_event_net_state", ""));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_net_state");
            com.bytedance.sdk.openadsdk.j.b.b("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", ""));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_net_trail");
            com.bytedance.sdk.openadsdk.j.b.b("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", ""));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_db_ad");
            com.bytedance.sdk.openadsdk.j.b.b("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_event_db_state", "tt_sdk_event_db_state", ""));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_db_state");
            com.bytedance.sdk.openadsdk.j.b.b("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", ""));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_event_db_trail");
        } catch (Throwable unused) {
        }
    }
}
