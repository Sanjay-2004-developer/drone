package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.MBridgeConstans;
import java.util.concurrent.Executor;

/* compiled from: LimitExecutor.java */
/* loaded from: classes3.dex */
public final class p implements Executor {

    /* renamed from: a, reason: collision with root package name */
    private Runnable f14274a;

    /* renamed from: b, reason: collision with root package name */
    private Runnable f14275b;

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        if (this.f14274a == null) {
            this.f14274a = a(runnable);
            n.a().execute(this.f14274a);
        } else if (this.f14275b == null) {
            this.f14275b = a(runnable);
        }
    }

    private Runnable a(final Runnable runnable) {
        return new Runnable() { // from class: com.mbridge.msdk.foundation.tools.p.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    try {
                        runnable.run();
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            aa.d("LimitExecutor", e2.getMessage());
                        }
                    }
                } finally {
                    p.this.a();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a() {
        Runnable runnable = this.f14275b;
        this.f14274a = runnable;
        this.f14275b = null;
        if (runnable != null) {
            n.a().execute(this.f14274a);
        }
    }
}
