package com.mbridge.msdk.f;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.GoogleApiAvailability;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: CronetEnvironmentCheckUtil.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static String f13274a = "";

    /* renamed from: b, reason: collision with root package name */
    private static boolean f13275b = false;

    private static String d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create(1, "org.chromium.net.impl.JavaCronetProvider"));
        arrayList.add(Pair.create(2, "org.chromium.net.impl.NativeCronetProvider"));
        arrayList.add(Pair.create(3, "com.google.android.gms.net.PlayServicesCronetProvider"));
        arrayList.add(Pair.create(4, "com.google.android.gms.net.GmsCoreCronetProvider"));
        try {
            StringBuilder sb = new StringBuilder();
            ClassLoader classLoader = com.mbridge.msdk.foundation.controller.b.d().g().getClassLoader();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                try {
                    if (!TextUtils.isEmpty(classLoader.loadClass((String) pair.second).getConstructor(Context.class).newInstance(com.mbridge.msdk.foundation.controller.b.d().g()).getClass().getName())) {
                        if (sb.length() > 0) {
                            sb.append(",");
                        }
                        sb.append(pair.first);
                    }
                } catch (Throwable th) {
                    aa.d("CronetEnvCheckUtil", th.getMessage());
                }
            }
            return sb.toString();
        } catch (Throwable th2) {
            aa.d("CronetEnvCheckUtil", th2.getMessage());
            return "";
        }
    }

    public static boolean b() {
        return ac.a().a("cronet_engine_open", false) && f13275b;
    }

    public static boolean c() {
        return f13275b;
    }

    public static boolean a(boolean z) {
        return f13275b && z;
    }

    public static void a() {
        boolean z = true;
        if (ac.a().a("cronet_env_check", true)) {
            try {
                Class.forName("com.google.android.gms.common.GoogleApiAvailability");
                GoogleApiAvailability.getInstance().getApkVersion(com.mbridge.msdk.foundation.controller.b.d().g());
                GoogleApiAvailability.getInstance().verifyGooglePlayServicesIsAvailable(com.mbridge.msdk.foundation.controller.b.d().g(), 11925000);
                try {
                    String d2 = d();
                    if (TextUtils.isEmpty(d2)) {
                        z = false;
                    }
                    f13275b = z;
                    if (z) {
                        f13274a = d2;
                    }
                } catch (Throwable th) {
                    aa.d("CronetEnvCheckUtil", th.getMessage());
                }
            } catch (Throwable th2) {
                aa.d("CronetEnvCheckUtil", th2.getMessage());
                f13275b = false;
            }
        }
    }
}
