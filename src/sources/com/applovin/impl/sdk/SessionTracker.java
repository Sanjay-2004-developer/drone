package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1719f;
import com.applovin.impl.sdk.utils.AbstractC1792a;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.ironsource.sdk.constants.C7198a;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public class SessionTracker {
    public static final String ACTION_APPLICATION_PAUSED = "com.applovin.application_paused";
    public static final String ACTION_APPLICATION_RESUMED = "com.applovin.application_resumed";
    private final AtomicBoolean aFD = new AtomicBoolean();
    private final AtomicBoolean aFE = new AtomicBoolean();
    private final AtomicInteger aFF = new AtomicInteger();
    private final AtomicLong aFG = new AtomicLong();
    private final AtomicLong aFH = new AtomicLong();
    private Date aFI;
    private Date aFJ;
    final C1760n mSdk;

    SessionTracker(C1760n c1760n) {
        this.mSdk = c1760n;
        Application application = (Application) C1760n.getApplicationContext();
        application.registerActivityLifecycleCallbacks(new AbstractC1792a() { // from class: com.applovin.impl.sdk.SessionTracker.1
            @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                super.onActivityResumed(activity);
                SessionTracker.this.m8412AC();
            }
        });
        application.registerComponentCallbacks(new ComponentCallbacks2() { // from class: com.applovin.impl.sdk.SessionTracker.2
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration configuration) {
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int i2) {
                SessionTracker.this.aFF.set(i2);
                if (i2 == 20) {
                    SessionTracker.this.m8411AB();
                }
            }
        });
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        application.registerReceiver(new BroadcastReceiver() { // from class: com.applovin.impl.sdk.SessionTracker.3
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String action = intent.getAction();
                if ("android.intent.action.USER_PRESENT".equals(action)) {
                    if (AbstractC1812u.m9883Ly()) {
                        SessionTracker.this.m8412AC();
                    }
                } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    SessionTracker.this.m8411AB();
                }
            }
        }, intentFilter);
    }

    public boolean isApplicationPaused() {
        return this.aFE.get();
    }

    public int getLastTrimMemoryLevel() {
        return this.aFF.get();
    }

    public long getAppEnteredBackgroundTimeMillis() {
        return this.aFG.get();
    }

    public long getAppEnteredForegroundTimeMillis() {
        return this.aFH.get();
    }

    public void pauseForClick() {
        this.aFD.set(true);
    }

    public void resumeForClick() {
        this.aFD.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: AC */
    public void m8412AC() {
        if (this.aFE.compareAndSet(true, false)) {
            m8414Fv();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: AB */
    public void m8411AB() {
        if (this.aFE.compareAndSet(false, true)) {
            m8413Fu();
        }
    }

    /* renamed from: Fu */
    private void m8413Fu() {
        this.mSdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.mSdk.m9105BN().m10033f("SessionTracker", "Application Paused");
        }
        this.aFG.set(System.currentTimeMillis());
        AppLovinBroadcastManager.sendBroadcastSync(new Intent(ACTION_APPLICATION_PAUSED), null);
        if (this.aFD.get()) {
            return;
        }
        boolean booleanValue = ((Boolean) this.mSdk.m9165a(C1709b.aOl)).booleanValue();
        long millis = TimeUnit.MINUTES.toMillis(((Long) this.mSdk.m9165a(C1709b.aOn)).longValue());
        if (this.aFI == null || System.currentTimeMillis() - this.aFI.getTime() >= millis) {
            this.mSdk.m9098BF().trackEvent(C7198a.h.f17594f0);
            if (booleanValue) {
                this.aFI = new Date();
            }
        }
        if (booleanValue) {
            return;
        }
        this.aFI = new Date();
    }

    /* renamed from: Fv */
    private void m8414Fv() {
        this.mSdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.mSdk.m9105BN().m10033f("SessionTracker", "Application Resumed");
        }
        this.aFH.set(System.currentTimeMillis());
        boolean booleanValue = ((Boolean) this.mSdk.m9165a(C1709b.aOl)).booleanValue();
        long longValue = ((Long) this.mSdk.m9165a(C1709b.aOm)).longValue();
        AppLovinBroadcastManager.sendBroadcastSync(new Intent(ACTION_APPLICATION_RESUMED), null);
        if (this.aFD.getAndSet(false)) {
            return;
        }
        long millis = TimeUnit.MINUTES.toMillis(longValue);
        if (this.aFJ == null || System.currentTimeMillis() - this.aFJ.getTime() >= millis) {
            this.mSdk.m9098BF().trackEvent("resumed");
            if (booleanValue) {
                this.aFJ = new Date();
            }
        }
        if (!booleanValue) {
            this.aFJ = new Date();
        }
        this.mSdk.m9109BR().m8783a(C1719f.aTe);
    }
}
