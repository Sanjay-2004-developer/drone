package com.apm.insight.runtime;

import android.system.Os;
import android.system.OsConstants;

/* loaded from: classes.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    private static long f1331a = -1;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static long f1332a = -1;

        public static long a() {
            if (q.f1331a == -1) {
                long unused = q.f1331a = 1000 / b();
            }
            return q.f1331a;
        }

        public static long a(long j2) {
            long j3 = f1332a;
            if (j3 > 0) {
                return j3;
            }
            long sysconf = Os.sysconf(OsConstants._SC_CLK_TCK);
            if (sysconf > 0) {
                j2 = sysconf;
            }
            f1332a = j2;
            return j2;
        }

        private static long a(String str, long j2) {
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

        public static long b() {
            return a(100L);
        }
    }
}
