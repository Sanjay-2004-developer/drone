package com.applovin.impl.sdk;

import com.applovin.impl.mediation.p096e.C1637c;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.impl.sdk.u */
/* loaded from: classes.dex */
public class C1790u {
    private static final a aEW = new a();
    private long aEY;
    private long aFb;
    private Object aFc;
    private final C1760n sdk;
    private final AtomicBoolean aEX = new AtomicBoolean();
    private final Object aEZ = new Object();
    private final AtomicBoolean aFa = new AtomicBoolean();
    private final Map<String, a> aFd = new HashMap();
    private final Object aFe = new Object();

    /* renamed from: com.applovin.impl.sdk.u$a */
    public static class a {
        private long aFf = -1;
        private int aFg;

        protected boolean canEqual(Object obj) {
            return obj instanceof a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.canEqual(this) && m9612Fe() == aVar.m9612Fe() && m9613Ff() == aVar.m9613Ff();
        }

        public int hashCode() {
            long m9612Fe = m9612Fe();
            return ((((int) (m9612Fe ^ (m9612Fe >>> 32))) + 59) * 59) + m9613Ff();
        }

        public String toString() {
            return "FullScreenAdTracker.LostShowAttemptsData(lastAttemptedTimeMillis=" + m9612Fe() + ", attemptCount=" + m9613Ff() + ")";
        }

        /* renamed from: a */
        static /* synthetic */ int m9610a(a aVar) {
            int i2 = aVar.aFg;
            aVar.aFg = i2 + 1;
            return i2;
        }

        /* renamed from: Fe */
        public long m9612Fe() {
            return this.aFf;
        }

        /* renamed from: Ff */
        public int m9613Ff() {
            return this.aFg;
        }
    }

    C1790u(C1760n c1760n) {
        this.sdk = c1760n;
    }

    /* renamed from: Fb */
    public boolean m9601Fb() {
        return this.aFa.get();
    }

    /* renamed from: aM */
    public void m9604aM(boolean z) {
        synchronized (this.aEZ) {
            this.aFa.set(z);
            if (z) {
                this.aFb = System.currentTimeMillis();
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10033f("FullScreenAdTracker", "Setting fullscreen ad pending display: " + this.aFb);
                }
                final Long l2 = (Long) this.sdk.m9165a(C1709b.aMO);
                if (l2.longValue() >= 0) {
                    AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.u$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1790u.this.m9599a(l2);
                        }
                    }, l2.longValue());
                }
            } else {
                this.aFb = 0L;
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10033f("FullScreenAdTracker", "Setting fullscreen ad not pending display: " + System.currentTimeMillis());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m9599a(Long l2) {
        if (m9601Fb() && System.currentTimeMillis() - this.aFb >= l2.longValue()) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("FullScreenAdTracker", "Resetting \"pending display\" state...");
            }
            this.aFa.set(false);
        }
    }

    /* renamed from: Fc */
    public boolean m9602Fc() {
        return this.aEX.get();
    }

    /* renamed from: Fd */
    public Object m9603Fd() {
        return this.aFc;
    }

    /* renamed from: ab */
    public void m9605ab(final Object obj) {
        if (!C1637c.m8111Z(obj) && this.aEX.compareAndSet(false, true)) {
            this.aFc = obj;
            this.aEY = System.currentTimeMillis();
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("FullScreenAdTracker", "Setting fullscreen ad displayed: " + this.aEY);
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_displayed", obj);
            final Long l2 = (Long) this.sdk.m9165a(C1709b.aMP);
            if (l2.longValue() >= 0) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.u$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1790u.this.m9600a(l2, obj);
                    }
                }, l2.longValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m9600a(Long l2, Object obj) {
        if (this.aEX.get() && System.currentTimeMillis() - this.aEY >= l2.longValue()) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("FullScreenAdTracker", "Resetting \"display\" state...");
            }
            m9606ac(obj);
        }
    }

    /* renamed from: ac */
    public void m9606ac(Object obj) {
        if (!C1637c.m8111Z(obj) && this.aEX.compareAndSet(true, false)) {
            this.aFc = null;
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("FullScreenAdTracker", "Setting fullscreen ad hidden: " + System.currentTimeMillis());
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_hidden", obj);
        }
    }

    /* renamed from: cG */
    public void m9607cG(String str) {
        synchronized (this.aFe) {
            a aVar = this.aFd.get(str);
            if (aVar == null) {
                aVar = new a();
                this.aFd.put(str, aVar);
            }
            aVar.aFf = System.currentTimeMillis();
            a.m9610a(aVar);
        }
    }

    /* renamed from: cH */
    public a m9608cH(String str) {
        a aVar;
        synchronized (this.aFe) {
            aVar = this.aFd.get(str);
            if (aVar == null) {
                aVar = aEW;
            }
        }
        return aVar;
    }

    /* renamed from: cI */
    public void m9609cI(String str) {
        synchronized (this.aFe) {
            this.aFd.remove(str);
        }
    }
}
