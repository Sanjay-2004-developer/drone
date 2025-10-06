package com.bytedance.sdk.openadsdk.utils;

import java.util.ArrayList;
import java.util.List;

/* compiled from: InitChecker.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.k */
/* loaded from: classes2.dex */
public class C3176k {
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c1  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m18431a() {
        /*
            android.content.Context r0 = com.bytedance.sdk.openadsdk.core.C2985o.m16723a()
            if (r0 != 0) goto L7
            return
        L7:
            boolean r1 = com.bytedance.sdk.component.utils.C2528l.m13488d()
            if (r1 != 0) goto Le
            return
        Le:
            java.lang.String r1 = "The pangolin sdk access, the environment is debug, the initial configuration detection starts"
            java.lang.String r2 = "TTAdSdk-InitChecker"
            com.bytedance.sdk.component.utils.C2528l.m13490e(r2, r1)
            java.lang.String r1 = r0.getPackageName()
            android.content.pm.ApplicationInfo r3 = r0.getApplicationInfo()
            int r3 = r3.targetSdkVersion
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            r4 = 4096(0x1000, float:5.74E-42)
            r5 = 1
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r1, r4)     // Catch: java.lang.Throwable -> L84
            java.lang.String[] r0 = r0.requestedPermissions     // Catch: java.lang.Throwable -> L84
            if (r0 == 0) goto L7e
            int r1 = r0.length     // Catch: java.lang.Throwable -> L84
            if (r1 <= 0) goto L7e
            java.util.List r1 = m18432b()     // Catch: java.lang.Throwable -> L84
            int r4 = r0.length     // Catch: java.lang.Throwable -> L84
            r6 = 0
            r7 = 0
        L38:
            if (r7 >= r4) goto L44
            r8 = r0[r7]     // Catch: java.lang.Throwable -> L84
            if (r8 == 0) goto L41
            r1.remove(r8)     // Catch: java.lang.Throwable -> L84
        L41:
            int r7 = r7 + 1
            goto L38
        L44:
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> L84
            if (r0 == 0) goto L50
            java.lang.String r0 = "AndroidManifest.xml permissions configuration is normal"
            com.bytedance.sdk.component.utils.C2528l.m13490e(r2, r0)     // Catch: java.lang.Throwable -> L84
            goto L8a
        L50:
            java.util.Iterator r0 = r1.iterator()     // Catch: java.lang.Throwable -> L84
        L54:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L84
            if (r1 == 0) goto L8a
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L84
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L84
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7b
            r4.<init>()     // Catch: java.lang.Throwable -> L7b
            java.lang.String r5 = "    May be missing permissions："
            r4.append(r5)     // Catch: java.lang.Throwable -> L7b
            r4.append(r1)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r1 = "，Please refer to the access documentation"
            r4.append(r1)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L7b
            com.bytedance.sdk.component.utils.C2528l.m13490e(r2, r1)     // Catch: java.lang.Throwable -> L7b
            r5 = 0
            goto L54
        L7b:
            r0 = move-exception
            r5 = 0
            goto L85
        L7e:
            java.lang.String r0 = "The uses-permission configuration in AndroidManifest.xml is missing, please refer to the access documentation"
            com.bytedance.sdk.component.utils.C2528l.m13490e(r2, r0)     // Catch: java.lang.Throwable -> L84
            goto L8a
        L84:
            r0 = move-exception
        L85:
            java.lang.String r1 = "The usage-permission configuration error in AndroidManifest.xml, please refer to the access documentation"
            com.bytedance.sdk.component.utils.C2528l.m13483c(r2, r1, r0)
        L8a:
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lb9
            r1 = 23
            if (r0 < r1) goto L92
            if (r3 >= r1) goto Lbf
        L92:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb9
            r0.<init>()     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r4 = "No adaptation required for dynamic permissions：target="
            r0.append(r4)     // Catch: java.lang.Throwable -> Lb9
            r0.append(r3)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r3 = "&phone="
            r0.append(r3)     // Catch: java.lang.Throwable -> Lb9
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lb9
            r0.append(r3)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r3 = ", require="
            r0.append(r3)     // Catch: java.lang.Throwable -> Lb9
            r0.append(r1)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lb9
            com.bytedance.sdk.component.utils.C2528l.m13490e(r2, r0)     // Catch: java.lang.Throwable -> Lb9
            goto Lbf
        Lb9:
            r0 = move-exception
            java.lang.String r1 = "The dynamic permission is abnormal. Please check and read the access document in detail： "
            com.bytedance.sdk.component.utils.C2528l.m13483c(r2, r1, r0)
        Lbf:
            if (r5 != 0) goto Lc6
            java.lang.String r0 = "You have not configured permission, please refer to the access documentation, otherwise it will affect the conversion"
            com.bytedance.sdk.component.utils.C2528l.m13490e(r2, r0)
        Lc6:
            java.lang.String r0 = "End of pangolin sdk initial configuration test"
            com.bytedance.sdk.component.utils.C2528l.m13490e(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.C3176k.m18431a():void");
    }

    /* renamed from: b */
    private static List<String> m18432b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.INTERNET");
        arrayList.add("android.permission.ACCESS_NETWORK_STATE");
        arrayList.add("android.permission.WAKE_LOCK");
        return arrayList;
    }
}
