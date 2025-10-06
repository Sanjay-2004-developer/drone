package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.mediation.p077b.C1563c;
import com.applovin.impl.sdk.C1678a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.AbstractC1792a;
import com.applovin.impl.sdk.utils.AbstractC1812u;

/* renamed from: com.applovin.impl.mediation.a */
/* loaded from: classes.dex */
public class C1542a extends AbstractC1792a {

    /* renamed from: GL */
    private boolean f5588GL;
    private final C1678a akM;
    private final String akN = AbstractC1812u.m9930af(C1760n.getApplicationContext());
    private a akO;
    private C1563c akP;
    private boolean akQ;
    private int akR;
    private final C1820x logger;

    /* renamed from: com.applovin.impl.mediation.a$a */
    public interface a {
        /* renamed from: a */
        void mo7299a(C1563c c1563c);
    }

    /* renamed from: ay */
    public void m7298ay(boolean z) {
        this.akQ = z;
    }

    C1542a(C1760n c1760n) {
        this.logger = c1760n.m9105BN();
        this.akM = c1760n.m9104BM();
    }

    /* renamed from: a */
    public void m7297a(C1563c c1563c, a aVar) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AdActivityObserver", "Starting for ad " + c1563c.getAdUnitId() + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        m7296W();
        this.akO = aVar;
        this.akP = c1563c;
        this.akM.m8420a(this);
    }

    /* renamed from: W */
    public void m7296W() {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AdActivityObserver", "Cancelling...");
        }
        this.akM.m8421b(this);
        this.akO = null;
        this.akP = null;
        this.akR = 0;
        this.f5588GL = false;
    }

    @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity.getClass().getName().equals(this.akN) && (this.akP.m7440xY() || this.akQ)) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AdActivityObserver", "App relaunched via launcher without an ad hidden callback, manually invoking ad hidden");
            }
            if (this.akO != null) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("AdActivityObserver", "Invoking callback...");
                }
                this.akO.mo7299a(this.akP);
            }
            m7296W();
            return;
        }
        if (!this.f5588GL) {
            this.f5588GL = true;
        }
        this.akR++;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AdActivityObserver", "Created Activity: " + activity + ", counter is " + this.akR);
        }
    }

    @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.f5588GL) {
            this.akR--;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AdActivityObserver", "Destroyed Activity: " + activity + ", counter is " + this.akR);
            }
            if (this.akR <= 0) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("AdActivityObserver", "Last ad Activity destroyed");
                }
                if (this.akO != null) {
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f("AdActivityObserver", "Invoking callback...");
                    }
                    this.akO.mo7299a(this.akP);
                }
                m7296W();
            }
        }
    }
}
