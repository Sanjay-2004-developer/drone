package com.ironsource.mediationsdk.adunit.smash;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.manager.i;
import com.ironsource.mediationsdk.adunit.smash.bases.c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.t;
import java.util.Map;

/* loaded from: classes3.dex */
public class b extends com.ironsource.mediationsdk.adunit.smash.bases.c<j.a> implements BannerAdListener, com.ironsource.mediationsdk.adunit.events.c {
    public static final String t = "bannerLayout";
    public static final String u = "bannerSize";

    /* renamed from: r, reason: collision with root package name */
    private final IronSourceBannerLayout f9273r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f9274s;

    public b(i iVar, a aVar, BaseAdAdapter<?, AdapterAdViewListener> baseAdAdapter, IronSourceBannerLayout ironSourceBannerLayout, Placement placement, boolean z, p pVar, j.a aVar2) {
        super(iVar, aVar, baseAdAdapter, new com.ironsource.mediationsdk.model.a(aVar.g(), aVar.g().getBannerSettings(), IronSource.AD_UNIT.BANNER), pVar, aVar2);
        this.f9273r = ironSourceBannerLayout;
        this.f9291g = placement;
        this.f9274s = z;
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.c
    protected void F() {
        Object obj = this.f9287c;
        if (obj instanceof AdapterBannerInterface) {
            ((AdapterBannerInterface) obj).loadAd(this.f9295k, ContextProvider.getInstance().getCurrentActiveActivity(), this.f9273r.getSize(), this);
        } else {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterBannerInterface"));
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.c
    protected boolean N() {
        return false;
    }

    public void O() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(k());
        a(c.h.NONE);
        Object obj = this.f9287c;
        if (obj == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            if (obj instanceof AdapterBannerInterface) {
                ((AdapterBannerInterface) obj).destroyAd(this.f9295k);
            } else {
                ironLog.error(a("adapter not instance of AdapterBannerInterface"));
            }
        } catch (Throwable th) {
            String str = "destroyBanner - exception = " + th.getLocalizedMessage() + " state = " + this.f9289e;
            IronLog.INTERNAL.error(a(str));
            com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
            if (dVar != null) {
                dVar.f9209k.c(str);
            }
        }
        com.ironsource.mediationsdk.adunit.events.d dVar2 = this.f9288d;
        if (dVar2 != null) {
            dVar2.f9205g.a(r().intValue());
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.c
    protected AdData a(String str, Map<String, Object> map) {
        return new AdData(str, q(), a(map));
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.c, com.ironsource.mediationsdk.adunit.events.c
    public Map<String, Object> a(com.ironsource.mediationsdk.adunit.events.b bVar) {
        Map<String, Object> a2 = super.a(bVar);
        IronSourceBannerLayout ironSourceBannerLayout = this.f9273r;
        if (ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed()) {
            t.a(a2, this.f9273r.getSize());
        }
        if (this.f9291g != null) {
            a2.put("placement", j());
        }
        return a2;
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.c
    protected Map<String, Object> a(Map<String, Object> map) {
        Map<String, Object> a2 = super.a(map);
        a aVar = this.f9285a;
        if (aVar != null && this.f9273r != null && TextUtils.isEmpty(aVar.g().getCustomNetwork())) {
            a2.put("bannerLayout", this.f9273r);
        }
        return a2;
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLeftApplication() {
        com.ironsource.mediationsdk.adunit.events.d dVar;
        Placement placement = this.f9291g;
        if (placement != null && (dVar = this.f9288d) != null) {
            dVar.f9208j.d(placement.getPlacementName());
        }
        Listener listener = this.f9286b;
        if (listener != 0) {
            ((j.a) listener).f(this);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLoadSuccess(View view, FrameLayout.LayoutParams layoutParams) {
        Listener listener;
        super.onAdLoadSuccess();
        if (!x() || (listener = this.f9286b) == 0) {
            return;
        }
        ((j.a) listener).a(this, view, layoutParams);
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.c, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        if (x()) {
            super.onAdOpened();
        } else {
            if (this.f9289e == c.h.FAILED) {
                return;
            }
            ironLog.error(String.format("unexpected onAdOpened for %s, state - %s", k(), this.f9289e));
            if (this.f9288d != null) {
                this.f9288d.f9209k.l(String.format("unexpected onAdOpened, state - %s", this.f9289e));
            }
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenDismissed() {
        com.ironsource.mediationsdk.adunit.events.d dVar;
        Placement placement = this.f9291g;
        if (placement != null && (dVar = this.f9288d) != null) {
            dVar.f9208j.b(placement.getPlacementName());
        }
        Listener listener = this.f9286b;
        if (listener != 0) {
            ((j.a) listener).d(this);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenPresented() {
        com.ironsource.mediationsdk.adunit.events.d dVar;
        Placement placement = this.f9291g;
        if (placement != null && (dVar = this.f9288d) != null) {
            dVar.f9208j.f(placement.getPlacementName());
        }
        Listener listener = this.f9286b;
        if (listener != 0) {
            ((j.a) listener).c(this);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.c
    protected boolean u() {
        return this.f9274s;
    }
}
