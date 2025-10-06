package com.ironsource.mediationsdk.adunit.manager;

import com.ironsource.mediationsdk.C7049h0;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.smash.bases.C6969b;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import p430i.C8736a;
import p431j.InterfaceC8746e;

/* renamed from: com.ironsource.mediationsdk.adunit.manager.e */
/* loaded from: classes3.dex */
public abstract class AbstractC6960e<Smash extends C6969b<?>> extends AbstractC6958c<Smash, AdapterAdRewardListener> implements InterfaceC8746e {
    public AbstractC6960e(C8736a c8736a, C7049h0 c7049h0, IronSourceSegment ironSourceSegment, boolean z) {
        super(c8736a, c7049h0, ironSourceSegment, z);
    }

    @Override // p431j.InterfaceC8746e
    /* renamed from: a */
    public void mo21010a(C6969b<?> c6969b, Placement placement) {
        IronLog.INTERNAL.verbose(m20991b(c6969b.m21088k()));
        this.f15202t.mo29373b(placement, c6969b.m21083f());
    }
}
