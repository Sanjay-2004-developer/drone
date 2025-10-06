package com.ironsource.mediationsdk.demandOnly;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7013m;
import kotlin.Metadata;

@Metadata(m29323d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/n;", "", "a", "b", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.demandOnly.n */
/* loaded from: classes3.dex */
public interface InterfaceC7014n {

    @Metadata(m29323d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&J&\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004H&J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¨\u0006\t"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/n$a;", "", "Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyBannerLayout;", "banner", "", "instanceId", "", "a", "adm", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.demandOnly.n$a */
    public interface a {
        /* renamed from: a */
        void mo21278a(ISDemandOnlyBannerLayout banner, String instanceId);

        /* renamed from: a */
        void mo21279a(ISDemandOnlyBannerLayout banner, String instanceId, String adm);

        /* renamed from: a */
        void mo21280a(String instanceId);
    }

    @Metadata(m29323d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¨\u0006\n"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/n$b;", "", "Lcom/ironsource/mediationsdk/demandOnly/m$d;", "loadParams", "", "a", "", "instanceId", "", "b", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.demandOnly.n$b */
    public interface b {
        /* renamed from: a */
        void mo21303a(InterfaceC7013m.d loadParams);

        /* renamed from: a */
        void mo21304a(String instanceId);

        /* renamed from: b */
        boolean mo21305b(String instanceId);
    }

    @Metadata(m29323d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0012\u0010\u0005\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¨\u0006\n"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/n$c;", "", "Lcom/ironsource/mediationsdk/demandOnly/m$d;", "loadParams", "", "a", "", "instanceId", "", "b", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.demandOnly.n$c */
    public interface c {
        /* renamed from: a */
        void mo21335a(InterfaceC7013m.d loadParams);

        /* renamed from: a */
        boolean mo21336a(String instanceId);

        /* renamed from: b */
        void mo21337b(String instanceId);
    }
}
