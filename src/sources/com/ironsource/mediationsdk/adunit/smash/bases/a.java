package com.ironsource.mediationsdk.adunit.smash.bases;

import android.app.Activity;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.manager.i;
import com.ironsource.mediationsdk.adunit.smash.bases.c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.p;
import j.b;
import java.util.Locale;

/* loaded from: classes3.dex */
public abstract class a<Listener extends j.b> extends com.ironsource.mediationsdk.adunit.smash.bases.c<Listener> implements AdapterAdInteractionListener {

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.a$a, reason: collision with other inner class name */
    class C0222a extends com.ironsource.environment.thread.e {
        C0222a() {
        }

        @Override // com.ironsource.environment.thread.e
        public void a() {
            a.this.O();
        }
    }

    class b extends com.ironsource.environment.thread.e {
        b() {
        }

        @Override // com.ironsource.environment.thread.e
        public void a() {
            a.this.R();
        }
    }

    class c extends com.ironsource.environment.thread.e {
        c() {
        }

        @Override // com.ironsource.environment.thread.e
        public void a() {
            a.this.P();
        }
    }

    class d extends com.ironsource.environment.thread.e {
        d() {
        }

        @Override // com.ironsource.environment.thread.e
        public void a() {
            a.this.S();
        }
    }

    class e extends com.ironsource.environment.thread.e {
        e() {
        }

        @Override // com.ironsource.environment.thread.e
        public void a() {
            a.this.Q();
        }
    }

    class f extends com.ironsource.environment.thread.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f9280a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f9281b;

        f(int i2, String str) {
            this.f9280a = i2;
            this.f9281b = str;
        }

        @Override // com.ironsource.environment.thread.e
        public void a() {
            a.this.b(this.f9280a, this.f9281b);
        }
    }

    public a(i iVar, com.ironsource.mediationsdk.adunit.smash.a aVar, BaseAdAdapter<?, ?> baseAdAdapter, com.ironsource.mediationsdk.model.a aVar2, p pVar, Listener listener) {
        super(iVar, aVar, baseAdAdapter, aVar2, pVar, listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        String str;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        synchronized (this.f9301q) {
            if (this.f9289e != c.h.SHOWING) {
                ironLog.error("unexpected ad closed for " + k() + " - state = " + this.f9289e);
                com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
                if (dVar != null) {
                    dVar.f9209k.g("unexpected ad closed - state = " + this.f9289e);
                }
                return;
            }
            a(c.h.NONE);
            if (this.f9288d != null) {
                String str2 = "";
                if (this.f9285a.a() == IronSource.AD_UNIT.REWARDED_VIDEO) {
                    String d2 = ((j.b) this.f9286b).d();
                    StringBuilder sb = new StringBuilder("otherInstanceAvailable = ");
                    if (d2.length() > 0) {
                        str = "true|" + d2;
                    } else {
                        str = "false";
                    }
                    sb.append(str);
                    str2 = sb.toString();
                }
                this.f9288d.f9208j.a(j(), str2);
            }
            ((j.b) this.f9286b).d(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        IronLog.INTERNAL.verbose(d());
        com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
        if (dVar != null) {
            dVar.f9208j.c(j());
        }
        ((j.b) this.f9286b).a((a<?>) this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        IronLog.INTERNAL.verbose(d());
        com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
        if (dVar != null) {
            dVar.f9208j.j(j());
        }
        ((j.b) this.f9286b).c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        IronLog.INTERNAL.verbose(d());
        com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
        if (dVar != null) {
            dVar.f9208j.g(j());
        }
        ((j.b) this.f9286b).b((a<?>) this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        IronLog.INTERNAL.verbose(d());
        com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
        if (dVar != null) {
            dVar.f9208j.h(j());
        }
    }

    static String a(c.h hVar, int i2, String str) {
        return String.format(Locale.ENGLISH, "unexpected show failed, state - %s, error - %d %s", hVar, Integer.valueOf(i2), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("error = " + i2 + ", " + str));
        c.h hVar = this.f9289e;
        if (hVar == c.h.SHOWING) {
            a(c.h.FAILED);
            com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
            if (dVar != null) {
                dVar.f9208j.a(j(), i2, str, "");
            }
            ((j.b) this.f9286b).a(new IronSourceError(i2, str), (a<?>) this);
            return;
        }
        String a2 = a(hVar, i2, str);
        ironLog.error(a(a2));
        com.ironsource.mediationsdk.adunit.events.d dVar2 = this.f9288d;
        if (dVar2 != null) {
            dVar2.f9209k.o(a2);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.c
    public boolean A() {
        Object obj;
        if (this.f9295k == null || !x()) {
            return false;
        }
        try {
            obj = this.f9287c;
        } catch (Throwable th) {
            String str = "isReadyToShow - exception = " + th.getMessage() + " - state = " + this.f9289e;
            IronLog.INTERNAL.error(a(str));
            com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
            if (dVar != null) {
                dVar.f9209k.c(str);
            }
        }
        if (obj instanceof AdapterAdFullScreenInterface) {
            return ((AdapterAdFullScreenInterface) obj).isAdAvailable(this.f9295k);
        }
        IronLog.INTERNAL.error(a("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface"));
        com.ironsource.mediationsdk.adunit.events.d dVar2 = this.f9288d;
        if (dVar2 != null) {
            dVar2.f9209k.c("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface");
        }
        return false;
    }

    public void a(Activity activity, Placement placement) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("placementName = " + placement.getPlacementName()));
        try {
            this.f9291g = placement;
            a(c.h.SHOWING);
            this.f9288d.f9208j.a(activity, j());
            Object obj = this.f9287c;
            if (obj instanceof AdapterAdFullScreenInterface) {
                ((AdapterAdFullScreenInterface) obj).showAd(this.f9295k, this);
            } else {
                ironLog.error(a("showAd - adapter not instance of AdapterAdFullScreenInterface"));
                com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
                if (dVar != null) {
                    dVar.f9209k.c("showAd - adapter not instance of AdapterAdFullScreenInterface");
                }
            }
        } catch (Throwable th) {
            a(c.h.FAILED);
            String str = "showAd - exception = " + th.getMessage() + " - state = " + this.f9289e;
            IronLog.INTERNAL.error(a(str));
            com.ironsource.mediationsdk.adunit.events.d dVar2 = this.f9288d;
            if (dVar2 != null) {
                dVar2.f9209k.c(str);
            }
            onAdShowFailed(h.a.h(this.f9285a.a()), str);
        }
    }

    public void b(boolean z) {
        com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
        if (dVar != null) {
            dVar.f9208j.a(z);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdClosed() {
        if (t().c()) {
            t().a(new C0222a());
        } else {
            O();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdEnded() {
        if (t().c()) {
            t().a(new c());
        } else {
            P();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdShowFailed(int i2, String str) {
        if (t().c()) {
            t().a(new f(i2, str));
        } else {
            b(i2, str);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdShowSuccess() {
        if (t().c()) {
            t().a(new e());
        } else {
            Q();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdStarted() {
        if (t().c()) {
            t().a(new b());
        } else {
            R();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdVisible() {
        if (t().c()) {
            t().a(new d());
        } else {
            S();
        }
    }
}
