package com.ironsource.mediationsdk.adunit.smash.bases;

import android.app.Activity;
import com.ironsource.environment.thread.AbstractRunnableC6914e;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.events.C6949d;
import com.ironsource.mediationsdk.adunit.manager.InterfaceC6964i;
import com.ironsource.mediationsdk.adunit.smash.C6966a;
import com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.C7070a;
import com.ironsource.mediationsdk.model.Placement;
import java.util.Locale;
import p429h.C8735a;
import p431j.InterfaceC8743b;

/* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.a */
/* loaded from: classes3.dex */
public abstract class AbstractC6968a<Listener extends InterfaceC8743b> extends AbstractC6970c<Listener> implements AdapterAdInteractionListener {

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.a$a */
    class a extends AbstractRunnableC6914e {
        a() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            AbstractC6968a.this.m21032O();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.a$b */
    class b extends AbstractRunnableC6914e {
        b() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            AbstractC6968a.this.m21035R();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.a$c */
    class c extends AbstractRunnableC6914e {
        c() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            AbstractC6968a.this.m21033P();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.a$d */
    class d extends AbstractRunnableC6914e {
        d() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            AbstractC6968a.this.m21036S();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.a$e */
    class e extends AbstractRunnableC6914e {
        e() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            AbstractC6968a.this.m21034Q();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.a$f */
    class f extends AbstractRunnableC6914e {

        /* renamed from: a */
        final /* synthetic */ int f15243a;

        /* renamed from: b */
        final /* synthetic */ String f15244b;

        f(int i2, String str) {
            this.f15243a = i2;
            this.f15244b = str;
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            AbstractC6968a.this.m21040b(this.f15243a, this.f15244b);
        }
    }

