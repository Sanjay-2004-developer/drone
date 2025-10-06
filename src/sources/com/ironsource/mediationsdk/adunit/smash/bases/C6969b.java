package com.ironsource.mediationsdk.adunit.smash.bases;

import com.ironsource.environment.thread.AbstractRunnableC6914e;
import com.ironsource.mediationsdk.C7044g0;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.events.C6949d;
import com.ironsource.mediationsdk.adunit.manager.InterfaceC6964i;
import com.ironsource.mediationsdk.adunit.smash.C6966a;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.C7070a;
import com.ironsource.mediationsdk.utils.C7143e;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.HashMap;
import p431j.InterfaceC8746e;

/* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.b */
/* loaded from: classes3.dex */
public class C6969b<Listener extends InterfaceC8746e> extends AbstractC6968a<Listener> implements AdapterAdRewardListener {

    /* renamed from: r */
    private C7143e f15246r;

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.b$a */
    class a extends AbstractRunnableC6914e {
        a() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            C6969b.this.m21048T();
        }
    }

    public C6969b(InterfaceC6964i interfaceC6964i, C6966a c6966a, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, C7070a c7070a, C7098p c7098p, Listener listener) {
        super(interfaceC6964i, c6966a, baseAdAdapter, c7070a, c7098p, listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public void m21048T() {
        if (this.f15254g == null) {
            IronLog.INTERNAL.verbose(m21074a("placement is null "));
            C6949d c6949d = this.f15251d;
            if (c6949d != null) {
                c6949d.f15153k.m20869c("mCurrentPlacement is null state = " + this.f15252e);
                return;
            }
            return;
        }
        IronLog.INTERNAL.verbose(m21074a("placement name = " + m21087j()));
        if (this.f15251d != null) {
            HashMap hashMap = new HashMap();
            if (C7044g0.m21602o().m21684s() != null) {
                for (String str : C7044g0.m21602o().m21684s().keySet()) {
                    hashMap.put("custom_" + str, C7044g0.m21602o().m21684s().get(str));
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            this.f15251d.f15152j.m20807a(m21087j(), this.f15254g.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_REWARD_NAME java.lang.String(), this.f15254g.getRewardAmount(), currentTimeMillis, IronSourceUtils.getTransId(currentTimeMillis, mo21080c()), C7143e.m22607a(this.f15246r), hashMap, C7044g0.m21602o().m21678n());
        }
        ((InterfaceC8746e) this.f15249b).mo21010a((C6969b<?>) this, this.f15254g);
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6968a, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdClosed() {
        this.f15246r = new C7143e();
        super.onAdClosed();
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        this.f15246r = null;
        super.onAdOpened();
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener
    public void onAdRewarded() {
        if (m21095t().mo20996c()) {
            m21095t().mo20985a(new a());
        } else {
            m21048T();
        }
    }
}
