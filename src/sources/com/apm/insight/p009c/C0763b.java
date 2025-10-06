package com.apm.insight.p009c;

import com.apm.insight.C0790i;
import com.apm.insight.runtime.C0845a;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.apm.insight.c.b */
/* loaded from: classes.dex */
public class C0763b {

    /* renamed from: a */
    private static AtomicBoolean f1100a = new AtomicBoolean(false);

    /* renamed from: a */
    public static boolean m1263a() {
        synchronized (f1100a) {
            if (f1100a.get()) {
                return false;
            }
            f1100a.set(true);
            return m1264b();
        }
    }

    /* renamed from: b */
    public static boolean m1264b() {
        if (!C0845a.m1950h()) {
            return false;
        }
        try {
            File file = new File(C0790i.m1487h().getFilesDir(), "apminsight/crashCommand");
            file.mkdirs();
            new File(file, "0_" + System.currentTimeMillis()).createNewFile();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
