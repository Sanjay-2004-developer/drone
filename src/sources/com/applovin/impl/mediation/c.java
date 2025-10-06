package com.applovin.impl.mediation;

import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.x;

/* loaded from: classes.dex */
public class c {
    private final a akU;
    private com.applovin.impl.sdk.utils.f akV;
    private final x logger;
    private final n sdk;

    public interface a {
        void c(com.applovin.impl.mediation.b.c cVar);
    }

    c(n nVar, a aVar) {
        this.sdk = nVar;
        this.logger = nVar.BN();
        this.akU = aVar;
    }

    public void a(final com.applovin.impl.mediation.b.c cVar, long j2) {
        if (x.Fn()) {
            this.logger.f("AdHiddenCallbackTimeoutManager", "Scheduling in " + j2 + "ms...");
        }
        this.akV = com.applovin.impl.sdk.utils.f.a(j2, this.sdk, new Runnable() { // from class: com.applovin.impl.mediation.c$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                c.this.f(cVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(com.applovin.impl.mediation.b.c cVar) {
        if (x.Fn()) {
            this.logger.f("AdHiddenCallbackTimeoutManager", "Timing out...");
        }
        this.akU.c(cVar);
    }

    public void tT() {
        if (x.Fn()) {
            this.logger.f("AdHiddenCallbackTimeoutManager", "Cancelling timeout");
        }
        com.applovin.impl.sdk.utils.f fVar = this.akV;
        if (fVar != null) {
            fVar.tT();
            this.akV = null;
        }
    }
}
