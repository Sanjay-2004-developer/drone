package com.ironsource.mediationsdk.adunit.manager;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.h0;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.m;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class f extends c<com.ironsource.mediationsdk.adunit.smash.c, AdapterAdInteractionListener> {
    public f(List<NetworkSettings> list, m mVar, String str, h0 h0Var, IronSourceSegment ironSourceSegment, boolean z) {
        super(new i.c(str, list, mVar), h0Var, ironSourceSegment, z);
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.d
    protected /* bridge */ /* synthetic */ com.ironsource.mediationsdk.adunit.smash.bases.c a(NetworkSettings networkSettings, BaseAdAdapter baseAdAdapter, int i2, String str, p pVar) {
        return b(networkSettings, (BaseAdAdapter<?, AdapterAdInteractionListener>) baseAdAdapter, i2, str, pVar);
    }

    protected com.ironsource.mediationsdk.adunit.smash.c b(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdInteractionListener> baseAdAdapter, int i2, String str, p pVar) {
        return new com.ironsource.mediationsdk.adunit.smash.c(this, new com.ironsource.mediationsdk.adunit.smash.a(IronSource.AD_UNIT.INTERSTITIAL, this.f9243o.getUserId(), i2, this.f9235g, str, this.f9233e, this.f9234f, networkSettings, this.f9243o.getSmashLoadTimeout()), baseAdAdapter, pVar, this);
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.d
    protected JSONObject b(NetworkSettings networkSettings) {
        return networkSettings.getInterstitialSettings();
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.d
    protected l.a e() {
        return new l.d();
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.d
    protected String i() {
        return IronSourceConstants.INTERSTITIAL_EVENT_TYPE;
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.d
    protected String l() {
        return IronSourceConstants.OPW_IS_MANAGER_NAME;
    }
}
