package com.ironsource.mediationsdk.adunit.manager;

import android.app.Activity;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.AbstractRunnableC6914e;
import com.ironsource.mediationsdk.C7049h0;
import com.ironsource.mediationsdk.C7058k;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.manager.AbstractC6959d;
import com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6968a;
import com.ironsource.mediationsdk.adunit.waterfall.C6979f;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.C7151m;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Iterator;
import java.util.List;
import p429h.C8735a;
import p430i.C8736a;
import p431j.InterfaceC8743b;

/* renamed from: com.ironsource.mediationsdk.adunit.manager.c */
/* loaded from: classes3.dex */
public abstract class AbstractC6958c<Smash extends AbstractC6968a<?>, Listener extends AdapterAdInteractionListener> extends AbstractC6959d<Smash, Listener> implements InterfaceC8743b {

    /* renamed from: com.ironsource.mediationsdk.adunit.manager.c$a */
    class a extends AbstractRunnableC6914e {

        /* renamed from: a */
        final /* synthetic */ Activity f15172a;

        /* renamed from: b */
        final /* synthetic */ Placement f15173b;

        a(Activity activity, Placement placement) {
            this.f15172a = activity;
            this.f15173b = placement;
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            AbstractC6958c.this.m20926b(this.f15172a, this.f15173b);
        }
    }

    protected AbstractC6958c(C8736a c8736a, C7049h0 c7049h0, IronSourceSegment ironSourceSegment, boolean z) {
        super(c8736a, c7049h0, ironSourceSegment, z);
    }

