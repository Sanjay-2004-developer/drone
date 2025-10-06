package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.MBridgeConstans;
import java.util.concurrent.Executor;

/* compiled from: LimitExecutor.java */
/* renamed from: com.mbridge.msdk.foundation.tools.p */
/* loaded from: classes3.dex */
public final class ExecutorC7741p implements Executor {

    /* renamed from: a */
    private Runnable f21188a;

    /* renamed from: b */
    private Runnable f21189b;

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        if (this.f21188a == null) {
            this.f21188a = m26388a(runnable);
            C7739n.m26385a().execute(this.f21188a);
        } else if (this.f21189b == null) {
            this.f21189b = m26388a(runnable);
        }
    }

    /* renamed from: a */
    private Runnable m26388a(final Runnable runnable) {
        return new Runnable() { // from class: com.mbridge.msdk.foundation.tools.p.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    try {
                        runnable.run();
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            C7712aa.m26198d("LimitExecutor", e2.getMessage());
                        }
                    }
                } finally {
                    ExecutorC7741p.this.m26389a();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m26389a() {
        Runnable runnable = this.f21189b;
        this.f21188a = runnable;
        this.f21189b = null;
        if (runnable != null) {
            C7739n.m26385a().execute(this.f21188a);
        }
    }
}
