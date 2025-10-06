package com.ironsource.mediationsdk.logger;

import com.ironsource.mediationsdk.logger.IronSourceLogger;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class IronSourceLoggerManager extends IronSourceLogger implements LogListener {

    /* renamed from: d */
    private static IronSourceLoggerManager f16100d;

    /* renamed from: c */
    private ArrayList<IronSourceLogger> f16101c;

    private IronSourceLoggerManager(String str) {
        super(str);
        this.f16101c = new ArrayList<>();
        m21869c();
    }

    private IronSourceLoggerManager(String str, int i2) {
        super(str, i2);
        this.f16101c = new ArrayList<>();
        m21869c();
    }

    /* renamed from: a */
    private IronSourceLogger m21868a(String str) {
        Iterator<IronSourceLogger> it = this.f16101c.iterator();
        while (it.hasNext()) {
            IronSourceLogger next = it.next();
            if (next.m21867b().equals(str)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: c */
    private void m21869c() {
        this.f16101c.add(new C7062a(0));
    }

    public static synchronized IronSourceLoggerManager getLogger() {
        IronSourceLoggerManager ironSourceLoggerManager;
        synchronized (IronSourceLoggerManager.class) {
            if (f16100d == null) {
                f16100d = new IronSourceLoggerManager("IronSourceLoggerManager");
            }
            ironSourceLoggerManager = f16100d;
        }
        return ironSourceLoggerManager;
    }

    public static synchronized IronSourceLoggerManager getLogger(int i2) {
        IronSourceLoggerManager ironSourceLoggerManager;
        synchronized (IronSourceLoggerManager.class) {
            IronSourceLoggerManager ironSourceLoggerManager2 = f16100d;
            if (ironSourceLoggerManager2 == null) {
                f16100d = new IronSourceLoggerManager("IronSourceLoggerManager");
            } else {
                ironSourceLoggerManager2.f16096a = i2;
            }
            ironSourceLoggerManager = f16100d;
        }
        return ironSourceLoggerManager;
    }

    public void addLogger(IronSourceLogger ironSourceLogger) {
        this.f16101c.add(ironSourceLogger);
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public synchronized void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i2) {
        if (i2 < this.f16096a) {
            return;
        }
        Iterator<IronSourceLogger> it = this.f16101c.iterator();
        while (it.hasNext()) {
            IronSourceLogger next = it.next();
            if (next.m21866a() <= i2) {
                next.log(ironSourceTag, str, i2);
            }
        }
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public synchronized void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th) {
        if (th == null) {
            Iterator<IronSourceLogger> it = this.f16101c.iterator();
            while (it.hasNext()) {
                it.next().log(ironSourceTag, str, 3);
            }
        } else {
            Iterator<IronSourceLogger> it2 = this.f16101c.iterator();
            while (it2.hasNext()) {
                it2.next().logException(ironSourceTag, str, th);
            }
        }
    }

    @Override // com.ironsource.mediationsdk.logger.LogListener
    public synchronized void onLog(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i2) {
        log(ironSourceTag, str, i2);
    }

    public void setLoggerDebugLevel(String str, int i2) {
        if (str == null) {
            return;
        }
        IronSourceLogger m21868a = m21868a(str);
        if (m21868a == null) {
            log(IronSourceLogger.IronSourceTag.NATIVE, "Failed to find logger:setLoggerDebugLevel(loggerName:" + str + " ,debugLevel:" + i2 + ")", 0);
            return;
        }
        if (i2 < 0 || i2 > 3) {
            this.f16101c.remove(m21868a);
            return;
        }
        log(IronSourceLogger.IronSourceTag.NATIVE, "setLoggerDebugLevel(loggerName:" + str + " ,debugLevel:" + i2 + ")", 0);
        m21868a.setDebugLevel(i2);
    }
}
