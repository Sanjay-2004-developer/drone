package sg.bigo.ads.controller.loader;

import android.util.Pair;
import sg.bigo.ads.BigoAdSdk;
import sg.bigo.ads.api.AbstractC9003b;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.AdLoader;
import sg.bigo.ads.api.InterfaceC8983Ad;
import sg.bigo.ads.api.core.C9010f;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.controller.InterfaceC9157b;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.p447ad.AbstractC8940b;

/* loaded from: classes4.dex */
public abstract class AbstractAdLoader<U extends InterfaceC8983Ad, T extends AbstractC9003b> implements AbstractC8940b.a<U>, AdLoader<T>, InterfaceC9157b {

    /* renamed from: a */
    private final C9010f<U> f27130a;

    /* renamed from: b */
    private final String f27131b;

    public AbstractAdLoader(AdLoadListener<U> adLoadListener, String str) {
        if (adLoadListener == null) {
            this.f27130a = new C9010f<>();
        } else {
            this.f27130a = new C9010f<>(adLoadListener);
        }
        this.f27131b = str;
    }

    /* renamed from: a */
    protected U mo29966a(C9011g c9011g) {
        return null;
    }

    @Override // sg.bigo.ads.controller.InterfaceC9185d
    /* renamed from: a */
    public final /* synthetic */ void mo29674a(int i2, int i3, int i4, String str, Pair<AbstractC9003b, InterfaceC8999i> pair) {
        AbstractC9003b abstractC9003b;
        InterfaceC8999i interfaceC8999i;
        Pair<AbstractC9003b, InterfaceC8999i> pair2 = pair;
        if (pair2 != null) {
            abstractC9003b = (AbstractC9003b) pair2.first;
            interfaceC8999i = (InterfaceC8999i) pair2.second;
        } else {
            abstractC9003b = null;
            interfaceC8999i = null;
        }
        if (abstractC9003b != null) {
            abstractC9003b.m30042e();
        }
        C9252a.m31128a(interfaceC8999i, abstractC9003b, i3, i4, str);
        this.f27130a.onError(new AdError(i3, str));
    }

    @Override // sg.bigo.ads.controller.InterfaceC9185d
    /* renamed from: a */
    public final /* synthetic */ void mo29675a(int i2, C9011g c9011g) {
        C9011g c9011g2 = c9011g;
        c9011g2.f26072c.m30042e();
        C9252a.m31156a(c9011g2.f26070a, c9011g2.f26072c, c9011g2.f26071b.mo30022r() && c9011g2.f26070a.mo30087R());
        U mo29966a = mo29966a(c9011g2);
        if (mo29966a == null) {
            mo29498a(null, 1005, 1009, "Unmatched ad type.");
        } else if (mo29966a instanceof AbstractC8940b) {
            ((AbstractC8940b) mo29966a).mo29510a(this);
        } else {
            mo29498a(mo29966a, 1005, 1010, "Unknown ad.");
        }
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
    /* renamed from: a */
    public final void mo29497a(U u) {
        if (u instanceof AbstractC8940b) {
            ((AbstractC8940b) u).m29548a();
        }
        this.f27130a.onAdLoaded(u);
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
    /* renamed from: a */
    public final void mo29498a(U u, int i2, int i3, String str) {
        if (u instanceof AbstractC8940b) {
            ((AbstractC8940b) u).m29549a(i2, i3, str);
        }
        C9080a.m30531a(2, 5, "", "Failed to load ads: (" + i2 + ") " + str);
        this.f27130a.onError(new AdError(i2, str));
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
    /* renamed from: a */
    public final void mo29499a(U u, int i2, int i3, String str, boolean z) {
    }

    public void loadAd(T t) {
        t.f26029c = 0;
        t.m30038a(this.f27131b);
        BigoAdSdk.m29432a(t, this);
    }
}
