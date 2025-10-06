package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2139a;
import com.bytedance.sdk.component.utils.C2539w;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import java.io.File;
import java.lang.Thread;
import java.lang.reflect.Method;

/* compiled from: TTCrashHandler.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.x */
/* loaded from: classes2.dex */
public class C3189x implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private final Thread.UncaughtExceptionHandler f13240a = Thread.getDefaultUncaughtExceptionHandler();

    /* renamed from: b */
    private String f13241b;

    /* renamed from: a */
    public static C3189x m18491a() {
        return new C3189x();
    }

    private C3189x() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        m18493b();
    }

    /* renamed from: b */
    private void m18493b() {
        Context m16723a = C2985o.m16723a();
        if (m16723a == null) {
            return;
        }
        try {
            File file = new File(m16723a.getFilesDir(), "TTCache");
            file.mkdirs();
            this.f13241b = file.getPath();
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
            r3.m18492a(r4, r5)
        L2a:
            com.bytedance.sdk.component.p211g.C2511f.m13398a(r0)
            java.lang.Thread$UncaughtExceptionHandler r0 = r3.f13240a
            if (r0 == 0) goto L36
            if (r0 == r3) goto L36
            r0.uncaughtException(r4, r5)
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.C3189x.uncaughtException(java.lang.Thread, java.lang.Throwable):void");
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m18492a(java.lang.Thread r20, java.lang.Throwable r21) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.C3189x.m18492a(java.lang.Thread, java.lang.Throwable):void");
    }

    /* renamed from: c */
    private void m18494c() {
        try {
            Method m13563a = C2539w.m13563a("com.bytedance.sdk.openadsdk.TTC2Proxy", "a", Context.class);
            if (m13563a != null) {
                m13563a.invoke(null, C2985o.m16723a());
            }
        } catch (Throwable unused) {
        }
        try {
            Method m13563a2 = C2539w.m13563a("com.bytedance.sdk.openadsdk.TTC3Proxy", "a", Context.class);
            if (m13563a2 != null) {
                m13563a2.invoke(null, C2985o.m16723a());
            }
        } catch (Throwable unused2) {
        }
        try {
            C3004o.m16961aj().mo16862a();
        } catch (Throwable unused3) {
        }
        try {
            C2139a.m11239b();
        } catch (Throwable unused4) {
        }
    }
}
