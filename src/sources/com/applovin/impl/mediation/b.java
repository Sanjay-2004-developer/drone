package com.applovin.impl.mediation;

import com.applovin.impl.mediation.a;
import com.applovin.impl.mediation.c;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.m;
import com.applovin.sdk.AppLovinSdkUtils;

/* loaded from: classes.dex */
public class b implements a.InterfaceC0060a, c.a {
    private final a akS;
    private final c akT;
    private final n sdk;

    public b(n nVar) {
        this.sdk = nVar;
        this.akS = new a(nVar);
        this.akT = new c(nVar, this);
    }

    public void b(com.applovin.impl.mediation.b.c cVar) {
        long xW = cVar.xW();
        if (xW >= 0) {
            this.akT.a(cVar, xW);
        }
        boolean parseBoolean = Boolean.parseBoolean(this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.SHOULD_SCHEDULE_AD_HIDDEN_ON_AD_DESTROY));
        if (cVar.xX() || cVar.xY() || parseBoolean) {
            this.akS.ay(parseBoolean);
            this.akS.a(cVar, this);
        }
    }

    public void tS() {
        this.akT.tT();
        this.akS.W();
    }

    @Override // com.applovin.impl.mediation.c.a
    public void c(com.applovin.impl.mediation.b.c cVar) {
        e(cVar);
    }

    @Override // com.applovin.impl.mediation.a.InterfaceC0060a
    public void a(final com.applovin.impl.mediation.b.c cVar) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                b.this.e(cVar);
            }
        }, cVar.xZ());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void e(com.applovin.impl.mediation.b.c cVar) {
        if (cVar != null && cVar.xP().compareAndSet(false, true)) {
            m.c(cVar.xC().uf(), cVar);
        }
    }
}
