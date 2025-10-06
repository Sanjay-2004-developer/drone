package com.bytedance.sdk.openadsdk.core.settings;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: SdkSwitch.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.settings.k */
/* loaded from: classes2.dex */
public class C3000k {

    /* renamed from: a */
    private static final AtomicInteger f11909a = new AtomicInteger(1);

    /* renamed from: a */
    public static boolean m16932a() {
        return f11909a.get() == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected static void m16931a(int r5) {
        /*
            java.lang.String r0 = "SdkSwitch"
            r1 = 1
            if (r5 == r1) goto L9
            r2 = 2
            if (r5 == r2) goto L9
            return
        L9:
            r2 = 0
            java.util.concurrent.atomic.AtomicInteger r3 = com.bytedance.sdk.openadsdk.core.settings.C3000k.f11909a     // Catch: java.lang.Throwable -> L1a
            int r4 = r3.get()     // Catch: java.lang.Throwable -> L1a
            if (r4 == r5) goto L18
            r3.set(r5)     // Catch: java.lang.Throwable -> L16
            goto L23
        L16:
            r5 = move-exception
            goto L1c
        L18:
            r1 = 0
            goto L23
        L1a:
            r5 = move-exception
            r1 = 0
        L1c:
            java.lang.String r5 = r5.getMessage()
            com.bytedance.sdk.component.utils.C2528l.m13490e(r0, r5)
        L23:
            if (r1 == 0) goto L47
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "switch status changed: "
            r5.<init>(r1)
            boolean r1 = m16932a()
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r0, r5)
            boolean r5 = m16932a()
            if (r5 == 0) goto L44
            com.bytedance.sdk.openadsdk.p221b.p222a.C2690d.m14172b()
            goto L47
        L44:
            com.bytedance.sdk.openadsdk.p221b.p222a.C2690d.m14173c()
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.settings.C3000k.m16931a(int):void");
    }
}
