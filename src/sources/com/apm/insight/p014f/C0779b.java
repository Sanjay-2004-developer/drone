package com.apm.insight.p014f;

import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C0773b;
import com.apm.insight.entity.C0774c;
import com.apm.insight.p019k.C0805g;
import com.apm.insight.p020l.C0828q;
import com.apm.insight.p020l.C0833v;
import com.apm.insight.runtime.C0872p;
import com.apm.insight.runtime.p021a.C0851f;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.apm.insight.f.b */
/* loaded from: classes.dex */
public final class C0779b {
    /* renamed from: a */
    private static String m1382a(StackTraceElement[] stackTraceElementArr, int i2) {
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i2 < stackTraceElementArr.length) {
            C0833v.m1809a(stackTraceElementArr[i2], sb);
            i2++;
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static void m1384a(final Object obj, final Throwable th, final String str, final boolean z, final Map<String, String> map, final String str2, final String str3) {
        try {
            C0872p.m2145b().m2196a(new Runnable() { // from class: com.apm.insight.f.b.2
                @Override // java.lang.Runnable
                public void run() {
                    C0779b.m1394c(obj, th, str, z, map, str2, str3);
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m1385a(Throwable th, String str, boolean z) {
        m1386a(th, str, z, "core_exception_monitor");
    }

    /* renamed from: a */
    public static void m1386a(Throwable th, String str, boolean z, String str2) {
        m1387a(th, str, z, (Map<String, String>) null, str2);
    }

    /* renamed from: a */
    public static void m1387a(final Throwable th, final String str, final boolean z, final Map<String, String> map, final String str2) {
        try {
            C0872p.m2145b().m2196a(new Runnable() { // from class: com.apm.insight.f.b.1
                @Override // java.lang.Runnable
                public void run() {
                    C0779b.m1391b((Object) null, th, str, z, (Map<String, String>) map, str2);
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static void m1388a(Map<String, String> map, C0774c c0774c) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                for (String str : map.keySet()) {
                    jSONObject.put(str, map.get(str));
                }
                c0774c.m1329a("custom", jSONObject);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m1390a(final StackTraceElement[] stackTraceElementArr, final int i2, final String str, final String str2, final Map<String, String> map) {
        try {
            C0872p.m2145b().m2196a(new Runnable() { // from class: com.apm.insight.f.b.3
                @Override // java.lang.Runnable
                public void run() {
                    C0779b.m1393b(stackTraceElementArr, i2, str, str2, "core_exception_monitor", (Map<String, String>) map);
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m1391b(Object obj, Throwable th, String str, boolean z, Map<String, String> map, String str2) {
        m1394c(obj, th, str, z, map, "EnsureNotReachHere", str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m1393b(StackTraceElement[] stackTraceElementArr, int i2, String str, String str2, String str3, Map<String, String> map) {
        StackTraceElement stackTraceElement;
        if (stackTraceElementArr != null) {
            try {
                if (stackTraceElementArr.length > i2 + 1 && (stackTraceElement = stackTraceElementArr[i2]) != null) {
                    String m1382a = m1382a(stackTraceElementArr, i2);
                    if (TextUtils.isEmpty(m1382a)) {
                        return;
                    }
                    C0774c m1359a = C0774c.m1359a(stackTraceElement, m1382a, str, Thread.currentThread().getName(), true, str2, str3);
                    m1388a(map, m1359a);
                    C0851f.m2028a().m2029a(CrashType.ENSURE, m1359a);
                    C0805g.m1588a(m1359a);
                    C0828q.m1778b("[report] " + str);
                }
            } catch (Throwable th) {
                C0828q.m1779b(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m1394c(Object obj, Throwable th, String str, boolean z, Map<String, String> map, String str2, String str3) {
        if (th == null) {
            return;
        }
        try {
            StackTraceElement[] stackTrace = th.getStackTrace();
            StackTraceElement stackTraceElement = stackTrace[0];
            if (stackTraceElement == null) {
                return;
            }
            String m1805a = C0833v.m1805a(th);
            if (TextUtils.isEmpty(m1805a)) {
                return;
            }
            C0774c m1359a = C0774c.m1359a(stackTraceElement, m1805a, str, Thread.currentThread().getName(), z, str2, str3);
            if (obj != null) {
                m1359a.m1329a("exception_line_num", (Object) C0773b.m1348a(obj, th, stackTrace));
            }
            m1388a(map, m1359a);
            C0851f.m2028a().m2029a(CrashType.ENSURE, m1359a);
            C0805g.m1589a(obj, m1359a);
            C0828q.m1778b("[reportException] " + str);
        } catch (Throwable th2) {
            C0828q.m1779b(th2);
        }
    }
}
