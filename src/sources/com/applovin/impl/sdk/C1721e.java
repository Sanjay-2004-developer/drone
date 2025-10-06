package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.utils.C1809r;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.impl.sdk.e */
/* loaded from: classes.dex */
public class C1721e implements AppLovinBroadcastManager.Receiver {
    private C1809r ayU;
    private final Object ayX = new Object();
    private final AtomicBoolean ayY = new AtomicBoolean();
    private boolean ayZ;
    private final WeakReference<a> aza;
    private long azb;
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.sdk.e$a */
    public interface a {
        void onAdRefresh();
    }

    public C1721e(C1760n c1760n, a aVar) {
        this.aza = new WeakReference<>(aVar);
        this.sdk = c1760n;
    }

    /* renamed from: AG */
    public boolean m8796AG() {
        boolean z;
        synchronized (this.ayX) {
            z = this.ayU != null;
        }
        return z;
    }

    /* renamed from: AH */
    public long m8797AH() {
        long m9854AH;
        synchronized (this.ayX) {
            C1809r c1809r = this.ayU;
            m9854AH = c1809r != null ? c1809r.m9854AH() : -1L;
        }
        return m9854AH;
    }

    /* renamed from: bK */
    public void m8802bK(long j2) {
        synchronized (this.ayX) {
            m8798AI();
            this.azb = j2;
            this.ayU = C1809r.m9852b(j2, this.sdk, new Runnable() { // from class: com.applovin.impl.sdk.e$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1721e.this.m8792AQ();
                }
            });
            if (!((Boolean) this.sdk.m9165a(C1708a.aJv)).booleanValue()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_displayed"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_hidden"));
            }
            if (((Boolean) this.sdk.m9165a(C1708a.aJu)).booleanValue() && (this.sdk.m9143Cf().m9602Fc() || this.sdk.m9142Ce().isApplicationPaused())) {
                this.ayU.pause();
            }
            if (this.ayY.compareAndSet(true, false) && ((Boolean) this.sdk.m9165a(C1708a.aJw)).booleanValue()) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10033f("AdRefreshManager", "Pausing refresh for a previous request.");
                }
                this.ayU.pause();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: AQ */
    public /* synthetic */ void m8792AQ() {
        m8793Y();
        a aVar = this.aza.get();
        if (aVar != null) {
            aVar.onAdRefresh();
        }
    }

    /* renamed from: AI */
    public void m8798AI() {
        synchronized (this.ayX) {
            C1809r c1809r = this.ayU;
            if (c1809r != null) {
                c1809r.m9855tT();
                m8793Y();
            }
        }
    }

    /* renamed from: AJ */
    public void m8799AJ() {
        synchronized (this.ayX) {
            m8788AM();
            this.ayZ = true;
        }
    }

    /* renamed from: AK */
    public void m8800AK() {
        synchronized (this.ayX) {
            m8789AN();
            this.ayZ = false;
        }
    }

    /* renamed from: AL */
    public boolean m8801AL() {
        return this.ayZ;
    }

    /* renamed from: AM */
    private void m8788AM() {
        synchronized (this.ayX) {
            C1809r c1809r = this.ayU;
            if (c1809r != null) {
                c1809r.pause();
            } else {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10033f("AdRefreshManager", "An ad load is in progress. Will pause refresh once the ad finishes loading.");
                }
                this.ayY.set(true);
            }
        }
    }

    /* renamed from: AN */
    private void m8789AN() {
        synchronized (this.ayX) {
            C1809r c1809r = this.ayU;
            if (c1809r != null) {
                c1809r.resume();
            } else {
                this.ayY.set(false);
            }
        }
    }

    /* renamed from: Y */
    private void m8793Y() {
        synchronized (this.ayX) {
            this.ayU = null;
            if (!((Boolean) this.sdk.m9165a(C1708a.aJv)).booleanValue()) {
                AppLovinBroadcastManager.unregisterReceiver(this);
            }
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map<String, Object> map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            m8794AB();
            return;
        }
        if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            m8795AC();
        } else if ("com.applovin.fullscreen_ad_displayed".equals(action)) {
            m8790AO();
        } else if ("com.applovin.fullscreen_ad_hidden".equals(action)) {
            m8791AP();
        }
    }

    /* renamed from: AB */
    public void m8794AB() {
        if (((Boolean) this.sdk.m9165a(C1708a.aJt)).booleanValue()) {
            m8788AM();
        }
    }

    /* renamed from: AC */
    public void m8795AC() {
        a aVar;
        if (((Boolean) this.sdk.m9165a(C1708a.aJt)).booleanValue()) {
            synchronized (this.ayX) {
                if (this.ayZ) {
                    this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        this.sdk.m9105BN().m10033f("AdRefreshManager", "Application resumed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");
                    }
                    return;
                }
                if (this.sdk.m9143Cf().m9602Fc()) {
                    this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        this.sdk.m9105BN().m10033f("AdRefreshManager", "Waiting for the full screen ad to be dismissed to resume the timer.");
                    }
                    return;
                }
                boolean z = false;
                if (this.ayU != null) {
                    long m8797AH = this.azb - m8797AH();
                    long longValue = ((Long) this.sdk.m9165a(C1708a.aJs)).longValue();
                    if (longValue >= 0 && m8797AH > longValue) {
                        m8798AI();
                        z = true;
                    } else {
                        this.ayU.resume();
                    }
                }
                if (!z || (aVar = this.aza.get()) == null) {
                    return;
                }
                aVar.onAdRefresh();
            }
        }
    }

    /* renamed from: AO */
    private void m8790AO() {
        if (((Boolean) this.sdk.m9165a(C1708a.aJu)).booleanValue()) {
            m8788AM();
        }
    }

    /* renamed from: AP */
    private void m8791AP() {
        if (((Boolean) this.sdk.m9165a(C1708a.aJu)).booleanValue()) {
            synchronized (this.ayX) {
                if (this.ayZ) {
                    this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        this.sdk.m9105BN().m10033f("AdRefreshManager", "Fullscreen ad dismissed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");
                    }
                } else if (this.sdk.m9142Ce().isApplicationPaused()) {
                    this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        this.sdk.m9105BN().m10033f("AdRefreshManager", "Waiting for the application to enter foreground to resume the timer.");
                    }
                } else {
                    C1809r c1809r = this.ayU;
                    if (c1809r != null) {
                        c1809r.resume();
                    }
                }
            }
        }
    }
}
