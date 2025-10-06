package com.apm.insight.nativecrash;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apm.insight.C0749b;
import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.entity.C0772a;
import com.apm.insight.p007a.C0746a;
import com.apm.insight.p008b.C0756g;
import com.apm.insight.p008b.C0760k;
import com.apm.insight.p009c.C0763b;
import com.apm.insight.p019k.C0800b;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0826o;
import com.apm.insight.p020l.C0828q;
import com.apm.insight.p020l.C0833v;
import com.apm.insight.runtime.C0845a;
import com.apm.insight.runtime.C0871o;
import com.apm.insight.runtime.p021a.AbstractC0848c;
import com.apm.insight.runtime.p021a.C0851f;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.sdk.constants.C7198a;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.apm.insight.nativecrash.b */
/* loaded from: classes.dex */
public class C0838b {
    /* renamed from: a */
    public static int m1875a() {
        return 6;
    }

    /* renamed from: a */
    private static void m1877a(String str, String str2, String str3) {
        for (ICrashCallback iCrashCallback : C0871o.m2097a().m2043d()) {
            try {
                if (iCrashCallback instanceof C0749b) {
                    ((C0749b) iCrashCallback).m1157a(CrashType.NATIVE, str, str3, str2);
                } else {
                    iCrashCallback.onCrash(CrashType.NATIVE, str, null);
                }
            } catch (Throwable th) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m1878b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (C7198a.h.f17583Z.equalsIgnoreCase(str)) {
            return C0833v.m1808a(Looper.getMainLooper().getThread().getStackTrace());
        }
        ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
        int activeCount = threadGroup.activeCount();
        Thread[] threadArr = new Thread[activeCount + (activeCount / 2)];
        int enumerate = threadGroup.enumerate(threadArr);
        for (int i2 = 0; i2 < enumerate; i2++) {
            String name = threadArr[i2].getName();
            if (!TextUtils.isEmpty(name) && (name.equals(str) || name.startsWith(str) || name.endsWith(str))) {
                return C0833v.m1808a(threadArr[i2].getStackTrace());
            }
        }
        try {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                String name2 = entry.getKey().getName();
                if (name2.equals(str) || name2.startsWith(str) || name2.endsWith(str)) {
                    return C0833v.m1808a(entry.getValue());
                }
            }
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
        }
        return "";
    }

