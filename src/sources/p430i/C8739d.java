package p430i;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.C7083n;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.sdk.ISNAdView.C7180a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p432k.C8747a;

@Metadata(m29323d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J1\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m29324d2 = {"Li/d;", "Li/a;", "", ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, "", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", ApsMetricsDataMap.APSMETRICS_FIELD_URL, "Lcom/ironsource/mediationsdk/model/n;", ApsMetricsDataMap.APSMETRICS_FIELD_VERSION, "userId", "providerList", C7180a.f17208p, "a", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "Ljava/util/List;", "j", "()Ljava/util/List;", "Lcom/ironsource/mediationsdk/model/n;", "w", "()Lcom/ironsource/mediationsdk/model/n;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/ironsource/mediationsdk/model/n;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: i.d */
/* loaded from: classes4.dex */
public final /* data */ class C8739d extends C8736a {

    /* renamed from: t, reason: from kotlin metadata */
    private final String userId;

    /* renamed from: u, reason: from kotlin metadata */
    private final List<NetworkSettings> providerList;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    private final C7083n configs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C8739d(String str, List<? extends NetworkSettings> list, C7083n configs) {
        super(IronSource.AD_UNIT.NATIVE_AD, str, list, configs.getAuctionSettings(), configs.getAdaptersSmartLoadAmount(), (int) (configs.getAdaptersSmartLoadTimeoutInMills() / 1000), configs.getAdapterAdvancedLoading(), configs.getDelayLoadFailure(), -1, new C8747a(C8747a.a.MANUAL, configs.getAuctionSettings().m22600j(), configs.getAuctionSettings().m22592b(), -1L), configs.getMCollectBiddingDataAsyncEnabled(), configs.getMCollectBiddingDataTimeout(), configs.getMProvidersParallelInit(), configs.getMWaitUntilAllProvidersFinishInit(), configs.getMThreadPerManager(), configs.getMSharedManagersThread(), false, 65536, null);
        Intrinsics.checkNotNullParameter(configs, "configs");
        this.userId = str;
        this.providerList = list;
        this.configs = configs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ C8739d m29300a(C8739d c8739d, String str, List list, C7083n c7083n, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = c8739d.getUserId();
        }
        if ((i2 & 2) != 0) {
            list = c8739d.mo29278j();
        }
        if ((i2 & 4) != 0) {
            c7083n = c8739d.configs;
        }
        return c8739d.m29301a(str, list, c7083n);
    }

    /* renamed from: a */
    public final C8739d m29301a(String userId, List<? extends NetworkSettings> providerList, C7083n configs) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        return new C8739d(userId, providerList, configs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C8739d)) {
            return false;
        }
        C8739d c8739d = (C8739d) other;
        return Intrinsics.areEqual(getUserId(), c8739d.getUserId()) && Intrinsics.areEqual(mo29278j(), c8739d.mo29278j()) && Intrinsics.areEqual(this.configs, c8739d.configs);
    }

    public int hashCode() {
        return ((((getUserId() == null ? 0 : getUserId().hashCode()) * 31) + (mo29278j() != null ? mo29278j().hashCode() : 0)) * 31) + this.configs.hashCode();
    }

    @Override // p430i.C8736a
    /* renamed from: j */
    public List<NetworkSettings> mo29278j() {
        return this.providerList;
    }

    @Override // p430i.C8736a
    /* renamed from: p, reason: from getter */
    public String getUserId() {
        return this.userId;
    }

    /* renamed from: t */
    public final String m29302t() {
        return getUserId();
    }

    public String toString() {
        return "NativeAdManagerData(userId=" + getUserId() + ", providerList=" + mo29278j() + ", configs=" + this.configs + ')';
    }

    /* renamed from: u */
    public final List<NetworkSettings> m29303u() {
        return mo29278j();
    }

    /* renamed from: v, reason: from getter */
    public final C7083n getConfigs() {
        return this.configs;
    }

    /* renamed from: w */
    public final C7083n m29305w() {
        return this.configs;
    }
}
