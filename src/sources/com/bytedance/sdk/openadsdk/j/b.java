package com.bytedance.sdk.openadsdk.j;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.j;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.j.a.c;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.File;
import org.json.JSONObject;

/* compiled from: StatsLogManager.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static volatile b f7327a;

    private boolean d(com.bytedance.sdk.openadsdk.j.a.b bVar) {
        return bVar == null;
    }

    private b() {
    }

    public static b a() {
        if (f7327a == null) {
            synchronized (b.class) {
                if (f7327a == null) {
                    f7327a = new b();
                }
            }
        }
        return f7327a;
    }

    public void a(final com.bytedance.sdk.openadsdk.j.a.b bVar) {
        if (d(bVar)) {
            return;
        }
        bVar.a("express_ad_render");
        o.e().a(new a() { // from class: com.bytedance.sdk.openadsdk.j.b.8
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                return bVar;
            }
        });
    }

    public void b(final com.bytedance.sdk.openadsdk.j.a.b bVar) {
        if (d(bVar)) {
            return;
        }
        bVar.a("tpl_update_fail");
        o.e().a(new a() { // from class: com.bytedance.sdk.openadsdk.j.b.9
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                return bVar;
            }
        });
    }

    public void c(final com.bytedance.sdk.openadsdk.j.a.b bVar) {
        if (d(bVar)) {
            return;
        }
        bVar.a("show_backup_endcard");
        o.e().a(new a() { // from class: com.bytedance.sdk.openadsdk.j.b.10
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                return bVar;
            }
        });
    }

    public void a(final String str) {
        a("click_playable_test_tool", false, new a() { // from class: com.bytedance.sdk.openadsdk.j.b.11
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("click_playable_test_tool").b(jSONObject.toString());
            }
        });
    }

    public void b(final String str) {
        a("close_playable_test_tool", false, new a() { // from class: com.bytedance.sdk.openadsdk.j.b.12
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("close_playable_test_tool").b(jSONObject.toString());
            }
        });
    }

    public void a(final String str, final int i2, final String str2) {
        a("use_playable_test_tool_error", false, new a() { // from class: com.bytedance.sdk.openadsdk.j.b.13
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                    jSONObject.put("error_code", i2);
                    jSONObject.put("error_message", str2);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("use_playable_test_tool_error").b(jSONObject.toString());
            }
        });
    }

    public void a(final long j2, final long j3) {
        final long j4 = j3 - j2;
        a("general_label", false, new a() { // from class: com.bytedance.sdk.openadsdk.j.b.14
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                int i2 = !l.f6237b.get() ? 1 : 0;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("starttime", j2);
                    jSONObject.put("endtime", j3);
                    jSONObject.put("start_type", i2);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("general_label").h(String.valueOf(j4)).b(jSONObject.toString());
            }
        });
    }

    public void a(final String str, final JSONObject jSONObject) {
        if (str == null || jSONObject == null) {
            return;
        }
        a(str, false, new a() { // from class: com.bytedance.sdk.openadsdk.j.b.15
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                return com.bytedance.sdk.openadsdk.j.a.b.b().a(str).b(jSONObject.toString());
            }
        });
    }

    public void a(final String str, final String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        a(str, false, new a() { // from class: com.bytedance.sdk.openadsdk.j.b.1
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                return com.bytedance.sdk.openadsdk.j.a.b.b().a(str).b(str2);
            }
        });
    }

    public void b() {
        a("blind_mode_status", true, new a() { // from class: com.bytedance.sdk.openadsdk.j.b.2
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("blind_mode_status");
            }
        });
    }

    public void a(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Object opt = jSONObject.opt("device_ad_mediation_platform");
        if (!(opt instanceof String) || TextUtils.isEmpty((String) opt)) {
            return;
        }
        a("ad_revenue", true, new a() { // from class: com.bytedance.sdk.openadsdk.j.b.3
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                try {
                    jSONObject.put(NotificationCompat.CATEGORY_EVENT, 272);
                    jSONObject.put("uuid", j.c(o.a()));
                    String str = "";
                    try {
                        if (j.a(o.a()) != null) {
                            str = j.a(o.a());
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.l.b("StatsLogManager", th.getMessage());
                    }
                    jSONObject.put("device_id", str);
                    jSONObject.put("platform", DtbConstants.NATIVE_OS_NAME);
                    jSONObject.put("partner", "PangleSDK");
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.l.b("StatsLogManager", th2.getMessage());
                }
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("ad_revenue").b(jSONObject.toString());
            }
        });
    }

    public static void c() {
        a("disk_log", false, new a() { // from class: com.bytedance.sdk.openadsdk.j.b.4
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                File file = new File(CacheDirFactory.getRootDir());
                long j2 = 0;
                if (file.exists() && file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        long a2 = b.a(file2);
                        j2 += a2;
                        jSONObject.put(file2.getName(), a2);
                    }
                }
                if (j2 < 524288000) {
                    return null;
                }
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("disk_log").b(jSONObject.toString());
            }
        });
    }

    public static long a(File file) {
        if (file.isFile()) {
            return file.length();
        }
        long j2 = 0;
        for (File file2 : file.listFiles()) {
            j2 += a(file2);
        }
        return j2;
    }

    public static void b(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                final com.bytedance.sdk.openadsdk.j.a.b b2 = com.bytedance.sdk.openadsdk.j.a.b.b().a(str).b(str2);
                o.e().a(new a() { // from class: com.bytedance.sdk.openadsdk.j.b.5
                    @Override // com.bytedance.sdk.openadsdk.j.a
                    public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                        return com.bytedance.sdk.openadsdk.j.a.b.this;
                    }
                }, false);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("StatsLogManager", th.getMessage());
        }
    }

    public static void a(String str, boolean z, a aVar) {
        int b2 = com.bytedance.sdk.openadsdk.core.settings.o.aj().b(str);
        com.bytedance.sdk.component.utils.l.b("StatsLogManager", "type=", str, "  ", Integer.valueOf(b2));
        if (TextUtils.isEmpty(str) || b2 == 0 || aVar == null) {
            return;
        }
        boolean z2 = b2 == 100;
        if (!z2) {
            z2 = ((int) ((Math.random() * 100.0d) + 1.0d)) <= b2;
        }
        if (z2) {
            o.e().a(aVar, z);
        }
    }

    public static void a(long j2, long j3, final String str, final int i2) {
        if (j2 == 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final long j4 = elapsedRealtime - j2;
        final long j5 = elapsedRealtime - j3;
        final long j6 = j3 - j2;
        a("ad_show_cost_time", false, new a() { // from class: com.bytedance.sdk.openadsdk.j.b.6
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, j4);
                jSONObject.put("renderDuration", j5);
                jSONObject.put("showToRenderDuration", j6);
                jSONObject.put("tag", str);
                jSONObject.put("renderType", i2);
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("ad_show_cost_time").b(jSONObject.toString());
            }
        });
    }

    public static void a(final c cVar) {
        a("request_monitor", false, new a() { // from class: com.bytedance.sdk.openadsdk.j.b.7
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("request_monitor").b(c.this.toString());
            }
        });
    }
}
