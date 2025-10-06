package com.ironsource.mediationsdk.logger;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronSourceLogger;

/* renamed from: com.ironsource.mediationsdk.logger.c */
/* loaded from: classes3.dex */
public class C7064c extends IronSourceLogger {

    /* renamed from: e */
    private static final String f16104e = "publisher";

    /* renamed from: c */
    private LogListener f16105c;

    /* renamed from: d */
    private boolean f16106d;

    /* renamed from: com.ironsource.mediationsdk.logger.c$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f16107a;

        /* renamed from: b */
        final /* synthetic */ IronSourceLogger.IronSourceTag f16108b;

        /* renamed from: c */
        final /* synthetic */ int f16109c;

        a(String str, IronSourceLogger.IronSourceTag ironSourceTag, int i2) {
            this.f16107a = str;
            this.f16108b = ironSourceTag;
            this.f16109c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7064c.this.f16105c == null || this.f16107a == null) {
                return;
            }
            C7064c.this.f16105c.onLog(this.f16108b, this.f16107a, this.f16109c);
        }
    }

    private C7064c() {
        super(f16104e);
    }

    public C7064c(LogListener logListener, int i2) {
        super(f16104e, i2);
        this.f16105c = logListener;
        this.f16106d = false;
    }

    /* renamed from: a */
    public void m21871a(LogListener logListener) {
        this.f16105c = logListener;
    }

    /* renamed from: a */
    public void m21872a(boolean z) {
        this.f16106d = z;
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i2) {
        a aVar = new a(str, ironSourceTag, i2);
        if (this.f16106d) {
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
