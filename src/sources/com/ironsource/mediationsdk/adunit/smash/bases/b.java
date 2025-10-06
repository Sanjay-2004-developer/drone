package com.ironsource.mediationsdk.adunit.smash.bases;

import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.events.d;
import com.ironsource.mediationsdk.adunit.manager.i;
import com.ironsource.mediationsdk.g0;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import j.e;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class b<Listener extends e> extends com.ironsource.mediationsdk.adunit.smash.bases.a<Listener> implements AdapterAdRewardListener {

    /* renamed from: r, reason: collision with root package name */
    private com.ironsource.mediationsdk.utils.e f9283r;

    class a extends com.ironsource.environment.thread.e {
        a() {
        }

        @Override // com.ironsource.environment.thread.e
        public void a() {
            b.this.T();
        }
    }

    public b(i iVar, com.ironsource.mediationsdk.adunit.smash.a aVar, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, com.ironsource.mediationsdk.model.a aVar2, p pVar, Listener listener) {
        super(iVar, aVar, baseAdAdapter, aVar2, pVar, listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        if (this.f9291g == null) {
            IronLog.INTERNAL.verbose(a("placement is null "));
            d dVar = this.f9288d;
            if (dVar != null) {
                dVar.f9209k.c("mCurrentPlacement is null state = " + this.f9289e);
                return;
            }
            return;
        }
        IronLog.INTERNAL.verbose(a("placement name = " + j()));
        if (this.f9288d != null) {
            HashMap hashMap = new HashMap();
            if (g0.o().s() != null) {
                for (String str : g0.o().s().keySet()) {
                    hashMap.put("custom_" + str, g0.o().s().get(str));
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            this.f9288d.f9208j.a(j(), this.f9291g.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_REWARD_NAME java.lang.String(), this.f9291g.getRewardAmount(), currentTimeMillis, IronSourceUtils.getTransId(currentTimeMillis, c()), com.ironsource.mediationsdk.utils.e.a(this.f9283r), hashMap, g0.o().n());
        }
        ((e) this.f9286b).a((b<?>) this, this.f9291g);
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.a, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdClosed() {
        this.f9283r = new com.ironsource.mediationsdk.utils.e();
        super.onAdClosed();
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.c, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        this.f9283r = null;
        super.onAdOpened();
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener
    public void onAdRewarded() {
        if (t().c()) {
            t().a(new a());
        } else {
            T();
        }
    }
}
