package com.applovin.impl.adview.activity.p074b;

import android.app.Activity;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.applovin.impl.adview.activity.p073a.C1485b;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p100a.C1682d;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p101ad.C1690a;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1797f;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.impl.adview.activity.b.b */
/* loaded from: classes.dex */
public class C1490b extends AbstractC1489a {
    private final C1485b ajm;
    private C1797f ajn;
    private long ajo;
    private final AtomicBoolean ajp;

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: bE */
    public void mo6811bE(long j2) {
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    public void pauseVideo() {
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sJ */
    protected boolean mo6827sJ() {
        return false;
    }

    @Override // com.applovin.impl.sdk.p102b.C1705b.a
    /* renamed from: sR */
    public void mo6840sR() {
    }

    @Override // com.applovin.impl.sdk.p102b.C1705b.a
    /* renamed from: sS */
    public void mo6841sS() {
    }

    public C1490b(AbstractC1694e abstractC1694e, Activity activity, Map<String, Object> map, C1760n c1760n, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC1694e, activity, map, c1760n, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.ajm = new C1485b(this.aiL, this.ahM, this.sdk);
        this.ajp = new AtomicBoolean();
        if (AbstractC1812u.m9926a(C1709b.aMb, c1760n)) {
            checkCachedAdResourcesAsync(false);
        }
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sA */
    public void mo6818sA() {
        mo6807a(null);
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: a */
    public void mo6807a(ViewGroup viewGroup) {
        this.ajm.m6780a(this.aiR, this.agn, this.aiQ, viewGroup);
        if (!AbstractC1812u.m9926a(C1709b.aMb, this.sdk)) {
            checkCachedAdResourcesImmediately(false);
        }
        if (this.agn != null) {
            this.agn.m7091sg();
        }
        this.aiQ.renderAd(this.aiL);
        m6815d("javascript:al_onPoststitialShow();", this.aiL.m8555GI());
        if (m6828sK()) {
            long m6836sU = m6836sU();
            this.ajo = m6836sU;
            if (m6836sU > 0) {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("AppLovinFullscreenActivity", "Scheduling timer for ad fully watched in " + this.ajo + "ms...");
                }
                this.ajn = C1797f.m9643a(this.ajo, this.sdk, new Runnable() { // from class: com.applovin.impl.adview.activity.b.b$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1490b.this.m6839sX();
                    }
                });
            }
        }
        if (this.aiR != null) {
            if (this.aiL.m8576Ge() >= 0) {
                m6808a(this.aiR, this.aiL.m8576Ge(), new Runnable() { // from class: com.applovin.impl.adview.activity.b.b$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1490b.this.m6838sW();
                    }
                });
            } else {
                this.aiR.setVisibility(0);
            }
        }
        mo6829sL();
        this.sdk.m9106BO().m8930a(new C1724ab(this.sdk, "updateMainViewOM", new Runnable() { // from class: com.applovin.impl.adview.activity.b.b$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                C1490b.this.m6837sV();
            }
        }), C1742q.b.MAIN, TimeUnit.SECONDS.toMillis(1L));
        m6830sM();
        super.m6810au(AbstractC1812u.m9891P(this.sdk));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sX */
    public /* synthetic */ void m6839sX() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "Marking ad as fully watched");
        }
        this.ajp.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sW */
    public /* synthetic */ void m6838sW() {
        this.aiV = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sV */
    public /* synthetic */ void m6837sV() {
        ArrayList arrayList = new ArrayList();
        if (this.aiR != null) {
            arrayList.add(new C1682d(this.aiR, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        if (this.agn != null && this.agn.m7092sh()) {
            arrayList.add(new C1682d(this.agn, FriendlyObstructionPurpose.NOT_VISIBLE, this.agn.getIdentifier()));
        }
        this.aiL.getAdEventTracker().m8434a(this.aiQ, arrayList);
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    public void dismiss() {
        mo6821sD();
        C1797f c1797f = this.ajn;
        if (c1797f != null) {
            c1797f.m9646tT();
            this.ajn = null;
        }
        super.dismiss();
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sI */
    protected boolean mo6826sI() {
        if (m6828sK()) {
            return this.ajp.get();
        }
        return true;
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sD */
    protected void mo6821sD() {
        C1797f c1797f;
        boolean mo6826sI = mo6826sI();
        int i2 = 100;
        if (m6828sK()) {
            if (!mo6826sI && (c1797f = this.ajn) != null) {
                i2 = (int) Math.min(100.0d, ((this.ajo - c1797f.m9645AH()) / this.ajo) * 100.0d);
            }
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinFullscreenActivity", "Ad engaged at " + i2 + "%");
            }
        }
        super.m6806a(i2, false, mo6826sI, -2L);
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sL */
    protected void mo6829sL() {
        long m8567GU;
        long millis;
        long j2 = 0;
        if (this.aiL.m8566GT() >= 0 || this.aiL.m8567GU() >= 0) {
            if (this.aiL.m8566GT() >= 0) {
                m8567GU = this.aiL.m8566GT();
            } else {
                if (this.aiL.m8568GV()) {
                    int m8513FM = (int) ((C1690a) this.aiL).m8513FM();
                    if (m8513FM > 0) {
                        millis = TimeUnit.SECONDS.toMillis(m8513FM);
                    } else {
                        int m8576Ge = (int) this.aiL.m8576Ge();
                        if (m8576Ge > 0) {
                            millis = TimeUnit.SECONDS.toMillis(m8576Ge);
                        }
                    }
                    j2 = 0 + millis;
                }
                m8567GU = (long) (j2 * (this.aiL.m8567GU() / 100.0d));
            }
            m6812bF(m8567GU);
        }
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sN */
    public void mo6831sN() {
        super.mo6831sN();
        m6835sT();
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: rl */
    public void mo6817rl() {
        super.mo6817rl();
        m6835sT();
    }

    /* renamed from: sT */
    private void m6835sT() {
        this.ajm.mo6775a(this.aiS);
        this.aiV = SystemClock.elapsedRealtime();
        this.ajp.set(true);
    }

    /* renamed from: sU */
    private long m6836sU() {
        if (!(this.aiL instanceof C1690a)) {
            return 0L;
        }
        float m8513FM = ((C1690a) this.aiL).m8513FM();
        if (m8513FM <= 0.0f) {
            m8513FM = this.aiL.m8576Ge();
        }
        return (long) (AbstractC1812u.m9872C(m8513FM) * (this.aiL.m8552GF() / 100.0d));
    }
}
