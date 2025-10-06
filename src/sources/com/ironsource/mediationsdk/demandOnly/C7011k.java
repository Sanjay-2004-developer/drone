package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.C6996d;
import com.ironsource.mediationsdk.C7048h;
import com.ironsource.mediationsdk.C7050i;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7010j;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7013m;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7014n;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7025y;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.C7082m;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.C7144f;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.ironsource.mediationsdk.demandOnly.k */
/* loaded from: classes3.dex */
public class C7011k implements InterfaceC7014n.b {

    /* renamed from: a */
    private final InterfaceC7008h f15510a;

    /* renamed from: b */
    private final ConcurrentHashMap<String, C7012l> f15511b;

    /* renamed from: c */
    private final InterfaceC7023w<ISDemandOnlyInterstitialListener> f15512c;

    public C7011k(List<NetworkSettings> list, C7082m c7082m, C6996d c6996d, InterfaceC7023w<ISDemandOnlyInterstitialListener> interfaceC7023w, String str, String str2, InterfaceC7008h interfaceC7008h) {
        String sessionId = IronSourceUtils.getSessionId();
        boolean m22023k = c7082m.m22023k();
        C7050i c7050i = new C7050i(c7082m.m22019g(), m22023k, sessionId);
        this.f15511b = new ConcurrentHashMap<>();
        this.f15510a = interfaceC7008h;
        this.f15512c = interfaceC7023w;
        for (NetworkSettings networkSettings : list) {
            if (networkSettings.isIronSource()) {
                AbstractAdapter m21228a = c6996d.m21228a(networkSettings, networkSettings.getInterstitialSettings(), true);
                if (m21228a != null) {
                    C7012l c7012l = new C7012l(str, str2, networkSettings, this.f15512c.mo21382a(networkSettings.getSubProviderId()), c7082m.m22017e(), m21228a, new C7048h(c7050i));
                    c7012l.m21361a(m22023k);
                    this.f15511b.put(networkSettings.getSubProviderId(), c7012l);
                }
            } else {
                IronLog.INTERNAL.error("cannot load " + networkSettings.getProviderTypeForReflection());
            }
        }
    }

    /* renamed from: a */
    public ConcurrentHashMap<String, C7012l> m21302a() {
        return this.f15511b;
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7014n.b
    /* renamed from: a */
    public void mo21303a(InterfaceC7013m.d dVar) {
        String instanceId = dVar.getInstanceId();
        String str = dVar.getCom.ironsource.mediationsdk.p.n java.lang.String();
        try {
            C7012l c7012l = this.f15511b.get(instanceId);
            if (c7012l == null) {
                this.f15510a.mo21299a(InterfaceC7010j.b.INSTANCE_NOT_FOUND_IN_LOAD, instanceId);
                IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Interstitial");
                IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
                this.f15512c.mo21382a(instanceId).onInterstitialAdLoadFailed(instanceId, buildNonExistentInstanceError);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                c7012l.mo21320c();
            } else {
                c7012l.mo21316a(new InterfaceC7025y.a(IronSourceAES.decode(C7144f.m22609b().m22611c(), str)));
            }
        } catch (Exception e2) {
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadInterstitial exception " + e2.getMessage());
            IronLog.API.error(buildLoadFailedError.getErrorMessage());
            this.f15512c.mo21382a(instanceId).onInterstitialAdLoadFailed(instanceId, buildLoadFailedError);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7014n.b
    /* renamed from: a */
    public void mo21304a(String str) {
        try {
            C7012l c7012l = this.f15511b.get(str);
            if (c7012l != null) {
                c7012l.mo21319b();
                return;
            }
            this.f15510a.mo21299a(InterfaceC7010j.b.INSTANCE_NOT_FOUND_IN_SHOW, str);
            IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Interstitial");
            IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
            this.f15512c.mo21382a(str).onInterstitialAdShowFailed(str, buildNonExistentInstanceError);
        } catch (Exception e2) {
            IronSourceError buildShowFailedError = ErrorBuilder.buildShowFailedError("Interstitial", "showInterstitial exception " + e2.getMessage());
            IronLog.API.error(buildShowFailedError.getErrorMessage());
            this.f15512c.mo21382a(str).onInterstitialAdShowFailed(str, buildShowFailedError);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7014n.b
    /* renamed from: b */
    public boolean mo21305b(String str) {
        C7012l c7012l = this.f15511b.get(str);
        if (c7012l != null) {
            return c7012l.mo21318a();
        }
        this.f15510a.mo21299a(2500, str);
        return false;
    }
}
