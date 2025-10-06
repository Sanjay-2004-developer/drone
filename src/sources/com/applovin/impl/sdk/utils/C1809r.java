package com.applovin.impl.sdk.utils;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.applovin.impl.sdk.utils.r */
/* loaded from: classes.dex */
public class C1809r {
    private Timer aWf;
    private long aWg;
    private long aWh;
    private final Object amY = new Object();
    private final C1760n sdk;
    private long startTimeMillis;

    /* renamed from: v */
    private final Runnable f5635v;

    /* renamed from: b */
    public static C1809r m9852b(long j2, C1760n c1760n, Runnable runnable) {
        if (j2 < 0) {
            throw new IllegalArgumentException("Cannot create a scheduled timer. Invalid fire time passed in: " + j2 + ".");
        }
        if (runnable == null) {
            throw new IllegalArgumentException("Cannot create a scheduled timer. Runnable is null.");
        }
        C1809r c1809r = new C1809r(c1760n, runnable);
        c1809r.startTimeMillis = System.currentTimeMillis();
        c1809r.aWg = j2;
        try {
            Timer timer = new Timer();
            c1809r.aWf = timer;
            timer.schedule(c1809r.m9848Lt(), j2);
        } catch (OutOfMemoryError e2) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10032c("Timer", "Failed to create timer due to OOM error", e2);
            }
        }
        return c1809r;
    }

    private C1809r(C1760n c1760n, Runnable runnable) {
        this.sdk = c1760n;
        this.f5635v = runnable;
    }

    /* renamed from: AH */
    public long m9854AH() {
        if (this.aWf != null) {
            return this.aWg - (System.currentTimeMillis() - this.startTimeMillis);
        }
        return this.aWg - this.aWh;
    }

    public void pause() {
        synchronized (this.amY) {
            Timer timer = this.aWf;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.aWh = Math.max(1L, System.currentTimeMillis() - this.startTimeMillis);
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
    }

    public void resume() {
        synchronized (this.amY) {
            long j2 = this.aWh;
            if (j2 > 0) {
                try {
                    long j3 = this.aWg - j2;
                    this.aWg = j3;
                    if (j3 < 0) {
                        this.aWg = 0L;
                    }
                    Timer timer = new Timer();
                    this.aWf = timer;
                    timer.schedule(m9848Lt(), this.aWg);
                    this.startTimeMillis = System.currentTimeMillis();
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
    }

    /* renamed from: tT */
    public void m9855tT() {
        synchronized (this.amY) {
            Timer timer = this.aWf;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.aWf = null;
                } catch (Throwable th) {
                    try {
                        C1760n c1760n = this.sdk;
                        if (c1760n != null) {
                            c1760n.m9105BN();
                            if (C1820x.m10022Fn()) {
                                this.sdk.m9105BN();
                                if (C1820x.m10022Fn()) {
                                    this.sdk.m9105BN().m10032c("Timer", "Encountered error while cancelling timer", th);
                                }
                            }
                        }
                        this.aWf = null;
                    } catch (Throwable th2) {
                        this.aWf = null;
                        this.aWh = 0L;
                        throw th2;
                    }
                }
                this.aWh = 0L;
            }
        }
    }

    /* renamed from: Lt */
    private TimerTask m9848Lt() {
        return new TimerTask() { // from class: com.applovin.impl.sdk.utils.r.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    C1809r.this.f5635v.run();
                    synchronized (C1809r.this.amY) {
                        C1809r.this.aWf = null;
                    }
                } catch (Throwable th) {
                    try {
                        if (C1809r.this.sdk != null) {
                            C1809r.this.sdk.m9105BN();
                            if (C1820x.m10022Fn()) {
                                C1809r.this.sdk.m9105BN().m10032c("Timer", "Encountered error while executing timed task", th);
                            }
                            C1809r.this.sdk.m9156Cs().m9562d("Timer", "executingTimedTask", th);
                        }
                        synchronized (C1809r.this.amY) {
                            C1809r.this.aWf = null;
                        }
                    } catch (Throwable th2) {
                        synchronized (C1809r.this.amY) {
                            C1809r.this.aWf = null;
                            throw th2;
                        }
                    }
                }
            }
        };
    }
}
