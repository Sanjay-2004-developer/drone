package com.applovin.exoplayer2.p063l;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.applovin.exoplayer2.l.w */
/* loaded from: classes.dex */
public final class C1415w {
    private static C1415w acF;
    private final Handler acG = new Handler(Looper.getMainLooper());

    /* renamed from: Zl */
    private final CopyOnWriteArrayList<WeakReference<b>> f5102Zl = new CopyOnWriteArrayList<>();
    private final Object acH = new Object();
    private int aaa = 0;

    /* renamed from: com.applovin.exoplayer2.l.w$b */
    public interface b {
        void onNetworkTypeChanged(int i2);
    }

    /* renamed from: com.applovin.exoplayer2.l.w$a */
    public static final class a {
        private static volatile boolean acI;
    }

    /* renamed from: k */
    public static synchronized C1415w m6042k(Context context) {
        C1415w c1415w;
        synchronized (C1415w.class) {
            if (acF == null) {
                acF = new C1415w(context);
            }
            c1415w = acF;
        }
        return c1415w;
    }

    private C1415w(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new c(), intentFilter);
    }

    /* renamed from: a */
    public void m6046a(final b bVar) {
        m6045pd();
        this.f5102Zl.add(new WeakReference<>(bVar));
        this.acG.post(new Runnable() { // from class: com.applovin.exoplayer2.l.w$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1415w.this.m6040b(bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m6040b(b bVar) {
        bVar.onNetworkTypeChanged(m6047pc());
    }

    /* renamed from: pc */
    public int m6047pc() {
        int i2;
        synchronized (this.acH) {
            i2 = this.aaa;
        }
        return i2;
    }

    /* renamed from: pd */
    private void m6045pd() {
        Iterator<WeakReference<b>> it = this.f5102Zl.iterator();
        while (it.hasNext()) {
            WeakReference<b> next = it.next();
            if (next.get() == null) {
                this.f5102Zl.remove(next);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fw */
    public void m6041fw(int i2) {
        synchronized (this.acH) {
            if (this.aaa == i2) {
                return;
            }
            this.aaa = i2;
            Iterator<WeakReference<b>> it = this.f5102Zl.iterator();
            while (it.hasNext()) {
                WeakReference<b> next = it.next();
                b bVar = next.get();
                if (bVar != null) {
                    bVar.onNetworkTypeChanged(i2);
                } else {
                    this.f5102Zl.remove(next);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static int m6043l(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i2 = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i2 = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return m6038a(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i2;
    }

    /* renamed from: a */
    private static int m6038a(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return C1392ai.acV >= 29 ? 9 : 0;
        }
    }

    /* renamed from: com.applovin.exoplayer2.l.w$c */
    private final class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int m6043l = C1415w.m6043l(context);
            if (C1392ai.acV >= 29 && !a.acI && m6043l == 5) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) C1383a.checkNotNull((TelephonyManager) context.getSystemService("phone"));
                    d dVar = new d();
                    if (C1392ai.acV < 31) {
                        telephonyManager.listen(dVar, 1);
                    } else {
                        telephonyManager.listen(dVar, 1048576);
                    }
                    telephonyManager.listen(dVar, 0);
                    return;
                } catch (RuntimeException unused) {
                }
            }
            C1415w.this.m6041fw(m6043l);
        }
    }

    /* renamed from: com.applovin.exoplayer2.l.w$d */
    private class d extends PhoneStateListener {
        private d() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onServiceStateChanged(ServiceState serviceState) {
            String serviceState2 = serviceState == null ? "" : serviceState.toString();
            C1415w.this.m6041fw(serviceState2.contains("nrState=CONNECTED") || serviceState2.contains("nrState=NOT_RESTRICTED") ? 10 : 5);
        }

        @Override // android.telephony.PhoneStateListener
        public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
            int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
            C1415w.this.m6041fw(overrideNetworkType == 3 || overrideNetworkType == 4 ? 10 : 5);
        }
    }
}
