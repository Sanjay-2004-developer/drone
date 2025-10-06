package com.ironsource.mediationsdk.adunit.manager;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.C7049h0;
import com.ironsource.mediationsdk.C7096o;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.C7119t;
import com.ironsource.mediationsdk.C7158w;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.InterfaceC7027e;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.events.C6949d;
import com.ironsource.mediationsdk.adunit.events.EnumC6947b;
import com.ironsource.mediationsdk.adunit.manager.AbstractC6959d;
import com.ironsource.mediationsdk.adunit.smash.C6966a;
import com.ironsource.mediationsdk.adunit.smash.C6967b;
import com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.C7077h;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.C7143e;
import com.ironsource.mediationsdk.utils.C7151m;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import p429h.C8735a;
import p430i.C8737b;
import p431j.InterfaceC8742a;
import p435l.AbstractC8841a;
import p435l.C8842b;

/* renamed from: com.ironsource.mediationsdk.adunit.manager.b */
/* loaded from: classes3.dex */
public class C6957b extends AbstractC6959d<C6967b, AdapterAdViewListener> implements InterfaceC8742a {

    /* renamed from: I */
    private boolean f15170I;

    /* renamed from: J */
    private IronSourceBannerLayout f15171J;

    public C6957b(List<NetworkSettings> list, C7077h c7077h, String str, C7049h0 c7049h0, IronSourceSegment ironSourceSegment, boolean z) {
        super(new C8737b(str, list, c7077h), c7049h0, ironSourceSegment, z);
        this.f15170I = false;
    }

