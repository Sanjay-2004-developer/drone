package com.apm.insight.p017i;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.entity.C0772a;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p008b.C0756g;
import com.apm.insight.p008b.C0760k;
import com.apm.insight.p009c.C0763b;
import com.apm.insight.p015g.C0781a;
import com.apm.insight.p015g.InterfaceC0783c;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0826o;
import com.apm.insight.p020l.C0829r;
import com.apm.insight.p020l.C0833v;
import com.apm.insight.runtime.C0845a;
import com.apm.insight.runtime.C0867k;
import com.apm.insight.runtime.p021a.AbstractC0848c;
import com.apm.insight.runtime.p021a.C0847b;
import com.apm.insight.runtime.p021a.C0851f;
import com.ironsource.mediationsdk.metadata.C7069a;
import java.io.File;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.apm.insight.i.b */
/* loaded from: classes.dex */
public class C0792b implements InterfaceC0783c {

    /* renamed from: a */
    private Context f1214a;

    public C0792b(Context context) {
        this.f1214a = context;
    }

    /* renamed from: b */
    private synchronized void m1504b(final long j2, final Thread thread, final Throwable th, final String str, File file, final String str2, final boolean z) {
        final File file2 = new File(C0826o.m1732a(this.f1214a), str);
        C0781a.m1397a().m1414a(file2.getName());
        file2.mkdirs();
        C0820i.m1694f(file2);
        final boolean m1826c = C0833v.m1826c(th);
        C0772a m2030a = C0851f.m2028a().m2030a(CrashType.LAUNCH, null, new AbstractC0848c.a() { // from class: com.apm.insight.i.b.1

            /* renamed from: a */
            long f1215a = 0;

            @Override // com.apm.insight.runtime.p021a.AbstractC0848c.a
            /* renamed from: a */
            public C0772a mo1425a(int i2, C0772a c0772a) {
                String str3;
                String valueOf;
                this.f1215a = SystemClock.uptimeMillis();
                if (i2 == 0) {
                    c0772a.m1329a("stack", (Object) C0833v.m1805a(th));
                    c0772a.m1329a("event_type", "start_crash");
                    c0772a.m1329a("isOOM", Boolean.valueOf(m1826c));
                    c0772a.m1329a("crash_time", Long.valueOf(j2));
                    c0772a.m1329a("launch_mode", Integer.valueOf(C0847b.m1968b()));
                    c0772a.m1329a("launch_time", Long.valueOf(C0847b.m1973c()));
                    String str4 = str2;
                    if (str4 != null) {
                        c0772a.m1329a("crash_md5", (Object) str4);
                        c0772a.m1324a("crash_md5", str2);
                        boolean z2 = z;
                        if (z2) {
                            str3 = "has_ignore";
                            valueOf = String.valueOf(z2);
                            c0772a.m1324a(str3, valueOf);
                        }
                    }
                } else if (i2 == 1) {
                    c0772a.m1329a("timestamp", Long.valueOf(j2));
                    c0772a.m1329a("main_process", Boolean.valueOf(C0812a.m1631b(C0792b.this.f1214a)));
                    c0772a.m1329a("crash_type", CrashType.JAVA);
                    Thread thread2 = thread;
                    c0772a.m1329a("crash_thread_name", (Object) (thread2 != null ? thread2.getName() : ""));
                    c0772a.m1329a("tid", Integer.valueOf(Process.myTid()));
                    boolean hasCrashWhenJavaCrash = Npth.hasCrashWhenJavaCrash();
                    String str5 = C7069a.f16126e;
                    c0772a.m1324a("crash_after_crash", hasCrashWhenJavaCrash ? C7069a.f16126e : "false");
                    if (!NativeImpl.m1858d()) {
                        str5 = "false";
                    }
                    c0772a.m1324a("crash_after_native", str5);
                    C0781a.m1397a().m1415a(thread, th, true, c0772a);
                } else if (i2 == 2) {
                    if (m1826c) {
                        C0812a.m1625a(C0792b.this.f1214a, c0772a.m1343h());
                    }
                    c0772a.m1329a("launch_did", (Object) C0791a.m1501a(C0792b.this.f1214a));
                    JSONArray m1234c = C0756g.m1209b().m1234c();
                    long uptimeMillis = SystemClock.uptimeMillis();
                    JSONObject m1239a = C0756g.m1209b().m1231a(uptimeMillis).m1239a();
                    JSONArray m1257a = C0760k.m1257a(100, uptimeMillis);
                    c0772a.m1329a("history_message", (Object) m1234c);
                    c0772a.m1329a("current_message", m1239a);
                    c0772a.m1329a("pending_messages", (Object) m1257a);
                    c0772a.m1324a("disable_looper_monitor", String.valueOf(C0845a.m1946d()));
                    valueOf = String.valueOf(C0763b.m1263a());
                    str3 = "npth_force_apm_crash";
                    c0772a.m1324a(str3, valueOf);
                } else if (i2 == 3) {
                    JSONObject m1821b = C0833v.m1821b(Thread.currentThread().getName());
                    if (m1821b != null) {
                        c0772a.m1329a("all_thread_stacks", m1821b);
                    }
                    c0772a.m1329a("logcat", (Object) C0867k.m2079b(C0790i.m1485f()));
                } else if (i2 != 4) {
                    if (i2 == 5) {
                        c0772a.m1329a("crash_uuid", (Object) str);
                    }
                } else if (!m1826c) {
                    C0812a.m1625a(C0792b.this.f1214a, c0772a.m1343h());
                }
                return c0772a;
            }

            @Override // com.apm.insight.runtime.p021a.AbstractC0848c.a
            /* renamed from: a */
            public C0772a mo1426a(int i2, C0772a c0772a, boolean z2) {
                if (C0829r.m1784a(C0829r.m1785b(i2))) {
                    return c0772a;
                }
                try {
                    C0820i.m1675a(new File(file2, file2.getName() + "." + i2), c0772a.m1343h(), false);
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return c0772a;
            }

            @Override // com.apm.insight.runtime.p021a.AbstractC0848c.a
            /* renamed from: a */
            public void mo1427a(Throwable th2) {
            }
        }, true);
        long currentTimeMillis = System.currentTimeMillis() - j2;
        try {
            m2030a.m1324a("crash_type", "normal");
            m2030a.m1331b("crash_cost", String.valueOf(currentTimeMillis));
            m2030a.m1324a("crash_cost", String.valueOf(currentTimeMillis / 1000));
        } catch (Throwable th2) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th2);
        }
        if (C0829r.m1784a(4)) {
            return;
        }
        if (!Npth.isStopUpload()) {
            if (!C0829r.m1784a(2048)) {
            }
        }
    }

    @Override // com.apm.insight.p015g.InterfaceC0783c
    /* renamed from: a */
    public void mo1421a(long j2, Thread thread, Throwable th, String str, File file, String str2, boolean z) {
        m1504b(j2, thread, th, str, file, str2, z);
    }

    @Override // com.apm.insight.p015g.InterfaceC0783c
    /* renamed from: a */
    public boolean mo1422a(Throwable th) {
        return true;
    }
}
