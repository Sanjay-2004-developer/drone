package com.apm.insight.entity;

import com.apm.insight.C0790i;
import com.apm.insight.p020l.C0812a;

/* renamed from: com.apm.insight.entity.c */
/* loaded from: classes.dex */
public class C0774c extends C0772a {

    /* renamed from: c */
    private String f1124c;

    public C0774c(String str) {
        this.f1124c = str;
    }

    /* renamed from: a */
    public static C0774c m1359a(StackTraceElement stackTraceElement, String str, String str2, String str3, boolean z, String str4, String str5) {
        C0774c c0774c = new C0774c(str5);
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        int lineNumber = stackTraceElement.getLineNumber();
        c0774c.m1329a("event_type", (Object) "exception");
        c0774c.m1329a("log_type", (Object) str5);
        c0774c.m1329a("timestamp", Long.valueOf(System.currentTimeMillis()));
        c0774c.m1329a("crash_time", Long.valueOf(System.currentTimeMillis()));
        c0774c.m1329a("class_ref", (Object) className);
        c0774c.m1329a("method", (Object) methodName);
        c0774c.m1329a("line_num", Integer.valueOf(lineNumber));
        c0774c.m1329a("stack", (Object) str);
        c0774c.m1329a("exception_type", (Object) 1);
        c0774c.m1329a("ensure_type", (Object) str4);
        c0774c.m1329a("is_core", Integer.valueOf(z ? 1 : 0));
        c0774c.m1329a("message", (Object) str2);
        c0774c.m1329a("process_name", (Object) C0812a.m1632c(C0790i.m1486g()));
        c0774c.m1329a("crash_thread_name", (Object) str3);
        C0775d.m1362b(c0774c.m1343h());
        return c0774c;
    }
}
