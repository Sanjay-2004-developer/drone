package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.C6996d;
import com.ironsource.mediationsdk.C7048h;
import com.ironsource.mediationsdk.C7050i;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7013m;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7014n;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7015o;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7025y;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.C7091v;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.C7144f;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.ironsource.mediationsdk.demandOnly.p */
/* loaded from: classes3.dex */
public class C7016p implements InterfaceC7014n.c {

    /* renamed from: a */
    private final InterfaceC7008h f15575a;

    /* renamed from: b */
    private final ConcurrentHashMap<String, C7017q> f15576b;

    /* renamed from: c */
    private final InterfaceC7023w<ISDemandOnlyRewardedVideoListener> f15577c;

    public C7016p(List<NetworkSettings> list, C7091v c7091v, C6996d c6996d, InterfaceC7023w<ISDemandOnlyRewardedVideoListener> interfaceC7023w, String str, String str2, InterfaceC7008h interfaceC7008h) {
        String sessionId = IronSourceUtils.getSessionId();
        boolean m22089d = c7091v.m22089d();
        C7050i c7050i = new C7050i(c7091v.m22096k(), m22089d, sessionId);
        this.f15576b = new ConcurrentHashMap<>();
        this.f15575a = interfaceC7008h;
        this.f15577c = interfaceC7023w;
        for (NetworkSettings networkSettings : list) {
            if (networkSettings.isIronSource()) {
                AbstractAdapter m21228a = c6996d.m21228a(networkSettings, networkSettings.getRewardedVideoSettings(), true);
                if (m21228a != null) {
                    C7017q c7017q = new C7017q(str, str2, networkSettings, this.f15577c.mo21382a(networkSettings.getSubProviderId()), c7091v.m22094i(), m21228a, new C7048h(c7050i));
                    c7017q.m21361a(m22089d);
                    this.f15576b.put(networkSettings.getSubProviderId(), c7017q);
                }
            } else {
                IronLog.INTERNAL.error("cannot load " + networkSettings.getProviderTypeForReflection());
            }
        }
    }

    /* renamed from: a */
    public ConcurrentHashMap<String, C7017q> m21338a() {
        return this.f15576b;
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7014n.c
    /* renamed from: a */
    public void mo21335a(InterfaceC7013m.d dVar) {
        String instanceId = dVar.getInstanceId();
        try {
            C7017q c7017q = this.f15576b.get(instanceId);
            if (c7017q == null) {
                this.f15575a.mo21299a(InterfaceC7015o.b.NOT_FOUND_IN_LOAD, instanceId);
                IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
                IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
                this.f15577c.mo21382a(instanceId).onRewardedVideoAdLoadFailed(instanceId, buildNonExistentInstanceError);
                return;
            }
            if (dVar.getBidding()) {
                c7017q.mo21353b(new InterfaceC7025y.a(IronSourceAES.decode(C7144f.m22609b().m22611c(), dVar.getCom.ironsource.mediationsdk.p.n java.lang.String())));
            } else {
                c7017q.mo21354d();
            }
        } catch (Exception e2) {
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadRewardedVideo exception " + e2.getMessage());
            IronLog.API.error(buildLoadFailedError.getErrorMessage());
            this.f15577c.mo21382a(instanceId).onRewardedVideoAdLoadFailed(instanceId, buildLoadFailedError);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7014n.c
    /* renamed from: a */
    public boolean mo21336a(String str) {
        C7017q c7017q = this.f15576b.get(str);
        if (c7017q != null) {
            return c7017q.mo21352a();
        }
        this.f15575a.mo21299a(1500, str);
        return false;
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7014n.c
    /* renamed from: b */
    public void mo21337b(String str) {
        try {
            C7017q c7017q = this.f15576b.get(str);
            if (c7017q != null) {
                c7017q.mo21355e();
                return;
            }
            this.f15575a.mo21299a(InterfaceC7015o.b.NOT_FOUND_IN_SHOW, str);
            IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
            IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
            this.f15577c.mo21382a(str).onRewardedVideoAdShowFailed(str, buildNonExistentInstanceError);
        } catch (Exception e2) {
            IronSourceError buildShowFailedError = ErrorBuilder.buildShowFailedError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT, "showRewardedVideo exception " + e2.getMessage());
            IronLog.API.error(buildShowFailedError.getErrorMessage());
            this.f15577c.mo21382a(str).onRewardedVideoAdShowFailed(str, buildShowFailedError);
        }
    }
}
