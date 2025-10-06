package com.applovin.impl.sdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.SessionTracker;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.applovin.impl.sdk.utils.w */
/* loaded from: classes.dex */
public class C1814w {
    private static final Set<C1814w> aVB = new HashSet();
    private final Timer aWf;
    private final boolean aWw;
    private final Object ayX = new Object();
    private final C1760n sdk;

    /* renamed from: v */
    private Runnable f5636v;

    /* renamed from: a */
    public static C1814w m9984a(long j2, boolean z, C1760n c1760n, Runnable runnable) {
        return new C1814w(j2, z, c1760n, runnable);
    }

    private C1814w(long j2, boolean z, C1760n c1760n, Runnable runnable) {
        Timer timer = new Timer();
        this.aWf = timer;
        if (j2 < 0) {
            throw new IllegalArgumentException("Cannot create wall clock timer. Invalid timer length: " + j2);
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("Cannot create wall clock timer. Sdk is null");
        }
        if (runnable == null) {
            throw new IllegalArgumentException("Cannot create wall clock timer. Runnable is null.");
        }
        this.aWw = z;
        this.sdk = c1760n;
        this.f5636v = runnable;
        aVB.add(this);
        timer.schedule(m9982Lt(), j2);
    }

    /* renamed from: tT */
    public void m9987tT() {
        synchronized (this.ayX) {
            this.aWf.cancel();
            this.f5636v = null;
            aVB.remove(this);
        }
    }

    /* renamed from: Lt */
    private TimerTask m9982Lt() {
        return new TimerTask() { // from class: com.applovin.impl.sdk.utils.w.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (!C1814w.this.sdk.m9142Ce().isApplicationPaused() || C1814w.this.aWw) {
                    C1814w.this.m9981LH();
                } else {
                    AppLovinBroadcastManager.registerReceiver(new AppLovinBroadcastManager.Receiver() { // from class: com.applovin.impl.sdk.utils.w.1.1
                        @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
                        public void onReceive(Intent intent, Map<String, Object> map) {
                            AppLovinBroadcastManager.unregisterReceiver(this);
                            C1814w.this.m9981LH();
                        }
                    }, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: LH */
    public void m9981LH() {
        Runnable runnable = this.f5636v;
        if (runnable != null) {
            runnable.run();
            m9987tT();
        }
    }
}
