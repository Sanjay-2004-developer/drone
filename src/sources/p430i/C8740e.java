package p430i;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.model.C7091v;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.sdk.ISNAdView.C7180a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\"\u0010#J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J;\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\tHÆ\u0001J\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0011HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, m29324d2 = {"Li/e;", "Li/a;", "", ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, "", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", ApsMetricsDataMap.APSMETRICS_FIELD_URL, "Lcom/ironsource/mediationsdk/model/v;", ApsMetricsDataMap.APSMETRICS_FIELD_VERSION, "", "w", "userId", "providerList", C7180a.f17208p, "isManual", "a", "toString", "", "hashCode", "", "other", "equals", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "Ljava/util/List;", "j", "()Ljava/util/List;", "Lcom/ironsource/mediationsdk/model/v;", "x", "()Lcom/ironsource/mediationsdk/model/v;", "Z", "y", "()Z", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/ironsource/mediationsdk/model/v;Z)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: i.e */
/* loaded from: classes4.dex */
public final /* data */ class C8740e extends C8736a {

    /* renamed from: t, reason: from kotlin metadata */
    private final String userId;

    /* renamed from: u, reason: from kotlin metadata */
    private final List<NetworkSettings> providerList;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    private final C7091v configs;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    private final boolean isManual;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C8740e(java.lang.String r22, java.util.List<? extends com.ironsource.mediationsdk.model.NetworkSettings> r23, com.ironsource.mediationsdk.model.C7091v r24, boolean r25) {
        /*
            r21 = this;
            r15 = r21
            r14 = r24
            r0 = r21
            r2 = r22
            r3 = r23
            java.lang.String r1 = "configs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r1)
            com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO
            com.ironsource.mediationsdk.utils.d r5 = r24.m22096k()
            r4 = r5
            java.lang.String r6 = "configs.rewardedVideoAuctionSettings"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            int r5 = r24.m22092g()
            int r6 = r24.m22093h()
            boolean r7 = r24.m22095j()
            int r8 = r24.m22087b()
            int r9 = r24.m22088c()
            k.a r10 = p430i.C8741f.m29314a(r24, r25)
            boolean r11 = r24.m22097l()
            long r12 = r24.m22098m()
            boolean r16 = r24.m22091f()
            r14 = r16
            boolean r16 = r24.m22102q()
            r15 = r16
            boolean r16 = r24.m22101p()
            boolean r17 = r24.m22100o()
            r18 = 0
            r19 = 65536(0x10000, float:9.18355E-41)
            r20 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r18, r19, r20)
            r1 = r22
            r0.userId = r1
            r1 = r23
            r0.providerList = r1
            r1 = r24
            r0.configs = r1
            r1 = r25
            r0.isManual = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p430i.C8740e.<init>(java.lang.String, java.util.List, com.ironsource.mediationsdk.model.v, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ C8740e m29306a(C8740e c8740e, String str, List list, C7091v c7091v, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = c8740e.getUserId();
        }
        if ((i2 & 2) != 0) {
            list = c8740e.mo29278j();
        }
        if ((i2 & 4) != 0) {
            c7091v = c8740e.configs;
        }
        if ((i2 & 8) != 0) {
            z = c8740e.isManual;
        }
        return c8740e.m29307a(str, list, c7091v, z);
    }

    /* renamed from: a */
    public final C8740e m29307a(String userId, List<? extends NetworkSettings> providerList, C7091v configs, boolean isManual) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        return new C8740e(userId, providerList, configs, isManual);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C8740e)) {
            return false;
        }
        C8740e c8740e = (C8740e) other;
        return Intrinsics.areEqual(getUserId(), c8740e.getUserId()) && Intrinsics.areEqual(mo29278j(), c8740e.mo29278j()) && Intrinsics.areEqual(this.configs, c8740e.configs) && this.isManual == c8740e.isManual;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = (((((getUserId() == null ? 0 : getUserId().hashCode()) * 31) + (mo29278j() != null ? mo29278j().hashCode() : 0)) * 31) + this.configs.hashCode()) * 31;
        boolean z = this.isManual;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        return hashCode + i2;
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
    public final String m29308t() {
        return getUserId();
    }

    public String toString() {
        return "RewardedVideoAdDataManager(userId=" + getUserId() + ", providerList=" + mo29278j() + ", configs=" + this.configs + ", isManual=" + this.isManual + ')';
    }

    /* renamed from: u */
    public final List<NetworkSettings> m29309u() {
        return mo29278j();
    }

    /* renamed from: v, reason: from getter */
    public final C7091v getConfigs() {
        return this.configs;
    }

    /* renamed from: w, reason: from getter */
    public final boolean getIsManual() {
        return this.isManual;
    }

    /* renamed from: x */
    public final C7091v m29312x() {
        return this.configs;
    }

    /* renamed from: y */
    public final boolean m29313y() {
        return this.isManual;
    }
}
