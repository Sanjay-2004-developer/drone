package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.C6996d;
import com.ironsource.mediationsdk.C7048h;
import com.ironsource.mediationsdk.C7050i;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7014n;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7025y;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.C7077h;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.C7144f;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.ironsource.mediationsdk.demandOnly.f */
/* loaded from: classes3.dex */
public class C7006f implements InterfaceC7014n.a {

    /* renamed from: a */
    private ConcurrentHashMap<String, C7007g> f15452a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private InterfaceC7008h f15453b;

    public C7006f(List<NetworkSettings> list, C7077h c7077h, String str, String str2, InterfaceC7008h interfaceC7008h) {
        String sessionId = IronSourceUtils.getSessionId();
        boolean m21953k = c7077h.m21953k();
        this.f15453b = interfaceC7008h;
        C7048h c7048h = new C7048h(new C7050i(c7077h.m21946d(), m21953k, sessionId));
        for (NetworkSettings networkSettings : list) {
            if (networkSettings.isIronSource()) {
                AbstractAdapter m21228a = C6996d.m21220b().m21228a(networkSettings, networkSettings.getBannerSettings(), true);
                if (m21228a != null) {
                    C7007g c7007g = new C7007g(str, str2, networkSettings, c7077h.m21944b(), m21228a, c7048h);
                    c7007g.m21361a(m21953k);
                    this.f15452a.put(c7007g.m21371l(), c7007g);
                }
            } else {
                IronLog.INTERNAL.error("cannot load " + networkSettings.getProviderTypeForReflection());
            }
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7014n.a
    /* renamed from: a */
    public void mo21278a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str) {
        C7007g c7007g = this.f15452a.get(str);
        if (c7007g != null) {
            c7007g.m21293a(iSDemandOnlyBannerLayout);
            return;
        }
        this.f15453b.mo21299a(IronSourceConstants.BN_DO_INSTANCE_NOT_FOUND_IN_LOAD, str);
        IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Banner");
        IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
        iSDemandOnlyBannerLayout.getListener().m21256a(str, buildNonExistentInstanceError);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7014n.a
    /* renamed from: a */
    public void mo21279a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str, String str2) {
        C7007g c7007g = this.f15452a.get(str);
        if (c7007g != null) {
            c7007g.m21294a(iSDemandOnlyBannerLayout, new InterfaceC7025y.a(IronSourceAES.decode(C7144f.m22609b().m22611c(), str2)));
            return;
        }
        this.f15453b.mo21299a(IronSourceConstants.BN_DO_INSTANCE_NOT_FOUND_IN_LOAD, str);
        IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Banner");
        IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
        iSDemandOnlyBannerLayout.getListener().m21256a(str, buildNonExistentInstanceError);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7014n.a
    /* renamed from: a */
    public synchronized void mo21280a(String str) {
        C7007g c7007g = this.f15452a.get(str);
        if (c7007g != null) {
            c7007g.m21297r();
            return;
        }
        this.f15453b.mo21299a(IronSourceConstants.BN_DO_INSTANCE_NOT_FOUND_IN_DESTROY, str);
        IronLog.API.error(ErrorBuilder.buildNonExistentInstanceError("Banner").getErrorMessage());
    }
}
