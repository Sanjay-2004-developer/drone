package com.applovin.impl.sdk;

import android.util.Log;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ironsource.sdk.constants.a;

/* loaded from: classes.dex */
public class x {
    private static n aFm;
    private final n sdk;

    x(n nVar) {
        this.sdk = nVar;
        if (nVar.Bq()) {
            return;
        }
        aFm = nVar;
        cJ("SDK Session Begin");
    }

    private void cJ(String str) {
        com.applovin.impl.sdk.utils.n nVar = new com.applovin.impl.sdk.utils.n();
        nVar.Lo().dz(str).Lo();
        D("AppLovinSdk", nVar.toString());
    }

    public void C(String str, String str2) {
        if (y(this.sdk)) {
            b(str, str2, false);
        }
    }

    private void b(String str, String str2, boolean z) {
        int intValue;
        if (StringUtils.isValidString(str2) && (intValue = ((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.aKy)).intValue()) > 0) {
            int length = str2.length();
            int i2 = ((length + intValue) - 1) / intValue;
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i3 * intValue;
                int min = Math.min(length, i4 + intValue);
                if (z) {
                    Log.d(str, str2.substring(i4, min));
                } else {
                    f(str, str2.substring(i4, min));
                }
            }
        }
    }

    public void f(String str, String str2) {
        Log.d("AppLovinSdk", a.i.f11175d + str + "] " + str2);
    }

    public void g(String str, String str2) {
        Log.i("AppLovinSdk", a.i.f11175d + str + "] " + str2);
    }

    public void h(String str, String str2) {
        b(str, str2, (Throwable) null);
    }

    public void b(String str, String str2, Throwable th) {
        Log.w("AppLovinSdk", a.i.f11175d + str + "] " + str2, th);
    }

    public void i(String str, String str2) {
        c(str, str2, null);
    }

    public void c(String str, String str2, Throwable th) {
        Log.e("AppLovinSdk", a.i.f11175d + str + "] " + str2, th);
    }

    public static void D(String str, String str2) {
        Log.d("AppLovinSdk", a.i.f11175d + str + "] " + str2);
    }

    public static void E(String str, String str2) {
        Log.i("AppLovinSdk", a.i.f11175d + str + "] " + str2);
    }

    public static void F(String str, String str2) {
        Log.w("AppLovinSdk", a.i.f11175d + str + "] " + str2);
    }

    public static void G(String str, String str2) {
        n nVar = aFm;
        if (nVar == null) {
            return;
        }
        nVar.BN();
        if (Fn()) {
            aFm.BN().h(str, str2);
        }
    }

    public static void H(String str, String str2) {
        e(str, str2, null);
    }

    public static void e(String str, String str2, Throwable th) {
        Log.e("AppLovinSdk", a.i.f11175d + str + "] " + str2, th);
    }

    public static void f(String str, String str2, Throwable th) {
        n nVar = aFm;
        if (nVar == null) {
            return;
        }
        nVar.BN();
        if (Fn()) {
            aFm.BN().c(str, str2, th);
        }
    }

    public static boolean Fn() {
        n nVar = aFm;
        return nVar == null || y(nVar);
    }

    public static boolean y(n nVar) {
        return nVar != null && nVar.BP().isVerboseLoggingEnabled();
    }

    public static void logApiCall(String str, String str2) {
        D(str, str2);
    }
}
