package com.apm.insight.runtime;

import androidx.work.WorkRequest;
import com.apm.insight.C0790i;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0826o;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.apm.insight.runtime.b */
/* loaded from: classes.dex */
public class C0858b {

    /* renamed from: a */
    private static long f1449a = -30000;

    /* renamed from: b */
    private static File f1450b;

    /* renamed from: a */
    public static String m2032a(long j2, String str) {
        try {
            return C0820i.m1687c(new File(C0826o.m1762j(C0790i.m1486g()), "apminsight/TrackInfo/" + ((j2 - (j2 % 86400000)) / 86400000) + "/" + str));
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    /* renamed from: a */
    public static void m2033a() {
        File file = new File(C0826o.m1762j(C0790i.m1486g()), "apminsight/TrackInfo/");
        String[] list = file.list();
        if (list != null && list.length > 5) {
            Arrays.sort(list);
            for (int i2 = 0; i2 < list.length - 5; i2++) {
                C0820i.m1680a(new File(file, list[i2]));
            }
        }
    }

    /* renamed from: a */
    public static void m2034a(long j2) {
        if (j2 - f1449a < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            return;
        }
        f1449a = j2;
        try {
            C0820i.m1672a(m2035b(), String.valueOf(System.currentTimeMillis()), false);
        } catch (IOException unused) {
        }
    }

    /* renamed from: b */
    private static File m2035b() {
        if (f1450b == null) {
            long currentTimeMillis = System.currentTimeMillis();
            f1450b = new File(C0826o.m1762j(C0790i.m1486g()), "apminsight/TrackInfo/" + ((currentTimeMillis - (currentTimeMillis % 86400000)) / 86400000) + "/" + C0790i.m1485f());
        }
        return f1450b;
    }
}
