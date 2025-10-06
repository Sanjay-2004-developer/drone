package com.ironsource.environment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import com.ironsource.environment.thread.IronSourceThreadManager;

/* loaded from: classes3.dex */
public class NetworkStateReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private ConnectivityManager f14557a;

    /* renamed from: b */
    private InterfaceC6902k f14558b;

    /* renamed from: c */
    private boolean f14559c = false;

    /* renamed from: com.ironsource.environment.NetworkStateReceiver$a */
    class RunnableC6886a implements Runnable {
        RunnableC6886a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NetworkStateReceiver.this.f14558b != null) {
                NetworkStateReceiver.this.f14558b.mo20608a(NetworkStateReceiver.this.f14559c);
            }
        }
    }

    public NetworkStateReceiver(Context context, InterfaceC6902k interfaceC6902k) {
        this.f14558b = interfaceC6902k;
        if (context != null) {
            this.f14557a = (ConnectivityManager) context.getSystemService("connectivity");
        }
        m20509a();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0021 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m20509a() {
        /*
            r4 = this;
            boolean r0 = r4.f14559c
            android.net.ConnectivityManager r1 = r4.f14557a
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1a
            android.net.NetworkInfo r1 = r1.getActiveNetworkInfo()     // Catch: java.lang.Exception -> L1a
            if (r1 == 0) goto L16
            boolean r1 = r1.isConnectedOrConnecting()     // Catch: java.lang.Exception -> L1a
            if (r1 == 0) goto L16
            r1 = 1
            goto L17
        L16:
            r1 = 0
        L17:
            r4.f14559c = r1     // Catch: java.lang.Exception -> L1a
            goto L1c
        L1a:
            r4.f14559c = r3
        L1c:
            boolean r1 = r4.f14559c
            if (r0 == r1) goto L21
            goto L22
        L21:
            r2 = 0
        L22:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.environment.NetworkStateReceiver.m20509a():boolean");
    }

    /* renamed from: b */
    private void m20510b() {
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new RunnableC6886a());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getExtras() == null || !m20509a()) {
            return;
        }
        m20510b();
    }
}
