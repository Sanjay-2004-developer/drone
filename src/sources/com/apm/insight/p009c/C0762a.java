package com.apm.insight.p009c;

import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import java.io.File;

/* renamed from: com.apm.insight.c.a */
/* loaded from: classes.dex */
public class C0762a {
    /* renamed from: a */
    public static void m1261a() {
        File[] listFiles;
        File file = new File(C0790i.m1486g().getFilesDir(), "apminsight/crashCommand");
        if (file.exists() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                try {
                    String[] split = file2.getName().split("_");
                    if (split[0].equals(String.valueOf(0))) {
                        m1262a(split);
                    }
                    file2.delete();
                } catch (Throwable th) {
                    C0761c.m1259a().m1267a("NPTH_CATCH", th);
                    try {
                        file2.delete();
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static void m1262a(String... strArr) {
    }
}
