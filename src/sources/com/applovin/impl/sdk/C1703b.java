package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.p101ad.InterfaceC1696g;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.sdk.b */
/* loaded from: classes.dex */
public class C1703b implements AppLovinBroadcastManager.Receiver {
    private static final long ayP = TimeUnit.SECONDS.toMillis(2);
    private final HashSet<C1707c> ayQ = new HashSet<>();
    private final Object ayR = new Object();
    private final C1820x logger;
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.sdk.b$a */
    public interface a {
        void onAdExpired(InterfaceC1696g interfaceC1696g);
    }

    public C1703b(C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
    }

    /* renamed from: a */
    public boolean m8659a(InterfaceC1696g interfaceC1696g, a aVar) {
        synchronized (this.ayR) {
            if (m8656b(interfaceC1696g) != null) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("AdExpirationManager", "Ad expiration already scheduled for ad: " + interfaceC1696g);
                }
                return true;
            }
            if (interfaceC1696g.getTimeToLiveMillis() <= ayP) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("AdExpirationManager", "Ad has already expired: " + interfaceC1696g);
                }
                interfaceC1696g.setExpired();
                return false;
            }
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AdExpirationManager", "Scheduling ad expiration " + TimeUnit.MILLISECONDS.toSeconds(interfaceC1696g.getTimeToLiveMillis()) + " seconds from now for " + interfaceC1696g + APSSharedUtil.TRUNCATE_SEPARATOR);
            }
            if (this.ayQ.isEmpty()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
            }
            this.ayQ.add(C1707c.m8699a(interfaceC1696g, aVar, this.sdk));
            return true;
        }
    }

    /* renamed from: a */
    public void m8657a(InterfaceC1696g interfaceC1696g) {
        synchronized (this.ayR) {
            C1707c m8656b = m8656b(interfaceC1696g);
            if (m8656b != null) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("AdExpirationManager", "Cancelling expiration timer for ad: " + interfaceC1696g);
                }
                m8656b.m8703tT();
                m8658a(m8656b);
            }
        }
    }

    /* renamed from: a */
    public void m8658a(C1707c c1707c) {
        synchronized (this.ayR) {
            this.ayQ.remove(c1707c);
            if (this.ayQ.isEmpty()) {
                AppLovinBroadcastManager.unregisterReceiver(this);
            }
        }
    }

    /* renamed from: b */
    private C1707c m8656b(InterfaceC1696g interfaceC1696g) {
        synchronized (this.ayR) {
            if (interfaceC1696g == null) {
                return null;
            }
            Iterator<C1707c> it = this.ayQ.iterator();
            while (it.hasNext()) {
                C1707c next = it.next();
                if (interfaceC1696g == next.m8700AD()) {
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
            m8654AB();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            m8655AC();
        }
    }

    /* renamed from: AB */
    private void m8654AB() {
        synchronized (this.ayR) {
            Iterator<C1707c> it = this.ayQ.iterator();
            while (it.hasNext()) {
                it.next().m8703tT();
            }
        }
    }

    /* renamed from: AC */
    private void m8655AC() {
        HashSet hashSet = new HashSet();
        synchronized (this.ayR) {
            Iterator<C1707c> it = this.ayQ.iterator();
            while (it.hasNext()) {
                C1707c next = it.next();
                InterfaceC1696g m8700AD = next.m8700AD();
                if (m8700AD == null) {
                    hashSet.add(next);
                } else {
                    long timeToLiveMillis = m8700AD.getTimeToLiveMillis();
                    if (timeToLiveMillis <= 0) {
                        if (C1820x.m10022Fn()) {
                            this.logger.m10033f("AdExpirationManager", "Ad expired while app was paused. Preparing to notify listener for ad: " + m8700AD);
                        }
                        hashSet.add(next);
                    } else {
                        if (C1820x.m10022Fn()) {
                            this.logger.m10033f("AdExpirationManager", "Rescheduling expiration with remaining " + TimeUnit.MILLISECONDS.toSeconds(timeToLiveMillis) + " seconds for ad: " + m8700AD);
                        }
                        next.m8702bJ(timeToLiveMillis);
                    }
                }
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            C1707c c1707c = (C1707c) it2.next();
            m8658a(c1707c);
            c1707c.m8701AE();
        }
    }
}
