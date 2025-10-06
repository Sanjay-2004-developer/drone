package com.ironsource.mediationsdk.adunit.manager;

import com.ironsource.mediationsdk.C7049h0;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.smash.C6966a;
import com.ironsource.mediationsdk.adunit.smash.C6971c;
import com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c;
import com.ironsource.mediationsdk.model.C7082m;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONObject;
import p430i.C8738c;
import p435l.AbstractC8841a;
import p435l.C8844d;

/* renamed from: com.ironsource.mediationsdk.adunit.manager.f */
/* loaded from: classes3.dex */
public class C6961f extends AbstractC6958c<C6971c, AdapterAdInteractionListener> {
    public C6961f(List<NetworkSettings> list, C7082m c7082m, String str, C7049h0 c7049h0, IronSourceSegment ironSourceSegment, boolean z) {
        super(new C8738c(str, list, c7082m), c7049h0, ironSourceSegment, z);
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: a */
    protected /* bridge */ /* synthetic */ AbstractC6970c mo20901a(NetworkSettings networkSettings, BaseAdAdapter baseAdAdapter, int i2, String str, C7098p c7098p) {
        return m21011b(networkSettings, (BaseAdAdapter<?, AdapterAdInteractionListener>) baseAdAdapter, i2, str, c7098p);
    }

    /* renamed from: b */
    protected C6971c m21011b(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdInteractionListener> baseAdAdapter, int i2, String str, C7098p c7098p) {
        return new C6971c(this, new C6966a(IronSource.AD_UNIT.INTERSTITIAL, this.f15197o.getUserId(), i2, this.f15189g, str, this.f15187e, this.f15188f, networkSettings, this.f15197o.getSmashLoadTimeout()), baseAdAdapter, c7098p, this);
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: b */
    protected JSONObject mo20909b(NetworkSettings networkSettings) {
        return networkSettings.getInterstitialSettings();
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: e */
    protected AbstractC8841a mo20913e() {
        return new C8844d();
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: i */
    protected String mo20917i() {
        return IronSourceConstants.INTERSTITIAL_EVENT_TYPE;
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: l */
    protected String mo20918l() {
        return IronSourceConstants.OPW_IS_MANAGER_NAME;
    }
}
