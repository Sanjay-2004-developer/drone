package com.applovin.exoplayer2.p063l;

import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: com.applovin.exoplayer2.l.b */
/* loaded from: classes.dex */
public final class C1394b {
    private static Method abI;

    /* renamed from: a */
    public static IBinder m5933a(Bundle bundle, String str) {
        if (C1392ai.acV >= 18) {
            return bundle.getBinder(str);
        }
        return m5934b(bundle, str);
    }

    /* renamed from: b */
    private static IBinder m5934b(Bundle bundle, String str) {
        Method method = abI;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("getIBinder", String.class);
                abI = method2;
                method2.setAccessible(true);
                method = abI;
            } catch (NoSuchMethodException e2) {
                C1409q.m5995a("BundleUtil", "Failed to retrieve getIBinder method", e2);
                return null;
            }
        }
        try {
            return (IBinder) method.invoke(bundle, str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e3) {
            C1409q.m5995a("BundleUtil", "Failed to invoke getIBinder via reflection", e3);
            return null;
        }
    }
}
