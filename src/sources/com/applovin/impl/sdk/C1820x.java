package com.applovin.impl.sdk;

import android.util.Log;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1805n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ironsource.sdk.constants.C7198a;

/* renamed from: com.applovin.impl.sdk.x */
/* loaded from: classes.dex */
public class C1820x {
    private static C1760n aFm;
    private final C1760n sdk;

    C1820x(C1760n c1760n) {
        this.sdk = c1760n;
        if (c1760n.m9120Bq()) {
            return;
        }
        aFm = c1760n;
        m10026cJ("SDK Session Begin");
    }

    /* renamed from: cJ */
    private void m10026cJ(String str) {
        C1805n c1805n = new C1805n();
        c1805n.m9808Lo().m9813dz(str).m9808Lo();
        m10019D("AppLovinSdk", c1805n.toString());
    }

    /* renamed from: C */
    public void m10030C(String str, String str2) {
        if (m10029y(this.sdk)) {
            m10025b(str, str2, false);
        }
    }

    /* renamed from: b */
    private void m10025b(String str, String str2, boolean z) {
        int intValue;
        if (StringUtils.isValidString(str2) && (intValue = ((Integer) this.sdk.m9165a(C1709b.aKy)).intValue()) > 0) {
            int length = str2.length();
            int i2 = ((length + intValue) - 1) / intValue;
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i3 * intValue;
                int min = Math.min(length, i4 + intValue);
                if (z) {
                    Log.d(str, str2.substring(i4, min));
                } else {
                    m10033f(str, str2.substring(i4, min));
                }
            }
        }
    }

    /* renamed from: f */
    public void m10033f(String str, String str2) {
        Log.d("AppLovinSdk", C7198a.i.f17667d + str + "] " + str2);
    }

    /* renamed from: g */
    public void m10034g(String str, String str2) {
        Log.i("AppLovinSdk", C7198a.i.f17667d + str + "] " + str2);
    }

    /* renamed from: h */
    public void m10035h(String str, String str2) {
        m10031b(str, str2, (Throwable) null);
    }

    /* renamed from: b */
    public void m10031b(String str, String str2, Throwable th) {
        Log.w("AppLovinSdk", C7198a.i.f17667d + str + "] " + str2, th);
    }

    /* renamed from: i */
    public void m10036i(String str, String str2) {
        m10032c(str, str2, null);
    }

    /* renamed from: c */
    public void m10032c(String str, String str2, Throwable th) {
        Log.e("AppLovinSdk", C7198a.i.f17667d + str + "] " + str2, th);
    }

    /* renamed from: D */
    public static void m10019D(String str, String str2) {
        Log.d("AppLovinSdk", C7198a.i.f17667d + str + "] " + str2);
    }

    /* renamed from: E */
    public static void m10020E(String str, String str2) {
        Log.i("AppLovinSdk", C7198a.i.f17667d + str + "] " + str2);
    }

    /* renamed from: F */
    public static void m10021F(String str, String str2) {
        Log.w("AppLovinSdk", C7198a.i.f17667d + str + "] " + str2);
    }

    /* renamed from: G */
    public static void m10023G(String str, String str2) {
        C1760n c1760n = aFm;
        if (c1760n == null) {
            return;
        }
        c1760n.m9105BN();
        if (m10022Fn()) {
            aFm.m9105BN().m10035h(str, str2);
        }
    }

    /* renamed from: H */
    public static void m10024H(String str, String str2) {
        m10027e(str, str2, null);
    }

    /* renamed from: e */
    public static void m10027e(String str, String str2, Throwable th) {
        Log.e("AppLovinSdk", C7198a.i.f17667d + str + "] " + str2, th);
    }

    /* renamed from: f */
    public static void m10028f(String str, String str2, Throwable th) {
        C1760n c1760n = aFm;
        if (c1760n == null) {
            return;
        }
        c1760n.m9105BN();
        if (m10022Fn()) {
            aFm.m9105BN().m10032c(str, str2, th);
        }
    }

    /* renamed from: Fn */
    public static boolean m10022Fn() {
        C1760n c1760n = aFm;
        return c1760n == null || m10029y(c1760n);
    }

    /* renamed from: y */
    public static boolean m10029y(C1760n c1760n) {
        return c1760n != null && c1760n.m9107BP().isVerboseLoggingEnabled();
    }

    public static void logApiCall(String str, String str2) {
        m10019D(str, str2);
    }
}
