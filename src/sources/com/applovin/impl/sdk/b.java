package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class b implements AppLovinBroadcastManager.Receiver {
    private static final long ayP = TimeUnit.SECONDS.toMillis(2);
    private final HashSet<c> ayQ = new HashSet<>();
    private final Object ayR = new Object();
    private final x logger;
    private final n sdk;

    public interface a {
        void onAdExpired(com.applovin.impl.sdk.ad.g gVar);
    }

    public b(n nVar) {
        this.sdk = nVar;
        this.logger = nVar.BN();
    }

    public boolean a(com.applovin.impl.sdk.ad.g gVar, a aVar) {
        synchronized (this.ayR) {
            if (b(gVar) != null) {
                if (x.Fn()) {
                    this.logger.f("AdExpirationManager", "Ad expiration already scheduled for ad: " + gVar);
                }
                return true;
            }
            if (gVar.getTimeToLiveMillis() <= ayP) {
                if (x.Fn()) {
                    this.logger.f("AdExpirationManager", "Ad has already expired: " + gVar);
                }
                gVar.setExpired();
                return false;
            }
            if (x.Fn()) {
                this.logger.f("AdExpirationManager", "Scheduling ad expiration " + TimeUnit.MILLISECONDS.toSeconds(gVar.getTimeToLiveMillis()) + " seconds from now for " + gVar + APSSharedUtil.TRUNCATE_SEPARATOR);
            }
            if (this.ayQ.isEmpty()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
            }
            this.ayQ.add(c.a(gVar, aVar, this.sdk));
            return true;
        }
    }

    public void a(com.applovin.impl.sdk.ad.g gVar) {
        synchronized (this.ayR) {
            c b2 = b(gVar);
            if (b2 != null) {
                if (x.Fn()) {
                    this.logger.f("AdExpirationManager", "Cancelling expiration timer for ad: " + gVar);
                }
                b2.tT();
                a(b2);
            }
        }
    }

    public void a(c cVar) {
        synchronized (this.ayR) {
            this.ayQ.remove(cVar);
            if (this.ayQ.isEmpty()) {
                AppLovinBroadcastManager.unregisterReceiver(this);
            }
        }
    }

    private c b(com.applovin.impl.sdk.ad.g gVar) {
        synchronized (this.ayR) {
            if (gVar == null) {
                return null;
            }
            Iterator<c> it = this.ayQ.iterator();
            while (it.hasNext()) {
                c next = it.next();
                if (gVar == next.AD()) {
                    return next;
                }
            }
            return null;
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map<String, Object> map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            AB();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            AC();
        }
    }

    private void AB() {
        synchronized (this.ayR) {
            Iterator<c> it = this.ayQ.iterator();
            while (it.hasNext()) {
                it.next().tT();
            }
        }
    }

    private void AC() {
        HashSet hashSet = new HashSet();
        synchronized (this.ayR) {
            Iterator<c> it = this.ayQ.iterator();
            while (it.hasNext()) {
                c next = it.next();
                com.applovin.impl.sdk.ad.g AD = next.AD();
                if (AD == null) {
                    hashSet.add(next);
                } else {
                    long timeToLiveMillis = AD.getTimeToLiveMillis();
                    if (timeToLiveMillis <= 0) {
                        if (x.Fn()) {
                            this.logger.f("AdExpirationManager", "Ad expired while app was paused. Preparing to notify listener for ad: " + AD);
                        }
                        hashSet.add(next);
                    } else {
                        if (x.Fn()) {
                            this.logger.f("AdExpirationManager", "Rescheduling expiration with remaining " + TimeUnit.MILLISECONDS.toSeconds(timeToLiveMillis) + " seconds for ad: " + AD);
                        }
                        next.bJ(timeToLiveMillis);
                    }
                }
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            c cVar = (c) it2.next();
            a(cVar);
            cVar.AE();
        }
    }
}
