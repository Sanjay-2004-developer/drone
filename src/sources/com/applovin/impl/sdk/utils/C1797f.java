package com.applovin.impl.sdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.SessionTracker;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: com.applovin.impl.sdk.utils.f */
/* loaded from: classes.dex */
public class C1797f implements AppLovinBroadcastManager.Receiver {
    private static final Set<C1797f> aVB = new HashSet();
    private final C1809r ayU;
    private final C1760n sdk;

    /* renamed from: a */
    public static C1797f m9643a(long j2, C1760n c1760n, Runnable runnable) {
        return new C1797f(j2, c1760n, runnable);
    }

    private C1797f(long j2, C1760n c1760n, final Runnable runnable) {
        this.ayU = C1809r.m9852b(j2, c1760n, new Runnable() { // from class: com.applovin.impl.sdk.utils.f$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1797f.this.m9644j(runnable);
            }
        });
        this.sdk = c1760n;
        aVB.add(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public /* synthetic */ void m9644j(Runnable runnable) {
        m9646tT();
        if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: tT */
    public void m9646tT() {
        this.ayU.m9855tT();
        AppLovinBroadcastManager.unregisterReceiver(this);
        aVB.remove(this);
    }

    /* renamed from: AH */
    public long m9645AH() {
        return this.ayU.m9854AH();
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map<String, Object> map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.ayU.pause();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            this.ayU.resume();
        }
    }
}