    public AbstractC6968a(InterfaceC6964i interfaceC6964i, C6966a c6966a, BaseAdAdapter<?, ?> baseAdAdapter, C7070a c7070a, C7098p c7098p, Listener listener) {
        super(interfaceC6964i, c6966a, baseAdAdapter, c7070a, c7098p, listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public void m21032O() {
        String str;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m21081d());
        synchronized (this.f15264q) {
            if (this.f15252e != AbstractC6970c.h.SHOWING) {
                ironLog.error("unexpected ad closed for " + m21088k() + " - state = " + this.f15252e);
                C6949d c6949d = this.f15251d;
                if (c6949d != null) {
                    c6949d.f15153k.m20873g("unexpected ad closed - state = " + this.f15252e);
                }
                return;
            }
            m21076a(AbstractC6970c.h.NONE);
            if (this.f15251d != null) {
                String str2 = "";
                if (this.f15248a.m21017a() == IronSource.AD_UNIT.REWARDED_VIDEO) {
                    String mo20932d = ((InterfaceC8743b) this.f15249b).mo20932d();
                    StringBuilder sb = new StringBuilder("otherInstanceAvailable = ");
                    if (mo20932d.length() > 0) {
                        str = "true|" + mo20932d;
                    } else {
                        str = "false";
                    }
                    sb.append(str);
                    str2 = sb.toString();
                }
                this.f15251d.f15152j.m20806a(m21087j(), str2);
            }
            ((InterfaceC8743b) this.f15249b).mo20933d(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public void m21033P() {
        IronLog.INTERNAL.verbose(m21081d());
        C6949d c6949d = this.f15251d;
        if (c6949d != null) {
            c6949d.f15152j.m20810c(m21087j());
        }
        ((InterfaceC8743b) this.f15249b).mo20928a((AbstractC6968a<?>) this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public void m21034Q() {
        IronLog.INTERNAL.verbose(m21081d());
        C6949d c6949d = this.f15251d;
        if (c6949d != null) {
            c6949d.f15152j.m20817j(m21087j());
        }
        ((InterfaceC8743b) this.f15249b).mo20931c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void m21035R() {
        IronLog.INTERNAL.verbose(m21081d());
        C6949d c6949d = this.f15251d;
        if (c6949d != null) {
            c6949d.f15152j.m20814g(m21087j());
        }
        ((InterfaceC8743b) this.f15249b).mo20930b((AbstractC6968a<?>) this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public void m21036S() {
        IronLog.INTERNAL.verbose(m21081d());
        C6949d c6949d = this.f15251d;
        if (c6949d != null) {
            c6949d.f15152j.m20815h(m21087j());
        }
    }

    /* renamed from: a */
    static String m21037a(AbstractC6970c.h hVar, int i2, String str) {
        return String.format(Locale.ENGLISH, "unexpected show failed, state - %s, error - %d %s", hVar, Integer.valueOf(i2), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m21040b(int i2, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m21074a("error = " + i2 + ", " + str));
        AbstractC6970c.h hVar = this.f15252e;
        if (hVar == AbstractC6970c.h.SHOWING) {
            m21076a(AbstractC6970c.h.FAILED);
            C6949d c6949d = this.f15251d;
            if (c6949d != null) {
                c6949d.f15152j.m20805a(m21087j(), i2, str, "");
            }
            ((InterfaceC8743b) this.f15249b).mo20929a(new IronSourceError(i2, str), (AbstractC6968a<?>) this);
            return;
        }
        String m21037a = m21037a(hVar, i2, str);
        ironLog.error(m21074a(m21037a));
        C6949d c6949d2 = this.f15251d;
        if (c6949d2 != null) {
            c6949d2.f15153k.m20881o(m21037a);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c
    /* renamed from: A */
    public boolean mo21045A() {
        Object obj;
        if (this.f15258k == null || !m21098x()) {
            return false;
        }
        try {
            obj = this.f15250c;
        } catch (Throwable th) {
            String str = "isReadyToShow - exception = " + th.getMessage() + " - state = " + this.f15252e;
            IronLog.INTERNAL.error(m21074a(str));
            C6949d c6949d = this.f15251d;
            if (c6949d != null) {
                c6949d.f15153k.m20869c(str);
            }
        }
        if (obj instanceof AdapterAdFullScreenInterface) {
            return ((AdapterAdFullScreenInterface) obj).isAdAvailable(this.f15258k);
        }
        IronLog.INTERNAL.error(m21074a("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface"));
        C6949d c6949d2 = this.f15251d;
        if (c6949d2 != null) {
            c6949d2.f15153k.m20869c("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface");
        }
        return false;
    }

    /* renamed from: a */
    public void m21046a(Activity activity, Placement placement) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m21074a("placementName = " + placement.getPlacementName()));
        try {
            this.f15254g = placement;
            m21076a(AbstractC6970c.h.SHOWING);
            this.f15251d.f15152j.m20803a(activity, m21087j());
            Object obj = this.f15250c;
            if (obj instanceof AdapterAdFullScreenInterface) {
                ((AdapterAdFullScreenInterface) obj).showAd(this.f15258k, this);
            } else {
                ironLog.error(m21074a("showAd - adapter not instance of AdapterAdFullScreenInterface"));
                C6949d c6949d = this.f15251d;
                if (c6949d != null) {
                    c6949d.f15153k.m20869c("showAd - adapter not instance of AdapterAdFullScreenInterface");
                }
            }
        } catch (Throwable th) {
            m21076a(AbstractC6970c.h.FAILED);
            String str = "showAd - exception = " + th.getMessage() + " - state = " + this.f15252e;
            IronLog.INTERNAL.error(m21074a(str));
            C6949d c6949d2 = this.f15251d;
            if (c6949d2 != null) {
                c6949d2.f15153k.m20869c(str);
            }
            onAdShowFailed(C8735a.m29264h(this.f15248a.m21017a()), str);
        }
    }

    /* renamed from: b */
    public void m21047b(boolean z) {
        C6949d c6949d = this.f15251d;
        if (c6949d != null) {
            c6949d.f15152j.m20808a(z);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdClosed() {
        if (m21095t().mo20996c()) {
            m21095t().mo20985a(new a());
        } else {
            m21032O();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdEnded() {
        if (m21095t().mo20996c()) {
            m21095t().mo20985a(new c());
        } else {
            m21033P();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdShowFailed(int i2, String str) {
        if (m21095t().mo20996c()) {
            m21095t().mo20985a(new f(i2, str));
        } else {
            m21040b(i2, str);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdShowSuccess() {
        if (m21095t().mo20996c()) {
            m21095t().mo20985a(new e());
        } else {
            m21034Q();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdStarted() {
        if (m21095t().mo20996c()) {
            m21095t().mo20985a(new b());
        } else {
            m21035R();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdVisible() {
        if (m21095t().mo20996c()) {
            m21095t().mo20985a(new d());
        } else {
            m21036S();
        }
    }
}
