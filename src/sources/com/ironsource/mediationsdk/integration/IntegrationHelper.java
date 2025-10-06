package com.ironsource.mediationsdk.integration;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.mediationsdk.C7044g0;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.utils.IronSourceUtils;

/* loaded from: classes3.dex */
public class IntegrationHelper {

    /* renamed from: a */
    private static final String f16034a = "IntegrationHelper";

    /* renamed from: b */
    private static final String f16035b = "4.1";

    /* renamed from: c */
    private static final String f16036c = "4.3";

    /* renamed from: com.ironsource.mediationsdk.integration.IntegrationHelper$a */
    class C7055a extends Thread {

        /* renamed from: a */
        final /* synthetic */ Context f16037a;

        C7055a(Context context) {
            this.f16037a = context;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                Log.w(IntegrationHelper.f16034a, "--------------- Google Play Services --------------");
                if (this.f16037a.getPackageManager().getApplicationInfo(this.f16037a.getPackageName(), 128).metaData.containsKey("com.google.android.gms.version")) {
                    Log.i(IntegrationHelper.f16034a, "Google Play Services - VERIFIED");
                    String mo21651b = C7044g0.m21602o().mo21651b(this.f16037a);
                    if (!TextUtils.isEmpty(mo21651b)) {
                        Log.i(IntegrationHelper.f16034a, "GAID is: " + mo21651b + " (use this for test devices)");
                    }
                } else {
                    Log.e(IntegrationHelper.f16034a, "Google Play Services - MISSING");
                }
            } catch (Exception unused) {
                Log.e(IntegrationHelper.f16034a, "Google Play Services - MISSING");
            }
        }
    }

    /* renamed from: a */
    private static IntegrationData m21797a(Context context, String str) {
        String str2;
        try {
            IntegrationData integrationData = (IntegrationData) Class.forName(str).getMethod("getIntegrationData", Context.class).invoke(null, context);
            Log.i(f16034a, "Adapter " + integrationData.version + " - VERIFIED");
            return integrationData;
        } catch (ClassNotFoundException unused) {
            str2 = "Adapter - MISSING";
            Log.e(f16034a, str2);
            return null;
        } catch (Exception unused2) {
            str2 = "Adapter version - NOT VERIFIED";
            Log.e(f16034a, str2);
            return null;
        }
    }

    /* renamed from: a */
    private static void m21798a(Context context) {
        new C7055a(context).start();
    }

    /* renamed from: a */
    private static void m21799a(String str) {
        try {
            Log.i(f16034a, "SDK Version - " + ((String) Class.forName(str).getMethod("getAdapterSDKVersion", new Class[0]).invoke(null, new Object[0])));
        } catch (Exception unused) {
            Log.w("validateSDKVersion", "Unable to get SDK version");
        }
    }

    /* renamed from: a */
    private static boolean m21800a(IntegrationData integrationData) {
        if (integrationData.version.startsWith(f16035b) || integrationData.version.startsWith(f16036c)) {
            Log.i(f16034a, "Adapter - VERIFIED");
            return true;
        }
        Log.e(f16034a, integrationData.name + " adapter " + integrationData.version + " is incompatible with SDK version " + IronSourceUtils.getSDKVersion() + ", please update your adapter to version 4.1.*");
        return false;
    }

    /* renamed from: b */
    private static void m21801b(Context context) {
        Log.i(f16034a, "*** Permissions ***");
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.checkPermission("android.permission.INTERNET", context.getPackageName()) == 0) {
            Log.i(f16034a, "android.permission.INTERNET - VERIFIED");
        } else {
            Log.e(f16034a, "android.permission.INTERNET - MISSING");
        }
        if (packageManager.checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0) {
            Log.i(f16034a, "android.permission.ACCESS_NETWORK_STATE - VERIFIED");
        } else {
            Log.e(f16034a, "android.permission.ACCESS_NETWORK_STATE - MISSING");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0087 A[Catch: Exception -> 0x009a, TryCatch #0 {Exception -> 0x009a, blocks: (B:3:0x0007, B:14:0x0046, B:15:0x0060, B:19:0x0087, B:21:0x008f, B:24:0x0096, B:30:0x0021, B:33:0x002b, B:36:0x0035), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m21802b(android.content.Context r9, java.lang.String r10) {
        /*
            java.lang.String r0 = "IntegrationHelper"
            java.lang.String r1 = "com.ironsource.adapters."
            java.lang.String r2 = "--------------- "
            r3 = 0
            java.lang.String r4 = com.ironsource.environment.StringUtils.toLowerCase(r10)     // Catch: java.lang.Exception -> L9a
            int r5 = r4.hashCode()     // Catch: java.lang.Exception -> L9a
            r6 = -1875652737(0xffffffff9033cf7f, float:-3.5461375E-29)
            r7 = 2
            r8 = 1
            if (r5 == r6) goto L35
            r6 = 92668925(0x58603fd, float:1.2602765E-35)
            if (r5 == r6) goto L2b
            r6 = 497130182(0x1da19ac6, float:4.2776377E-21)
            if (r5 == r6) goto L21
            goto L3f
        L21:
            java.lang.String r5 = "facebook"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Exception -> L9a
            if (r4 == 0) goto L3f
            r4 = 1
            goto L40
        L2b:
            java.lang.String r5 = "admob"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Exception -> L9a
            if (r4 == 0) goto L3f
            r4 = 2
            goto L40
        L35:
            java.lang.String r5 = "supersonicads"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Exception -> L9a
            if (r4 == 0) goto L3f
            r4 = 0
            goto L40
        L3f:
            r4 = -1
        L40:
            if (r4 == 0) goto L5e
            if (r4 == r8) goto L5b
            if (r4 == r7) goto L58
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L9a
            r4.<init>(r2)     // Catch: java.lang.Exception -> L9a
            r4.append(r10)     // Catch: java.lang.Exception -> L9a
            java.lang.String r2 = " --------------"
            r4.append(r2)     // Catch: java.lang.Exception -> L9a
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Exception -> L9a
            goto L60
        L58:
            java.lang.String r2 = "--------------- Google (AdMob and Ad Manager) --------------"
            goto L60
        L5b:
            java.lang.String r2 = "--------------- Meta --------------"
            goto L60
        L5e:
            java.lang.String r2 = "--------------- IronSource --------------"
        L60:
            android.util.Log.i(r0, r2)     // Catch: java.lang.Exception -> L9a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L9a
            r2.<init>(r1)     // Catch: java.lang.Exception -> L9a
            java.lang.String r1 = com.ironsource.environment.StringUtils.toLowerCase(r10)     // Catch: java.lang.Exception -> L9a
            r2.append(r1)     // Catch: java.lang.Exception -> L9a
            java.lang.String r1 = "."
            r2.append(r1)     // Catch: java.lang.Exception -> L9a
            r2.append(r10)     // Catch: java.lang.Exception -> L9a
            java.lang.String r1 = "Adapter"
            r2.append(r1)     // Catch: java.lang.Exception -> L9a
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L9a
            com.ironsource.mediationsdk.IntegrationData r9 = m21797a(r9, r1)     // Catch: java.lang.Exception -> L9a
            if (r9 != 0) goto L87
            return r3
        L87:
            java.lang.String r2 = "SupersonicAds"
            boolean r2 = r10.equalsIgnoreCase(r2)     // Catch: java.lang.Exception -> L9a
            if (r2 != 0) goto L96
            boolean r9 = m21800a(r9)     // Catch: java.lang.Exception -> L9a
            if (r9 != 0) goto L96
            return r3
        L96:
            m21799a(r1)     // Catch: java.lang.Exception -> L9a
            return r8
        L9a:
            r9 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "isAdapterValid "
            r1.<init>(r2)
            r1.append(r10)
            java.lang.String r10 = r1.toString()
            android.util.Log.e(r0, r10, r9)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.integration.IntegrationHelper.m21802b(android.content.Context, java.lang.String):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        if (r6.equals("facebook") == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b1, code lost:
    
        if (r6.equals("facebook") == false) goto L28;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x00c5. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void validateIntegration(android.content.Context r22) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.integration.IntegrationHelper.validateIntegration(android.content.Context):void");
    }
}
