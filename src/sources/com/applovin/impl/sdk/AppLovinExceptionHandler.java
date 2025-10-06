package com.applovin.impl.sdk;

import android.os.Process;
import com.applovin.impl.sdk.C1787r;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.ironsource.sdk.constants.C7198a;
import java.lang.Thread;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class AppLovinExceptionHandler implements Thread.UncaughtExceptionHandler {
    private static final AppLovinExceptionHandler azQ = new AppLovinExceptionHandler();
    private Thread.UncaughtExceptionHandler azS;
    private final Set<C1760n> azR = new HashSet(2);
    private final AtomicBoolean ams = new AtomicBoolean();

    public static AppLovinExceptionHandler shared() {
        return azQ;
    }

    public void enable() {
        if (this.ams.compareAndSet(false, true)) {
            this.azS = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    public void addSdk(C1760n c1760n) {
        this.azR.add(c1760n);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        long j2 = 500;
        for (C1760n c1760n : this.azR) {
            if (!c1760n.m9120Bq()) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10033f("AppLovinExceptionHandler", "Detected unhandled exception");
                }
                c1760n.m9156Cs().m9559a(C1787r.a.CRASH, CollectionUtils.map("top_main_method", th.toString()));
                c1760n.m9098BF().trackEventSynchronously(C7198a.h.f17594f0);
                j2 = ((Long) c1760n.m9165a(C1709b.aOg)).longValue();
            }
        }
        try {
            Thread.sleep(j2);
        } catch (InterruptedException unused) {
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.azS;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            Process.killProcess(Process.myPid());
            System.exit(1);
        }
    }
}
