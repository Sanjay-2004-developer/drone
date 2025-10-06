package com.applovin.impl.mediation;

import com.applovin.impl.mediation.C1542a;
import com.applovin.impl.mediation.C1569c;
import com.applovin.impl.mediation.p077b.C1563c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.sdk.AppLovinSdkUtils;

/* renamed from: com.applovin.impl.mediation.b */
/* loaded from: classes.dex */
public class C1560b implements C1542a.a, C1569c.a {
    private final C1542a akS;
    private final C1569c akT;
    private final C1760n sdk;

    public C1560b(C1760n c1760n) {
        this.sdk = c1760n;
        this.akS = new C1542a(c1760n);
        this.akT = new C1569c(c1760n, this);
    }

    /* renamed from: b */
    public void m7395b(C1563c c1563c) {
        long m7438xW = c1563c.m7438xW();
        if (m7438xW >= 0) {
            this.akT.m7502a(c1563c, m7438xW);
        }
        boolean parseBoolean = Boolean.parseBoolean(this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.SHOULD_SCHEDULE_AD_HIDDEN_ON_AD_DESTROY));
        if (c1563c.m7439xX() || c1563c.m7440xY() || parseBoolean) {
            this.akS.m7298ay(parseBoolean);
            this.akS.m7297a(c1563c, this);
        }
    }

    /* renamed from: tS */
    public void m7397tS() {
        this.akT.m7503tT();
        this.akS.m7296W();
    }

    @Override // com.applovin.impl.mediation.C1569c.a
    /* renamed from: c */
    public void mo7396c(C1563c c1563c) {
        m7394e(c1563c);
    }

    @Override // com.applovin.impl.mediation.C1542a.a
    /* renamed from: a */
    public void mo7299a(final C1563c c1563c) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1560b.this.m7394e(c1563c);
            }
        }, c1563c.m7441xZ());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void m7394e(C1563c c1563c) {
        if (c1563c != null && c1563c.m7420xP().compareAndSet(false, true)) {
            C1804m.m9776c(c1563c.m7408xC().m8181uf(), c1563c);
        }
    }
}
