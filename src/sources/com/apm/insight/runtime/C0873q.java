package com.apm.insight.runtime;

import android.system.Os;
import android.system.OsConstants;

/* renamed from: com.apm.insight.runtime.q */
/* loaded from: classes.dex */
public class C0873q {

    /* renamed from: a */
    private static long f1503a = -1;

    /* renamed from: com.apm.insight.runtime.q$a */
    public static class a {

        /* renamed from: a */
        private static long f1504a = -1;

        /* renamed from: a */
        public static long m2148a() {
            if (C0873q.f1503a == -1) {
                long unused = C0873q.f1503a = 1000 / m2151b();
            }
            return C0873q.f1503a;
        }

        /* renamed from: a */
        public static long m2149a(long j2) {
            long j3 = f1504a;
            if (j3 > 0) {
                return j3;
            }
            long sysconf = Os.sysconf(OsConstants._SC_CLK_TCK);
            if (sysconf > 0) {
                j2 = sysconf;
            }
            f1504a = j2;
            return j2;
        }

        /* renamed from: a */
        private static long m2150a(String str, long j2) {
            try {
                int i2 = Class.forName("libcore.io.OsConstants").getField(str).getInt(null);
                Class<?> cls = Class.forName("libcore.io.Libcore");
                Class<?> cls2 = Class.forName("libcore.io.Os");
                return ((Long) cls2.getMethod("sysconf", Integer.TYPE).invoke(cls.getField("os").get(null), Integer.valueOf(i2))).longValue();
            } catch (Throwable th) {
                th.printStackTrace();
                return j2;
            }
        }

        /* renamed from: b */
        public static long m2151b() {
            return m2149a(100L);
        }
    }
}
