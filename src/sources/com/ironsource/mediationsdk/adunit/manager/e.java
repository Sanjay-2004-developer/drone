package com.ironsource.mediationsdk.adunit.manager;

import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.smash.bases.b;
import com.ironsource.mediationsdk.h0;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;

/* loaded from: classes3.dex */
public abstract class e<Smash extends com.ironsource.mediationsdk.adunit.smash.bases.b<?>> extends c<Smash, AdapterAdRewardListener> implements j.e {
    public e(i.a aVar, h0 h0Var, IronSourceSegment ironSourceSegment, boolean z) {
        super(aVar, h0Var, ironSourceSegment, z);
    }

    @Override // j.e
    public void a(com.ironsource.mediationsdk.adunit.smash.bases.b<?> bVar, Placement placement) {
        IronLog.INTERNAL.verbose(b(bVar.k()));
        this.t.b(placement, bVar.f());
    }
}
