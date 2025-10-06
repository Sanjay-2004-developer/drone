package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import java.io.File;
import java.lang.Thread;
import java.lang.reflect.Method;

/* compiled from: TTCrashHandler.java */
/* loaded from: classes2.dex */
public class x implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f7761a = Thread.getDefaultUncaughtExceptionHandler();

    /* renamed from: b, reason: collision with root package name */
    private String f7762b;

    public static x a() {
        return new x();
    }

    private x() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        b();
    }

    private void b() {
        Context a2 = com.bytedance.sdk.openadsdk.core.o.a();
        if (a2 == null) {
            return;
        }
        try {
            File file = new File(a2.getFilesDir(), "TTCache");
            file.mkdirs();
            this.f7762b = file.getPath();
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void uncaughtException(java.lang.Thread r4, java.lang.Throwable r5) {
        /*
            r3 = this;
            r0 = 0
            java.io.StringWriter r1 = new java.io.StringWriter     // Catch: java.lang.Throwable -> L23
            r1.<init>()     // Catch: java.lang.Throwable -> L23
            java.io.PrintWriter r2 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L23
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L23
            r5.printStackTrace(r2)     // Catch: java.lang.Throwable -> L23
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto L24
            java.lang.Class<com.bytedance.sdk.openadsdk.AdSlot> r2 = com.bytedance.sdk.openadsdk.AdSlot.class
            java.lang.Package r2 = r2.getPackage()     // Catch: java.lang.Throwable -> L23
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> L23
            boolean r1 = r1.contains(r2)     // Catch: java.lang.Throwable -> L23
            goto L25
        L23:
        L24:
            r1 = 0
        L25:
            if (r1 == 0) goto L2a
            r3.a(r4, r5)
        L2a:
            com.bytedance.sdk.component.g.f.a(r0)
            java.lang.Thread$UncaughtExceptionHandler r0 = r3.f7761a
            if (r0 == 0) goto L36
            if (r0 == r3) goto L36
            r0.uncaughtException(r4, r5)
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.x.uncaughtException(java.lang.Thread, java.lang.Throwable):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Properties] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.Properties] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.lang.Thread r20, java.lang.Throwable r21) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.x.a(java.lang.Thread, java.lang.Throwable):void");
    }

    private void c() {
        try {
            Method a2 = com.bytedance.sdk.component.utils.w.a("com.bytedance.sdk.openadsdk.TTC2Proxy", "a", Context.class);
            if (a2 != null) {
                a2.invoke(null, com.bytedance.sdk.openadsdk.core.o.a());
            }
        } catch (Throwable unused) {
        }
        try {
            Method a3 = com.bytedance.sdk.component.utils.w.a("com.bytedance.sdk.openadsdk.TTC3Proxy", "a", Context.class);
            if (a3 != null) {
                a3.invoke(null, com.bytedance.sdk.openadsdk.core.o.a());
            }
        } catch (Throwable unused2) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.settings.o.aj().a();
        } catch (Throwable unused3) {
        }
        try {
            com.bytedance.sdk.component.adexpress.a.b.a.b();
        } catch (Throwable unused4) {
        }
    }
}
