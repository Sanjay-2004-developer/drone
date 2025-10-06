package com.mbridge.msdk.p330f;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.GoogleApiAvailability;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: CronetEnvironmentCheckUtil.java */
/* renamed from: com.mbridge.msdk.f.b */
/* loaded from: classes3.dex */
public final class C7524b {

    /* renamed from: a */
    public static String f20083a = "";

    /* renamed from: b */
    private static boolean f20084b = false;

    /* renamed from: d */
    private static String m25065d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create(1, "org.chromium.net.impl.JavaCronetProvider"));
        arrayList.add(Pair.create(2, "org.chromium.net.impl.NativeCronetProvider"));
        arrayList.add(Pair.create(3, "com.google.android.gms.net.PlayServicesCronetProvider"));
        arrayList.add(Pair.create(4, "com.google.android.gms.net.GmsCoreCronetProvider"));
        try {
            StringBuilder sb = new StringBuilder();
            ClassLoader classLoader = C7535b.m25216d().m25238g().getClassLoader();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                try {
                    if (!TextUtils.isEmpty(classLoader.loadClass((String) pair.second).getConstructor(Context.class).newInstance(C7535b.m25216d().m25238g()).getClass().getName())) {
                        if (sb.length() > 0) {
                            sb.append(",");
                        }
                        sb.append(pair.first);
                    }
                } catch (Throwable th) {
                    C7712aa.m26198d("CronetEnvCheckUtil", th.getMessage());
                }
            }
            return sb.toString();
        } catch (Throwable th2) {
            C7712aa.m26198d("CronetEnvCheckUtil", th2.getMessage());
            return "";
        }
    }

    /* renamed from: b */
    public static boolean m25063b() {
        return C7714ac.m26204a().m26215a("cronet_engine_open", false) && f20084b;
    }

    /* renamed from: c */
    public static boolean m25064c() {
        return f20084b;
    }

    /* renamed from: a */
    public static boolean m25062a(boolean z) {
        return f20084b && z;
    }

    /* renamed from: a */
    public static void m25061a() {
        boolean z = true;
        if (C7714ac.m26204a().m26215a("cronet_env_check", true)) {
            try {
                Class.forName("com.google.android.gms.common.GoogleApiAvailability");
                GoogleApiAvailability.getInstance().getApkVersion(C7535b.m25216d().m25238g());
                GoogleApiAvailability.getInstance().verifyGooglePlayServicesIsAvailable(C7535b.m25216d().m25238g(), 11925000);
                try {
                    String m25065d = m25065d();
                    if (TextUtils.isEmpty(m25065d)) {
                        z = false;
                    }
                    f20084b = z;
                    if (z) {
                        f20083a = m25065d;
                    }
                } catch (Throwable th) {
                    C7712aa.m26198d("CronetEnvCheckUtil", th.getMessage());
                }
            } catch (Throwable th2) {
                C7712aa.m26198d("CronetEnvCheckUtil", th2.getMessage());
                f20084b = false;
            }
        }
    }
}
