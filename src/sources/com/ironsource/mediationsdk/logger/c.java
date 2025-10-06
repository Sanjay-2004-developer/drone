package com.ironsource.mediationsdk.logger;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronSourceLogger;

/* loaded from: classes3.dex */
public class c extends IronSourceLogger {

    /* renamed from: e, reason: collision with root package name */
    private static final String f9987e = "publisher";

    /* renamed from: c, reason: collision with root package name */
    private LogListener f9988c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f9989d;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f9990a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ IronSourceLogger.IronSourceTag f9991b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f9992c;

        a(String str, IronSourceLogger.IronSourceTag ironSourceTag, int i2) {
            this.f9990a = str;
            this.f9991b = ironSourceTag;
            this.f9992c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f9988c == null || this.f9990a == null) {
                return;
            }
            c.this.f9988c.onLog(this.f9991b, this.f9990a, this.f9992c);
        }
    }

    private c() {
        super(f9987e);
    }

    public c(LogListener logListener, int i2) {
        super(f9987e, i2);
        this.f9988c = logListener;
        this.f9989d = false;
    }

    public void a(LogListener logListener) {
        this.f9988c = logListener;
    }

    public void a(boolean z) {
        this.f9989d = z;
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i2) {
        a aVar = new a(str, ironSourceTag, i2);
        if (this.f9989d) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(aVar);
        } else {
            IronSourceThreadManager.INSTANCE.postPublisherCallback(aVar);
        }
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th) {
        if (th != null) {
            log(ironSourceTag, th.getMessage(), 3);
        }
    }
}
