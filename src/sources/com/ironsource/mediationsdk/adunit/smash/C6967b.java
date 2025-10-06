package com.ironsource.mediationsdk.adunit.smash;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.C7119t;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.events.C6949d;
import com.ironsource.mediationsdk.adunit.events.EnumC6947b;
import com.ironsource.mediationsdk.adunit.events.InterfaceC6948c;
import com.ironsource.mediationsdk.adunit.manager.InterfaceC6964i;
import com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.C7070a;
import com.ironsource.mediationsdk.model.Placement;
import java.util.Map;
import p431j.InterfaceC8742a;

/* renamed from: com.ironsource.mediationsdk.adunit.smash.b */
/* loaded from: classes3.dex */
public class C6967b extends AbstractC6970c<InterfaceC8742a> implements BannerAdListener, InterfaceC6948c {

    /* renamed from: t */
    public static final String f15234t = "bannerLayout";

    /* renamed from: u */
    public static final String f15235u = "bannerSize";

    /* renamed from: r */
    private final IronSourceBannerLayout f15236r;

    /* renamed from: s */
    private final boolean f15237s;

    public C6967b(InterfaceC6964i interfaceC6964i, C6966a c6966a, BaseAdAdapter<?, AdapterAdViewListener> baseAdAdapter, IronSourceBannerLayout ironSourceBannerLayout, Placement placement, boolean z, C7098p c7098p, InterfaceC8742a interfaceC8742a) {
        super(interfaceC6964i, c6966a, baseAdAdapter, new C7070a(c6966a.m21023g(), c6966a.m21023g().getBannerSettings(), IronSource.AD_UNIT.BANNER), c7098p, interfaceC8742a);
        this.f15236r = ironSourceBannerLayout;
        this.f15254g = placement;
        this.f15237s = z;
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c
    /* renamed from: F */
    protected void mo21026F() {
        Object obj = this.f15250c;
        if (obj instanceof AdapterBannerInterface) {
            ((AdapterBannerInterface) obj).loadAd(this.f15258k, ContextProvider.getInstance().getCurrentActiveActivity(), this.f15236r.getSize(), this);
        } else {
            IronLog.INTERNAL.error(m21074a("adapter not instance of AdapterBannerInterface"));
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c
    /* renamed from: N */
    protected boolean mo21027N() {
        return false;
    }

    /* renamed from: O */
    public void m21028O() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m21088k());
        m21076a(AbstractC6970c.h.NONE);
        Object obj = this.f15250c;
        if (obj == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            if (obj instanceof AdapterBannerInterface) {
                ((AdapterBannerInterface) obj).destroyAd(this.f15258k);
            } else {
                ironLog.error(m21074a("adapter not instance of AdapterBannerInterface"));
            }
        } catch (Throwable th) {
            String str = "destroyBanner - exception = " + th.getLocalizedMessage() + " state = " + this.f15252e;
            IronLog.INTERNAL.error(m21074a(str));
            C6949d c6949d = this.f15251d;
            if (c6949d != null) {
                c6949d.f15153k.m20869c(str);
            }
        }
        C6949d c6949d2 = this.f15251d;
        if (c6949d2 != null) {
            c6949d2.f15149g.m20845a(m21094r().intValue());
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c
    /* renamed from: a */
    protected AdData mo21029a(String str, Map<String, Object> map) {
        return new AdData(str, m21093q(), mo21030a(map));
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c, com.ironsource.mediationsdk.adunit.events.InterfaceC6948c
    /* renamed from: a */
    public Map<String, Object> mo20818a(EnumC6947b enumC6947b) {
        Map<String, Object> mo20818a = super.mo20818a(enumC6947b);
        IronSourceBannerLayout ironSourceBannerLayout = this.f15236r;
        if (ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed()) {
            C7119t.m22390a(mo20818a, this.f15236r.getSize());
        }
        if (this.f15254g != null) {
            mo20818a.put("placement", m21087j());
        }
        return mo20818a;
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c
    /* renamed from: a */
    protected Map<String, Object> mo21030a(Map<String, Object> map) {
        Map<String, Object> mo21030a = super.mo21030a(map);
        C6966a c6966a = this.f15248a;
        if (c6966a != null && this.f15236r != null && TextUtils.isEmpty(c6966a.m21023g().getCustomNetwork())) {
            mo21030a.put("bannerLayout", this.f15236r);
        }
        return mo21030a;
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLeftApplication() {
        C6949d c6949d;
        Placement placement = this.f15254g;
        if (placement != null && (c6949d = this.f15251d) != null) {
            c6949d.f15152j.m20811d(placement.getPlacementName());
        }
        Listener listener = this.f15249b;
        if (listener != 0) {
            ((InterfaceC8742a) listener).mo20914f(this);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLoadSuccess(View view, FrameLayout.LayoutParams layoutParams) {
        Listener listener;
        super.onAdLoadSuccess();
        if (!m21098x() || (listener = this.f15249b) == 0) {
            return;
        }
        ((InterfaceC8742a) listener).mo20907a(this, view, layoutParams);
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m21081d());
        if (m21098x()) {
            super.onAdOpened();
        } else {
            if (this.f15252e == AbstractC6970c.h.FAILED) {
                return;
            }
            ironLog.error(String.format("unexpected onAdOpened for %s, state - %s", m21088k(), this.f15252e));
            if (this.f15251d != null) {
                this.f15251d.f15153k.m20878l(String.format("unexpected onAdOpened, state - %s", this.f15252e));
            }
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenDismissed() {
        C6949d c6949d;
        Placement placement = this.f15254g;
        if (placement != null && (c6949d = this.f15251d) != null) {
            c6949d.f15152j.m20809b(placement.getPlacementName());
        }
        Listener listener = this.f15249b;
        if (listener != 0) {
            ((InterfaceC8742a) listener).mo20912d(this);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenPresented() {
        C6949d c6949d;
        Placement placement = this.f15254g;
        if (placement != null && (c6949d = this.f15251d) != null) {
            c6949d.f15152j.m20813f(placement.getPlacementName());
        }
        Listener listener = this.f15249b;
        if (listener != 0) {
            ((InterfaceC8742a) listener).mo20911c(this);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c
    /* renamed from: u */
    protected boolean mo21031u() {
        return this.f15237s;
    }
}
