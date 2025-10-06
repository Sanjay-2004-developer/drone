package com.bytedance.sdk.openadsdk.utils;

import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: SimUtils.java */
/* loaded from: classes2.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    private static String f7755a = null;

    /* renamed from: b, reason: collision with root package name */
    private static String f7756b = null;

    /* renamed from: c, reason: collision with root package name */
    private static String f7757c = null;

    /* renamed from: d, reason: collision with root package name */
    private static volatile boolean f7758d = true;

    /* JADX INFO: Access modifiers changed from: private */
    public static void e() {
        String str;
        String str2;
        String str3;
        if (com.bytedance.sdk.openadsdk.core.o.a() == null) {
            return;
        }
        f7758d = true;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) com.bytedance.sdk.openadsdk.core.o.a().getSystemService("phone");
            try {
                int simState = telephonyManager.getSimState();
                if (simState == 0) {
                    f7758d = false;
                } else if (simState == 1) {
                    f7758d = false;
                }
                com.bytedance.sdk.component.utils.l.e("MCC", f7758d ? "Have SIM card" : "No SIM card");
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.l.e("SimUtils", th.getMessage());
            }
            String str4 = null;
            try {
                str = telephonyManager.getSimOperatorName();
            } catch (Throwable unused) {
                str = null;
            }
            try {
                str2 = telephonyManager.getNetworkOperator();
            } catch (Throwable unused2) {
                str2 = null;
            }
            if (str2 == null || str2.length() < 5) {
                try {
                    str2 = telephonyManager.getSimOperator();
                } catch (Throwable unused3) {
                }
            }
            if (TextUtils.isEmpty(str2) || str2.length() <= 4) {
                str3 = null;
            } else {
                String substring = str2.substring(0, 3);
                str3 = str2.substring(3);
                str4 = substring;
            }
            if (!TextUtils.isEmpty(str)) {
                f7755a = str;
            }
            if (!TextUtils.isEmpty(str4)) {
                f7756b = str4;
            }
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            f7757c = str3;
        } catch (Throwable unused4) {
        }
    }

    public static String a() {
        a.a();
        return f7755a;
    }

    public static String b() {
        try {
            a.a();
            if (!f7758d) {
                com.bytedance.sdk.component.utils.l.e("MCC", "getMCC".concat(f7758d ? "Have SIM card" : "No SIM card, MCC returns null"));
                return null;
            }
            Configuration configuration = com.bytedance.sdk.openadsdk.core.o.a().getResources().getConfiguration();
            String valueOf = configuration.mcc != 0 ? String.valueOf(configuration.mcc) : f7756b;
            com.bytedance.sdk.component.utils.l.e("MCC", "config=" + configuration.mcc + ",sMCC=" + f7756b);
            return valueOf;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("SimUtils", th.getMessage());
            return null;
        }
    }

    public static String c() {
        a.a();
        return f7757c;
    }

    /* compiled from: SimUtils.java */
    public static class a extends com.bytedance.sdk.component.g.h {

        /* renamed from: a, reason: collision with root package name */
        public static AtomicBoolean f7759a = new AtomicBoolean(false);

        /* renamed from: b, reason: collision with root package name */
        private static final AtomicLong f7760b = new AtomicLong(0);

        public a(String str, int i2) {
            super(str, i2);
        }

        public static void a() {
            if (f7759a.get()) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            AtomicLong atomicLong = f7760b;
            if (currentTimeMillis - atomicLong.get() < TTAdConstant.AD_MAX_EVENT_TIME) {
                return;
            }
            atomicLong.set(currentTimeMillis);
            aa.b(new a("UpdateSimStatusTask", 5));
        }

        @Override // java.lang.Runnable
        public void run() {
            f7759a.set(true);
            u.e();
            f7759a.set(false);
        }
    }
}
