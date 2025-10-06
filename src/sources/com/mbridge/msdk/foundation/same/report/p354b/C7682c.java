package com.mbridge.msdk.foundation.same.report.p354b;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7692h;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import com.mbridge.msdk.p327e.C7500e;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AnrMonitorManager.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.b.c */
/* loaded from: classes3.dex */
public final class C7682c {

    /* renamed from: a */
    private static long f20932a;

    /* renamed from: b */
    private static long f20933b;

    /* renamed from: a */
    public static void m25992a() {
        if (!m25999c()) {
            C7712aa.m26192a("AnrMonitorManager", "anr monitor is not available");
            return;
        }
        try {
            C7681b.m25984a().m25986a(m25995b(), new a()).start();
        } catch (Exception e2) {
            C7712aa.m26196b("AnrMonitorManager", "start anr monitor failed", e2);
        }
    }

    /* renamed from: b */
    private static int m25995b() {
        try {
            int m26213a = C7714ac.m26204a().m26213a("anr_check_timeout", 5000);
            if (m26213a <= 0) {
                return 5000;
            }
            return m26213a;
        } catch (Exception e2) {
            C7712aa.m26196b("AnrMonitorManager", "get anr check timeout failed", e2);
            return 5000;
        }
    }

    /* renamed from: c */
    private static boolean m25999c() {
        try {
            return C7714ac.m26204a().m26215a("anr_monitor_available", false);
        } catch (Exception e2) {
            C7712aa.m26196b("AnrMonitorManager", "get anr monitor available failed", e2);
            return false;
        }
    }

