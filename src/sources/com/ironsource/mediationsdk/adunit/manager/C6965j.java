package com.ironsource.mediationsdk.adunit.manager;

import com.ironsource.mediationsdk.C7049h0;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.smash.C6966a;
import com.ironsource.mediationsdk.adunit.smash.C6973e;
import com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c;
import com.ironsource.mediationsdk.model.C7091v;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONObject;
import p430i.C8740e;
import p432k.C8747a;
import p435l.AbstractC8841a;
import p435l.C8846f;

/* renamed from: com.ironsource.mediationsdk.adunit.manager.j */
/* loaded from: classes3.dex */
public class C6965j extends AbstractC6960e<C6973e> {
    public C6965j(List<NetworkSettings> list, C7091v c7091v, String str, boolean z, C7049h0 c7049h0, IronSourceSegment ironSourceSegment, boolean z2) {
        super(new C8740e(str, list, c7091v, z), c7049h0, ironSourceSegment, z2);
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: a */
    protected /* bridge */ /* synthetic */ AbstractC6970c mo20901a(NetworkSettings networkSettings, BaseAdAdapter baseAdAdapter, int i2, String str, C7098p c7098p) {
        return m21016b(networkSettings, (BaseAdAdapter<?, AdapterAdRewardListener>) baseAdAdapter, i2, str, c7098p);
    }

    /* renamed from: b */
    protected C6973e m21016b(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, int i2, String str, C7098p c7098p) {
        return new C6973e(this, new C6966a(IronSource.AD_UNIT.REWARDED_VIDEO, this.f15197o.getUserId(), i2, this.f15189g, str, this.f15187e, this.f15188f, networkSettings, this.f15197o.getSmashLoadTimeout()), baseAdAdapter, c7098p, this);
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: b */
    protected JSONObject mo20909b(NetworkSettings networkSettings) {
        return networkSettings.getRewardedVideoSettings();
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: e */
    protected AbstractC8841a mo20913e() {
        return new C8846f();
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: i */
    protected String mo20917i() {
        return IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE;
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: l */
    protected String mo20918l() {
        return IronSourceConstants.OPW_RV_MANAGER_NAME;
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: n */
    protected boolean mo21003n() {
        return this.f15197o.getLoadingData().m29316a() == C8747a.a.MANUAL;
    }
}
