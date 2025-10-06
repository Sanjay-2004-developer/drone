package com.applovin.impl.sdk.p105e;

import com.applovin.impl.p075b.C1525e;
import com.applovin.impl.p075b.C1533m;
import com.applovin.impl.p075b.EnumC1526f;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1777c;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1816y;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;

/* renamed from: com.applovin.impl.sdk.e.z */
/* loaded from: classes.dex */
class C1751z extends AbstractRunnableC1729d {
    private final AppLovinAdLoadListener aTG;
    private final C1525e aUX;

    C1751z(C1525e c1525e, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
        super("TaskResolveVastWrapper", c1760n);
        this.aTG = appLovinAdLoadListener;
        this.aUX = c1525e;
    }

    @Override // java.lang.Runnable
    public void run() {
        String m7218a = C1533m.m7218a(this.aUX);
        if (StringUtils.isValidString(m7218a)) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Resolving VAST ad with depth " + this.aUX.m7188Mr() + " at " + m7218a);
            }
            try {
                this.sdk.m9106BO().m8932b(new AbstractC1748w<C1816y>(C1777c.m9227D(this.sdk).mo9259cW(m7218a).mo9260cX("GET").mo9258ad(C1816y.aWz).mo9262gE(((Integer) this.sdk.m9165a(C1709b.aPx)).intValue()).mo9263gF(((Integer) this.sdk.m9165a(C1709b.aPy)).intValue()).mo9255aS(false).mo9249Ig(), this.sdk) { // from class: com.applovin.impl.sdk.e.z.1
                    @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void mo7545d(C1816y c1816y, int i2) {
                        this.sdk.m9106BO().m8932b(AbstractC1745t.m8943a(c1816y, C1751z.this.aUX, C1751z.this.aTG, C1751z.this.sdk));
                    }

                    @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void mo7542a(int i2, String str, C1816y c1816y) {
                        C1820x c1820x2 = this.logger;
                        if (C1820x.m10022Fn()) {
                            this.logger.m10036i(this.tag, "Unable to resolve VAST wrapper. Server returned " + i2);
                        }
                        C1751z.this.m8965gP(i2);
                    }
                });
                return;
            } catch (Throwable th) {
                C1820x c1820x2 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10032c(this.tag, "Unable to resolve VAST wrapper", th);
                }
                m8965gP(-1);
                return;
            }
        }
        C1820x c1820x3 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10036i(this.tag, "Resolving VAST failed. Could not find resolution URL");
        }
        m8965gP(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gP */
    public void m8965gP(int i2) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10036i(this.tag, "Failed to resolve VAST wrapper due to error code " + i2);
        }
        if (i2 == -1009) {
            AppLovinAdLoadListener appLovinAdLoadListener = this.aTG;
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.failedToReceiveAd(i2);
                return;
            }
            return;
        }
        C1533m.m7222a(this.aUX, this.aTG, i2 == -1001 ? EnumC1526f.TIMED_OUT : EnumC1526f.GENERAL_WRAPPER_ERROR, i2, this.sdk);
    }
}
