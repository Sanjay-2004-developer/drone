package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class u {
    private static final a aEW = new a();
    private long aEY;
    private long aFb;
    private Object aFc;
    private final n sdk;
    private final AtomicBoolean aEX = new AtomicBoolean();
    private final Object aEZ = new Object();
    private final AtomicBoolean aFa = new AtomicBoolean();
    private final Map<String, a> aFd = new HashMap();
    private final Object aFe = new Object();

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
            return aVar.canEqual(this) && Fe() == aVar.Fe() && Ff() == aVar.Ff();
        }

        public int hashCode() {
            long Fe = Fe();
            return ((((int) (Fe ^ (Fe >>> 32))) + 59) * 59) + Ff();
        }

        public String toString() {
            return "FullScreenAdTracker.LostShowAttemptsData(lastAttemptedTimeMillis=" + Fe() + ", attemptCount=" + Ff() + ")";
        }

        static /* synthetic */ int a(a aVar) {
            int i2 = aVar.aFg;
            aVar.aFg = i2 + 1;
            return i2;
        }

        public long Fe() {
            return this.aFf;
        }

        public int Ff() {
            return this.aFg;
        }
    }

    u(n nVar) {
        this.sdk = nVar;
    }

    public boolean Fb() {
        return this.aFa.get();
    }

    public void aM(boolean z) {
        synchronized (this.aEZ) {
            this.aFa.set(z);
            if (z) {
                this.aFb = System.currentTimeMillis();
                this.sdk.BN();
                if (x.Fn()) {
                    this.sdk.BN().f("FullScreenAdTracker", "Setting fullscreen ad pending display: " + this.aFb);
                }
                final Long l2 = (Long) this.sdk.a(com.applovin.impl.sdk.c.b.aMO);
                if (l2.longValue() >= 0) {
                    AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.u$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            u.this.a(l2);
                        }
                    }, l2.longValue());
                }
            } else {
                this.aFb = 0L;
                this.sdk.BN();
                if (x.Fn()) {
                    this.sdk.BN().f("FullScreenAdTracker", "Setting fullscreen ad not pending display: " + System.currentTimeMillis());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l2) {
        if (Fb() && System.currentTimeMillis() - this.aFb >= l2.longValue()) {
            this.sdk.BN();
            if (x.Fn()) {
                this.sdk.BN().f("FullScreenAdTracker", "Resetting \"pending display\" state...");
            }
            this.aFa.set(false);
        }
    }

    public boolean Fc() {
        return this.aEX.get();
    }

    public Object Fd() {
        return this.aFc;
    }

    public void ab(final Object obj) {
        if (!com.applovin.impl.mediation.e.c.Z(obj) && this.aEX.compareAndSet(false, true)) {
            this.aFc = obj;
            this.aEY = System.currentTimeMillis();
            this.sdk.BN();
            if (x.Fn()) {
                this.sdk.BN().f("FullScreenAdTracker", "Setting fullscreen ad displayed: " + this.aEY);
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_displayed", obj);
            final Long l2 = (Long) this.sdk.a(com.applovin.impl.sdk.c.b.aMP);
            if (l2.longValue() >= 0) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.u$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        u.this.a(l2, obj);
                    }
                }, l2.longValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l2, Object obj) {
        if (this.aEX.get() && System.currentTimeMillis() - this.aEY >= l2.longValue()) {
            this.sdk.BN();
            if (x.Fn()) {
                this.sdk.BN().f("FullScreenAdTracker", "Resetting \"display\" state...");
            }
            ac(obj);
        }
    }

    public void ac(Object obj) {
        if (!com.applovin.impl.mediation.e.c.Z(obj) && this.aEX.compareAndSet(true, false)) {
            this.aFc = null;
            this.sdk.BN();
            if (x.Fn()) {
                this.sdk.BN().f("FullScreenAdTracker", "Setting fullscreen ad hidden: " + System.currentTimeMillis());
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_hidden", obj);
        }
    }

    public void cG(String str) {
        synchronized (this.aFe) {
            a aVar = this.aFd.get(str);
            if (aVar == null) {
                aVar = new a();
                this.aFd.put(str, aVar);
            }
            aVar.aFf = System.currentTimeMillis();
            a.a(aVar);
        }
    }

    public a cH(String str) {
        a aVar;
        synchronized (this.aFe) {
            aVar = this.aFd.get(str);
            if (aVar == null) {
                aVar = aEW;
            }
        }
        return aVar;
    }

    public void cI(String str) {
        synchronized (this.aFe) {
            this.aFd.remove(str);
        }
    }
}
