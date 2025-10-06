package com.bytedance.sdk.openadsdk.p264j;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.C2924j;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3094c;
import com.bytedance.sdk.openadsdk.p264j.p265a.InterfaceC3092a;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.File;
import org.json.JSONObject;

/* compiled from: StatsLogManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.j.b */
/* loaded from: classes2.dex */
public class C3095b {

    /* renamed from: a */
    private static volatile C3095b f12606a;

    /* renamed from: d */
    private boolean m17793d(C3093b c3093b) {
        return c3093b == null;
    }

    private C3095b() {
    }

    /* renamed from: a */
    public static C3095b m17787a() {
        if (f12606a == null) {
            synchronized (C3095b.class) {
                if (f12606a == null) {
                    f12606a = new C3095b();
                }
            }
        }
        return f12606a;
    }

    /* renamed from: a */
    public void m17795a(final C3093b c3093b) {
        if (m17793d(c3093b)) {
            return;
        }
        c3093b.m17755a("express_ad_render");
        C2985o.m16728e().mo14195a(new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.8
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                return c3093b;
            }
        });
    }

    /* renamed from: b */
    public void m17802b(final C3093b c3093b) {
        if (m17793d(c3093b)) {
            return;
        }
        c3093b.m17755a("tpl_update_fail");
        C2985o.m16728e().mo14195a(new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.9
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                return c3093b;
            }
        });
    }

    /* renamed from: c */
    public void m17804c(final C3093b c3093b) {
        if (m17793d(c3093b)) {
            return;
        }
        c3093b.m17755a("show_backup_endcard");
        C2985o.m16728e().mo14195a(new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.10
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                return c3093b;
            }
        });
    }

    /* renamed from: a */
    public void m17796a(final String str) {
        m17790a("click_playable_test_tool", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.11
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return C3093b.m17751b().m17755a("click_playable_test_tool").m17757b(jSONObject.toString());
            }
        });
    }

    /* renamed from: b */
    public void m17803b(final String str) {
        m17790a("close_playable_test_tool", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.12
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return C3093b.m17751b().m17755a("close_playable_test_tool").m17757b(jSONObject.toString());
            }
        });
    }

    /* renamed from: a */
    public void m17797a(final String str, final int i2, final String str2) {
        m17790a("use_playable_test_tool_error", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.13
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                    jSONObject.put("error_code", i2);
                    jSONObject.put("error_message", str2);
                } catch (Throwable unused) {
                }
                return C3093b.m17751b().m17755a("use_playable_test_tool_error").m17757b(jSONObject.toString());
            }
        });
    }

    /* renamed from: a */
    public void m17794a(final long j2, final long j3) {
        final long j4 = j3 - j2;
        m17790a("general_label", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.14
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                int i2 = !C2926l.f11196b.get() ? 1 : 0;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("starttime", j2);
                    jSONObject.put("endtime", j3);
                    jSONObject.put("start_type", i2);
                } catch (Throwable unused) {
                }
                return C3093b.m17751b().m17755a("general_label").m17769h(String.valueOf(j4)).m17757b(jSONObject.toString());
            }
        });
    }

    /* renamed from: a */
    public void m17799a(final String str, final JSONObject jSONObject) {
        if (str == null || jSONObject == null) {
            return;
        }
        m17790a(str, false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.15
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                return C3093b.m17751b().m17755a(str).m17757b(jSONObject.toString());
            }
        });
    }

    /* renamed from: a */
    public void m17798a(final String str, final String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        m17790a(str, false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.1
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                return C3093b.m17751b().m17755a(str).m17757b(str2);
            }
        });
    }

    /* renamed from: b */
    public void m17801b() {
        m17790a("blind_mode_status", true, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.2
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                return C3093b.m17751b().m17755a("blind_mode_status");
            }
        });
    }

    /* renamed from: a */
    public void m17800a(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Object opt = jSONObject.opt("device_ad_mediation_platform");
        if (!(opt instanceof String) || TextUtils.isEmpty((String) opt)) {
            return;
        }
        m17790a("ad_revenue", true, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.3
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                try {
                    jSONObject.put(NotificationCompat.CATEGORY_EVENT, 272);
                    jSONObject.put("uuid", C2924j.m15953c(C2985o.m16723a()));
                    String str = "";
                    try {
                        if (C2924j.m15949a(C2985o.m16723a()) != null) {
                            str = C2924j.m15949a(C2985o.m16723a());
                        }
                    } catch (Throwable th) {
                        C2528l.m13477b("StatsLogManager", th.getMessage());
                    }
                    jSONObject.put("device_id", str);
                    jSONObject.put("platform", DtbConstants.NATIVE_OS_NAME);
                    jSONObject.put("partner", "PangleSDK");
                } catch (Throwable th2) {
                    C2528l.m13477b("StatsLogManager", th2.getMessage());
                }
                return C3093b.m17751b().m17755a("ad_revenue").m17757b(jSONObject.toString());
            }
        });
    }

    /* renamed from: c */
    public static void m17792c() {
        m17790a("disk_log", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.4
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                File file = new File(CacheDirFactory.getRootDir());
                long j2 = 0;
                if (file.exists() && file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        long m17786a = C3095b.m17786a(file2);
                        j2 += m17786a;
                        jSONObject.put(file2.getName(), m17786a);
                    }
                }
                if (j2 < 524288000) {
                    return null;
                }
                return C3093b.m17751b().m17755a("disk_log").m17757b(jSONObject.toString());
            }
        });
    }

    /* renamed from: a */
    public static long m17786a(File file) {
        if (file.isFile()) {
            return file.length();
        }
        long j2 = 0;
        for (File file2 : file.listFiles()) {
            j2 += m17786a(file2);
        }
        return j2;
    }

    /* renamed from: b */
    public static void m17791b(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                final C3093b m17757b = C3093b.m17751b().m17755a(str).m17757b(str2);
                C2985o.m16728e().mo14196a(new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.5
                    @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
                    public InterfaceC3092a getLogStats() throws Exception {
                        return C3093b.this;
                    }
                }, false);
            }
        } catch (Throwable th) {
            C2528l.m13490e("StatsLogManager", th.getMessage());
        }
    }

    /* renamed from: a */
    public static void m17790a(String str, boolean z, InterfaceC3091a interfaceC3091a) {
        int mo16876b = C3004o.m16961aj().mo16876b(str);
        C2528l.m13479b("StatsLogManager", "type=", str, "  ", Integer.valueOf(mo16876b));
        if (TextUtils.isEmpty(str) || mo16876b == 0 || interfaceC3091a == null) {
            return;
        }
        boolean z2 = mo16876b == 100;
        if (!z2) {
            z2 = ((int) ((Math.random() * 100.0d) + 1.0d)) <= mo16876b;
        }
        if (z2) {
            C2985o.m16728e().mo14196a(interfaceC3091a, z);
        }
    }

    /* renamed from: a */
    public static void m17788a(long j2, long j3, final String str, final int i2) {
        if (j2 == 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final long j4 = elapsedRealtime - j2;
        final long j5 = elapsedRealtime - j3;
        final long j6 = j3 - j2;
        m17790a("ad_show_cost_time", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.6
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, j4);
                jSONObject.put("renderDuration", j5);
                jSONObject.put("showToRenderDuration", j6);
                jSONObject.put("tag", str);
                jSONObject.put("renderType", i2);
                return C3093b.m17751b().m17755a("ad_show_cost_time").m17757b(jSONObject.toString());
            }
        });
    }

    /* renamed from: a */
    public static void m17789a(final C3094c c3094c) {
        m17790a("request_monitor", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.7
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                return C3093b.m17751b().m17755a("request_monitor").m17757b(C3094c.this.toString());
            }
        });
    }
}
