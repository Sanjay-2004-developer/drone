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
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.p211g.C2511f;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: TTNetworkUtils.java */
/* renamed from: com.bytedance.sdk.component.utils.v */
/* loaded from: classes2.dex */
public class C2538v {

    /* renamed from: a */
    private static final Object f8731a = new Object();

    /* renamed from: b */
    private static final Map<a, Object> f8732b = new ConcurrentHashMap();

    /* renamed from: c */
    private static AtomicBoolean f8733c = new AtomicBoolean(false);

    /* renamed from: d */
    private static volatile int f8734d = -1;

    /* renamed from: e */
    private static volatile long f8735e = 0;

    /* renamed from: f */
    private static volatile int f8736f = 60000;

    /* renamed from: g */
    private static InterfaceC2532p f8737g = null;

    /* renamed from: h */
    private static final AtomicBoolean f8738h = new AtomicBoolean(false);

    /* compiled from: TTNetworkUtils.java */
    /* renamed from: com.bytedance.sdk.component.utils.v$a */
    public interface a {
        /* renamed from: a */
        void mo13560a(Context context, Intent intent, boolean z, int i2);
    }

    /* renamed from: a */
    public static int m13548a(Context context, long j2) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (f8735e + j2 <= elapsedRealtime) {
            return m13555b(context);
        }
        if (f8734d == -1) {
            return m13555b(context);
        }
        if (elapsedRealtime - f8735e >= f8736f) {
            m13557b(context, (Intent) null, false, false);
        }
        return f8734d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m13557b(final Context context, final Intent intent, final boolean z, final boolean z2) {
        if (!z && z2) {
            f8734d = 0;
        } else if (f8738h.compareAndSet(false, true)) {
            C2511f.m13401b(new AbstractRunnableC2513h("getNetworkType") { // from class: com.bytedance.sdk.component.utils.v.1
                @Override // java.lang.Runnable
                public void run() {
                    int unused = C2538v.f8734d = z2 ? 0 : C2538v.m13555b(context);
                    C2538v.f8738h.set(false);
                    if (z) {
                        C2538v.m13556b(context, intent, C2538v.f8734d, z2);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m13556b(Context context, Intent intent, int i2, boolean z) {
        Map<a, Object> map = f8732b;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (a aVar : map.keySet()) {
            if (aVar != null) {
                aVar.mo13560a(context, intent, !z, i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static int m13555b(Context context) {
        f8734d = m13558c(context);
        f8735e = SystemClock.elapsedRealtime();
        return f8734d;
    }

    /* renamed from: c */
    private static int m13558c(Context context) {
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
                        InterfaceC2532p interfaceC2532p = f8737g;
                        return (interfaceC2532p == null || !interfaceC2532p.m13515a(context, telephonyManager)) ? 5 : 6;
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

    /* renamed from: a */
    public static void m13553a(a aVar, Context context) {
        if (aVar == null) {
            return;
        }
        if (!f8733c.get()) {
            try {
                context.registerReceiver(new b(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                f8733c.set(true);
            } catch (Throwable unused) {
            }
        }
        f8732b.put(aVar, f8731a);
    }

    /* renamed from: a */
    public static void m13552a(a aVar) {
        if (aVar == null) {
            return;
        }
        f8732b.remove(aVar);
    }

    /* compiled from: TTNetworkUtils.java */
    /* renamed from: com.bytedance.sdk.component.utils.v$b */
    private static class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z = false;
            boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
            if (C2538v.f8732b != null && C2538v.f8732b.size() > 0) {
                z = true;
            }
            C2538v.m13557b(context, intent, z, booleanExtra);
        }
    }
}
