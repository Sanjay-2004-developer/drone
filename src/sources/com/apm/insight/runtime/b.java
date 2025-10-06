package com.apm.insight.runtime;

import androidx.work.WorkRequest;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static long f1277a = -30000;

    /* renamed from: b, reason: collision with root package name */
    private static File f1278b;

    public static String a(long j2, String str) {
        try {
            return com.apm.insight.l.i.c(new File(com.apm.insight.l.o.j(com.apm.insight.i.g()), "apminsight/TrackInfo/" + ((j2 - (j2 % 86400000)) / 86400000) + "/" + str));
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    public static void a() {
        File file = new File(com.apm.insight.l.o.j(com.apm.insight.i.g()), "apminsight/TrackInfo/");
        String[] list = file.list();
        if (list != null && list.length > 5) {
            Arrays.sort(list);
            for (int i2 = 0; i2 < list.length - 5; i2++) {
                com.apm.insight.l.i.a(new File(file, list[i2]));
            }
        }
    }

    public static void a(long j2) {
        if (j2 - f1277a < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            return;
        }
        f1277a = j2;
        try {
            com.apm.insight.l.i.a(b(), String.valueOf(System.currentTimeMillis()), false);
        } catch (IOException unused) {
        }
    }

    private static File b() {
        if (f1278b == null) {
            long currentTimeMillis = System.currentTimeMillis();
            f1278b = new File(com.apm.insight.l.o.j(com.apm.insight.i.g()), "apminsight/TrackInfo/" + ((currentTimeMillis - (currentTimeMillis % 86400000)) / 86400000) + "/" + com.apm.insight.i.f());
        }
        return f1278b;
    }
}