    /* renamed from: I */
    private ISBannerSize m20896I() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f15171J;
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.getSize() == null) {
            return null;
        }
        return this.f15171J.getSize().isSmart() ? AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? C7119t.m22384a() : ISBannerSize.BANNER : this.f15171J.getSize();
    }

    /* renamed from: a */
    private void m20897a(View view, FrameLayout.LayoutParams layoutParams) {
        C7119t.m22387a(this.f15171J, view, layoutParams);
    }

    /* renamed from: J */
    boolean m20898J() {
        IronLog ironLog;
        String str;
        if (!this.f15171J.isShown()) {
            ironLog = IronLog.INTERNAL;
            str = "banner or one of its parents are INVISIBLE or GONE";
        } else {
            if (this.f15171J.hasWindowFocus()) {
                boolean globalVisibleRect = this.f15171J.getGlobalVisibleRect(new Rect());
                IronLog.INTERNAL.verbose("visible = " + globalVisibleRect);
                return globalVisibleRect;
            }
            ironLog = IronLog.INTERNAL;
            str = "banner has no window focus";
        }
        ironLog.verbose(str);
        return false;
    }

    /* renamed from: K */
    public void m20899K() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f15171J;
        if (ironSourceBannerLayout != null) {
            m20905a(ironSourceBannerLayout);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: a */
    protected AdData mo20900a(NetworkSettings networkSettings, String str) {
        return AdData.createAdDataForNetworkAdapter(mo20909b(networkSettings), this.f15197o.getAdUnit(), str, this.f15171J);
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d, com.ironsource.mediationsdk.adunit.events.InterfaceC6948c
    /* renamed from: a */
    public Map<String, Object> mo20818a(EnumC6947b enumC6947b) {
        Map<String, Object> mo20818a = super.mo20818a(enumC6947b);
        if (m20910b(this.f15171J)) {
            C7119t.m22390a(mo20818a, this.f15171J.getSize());
        }
        if (this.f15191i != null) {
            mo20818a.put("placement", m21002k());
        }
        return mo20818a;
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d, com.ironsource.mediationsdk.adunit.manager.InterfaceC6962g
    /* renamed from: a */
    public void mo20902a() {
        boolean z;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m20998f());
        try {
            if (this.f15171J == null) {
                ironLog.error("mIronSourceBanner is null");
                this.f15201s.f15149g.m20852b(IronSourceError.ERROR_BN_RELOAD_SKIP_BANNER_LAYOUT_IS_NULL);
                return;
            }
            if (!m20898J()) {
                ironLog.verbose("banner is not visible, reload skipped");
                this.f15201s.f15149g.m20852b(IronSourceError.ERROR_BN_RELOAD_SKIP_INVISIBLE);
                this.f15199q.m20895i();
                return;
            }
            synchronized (this.f15206x) {
                if (m20990a(AbstractC6959d.f.SHOWING, AbstractC6959d.f.READY_TO_LOAD)) {
                    ironLog.verbose("start reload");
                    z = true;
                    this.f15170I = true;
                } else {
                    ironLog.error("wrong state = " + this.f15198p);
                    z = false;
                }
            }
            if (z) {
                m20906a(this.f15171J, this.f15191i);
            }
        } catch (Throwable th) {
            this.f15201s.f15153k.m20868b(th.getMessage());
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: a */
    protected void mo20903a(int i2, String str, boolean z) {
        if (!mo20919r()) {
            super.mo20903a(i2, str, z);
            return;
        }
        if (!z) {
            this.f15201s.f15149g.m20854b(C7143e.m22607a(this.f15196n), i2, str);
            C7158w.m22744a().m22750b(this.f15197o.getAdUnit(), new IronSourceError(i2, str), true);
        }
        if (this.f15170I) {
            m20978a(AbstractC6959d.f.SHOWING);
        }
        this.f15199q.m20895i();
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: a */
    protected void mo20904a(Context context, C7096o c7096o, InterfaceC7027e interfaceC7027e) {
        if (this.f15185c == null) {
            IronLog.INTERNAL.error(m20991b("mAuctionHandler is null"));
        } else {
            c7096o.m22174a(m20896I());
            this.f15185c.m21716a(context, c7096o, interfaceC7027e);
        }
    }

    /* renamed from: a */
    public void m20905a(IronSourceBannerLayout ironSourceBannerLayout) {
        try {
            if (!m20910b(ironSourceBannerLayout)) {
                Object[] objArr = new Object[1];
                objArr[0] = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
                String format = String.format("can't destroy banner - %s", objArr);
                IronLog.API.error("destroy banner failed - errorMessage = " + format);
                return;
            }
            IronLog.INTERNAL.verbose("destroying banner");
            this.f15199q.m20890a();
            C6967b c6967b = (C6967b) this.f15183a.m21115d();
            if (c6967b != null) {
                this.f15201s.f15149g.m20845a(c6967b.m21094r() != null ? c6967b.m21094r().intValue() : this.f15177C.mo23949a(this.f15197o.getAdUnit()));
                c6967b.m21028O();
                this.f15183a.m21109a(null);
            }
            C7119t.m22386a(ironSourceBannerLayout);
            this.f15171J = null;
            this.f15191i = null;
            this.f15170I = false;
            m20978a(AbstractC6959d.f.READY_TO_LOAD);
        } catch (Throwable th) {
            String str = "destroyBanner - exception = " + th.getLocalizedMessage() + " state = " + this.f15198p;
            IronLog.INTERNAL.error(m20991b(str));
            C6949d c6949d = this.f15201s;
            if (c6949d != null) {
                c6949d.f15153k.m20869c(str);
            }
        }
    }

    /* renamed from: a */
    public void m20906a(IronSourceBannerLayout ironSourceBannerLayout, Placement placement) {
        String format;
        IronLog.INTERNAL.verbose("placement = " + placement);
        int i2 = 510;
        if (!m20910b(ironSourceBannerLayout)) {
            Object[] objArr = new Object[1];
            objArr[0] = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
            format = String.format("can't load banner - %s", objArr);
        } else if (placement == null || TextUtils.isEmpty(placement.getPlacementName())) {
            Object[] objArr2 = new Object[1];
            objArr2[0] = placement == null ? "placement is null" : "placement name is empty";
            format = String.format("can't load banner - %s", objArr2);
            i2 = C8735a.m29258b(this.f15197o.getAdUnit());
        } else if (C7151m.m22677b(ContextProvider.getInstance().getApplicationContext(), placement.getPlacementName(), this.f15197o.getAdUnit())) {
            format = String.format("placement %s is capped", placement.getPlacementName());
            i2 = C8735a.m29262f(this.f15197o.getAdUnit());
        } else {
            format = null;
        }
        if (!TextUtils.isEmpty(format)) {
            IronLog.API.error(m20991b(format));
            mo20903a(i2, format, false);
        } else {
            this.f15171J = ironSourceBannerLayout;
            this.f15191i = placement;
            m21008w();
        }
    }

    @Override // p431j.InterfaceC8742a
    /* renamed from: a */
    public void mo20907a(AbstractC6970c<?> abstractC6970c, View view, FrameLayout.LayoutParams layoutParams) {
        IronLog.INTERNAL.verbose("mState = " + this.f15198p);
        super.mo20993b(abstractC6970c);
        if (m20990a(AbstractC6959d.f.READY_TO_SHOW, AbstractC6959d.f.SHOWING)) {
            this.f15183a.m21109a(abstractC6970c);
            m20897a(view, layoutParams);
            this.f15199q.m20895i();
            this.f15202t.mo29366a(abstractC6970c.m21083f(), mo20919r());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6967b mo20901a(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdViewListener> baseAdAdapter, int i2, String str, C7098p c7098p) {
        return new C6967b(this, new C6966a(IronSource.AD_UNIT.BANNER, this.f15197o.getUserId(), i2, this.f15189g, str, this.f15187e, this.f15188f, networkSettings, this.f15197o.getSmashLoadTimeout()), baseAdAdapter, this.f15171J, this.f15191i, mo20919r(), c7098p, this);
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: b */
    protected JSONObject mo20909b(NetworkSettings networkSettings) {
        return networkSettings.getBannerSettings();
    }

    /* renamed from: b */
    boolean m20910b(IronSourceBannerLayout ironSourceBannerLayout) {
        return (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) ? false : true;
    }

    @Override // p431j.InterfaceC8745d
    /* renamed from: c */
    public void mo20911c(AbstractC6970c<?> abstractC6970c) {
        IronLog.INTERNAL.verbose(m20991b(abstractC6970c.m21088k()));
        this.f15202t.mo29377f(abstractC6970c.m21083f());
    }

    @Override // p431j.InterfaceC8745d
    /* renamed from: d */
    public void mo20912d(AbstractC6970c<?> abstractC6970c) {
        IronLog.INTERNAL.verbose(m20991b(abstractC6970c.m21088k()));
        this.f15202t.mo29376e(abstractC6970c.m21083f());
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: e */
    protected AbstractC8841a mo20913e() {
        return new C8842b();
    }

    @Override // p431j.InterfaceC8745d
    /* renamed from: f */
    public void mo20914f(AbstractC6970c<?> abstractC6970c) {
        IronLog.INTERNAL.verbose(m20991b(abstractC6970c.m21088k()));
        this.f15202t.mo29372b(abstractC6970c.m21083f());
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: g */
    protected void mo20915g(AbstractC6970c<?> abstractC6970c) {
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: h */
    protected void mo20916h(AbstractC6970c<?> abstractC6970c) {
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: i */
    protected String mo20917i() {
        return "BN";
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: l */
    protected String mo20918l() {
        return IronSourceConstants.OPW_BN_MANAGER_NAME;
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: r */
    protected boolean mo20919r() {
        return this.f15170I;
    }
}
