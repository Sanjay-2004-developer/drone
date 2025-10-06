package com.applovin.impl.sdk.p105e;

import android.net.Uri;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.C1690a;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1717d;
import com.applovin.impl.sdk.p105e.AbstractC1731f;
import com.applovin.impl.sdk.p105e.C1728c;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.applovin.impl.sdk.e.g */
/* loaded from: classes.dex */
public class C1732g extends AbstractC1731f {
    private final C1690a aTR;
    private boolean aTS;
    private boolean aTT;

    public C1732g(C1690a c1690a, C1760n c1760n, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheAppLovinAd", c1690a, c1760n, appLovinAdLoadListener);
        this.aTR = c1690a;
    }

    /* renamed from: bg */
    public void m8875bg(boolean z) {
        this.aTS = z;
    }

    /* renamed from: bh */
    public void m8876bh(boolean z) {
        this.aTT = z;
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1731f, java.lang.Runnable
    public void run() {
        super.run();
        boolean mo7120FF = this.aTR.mo7120FF();
        boolean z = this.aTT;
        if (mo7120FF || z) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Begin caching for streaming ad #" + this.aTR.getAdIdNumber() + APSSharedUtil.TRUNCATE_SEPARATOR);
            }
            if (((Boolean) this.sdk.m9165a(C1709b.aLQ)).booleanValue()) {
                m8846K(m8850Kl());
                ArrayList arrayList = new ArrayList();
                if (mo7120FF) {
                    if (this.aTS) {
                        mo8853Ko();
                        C1727b m8873Kt = m8873Kt();
                        if (m8873Kt != null) {
                            arrayList.add(m8873Kt);
                        }
                        C1728c m8872Ks = m8872Ks();
                        if (m8872Ks != null) {
                            arrayList.add(m8872Ks);
                        }
                    } else {
                        C1727b m8873Kt2 = m8873Kt();
                        if (m8873Kt2 != null) {
                            m8846K(Arrays.asList(m8873Kt2));
                        }
                        mo8853Ko();
                        C1728c m8872Ks2 = m8872Ks();
                        if (m8872Ks2 != null) {
                            arrayList.add(m8872Ks2);
                        }
                    }
                } else {
                    mo8853Ko();
                    C1727b m8873Kt3 = m8873Kt();
                    if (m8873Kt3 != null) {
                        arrayList.add(m8873Kt3);
                    }
                }
                m8846K(arrayList);
                mo8853Ko();
            } else {
                m8851Km();
                if (mo7120FF) {
                    if (this.aTS) {
                        mo8853Ko();
                    }
                    m8870Kq();
                    if (!this.aTS) {
                        mo8853Ko();
                    }
                    m8871Kr();
                } else {
                    mo8853Ko();
                    m8870Kq();
                }
            }
        } else {
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Begin processing for non-streaming ad #" + this.aTR.getAdIdNumber() + APSSharedUtil.TRUNCATE_SEPARATOR);
            }
            if (((Boolean) this.sdk.m9165a(C1709b.aLQ)).booleanValue()) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(m8850Kl());
                C1727b m8873Kt4 = m8873Kt();
                if (m8873Kt4 != null) {
                    arrayList2.add(m8873Kt4);
                }
                C1728c m8872Ks3 = m8872Ks();
                if (m8872Ks3 != null) {
                    arrayList2.add(m8872Ks3);
                }
                m8846K(arrayList2);
                mo8853Ko();
            } else {
                m8851Km();
                m8870Kq();
                m8871Kr();
                mo8853Ko();
            }
        }
        long currentTimeMillis = System.currentTimeMillis() - this.aTR.getCreatedAtMillis();
        C1717d.m8754a(this.aTR, this.sdk);
        C1717d.m8753a(currentTimeMillis, this.aTR, this.sdk);
        m8861b(this.aTR);
        m8847Ki();
    }

    /* renamed from: Kq */
    private void m8870Kq() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Caching HTML resources...");
        }
        String a2 = m8858a(this.aTR.m8508FB(), this.aTR.m8593Gx(), this.aTR);
        if (this.aTR.shouldInjectOpenMeasurementScriptDuringCaching() && this.aTR.isOpenMeasurementEnabled()) {
            a2 = this.sdk.m9153Cp().m8448dl(a2);
        }
        this.aTR.m8516cP(a2);
        this.aTR.m8624aN(true);
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Finish caching non-video resources for ad #" + this.aTR.getAdIdNumber());
        }
        this.logger.m10030C(this.tag, "Ad updated with cachedHTML = " + this.aTR.m8508FB());
    }

    /* renamed from: Kr */
    private void m8871Kr() {
        Uri dr;
        if (m8848Kj() || (dr = m8864dr(this.aTR.m8512FJ())) == null) {
            return;
        }
        if (this.aTR.m8620Hz()) {
            this.aTR.m8516cP(this.aTR.m8508FB().replaceFirst(this.aTR.m8510FE(), dr.toString()));
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Replaced video URL with cached video URI in HTML for web video ad");
            }
        }
        this.aTR.m8511FH();
        this.aTR.m8517j(dr);
    }

    /* renamed from: Ks */
    private C1728c m8872Ks() {
        return m8860b(this.aTR.m8512FJ(), new C1728c.a() { // from class: com.applovin.impl.sdk.e.g.1
            @Override // com.applovin.impl.sdk.p105e.C1728c.a
            /* renamed from: q */
            public void mo8826q(Uri uri) {
                if (uri != null) {
                    if (C1732g.this.aTR.m8620Hz()) {
                        C1732g.this.aTR.m8516cP(C1732g.this.aTR.m8508FB().replaceFirst(C1732g.this.aTR.m8510FE(), uri.toString()));
                        C1820x c1820x = C1732g.this.logger;
                        if (C1820x.m10022Fn()) {
                            C1732g.this.logger.m10033f(C1732g.this.tag, "Replaced video URL with cached video URI in HTML for web video ad");
                        }
                    }
                    C1732g.this.aTR.m8511FH();
                    C1732g.this.aTR.m8517j(uri);
                }
            }
        });
    }

    /* renamed from: Kt */
    private C1727b m8873Kt() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Caching HTML resources...");
        }
        return m8855a(this.aTR.m8508FB(), this.aTR.m8593Gx(), new AbstractC1731f.a() { // from class: com.applovin.impl.sdk.e.g.2
            @Override // com.applovin.impl.sdk.p105e.AbstractC1731f.a
            /* renamed from: du */
            public void mo8869du(String str) {
                if (C1732g.this.aTR.shouldInjectOpenMeasurementScriptDuringCaching() && C1732g.this.aTR.isOpenMeasurementEnabled()) {
                    str = C1732g.this.sdk.m9153Cp().m8448dl(str);
                }
                C1732g.this.aTR.m8516cP(str);
                C1732g.this.aTR.m8624aN(true);
                C1820x c1820x2 = C1732g.this.logger;
                if (C1820x.m10022Fn()) {
                    C1732g.this.logger.m10033f(C1732g.this.tag, "Finish caching non-video resources for ad #" + C1732g.this.aTR.getAdIdNumber());
                }
                C1732g.this.logger.m10030C(C1732g.this.tag, "Ad updated with cachedHTML = " + C1732g.this.aTR.m8508FB());
            }
        });
    }
}
