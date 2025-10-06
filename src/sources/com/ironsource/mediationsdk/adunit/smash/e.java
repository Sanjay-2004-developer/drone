package com.ironsource.mediationsdk.adunit.smash;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;
import com.ironsource.mediationsdk.adunit.manager.i;
import com.ironsource.mediationsdk.p;

/* loaded from: classes3.dex */
public class e extends com.ironsource.mediationsdk.adunit.smash.bases.b<j.e> implements RewardedVideoAdListener {
    public e(i iVar, a aVar, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, p pVar, j.e eVar) {
        super(iVar, aVar, baseAdAdapter, new com.ironsource.mediationsdk.model.a(aVar.g(), aVar.g().getRewardedVideoSettings(), IronSource.AD_UNIT.REWARDED_VIDEO), pVar, eVar);
    }
}