    /* renamed from: a */
    private String m20920a(List<Smash> list) {
        StringBuilder sb = new StringBuilder();
        for (Smash smash : list) {
            if (smash.m21082e() != null) {
                sb.append(smash.mo21080c());
                sb.append(":");
                sb.append(smash.m21082e());
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    private void m20921a(Activity activity, AbstractC6968a<?> abstractC6968a, Placement placement) {
        if (this.f15197o.getLoadingData().m29320e()) {
            this.f15200r.m22785a();
        }
        abstractC6968a.m21046a(activity, placement);
    }

    /* renamed from: a */
    private void m20923a(Smash smash, List<Smash> list) {
        for (Smash smash2 : list) {
            if (smash != null && smash2 == smash) {
                smash.m21047b(true);
                return;
            }
            smash2.m21047b(false);
            IronLog.INTERNAL.verbose(m20991b(smash2.m21088k() + " - not ready to show"));
        }
    }

    /* renamed from: a */
    private void m20924a(IronSourceError ironSourceError, AbstractC6968a<?> abstractC6968a, String str) {
        this.f15201s.f15152j.m20805a(m21002k(), ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), str);
        this.f15199q.m20893e();
        this.f15202t.mo29368a(ironSourceError, abstractC6968a != null ? abstractC6968a.m21083f() : null);
        if (this.f15197o.getLoadingData().m29320e()) {
            m20995b(false);
        }
    }

    /* renamed from: a */
    private void m20925a(IronSourceError ironSourceError, String str) {
        m20924a(ironSourceError, (AbstractC6968a<?>) null, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public void m20926b(Activity activity, Placement placement) {
        AbstractC6968a abstractC6968a;
        IronSourceError ironSourceError;
        String m20920a;
        IronLog.INTERNAL.verbose(m20991b("state = " + this.f15198p));
        synchronized (this.f15206x) {
            this.f15191i = placement;
            this.f15201s.f15152j.m20803a(activity, m21002k());
            AbstractC6959d.f fVar = this.f15198p;
            AbstractC6959d.f fVar2 = AbstractC6959d.f.SHOWING;
            abstractC6968a = null;
            if (fVar == fVar2) {
                ironSourceError = new IronSourceError(C8735a.m29263g(this.f15197o.getAdUnit()), "can't show ad while an ad is already showing");
            } else if (fVar != AbstractC6959d.f.READY_TO_SHOW) {
                ironSourceError = new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "show called while no ads are available");
            } else if (placement == null) {
                ironSourceError = new IronSourceError(C8735a.m29258b(this.f15197o.getAdUnit()), "empty default placement");
            } else if (C7151m.m22677b(ContextProvider.getInstance().getApplicationContext(), placement.getPlacementName(), this.f15197o.getAdUnit())) {
                ironSourceError = new IronSourceError(C8735a.m29262f(this.f15197o.getAdUnit()), "placement " + placement.getPlacementName() + " is capped");
            } else {
                ironSourceError = null;
            }
            if (ironSourceError != null) {
                IronLog.API.error(m20991b(ironSourceError.getErrorMessage()));
                m20920a = "";
            } else {
                List m21113b = this.f15183a.m21113b();
                C6979f c6979f = new C6979f(this.f15197o);
                abstractC6968a = (AbstractC6968a) c6979f.m21120c(m21113b);
                m20923a((AbstractC6958c<Smash, Listener>) abstractC6968a, (List<AbstractC6958c<Smash, Listener>>) c6979f.m21119b(m21113b));
                if (abstractC6968a != null) {
                    m20978a(fVar2);
                    m21000i(abstractC6968a);
                } else {
                    ironSourceError = ErrorBuilder.buildNoAdsToShowError(this.f15197o.getAdUnit().toString());
                    m20920a = m20920a(m21113b);
                }
            }
            m20925a(ironSourceError, m20920a);
        }
        if (abstractC6968a != null) {
            m20921a(activity, (AbstractC6968a<?>) abstractC6968a, this.f15191i);
        }
    }

    /* renamed from: a */
    public void m20927a(Activity activity, Placement placement) {
        if (mo20996c()) {
            mo20985a(new a(activity, placement));
        } else {
            m20926b(activity, placement);
        }
    }

    @Override // p431j.InterfaceC8743b
    /* renamed from: a */
    public void mo20928a(AbstractC6968a<?> abstractC6968a) {
        IronLog.INTERNAL.verbose(m20991b(abstractC6968a.m21088k()));
        this.f15202t.mo29363a();
    }

    @Override // p431j.InterfaceC8743b
    /* renamed from: a */
    public void mo20929a(IronSourceError ironSourceError, AbstractC6968a<?> abstractC6968a) {
        IronLog.INTERNAL.verbose(m20991b(abstractC6968a.m21088k() + " - error = " + ironSourceError));
        this.f15184b.put(abstractC6968a.mo21080c(), C7058k.a.ISAuctionPerformanceFailedToShow);
        m20978a(AbstractC6959d.f.READY_TO_LOAD);
        m20924a(ironSourceError, abstractC6968a, "");
    }

    @Override // p431j.InterfaceC8743b
    /* renamed from: b */
    public void mo20930b(AbstractC6968a<?> abstractC6968a) {
        IronLog.INTERNAL.verbose(m20991b(abstractC6968a.m21088k()));
        this.f15202t.mo29371b();
    }

    @Override // p431j.InterfaceC8743b
    /* renamed from: c */
    public void mo20931c(AbstractC6968a<?> abstractC6968a) {
        IronLog.INTERNAL.verbose(m20991b(abstractC6968a.m21088k()));
        this.f15202t.mo29378g(abstractC6968a.m21083f());
    }

    @Override // p431j.InterfaceC8743b
    /* renamed from: d */
    public String mo20932d() {
        StringBuilder sb = new StringBuilder();
        if (this.f15198p == AbstractC6959d.f.READY_TO_SHOW) {
            for (AbstractC6968a abstractC6968a : this.f15183a.m21113b()) {
                if (abstractC6968a.m21098x()) {
                    sb.append(abstractC6968a.mo21080c());
                    sb.append(";");
                }
            }
        }
        return sb.toString();
    }

    @Override // p431j.InterfaceC8743b
    /* renamed from: d */
    public void mo20933d(AbstractC6968a<?> abstractC6968a) {
        IronLog.INTERNAL.verbose(m20991b(abstractC6968a.m21088k()));
        if (this.f15198p == AbstractC6959d.f.SHOWING) {
            m20978a(AbstractC6959d.f.READY_TO_LOAD);
        }
        this.f15199q.m20892d();
        this.f15202t.mo29365a(abstractC6968a.m21083f());
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: q */
    public boolean mo20934q() {
        if (!m21005t()) {
            return false;
        }
        if (this.f15192j && !IronSourceUtils.isNetworkConnected(ContextProvider.getInstance().getApplicationContext())) {
            return false;
        }
        Iterator it = this.f15183a.m21113b().iterator();
        while (it.hasNext()) {
            if (((AbstractC6968a) it.next()).mo21045A()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: r */
    protected boolean mo20919r() {
        return false;
    }
}
