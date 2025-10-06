package com.applovin.impl.mediation;

import com.applovin.impl.mediation.p077b.C1563c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.C1797f;

/* renamed from: com.applovin.impl.mediation.c */
/* loaded from: classes.dex */
public class C1569c {
    private final a akU;
    private C1797f akV;
    private final C1820x logger;
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.mediation.c$a */
    public interface a {
        /* renamed from: c */
        void mo7396c(C1563c c1563c);
    }

    C1569c(C1760n c1760n, a aVar) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        this.akU = aVar;
    }

    /* renamed from: a */
    public void m7502a(final C1563c c1563c, long j2) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AdHiddenCallbackTimeoutManager", "Scheduling in " + j2 + "ms...");
        }
        this.akV = C1797f.m9643a(j2, this.sdk, new Runnable() { // from class: com.applovin.impl.mediation.c$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1569c.this.m7501f(c1563c);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m7501f(C1563c c1563c) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AdHiddenCallbackTimeoutManager", "Timing out...");
        }
        this.akU.mo7396c(c1563c);
    }

    /* renamed from: tT */
    public void m7503tT() {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AdHiddenCallbackTimeoutManager", "Cancelling timeout");
        }
        C1797f c1797f = this.akV;
        if (c1797f != null) {
            c1797f.m9646tT();
            this.akV = null;
        }
    }
}
