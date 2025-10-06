package com.ironsource.environment;

import java.lang.Thread;

/* renamed from: com.ironsource.environment.d */
/* loaded from: classes3.dex */
public class C6890d implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private Thread.UncaughtExceptionHandler f14576a;

    C6890d(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f14576a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        StringBuilder sb = new StringBuilder();
        sb.append(th.toString());
        sb.append(System.lineSeparator());
        boolean z = false;
        for (StackTraceElement stackTraceElement : stackTrace) {
            sb.append(stackTraceElement.toString());
            sb.append(";" + System.lineSeparator());
            if (stackTraceElement.toString().contains(C6891e.m20549d().m20553e())) {
                z = true;
            }
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            sb.append("--CAUSE");
            sb.append(System.lineSeparator());
            sb.append(cause.toString());
            sb.append(System.lineSeparator());
            for (StackTraceElement stackTraceElement2 : cause.getStackTrace()) {
                sb.append(stackTraceElement2.toString());
                sb.append(";" + System.lineSeparator());
                if (stackTraceElement2.toString().contains(C6891e.m20549d().m20553e())) {
                    z = true;
                }
            }
        }
        if (z) {
            new C6899h(sb.toString(), "" + System.currentTimeMillis(), "Crash").m20603a();
        }
        this.f14576a.uncaughtException(thread, th);
    }
}
