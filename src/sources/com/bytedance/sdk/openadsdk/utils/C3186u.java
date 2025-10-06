package com.bytedance.sdk.openadsdk.utils;

import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.C2985o;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: SimUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.u */
/* loaded from: classes2.dex */
public class C3186u {

    /* renamed from: a */
    private static String f13234a = null;

    /* renamed from: b */
    private static String f13235b = null;

    /* renamed from: c */
    private static String f13236c = null;

    /* renamed from: d */
    private static volatile boolean f13237d = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static void m18486e() {
        String str;
        String str2;
        String str3;
        if (C2985o.m16723a() == null) {
            return;
        }
        f13237d = true;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) C2985o.m16723a().getSystemService("phone");
            try {
                int simState = telephonyManager.getSimState();
                if (simState == 0) {
                    f13237d = false;
                } else if (simState == 1) {
                    f13237d = false;
                }
                C2528l.m13490e("MCC", f13237d ? "Have SIM card" : "No SIM card");
            } catch (Throwable th) {
                C2528l.m13490e("SimUtils", th.getMessage());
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
                f13234a = str;
            }
            if (!TextUtils.isEmpty(str4)) {
                f13235b = str4;
            }
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            f13236c = str3;
        } catch (Throwable unused4) {
        }
    }

    /* renamed from: a */
    public static String m18482a() {
        a.m18487a();
        return f13234a;
    }

    /* renamed from: b */
    public static String m18483b() {
        try {
            a.m18487a();
            if (!f13237d) {
                C2528l.m13490e("MCC", "getMCC".concat(f13237d ? "Have SIM card" : "No SIM card, MCC returns null"));
                return null;
            }
            Configuration configuration = C2985o.m16723a().getResources().getConfiguration();
            String valueOf = configuration.mcc != 0 ? String.valueOf(configuration.mcc) : f13235b;
            C2528l.m13490e("MCC", "config=" + configuration.mcc + ",sMCC=" + f13235b);
            return valueOf;
        } catch (Throwable th) {
            C2528l.m13490e("SimUtils", th.getMessage());
            return null;
        }
    }

    /* renamed from: c */
    public static String m18484c() {
        a.m18487a();
        return f13236c;
    }

    /* compiled from: SimUtils.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.u$a */
    public static class a extends AbstractRunnableC2513h {

        /* renamed from: a */
        public static AtomicBoolean f13238a = new AtomicBoolean(false);

        /* renamed from: b */
        private static final AtomicLong f13239b = new AtomicLong(0);

        public a(String str, int i2) {
            super(str, i2);
        }

        /* renamed from: a */
        public static void m18487a() {
            if (f13238a.get()) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            AtomicLong atomicLong = f13239b;
            if (currentTimeMillis - atomicLong.get() < TTAdConstant.AD_MAX_EVENT_TIME) {
                return;
            }
            atomicLong.set(currentTimeMillis);
            C3162aa.m18255b(new a("UpdateSimStatusTask", 5));
        }

        @Override // java.lang.Runnable
        public void run() {
            f13238a.set(true);
            C3186u.m18486e();
            f13238a.set(false);
        }
    }
}
