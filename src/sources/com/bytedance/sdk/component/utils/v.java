package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: TTNetworkUtils.java */
/* loaded from: classes2.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f4033a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static final Map<a, Object> f4034b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    private static AtomicBoolean f4035c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    private static volatile int f4036d = -1;

    /* renamed from: e, reason: collision with root package name */
    private static volatile long f4037e = 0;

    /* renamed from: f, reason: collision with root package name */
    private static volatile int f4038f = 60000;

    /* renamed from: g, reason: collision with root package name */
    private static p f4039g = null;

    /* renamed from: h, reason: collision with root package name */
    private static final AtomicBoolean f4040h = new AtomicBoolean(false);

    /* compiled from: TTNetworkUtils.java */
    public interface a {
        void a(Context context, Intent intent, boolean z, int i2);
    }

    public static int a(Context context, long j2) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (f4037e + j2 <= elapsedRealtime) {
            return b(context);
        }
        if (f4036d == -1) {
            return b(context);
        }
        if (elapsedRealtime - f4037e >= f4038f) {
            b(context, (Intent) null, false, false);
        }
        return f4036d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final Context context, final Intent intent, final boolean z, final boolean z2) {
        if (!z && z2) {
            f4036d = 0;
        } else if (f4040h.compareAndSet(false, true)) {
            com.bytedance.sdk.component.g.f.b(new com.bytedance.sdk.component.g.h("getNetworkType") { // from class: com.bytedance.sdk.component.utils.v.1
                @Override // java.lang.Runnable
                public void run() {
                    int unused = v.f4036d = z2 ? 0 : v.b(context);
                    v.f4040h.set(false);
                    if (z) {
                        v.b(context, intent, v.f4036d, z2);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, Intent intent, int i2, boolean z) {
        Map<a, Object> map = f4034b;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (a aVar : map.keySet()) {
            if (aVar != null) {
                aVar.a(context, intent, !z, i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(Context context) {
        f4036d = c(context);
        f4037e = SystemClock.elapsedRealtime();
        return f4036d;
    }

    private static int c(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    return type != 1 ? 1 : 4;
                }
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return 2;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return 3;
                    case 13:
                    case 18:
                    case 19:
                        p pVar = f4039g;
                        return (pVar == null || !pVar.a(context, telephonyManager)) ? 5 : 6;
                    case 20:
                        return 6;
                    default:
                        String subtypeName = activeNetworkInfo.getSubtypeName();
                        return (TextUtils.isEmpty(subtypeName) || !(subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000"))) ? 1 : 3;
                }
            }
            return 0;
        } catch (Throwable unused) {
            return 1;
        }
    }

    public static void a(a aVar, Context context) {
        if (aVar == null) {
            return;
        }
        if (!f4035c.get()) {
            try {
                context.registerReceiver(new b(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                f4035c.set(true);
            } catch (Throwable unused) {
            }
        }
        f4034b.put(aVar, f4033a);
    }

    public static void a(a aVar) {
        if (aVar == null) {
            return;
        }
        f4034b.remove(aVar);
    }

    /* compiled from: TTNetworkUtils.java */
    private static class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z = false;
            boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
            if (v.f4034b != null && v.f4034b.size() > 0) {
                z = true;
            }
            v.b(context, intent, z, booleanExtra);
        }
    }
}
