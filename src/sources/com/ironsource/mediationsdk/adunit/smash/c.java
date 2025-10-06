package com.ironsource.mediationsdk.adunit.smash;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener;
import com.ironsource.mediationsdk.adunit.manager.i;
import com.ironsource.mediationsdk.p;

/* loaded from: classes3.dex */
public class c extends com.ironsource.mediationsdk.adunit.smash.bases.a<j.b> implements InterstitialAdListener {
    public c(i iVar, a aVar, BaseAdAdapter<?, AdapterAdInteractionListener> baseAdAdapter, p pVar, j.b bVar) {
        super(iVar, aVar, baseAdAdapter, new com.ironsource.mediationsdk.model.a(aVar.g(), aVar.g().getInterstitialSettings(), IronSource.AD_UNIT.INTERSTITIAL), pVar, bVar);
    }
}