    public static void onNativeCrash(final String str) {
        String m1931c;
        String m1927a;
        final long currentTimeMillis = System.currentTimeMillis();
        C0828q.m1772a((Object) "[onNativeCrash] enter");
        try {
            try {
                C0800b.m1525a().m1547b();
                final File m1749e = C0826o.m1749e(new File(C0826o.m1731a(), C0790i.m1485f()));
                C0772a m2030a = C0851f.m2028a().m2030a(CrashType.NATIVE, null, new AbstractC0848c.a() { // from class: com.apm.insight.nativecrash.b.1
                    @Override // com.apm.insight.runtime.p021a.AbstractC0848c.a
                    /* renamed from: a */
                    public C0772a mo1425a(int i2, C0772a c0772a) {
                        String str2;
                        String str3 = C7069a.f16126e;
                        if (i2 != 1) {
                            if (i2 == 2) {
                                JSONArray m1234c = C0756g.m1209b().m1234c();
                                long uptimeMillis = SystemClock.uptimeMillis();
                                JSONObject m1239a = C0756g.m1209b().m1231a(uptimeMillis).m1239a();
                                JSONArray m1257a = C0760k.m1257a(100, uptimeMillis);
                                c0772a.m1329a("history_message", (Object) m1234c);
                                c0772a.m1329a("current_message", m1239a);
                                c0772a.m1329a("pending_messages", (Object) m1257a);
                                c0772a.m1324a("disable_looper_monitor", String.valueOf(C0845a.m1946d()));
                                c0772a.m1324a("npth_force_apm_crash", String.valueOf(C0763b.m1263a()));
                            } else if (i2 != 3) {
                                if (i2 == 4) {
                                    C0812a.m1625a(C0790i.m1486g(), c0772a.m1343h());
                                }
                            } else if (C0845a.m1947e()) {
                                c0772a.m1329a("all_thread_stacks", C0833v.m1821b(str));
                                str2 = "has_all_thread_stack";
                            }
                            return c0772a;
                        }
                        String str4 = str;
                        if (str4 != null && str4.length() != 0) {
                            c0772a.m1329a("java_data", (Object) C0838b.m1878b(str));
                        }
                        if (!Npth.hasCrashWhenNativeCrash()) {
                            str3 = "false";
                        }
                        str2 = "crash_after_crash";
                        c0772a.m1324a(str2, str3);
                        return c0772a;
                    }

                    @Override // com.apm.insight.runtime.p021a.AbstractC0848c.a
                    /* renamed from: a */
                    public C0772a mo1426a(int i2, C0772a c0772a, boolean z) {
                        try {
                            JSONObject m1343h = c0772a.m1343h();
                            if (m1343h.length() > 0) {
                                C0820i.m1675a(new File(m1749e.getAbsolutePath() + '.' + i2), m1343h, false);
                            }
                        } catch (IOException e2) {
                            C0761c.m1259a().m1267a("NPTH_CATCH", e2);
                        }
                        if (i2 == 0) {
                            C0746a.m1152a().m1156b();
                            C0746a.m1152a().m1153a(CrashType.NATIVE, currentTimeMillis, C0790i.m1485f());
                        }
                        return c0772a;
                    }

                    @Override // com.apm.insight.runtime.p021a.AbstractC0848c.a
                    /* renamed from: a */
                    public void mo1427a(Throwable th) {
                    }
                }, true);
                JSONObject m1343h = m2030a.m1343h();
                if (m1343h != null && m1343h.length() != 0) {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    long j2 = currentTimeMillis2 - currentTimeMillis;
                    try {
                        m1343h.put("java_end", currentTimeMillis2);
                        m2030a.m1331b("crash_cost", String.valueOf(j2));
                        m2030a.m1324a("crash_cost", String.valueOf(j2 / 1000));
                    } catch (Throwable unused) {
                    }
                    File file = new File(m1749e.getAbsolutePath() + ".tmp");
                    C0820i.m1675a(file, m1343h, false);
                    file.renameTo(m1749e);
                }
            } catch (Throwable unused2) {
                m1877a("", null, str);
                return;
            }
        } catch (Throwable th) {
            try {
                C0761c.m1259a().m1267a("NPTH_CATCH", th);
                if (C0871o.m2097a().m2043d().isEmpty()) {
                    return;
                }
                File file2 = new File(C0826o.m1731a(), C0790i.m1485f());
                C0841e c0841e = new C0841e(file2);
                c0841e.m1930b(file2);
                m1931c = c0841e.m1931c();
                m1927a = c0841e.m1927a();
            } catch (Throwable th2) {
                try {
                    if (!C0871o.m2097a().m2043d().isEmpty()) {
                        File file3 = new File(C0826o.m1731a(), C0790i.m1485f());
                        C0841e c0841e2 = new C0841e(file3);
                        c0841e2.m1930b(file3);
                        m1877a(c0841e2.m1931c(), c0841e2.m1927a(), str);
                    }
                } catch (Throwable unused3) {
                    m1877a("", null, str);
                }
                throw th2;
            }
        }
        if (C0871o.m2097a().m2043d().isEmpty()) {
            return;
        }
        File file4 = new File(C0826o.m1731a(), C0790i.m1485f());
        C0841e c0841e3 = new C0841e(file4);
        c0841e3.m1930b(file4);
        m1931c = c0841e3.m1931c();
        m1927a = c0841e3.m1927a();
        m1877a(m1931c, m1927a, str);
    }
}
