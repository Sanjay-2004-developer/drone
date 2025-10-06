package com.apm.insight.p020l;

import android.os.Process;
import java.io.File;

/* renamed from: com.apm.insight.l.h */
/* loaded from: classes.dex */
public final class C0819h {
    /* renamed from: a */
    public static int m1662a() {
        try {
            return new File("/proc/" + Process.myPid() + "/fd").listFiles().length;
        } catch (Throwable unused) {
            return -1;
        }
    }
}
