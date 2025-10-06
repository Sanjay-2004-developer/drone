package com.apm.insight.p020l;

/* renamed from: com.apm.insight.l.x */
/* loaded from: classes.dex */
public final class C0835x {
    /* renamed from: a */
    public static Thread m1839a(Runnable runnable, String str) {
        if (runnable == null) {
            return null;
        }
        Thread thread = str == null ? new Thread(runnable) : new Thread(runnable, str);
        thread.start();
        return thread;
    }
}
