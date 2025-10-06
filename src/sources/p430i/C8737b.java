package p430i;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.model.C7077h;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.sdk.ISNAdView.C7180a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J1\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m29324d2 = {"Li/b;", "Li/a;", "", ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, "", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", ApsMetricsDataMap.APSMETRICS_FIELD_URL, "Lcom/ironsource/mediationsdk/model/h;", ApsMetricsDataMap.APSMETRICS_FIELD_VERSION, "userId", "providerList", C7180a.f17208p, "a", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "Ljava/util/List;", "j", "()Ljava/util/List;", "Lcom/ironsource/mediationsdk/model/h;", "w", "()Lcom/ironsource/mediationsdk/model/h;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/ironsource/mediationsdk/model/h;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: i.b */
/* loaded from: classes4.dex */
public final /* data */ class C8737b extends C8736a {

    /* renamed from: t, reason: from kotlin metadata */
    private final String userId;

    /* renamed from: u, reason: from kotlin metadata */
    private final List<NetworkSettings> providerList;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    private final C7077h configs;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C8737b(java.lang.String r25, java.util.List<? extends com.ironsource.mediationsdk.model.NetworkSettings> r26, com.ironsource.mediationsdk.model.C7077h r27) {
        /*
            r24 = this;
            r9 = r24
            r15 = r27
            r0 = r24
            r2 = r25
            r3 = r26
            java.lang.String r1 = "configs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r1)
            com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.BANNER
            com.ironsource.mediationsdk.utils.d r5 = r27.m21946d()
            r4 = r5
            java.lang.String r6 = "configs.bannerAuctionSettings"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            int r5 = r27.m21941a()
            long r6 = r27.m21944b()
            r8 = 1000(0x3e8, float:1.401E-42)
            long r10 = (long) r8
            long r6 = r6 / r10
            int r6 = (int) r6
            boolean r7 = r27.m21945c()
            int r8 = r27.m21949g()
            k.a r16 = new k.a
            r10 = r16
            k.a$a r17 = p432k.C8747a.a.MANUAL_WITH_AUTOMATIC_RELOAD
            com.ironsource.mediationsdk.utils.d r11 = r27.m21946d()
            long r18 = r11.m22600j()
            com.ironsource.mediationsdk.utils.d r11 = r27.m21946d()
            long r20 = r11.m22592b()
            int r11 = r27.m21951i()
            long r11 = (long) r11
            r13 = 1000(0x3e8, double:4.94E-321)
            long r22 = r11 * r13
            r16.<init>(r17, r18, r20, r22)
            boolean r11 = r27.m21947e()
            long r12 = r27.m21948f()
            boolean r14 = r27.m21954l()
            boolean r16 = r27.m21957o()
            r15 = r16
            boolean r16 = r27.m21956n()
            boolean r17 = r27.m21955m()
            r18 = -1
            r9 = r18
            r18 = 0
            r19 = 65536(0x10000, float:9.18355E-41)
            r20 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r18, r19, r20)
            r1 = r25
            r0.userId = r1
            r1 = r26
            r0.providerList = r1
            r1 = r27
            r0.configs = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p430i.C8737b.<init>(java.lang.String, java.util.List, com.ironsource.mediationsdk.model.h):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ C8737b m29288a(C8737b c8737b, String str, List list, C7077h c7077h, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = c8737b.getUserId();
        }
        if ((i2 & 2) != 0) {
            list = c8737b.mo29278j();
        }
        if ((i2 & 4) != 0) {
            c7077h = c8737b.configs;
        }
        return c8737b.m29289a(str, list, c7077h);
    }

    /* renamed from: a */
    public final C8737b m29289a(String userId, List<? extends NetworkSettings> providerList, C7077h configs) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        return new C8737b(userId, providerList, configs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C8737b)) {
            return false;
        }
        C8737b c8737b = (C8737b) other;
        return Intrinsics.areEqual(getUserId(), c8737b.getUserId()) && Intrinsics.areEqual(mo29278j(), c8737b.mo29278j()) && Intrinsics.areEqual(this.configs, c8737b.configs);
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
    public final String m29290t() {
        return getUserId();
    }

    public String toString() {
        return "BannerAdManagerData(userId=" + getUserId() + ", providerList=" + mo29278j() + ", configs=" + this.configs + ')';
    }

    /* renamed from: u */
    public final List<NetworkSettings> m29291u() {
        return mo29278j();
    }

    /* renamed from: v, reason: from getter */
    public final C7077h getConfigs() {
        return this.configs;
    }

    /* renamed from: w */
    public final C7077h m29293w() {
        return this.configs;
    }
}