    /* compiled from: AnrMonitorManager.java */
    /* renamed from: com.mbridge.msdk.foundation.same.report.b.c$a */
    private static final class a implements InterfaceC7680a {
        @Override // com.mbridge.msdk.foundation.same.report.p354b.InterfaceC7680a
        /* renamed from: a */
        public final void mo25980a(final String str, final StackTraceElement[] stackTraceElementArr) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a("AnrMonitorManager", "onAnrHappened: " + str);
            }
            if (C7682c.m26001d(str)) {
                long unused = C7682c.f20932a = System.currentTimeMillis();
                C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.b.c.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2 = str;
                        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
                        try {
                            if (C7714ac.m26204a().m26214a("metrics", "e_t_l", C7714ac.m26204a().m26213a("e_t_l", 0)) == 1) {
                                C7682c.m25993a(str2, stackTraceElementArr2);
                            } else {
                                new C7700p(C7535b.m25216d().m25238g()).m26117a("key=m_anr_report&exception=" + C7682c.m25998c(str2) + "&crash_first_index_from_mtg=" + C7682c.m25991a(stackTraceElementArr2), (File) null);
                            }
                        } catch (Exception e2) {
                            C7712aa.m26196b("AnrMonitorManager", "handler anr failed", e2);
                        }
                    }
                });
                return;
            }
            C7712aa.m26192a("AnrMonitorManager", "onAnrHappened: can track false");
        }

        @Override // com.mbridge.msdk.foundation.same.report.p354b.InterfaceC7680a
        /* renamed from: a */
        public final void mo25979a() {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a("AnrMonitorManager", "onNotAnrHappened");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static JSONObject m25998c(String str) throws JSONException {
        JSONObject m26015a = C7683d.m26002a(C7535b.m25216d().m25238g()).m26015a(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(System.currentTimeMillis())));
        m26015a.put("crashinfo", str);
        return m26015a;
    }

    /* renamed from: a */
    public static String m25991a(StackTraceElement[] stackTraceElementArr) {
        return m26000c(stackTraceElementArr) ? "1" : "0";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static boolean m26001d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            for (String str2 : C7683d.m26011b(C7683d.m26010b())) {
                if (!TextUtils.isEmpty(str2) && str.contains(str2)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059 A[Catch: Exception -> 0x0071, TryCatch #0 {Exception -> 0x0071, blocks: (B:6:0x0008, B:8:0x0011, B:10:0x0015, B:15:0x0020, B:20:0x0059, B:23:0x002b, B:25:0x0033, B:27:0x003b, B:29:0x0043, B:31:0x004b, B:14:0x005c, B:37:0x005f, B:41:0x0066), top: B:5:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c A[SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m26000c(java.lang.StackTraceElement[] r6) {
        /*
            r0 = 0
            if (r6 == 0) goto L7d
            int r1 = r6.length
            if (r1 != 0) goto L8
            goto L7d
        L8:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> L71
            r1.<init>()     // Catch: java.lang.Exception -> L71
            int r2 = r6.length     // Catch: java.lang.Exception -> L71
            r3 = 0
        Lf:
            if (r3 >= r2) goto L5f
            r4 = r6[r3]     // Catch: java.lang.Exception -> L71
            if (r4 == 0) goto L5c
            java.lang.String r5 = r4.toString()     // Catch: java.lang.Exception -> L71
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L71
            if (r5 == 0) goto L20
            goto L5c
        L20:
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Exception -> L71
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L71
            if (r5 == 0) goto L2b
            goto L54
        L2b:
            java.lang.String r5 = "com.android"
            boolean r5 = r4.contains(r5)     // Catch: java.lang.Exception -> L71
            if (r5 != 0) goto L56
            java.lang.String r5 = "com.google"
            boolean r5 = r4.contains(r5)     // Catch: java.lang.Exception -> L71
            if (r5 != 0) goto L56
            java.lang.String r5 = "java.lang"
            boolean r5 = r4.contains(r5)     // Catch: java.lang.Exception -> L71
            if (r5 != 0) goto L56
            java.lang.String r5 = "android.os"
            boolean r5 = r4.contains(r5)     // Catch: java.lang.Exception -> L71
            if (r5 != 0) goto L56
            java.lang.String r5 = "android.app"
            boolean r5 = r4.contains(r5)     // Catch: java.lang.Exception -> L71
            if (r5 == 0) goto L54
            goto L56
        L54:
            r5 = 0
            goto L57
        L56:
            r5 = 1
        L57:
            if (r5 != 0) goto L5c
            r1.add(r4)     // Catch: java.lang.Exception -> L71
        L5c:
            int r3 = r3 + 1
            goto Lf
        L5f:
            int r6 = r1.size()     // Catch: java.lang.Exception -> L71
            if (r6 != 0) goto L66
            return r0
        L66:
            java.lang.Object r6 = r1.get(r0)     // Catch: java.lang.Exception -> L71
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L71
            boolean r6 = m26001d(r6)     // Catch: java.lang.Exception -> L71
            return r6
        L71:
            r6 = move-exception
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r1 == 0) goto L7d
            java.lang.String r1 = "AnrMonitorManager"
            java.lang.String r2 = "isMBridgeFirst exception"
            com.mbridge.msdk.foundation.tools.C7712aa.m26196b(r1, r2, r6)
        L7d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.report.p354b.C7682c.m26000c(java.lang.StackTraceElement[]):boolean");
    }

    /* renamed from: b */
    public static String m25996b(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr != null && stackTraceElementArr.length != 0) {
            try {
                StringBuilder sb = new StringBuilder();
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    if (stackTraceElement != null) {
                        sb.append(stackTraceElement.toString());
                        sb.append("\r\n");
                    }
                }
                return sb.toString();
            } catch (Exception unused) {
            }
        }
        return "";
    }

    /* renamed from: a */
    static /* synthetic */ void m25993a(String str, StackTraceElement[] stackTraceElementArr) throws JSONException {
        try {
            JSONObject m25998c = m25998c(str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception", m25998c.toString());
            jSONObject.put("crash_first_index_from_mtg", m25991a(stackTraceElementArr));
            C7500e c7500e = new C7500e("m_anr_report");
            c7500e.m24911a(jSONObject);
            c7500e.m24909a(C7692h.m26028b());
            c7500e.m24907a(0);
            c7500e.m24914b(1);
            C7697m.m26065a().m26100d().m24976a(c7500e);
        } catch (JSONException e2) {
            C7712aa.m26196b("AnrMonitorManager", "reportANRByEventLibrary anr failed", e2);
        }
    }
}
