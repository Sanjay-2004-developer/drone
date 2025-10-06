package com.applovin.impl.sdk.p105e;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1797f;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.applovin.impl.sdk.e.q */
/* loaded from: classes.dex */
public class C1742q {
    private static final ExecutorService aTt = Executors.newFixedThreadPool(4);
    private final ScheduledThreadPoolExecutor aUl;
    private final ScheduledThreadPoolExecutor aUm;
    private final List<d> aUn = new ArrayList(5);
    private final Object aUo = new Object();
    private boolean aUp;
    private final C1820x logger;
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.sdk.e.q$b */
    public enum b {
        MAIN,
        TIMEOUT,
        BACKGROUND,
        ADVERTISING_INFO_COLLECTION,
        POSTBACKS,
        CACHING_INTERSTITIAL,
        CACHING_INCENTIVIZED,
        CACHING_NATIVE,
        CACHING_OTHER,
        REWARD,
        MEDIATION_MAIN,
        MEDIATION_TIMEOUT,
        MEDIATION_BACKGROUND,
        MEDIATION_POSTBACKS,
        MEDIATION_BANNER,
        MEDIATION_INTERSTITIAL,
        MEDIATION_APP_OPEN,
        MEDIATION_INCENTIVIZED,
        MEDIATION_REWARDED_INTERSTITIAL,
        MEDIATION_REWARD
    }

    public C1742q(C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        this.aUl = m8921g("auxiliary_operations", ((Integer) c1760n.m9165a(C1709b.aMN)).intValue());
        this.aUm = m8921g("shared_thread_pool", ((Integer) c1760n.m9165a(C1709b.aKz)).intValue());
    }

    public boolean isInitialized() {
        return this.aUp;
    }

    /* renamed from: a */
    public void m8929a(AbstractRunnableC1729d abstractRunnableC1729d, b bVar) {
        m8930a(abstractRunnableC1729d, bVar, 0L);
    }

    /* renamed from: a */
    public void m8930a(AbstractRunnableC1729d abstractRunnableC1729d, b bVar, long j2) {
        m8931a(abstractRunnableC1729d, bVar, j2, false);
    }

    /* renamed from: a */
    public void m8931a(AbstractRunnableC1729d abstractRunnableC1729d, b bVar, long j2, boolean z) {
        if (abstractRunnableC1729d == null) {
            throw new IllegalArgumentException("No task specified");
        }
        if (j2 < 0) {
            throw new IllegalArgumentException("Invalid delay (millis) specified: " + j2);
        }
        d dVar = new d(this.sdk, abstractRunnableC1729d, bVar);
        if (!m8919a(dVar)) {
            m8918a(dVar, j2, z);
        } else if (C1820x.m10022Fn()) {
            this.logger.m10034g(abstractRunnableC1729d.m8830Kg(), "Task execution delayed until after init");
        }
    }

    /* renamed from: h */
    public void m8934h(Runnable runnable) {
        this.aUl.submit(runnable);
    }

    /* renamed from: KI */
    public Executor m8923KI() {
        return this.aUm;
    }

    /* renamed from: KJ */
    public ExecutorService m8924KJ() {
        return aTt;
    }

    /* renamed from: KK */
    public ExecutorService m8925KK() {
        return this.aUl;
    }

    /* renamed from: b */
    public void m8932b(AbstractRunnableC1729d abstractRunnableC1729d) {
        if (abstractRunnableC1729d == null) {
            throw new IllegalArgumentException("No task specified");
        }
        try {
            if (AbstractC1812u.m9882Lx()) {
                this.aUm.submit(new d(this.sdk, abstractRunnableC1729d, b.MAIN));
            } else {
                abstractRunnableC1729d.run();
            }
        } catch (Throwable th) {
            if (C1820x.m10022Fn()) {
                this.logger.m10032c(abstractRunnableC1729d.m8830Kg(), "Task failed execution", th);
            }
            abstractRunnableC1729d.m8834q(th);
        }
    }

    /* renamed from: a */
    private void m8918a(final Runnable runnable, long j2, boolean z) {
        if (j2 <= 0) {
            this.aUm.submit(runnable);
        } else if (z) {
            C1797f.m9643a(j2, this.sdk, new Runnable() { // from class: com.applovin.impl.sdk.e.q$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1742q.this.m8922i(runnable);
                }
            });
        } else {
            this.aUm.schedule(runnable, j2, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public /* synthetic */ void m8922i(Runnable runnable) {
        this.aUm.execute(runnable);
    }

    /* renamed from: f */
    public ExecutorService m8933f(String str, int i2) {
        return Executors.newFixedThreadPool(i2, new a(str));
    }

    /* renamed from: a */
    public List<Future<Boolean>> m8928a(List<AbstractCallableC1722a> list, ExecutorService executorService) {
        try {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("TaskManager", "Awaiting " + list.size() + " tasks...");
            }
            return executorService.invokeAll(list);
        } catch (Throwable th) {
            if (!C1820x.m10022Fn()) {
                return null;
            }
            this.logger.m10032c("TaskManager", "Awaiting tasks were interrupted", th);
            return null;
        }
    }

    /* renamed from: KL */
    public void m8926KL() {
        synchronized (this.aUo) {
            this.aUp = false;
        }
    }

    /* renamed from: KM */
    public void m8927KM() {
        synchronized (this.aUo) {
            this.aUp = true;
            for (d dVar : this.aUn) {
                m8929a(dVar.aUP, dVar.aUQ);
            }
            this.aUn.clear();
        }
    }

    /* renamed from: a */
    private boolean m8919a(d dVar) {
        if (dVar.aUP.m8831Kh()) {
            return false;
        }
        synchronized (this.aUo) {
            if (this.aUp) {
                return false;
            }
            this.aUn.add(dVar);
            return true;
        }
    }

    /* renamed from: g */
    private ScheduledThreadPoolExecutor m8921g(String str, int i2) {
        return new ScheduledThreadPoolExecutor(i2, new c(str));
    }

    /* renamed from: com.applovin.impl.sdk.e.q$d */
    private static class d implements Runnable {
        private final AbstractRunnableC1729d aUP;
        private final b aUQ;
        private final C1820x logger;
        private final C1760n sdk;
        private final String tag;

        public d(C1760n c1760n, AbstractRunnableC1729d abstractRunnableC1729d, b bVar) {
            this.sdk = c1760n;
            this.logger = c1760n.m9105BN();
            this.tag = abstractRunnableC1729d.m8830Kg();
            this.aUP = abstractRunnableC1729d;
            this.aUQ = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
        /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r6 = this;
                java.lang.String r0 = " queue finished task "
                com.applovin.impl.sdk.utils.C1799h.m9648KU()     // Catch: java.lang.Throwable -> L4a
                com.applovin.impl.sdk.n r1 = r6.sdk     // Catch: java.lang.Throwable -> L4a
                boolean r1 = r1.m9119Bp()     // Catch: java.lang.Throwable -> L4a
                if (r1 == 0) goto L35
                com.applovin.impl.sdk.e.d r1 = r6.aUP     // Catch: java.lang.Throwable -> L4a
                boolean r1 = r1.m8831Kh()     // Catch: java.lang.Throwable -> L4a
                if (r1 == 0) goto L16
                goto L35
            L16:
                boolean r1 = com.applovin.impl.sdk.C1820x.m10022Fn()     // Catch: java.lang.Throwable -> L4a
                if (r1 == 0) goto L25
                com.applovin.impl.sdk.x r1 = r6.logger     // Catch: java.lang.Throwable -> L4a
                java.lang.String r2 = r6.tag     // Catch: java.lang.Throwable -> L4a
                java.lang.String r3 = "Task re-scheduled..."
                r1.m10034g(r2, r3)     // Catch: java.lang.Throwable -> L4a
            L25:
                com.applovin.impl.sdk.n r1 = r6.sdk     // Catch: java.lang.Throwable -> L4a
                com.applovin.impl.sdk.e.q r1 = r1.m9106BO()     // Catch: java.lang.Throwable -> L4a
                com.applovin.impl.sdk.e.d r2 = r6.aUP     // Catch: java.lang.Throwable -> L4a
                com.applovin.impl.sdk.e.q$b r3 = r6.aUQ     // Catch: java.lang.Throwable -> L4a
                r4 = 2000(0x7d0, double:9.88E-321)
                r1.m8930a(r2, r3, r4)     // Catch: java.lang.Throwable -> L4a
                goto L3a
            L35:
                com.applovin.impl.sdk.e.d r1 = r6.aUP     // Catch: java.lang.Throwable -> L4a
                r1.run()     // Catch: java.lang.Throwable -> L4a
            L3a:
                boolean r1 = com.applovin.impl.sdk.C1820x.m10022Fn()
                if (r1 == 0) goto L86
                com.applovin.impl.sdk.x r1 = r6.logger
                java.lang.String r2 = r6.tag
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                goto L6e
            L4a:
                r1 = move-exception
                boolean r2 = com.applovin.impl.sdk.C1820x.m10022Fn()     // Catch: java.lang.Throwable -> L87
                if (r2 == 0) goto L5a
                com.applovin.impl.sdk.x r2 = r6.logger     // Catch: java.lang.Throwable -> L87
                java.lang.String r3 = r6.tag     // Catch: java.lang.Throwable -> L87
                java.lang.String r4 = "Task failed execution"
                r2.m10032c(r3, r4, r1)     // Catch: java.lang.Throwable -> L87
            L5a:
                com.applovin.impl.sdk.e.d r2 = r6.aUP     // Catch: java.lang.Throwable -> L87
                r2.m8834q(r1)     // Catch: java.lang.Throwable -> L87
                boolean r1 = com.applovin.impl.sdk.C1820x.m10022Fn()
                if (r1 == 0) goto L86
                com.applovin.impl.sdk.x r1 = r6.logger
                java.lang.String r2 = r6.tag
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
            L6e:
                com.applovin.impl.sdk.e.q$b r4 = r6.aUQ
                r3.append(r4)
                r3.append(r0)
                com.applovin.impl.sdk.e.d r0 = r6.aUP
                java.lang.String r0 = r0.m8830Kg()
                r3.append(r0)
                java.lang.String r0 = r3.toString()
                r1.m10034g(r2, r0)
            L86:
                return
            L87:
                r1 = move-exception
                boolean r2 = com.applovin.impl.sdk.C1820x.m10022Fn()
                if (r2 == 0) goto Laf
                com.applovin.impl.sdk.x r2 = r6.logger
                java.lang.String r3 = r6.tag
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                com.applovin.impl.sdk.e.q$b r5 = r6.aUQ
                r4.append(r5)
                r4.append(r0)
                com.applovin.impl.sdk.e.d r0 = r6.aUP
                java.lang.String r0 = r0.m8830Kg()
                r4.append(r0)
                java.lang.String r0 = r4.toString()
                r2.m10034g(r3, r0)
            Laf:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.p105e.C1742q.d.run():void");
        }
    }

    /* renamed from: com.applovin.impl.sdk.e.q$c */
    private class c implements ThreadFactory {
        private final String name;

        c(String str) {
            this.name = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppLovinSdk:" + this.name);
            thread.setDaemon(true);
            thread.setPriority(((Integer) C1742q.this.sdk.m9165a(C1709b.aQJ)).intValue());
            thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.applovin.impl.sdk.e.q.c.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread2, Throwable th) {
                    C1820x unused = C1742q.this.logger;
                    if (C1820x.m10022Fn()) {
                        C1742q.this.logger.m10032c("TaskManager", "Caught unhandled exception", th);
                    }
                }
            });
            return thread;
        }
    }

    /* renamed from: com.applovin.impl.sdk.e.q$a */
    private class a implements ThreadFactory {
        private final AtomicInteger aUq = new AtomicInteger(1);
        private final String name;

        a(String str) {
            this.name = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppLovinSdk:" + this.name + "-" + this.aUq.getAndIncrement());
            thread.setDaemon(true);
            thread.setPriority(((Integer) C1742q.this.sdk.m9165a(C1709b.aQJ)).intValue());
            thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.applovin.impl.sdk.e.q.a.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread2, Throwable th) {
                    C1742q.this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        C1742q.this.sdk.m9105BN().m10032c("TaskManager", "Caught unhandled exception", th);
                    }
                }
            });
            return thread;
        }
    }
}
