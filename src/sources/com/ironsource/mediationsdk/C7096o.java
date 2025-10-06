package com.ironsource.mediationsdk;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.smash.C6967b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.p312c.C7354f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\bT\u0010UJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0005\u001a\u00020\u0006HÆ\u0003J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R'\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0012j\b\u0012\u0004\u0012\u00020\u0002`\u00138\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u001d\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u0018\u0010\u001cR\"\u0010#\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\u0005\u0010\"R\"\u0010&\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b\u0010\u0010\u001cR4\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010)\u0012\u0004\b,\u0010-\u001a\u0004\b$\u0010*\"\u0004\b\u0005\u0010+R.\u00105\u001a\b\u0012\u0004\u0012\u00020\b0/8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u00100\u0012\u0004\b4\u0010-\u001a\u0004\b1\u00102\"\u0004\b\u0005\u00103R\"\u0010:\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00106\u001a\u0004\b7\u00108\"\u0004\b\u0005\u00109R$\u0010?\u001a\u0004\u0018\u00010;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010<\u001a\u0004\b\u0018\u0010=\"\u0004\b\u0005\u0010>R$\u0010F\u001a\u0004\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\b\u0005\u0010ER\"\u0010H\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010\u001f\u001a\u0004\bG\u0010!\"\u0004\b\u0010\u0010\"R$\u0010M\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010J\u001a\u0004\b\u001e\u0010K\"\u0004\b\u0005\u0010LR\"\u0010P\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010\u0019\u001a\u0004\bO\u0010\u001b\"\u0004\b\u0005\u0010\u001cR\"\u0010R\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010\u0019\u001a\u0004\bN\u0010\u001b\"\u0004\b\u001e\u0010\u001cR\"\u0010S\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010\u0019\u001a\u0004\bQ\u0010\u001b\"\u0004\b$\u0010\u001c¨\u0006V"}, m29324d2 = {"Lcom/ironsource/mediationsdk/o;", "", "Lcom/ironsource/mediationsdk/n;", "instanceInfo", "", "a", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "adUnit", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "b", "()Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "()Ljava/util/ArrayList;", "instancesInfo", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Z", "r", "()Z", "(Z)V", "isOneFlow", "d", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "instanceId", "e", "q", "isEncryptedResponse", "", C7354f.f19060a, "Ljava/util/Map;", "()Ljava/util/Map;", "(Ljava/util/Map;)V", "getBidders$annotations", "()V", "bidders", "", "Ljava/util/List;", "i", "()Ljava/util/List;", "(Ljava/util/List;)V", "getNonBidders$annotations", "nonBidders", "I", "l", "()I", "(I)V", "sessionDepth", "Lcom/ironsource/mediationsdk/k;", "Lcom/ironsource/mediationsdk/k;", "()Lcom/ironsource/mediationsdk/k;", "(Lcom/ironsource/mediationsdk/k;)V", "auctionHistory", "Lcom/ironsource/mediationsdk/IronSourceSegment;", "j", "Lcom/ironsource/mediationsdk/IronSourceSegment;", CampaignEx.JSON_KEY_AD_K, "()Lcom/ironsource/mediationsdk/IronSourceSegment;", "(Lcom/ironsource/mediationsdk/IronSourceSegment;)V", "segment", "o", "waterfallString", "Lcom/ironsource/mediationsdk/ISBannerSize;", "Lcom/ironsource/mediationsdk/ISBannerSize;", "()Lcom/ironsource/mediationsdk/ISBannerSize;", "(Lcom/ironsource/mediationsdk/ISBannerSize;)V", C6967b.f15235u, ApsMetricsDataMap.APSMETRICS_FIELD_METRICS, "p", "isDemandOnly", "n", "testSuiteLaunched", "useTestAds", "<init>", "(Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.o */
/* loaded from: classes3.dex */
public final /* data */ class C7096o {

    /* renamed from: a, reason: from kotlin metadata */
    private final IronSource.AD_UNIT adUnit;

    /* renamed from: b, reason: from kotlin metadata */
    private final ArrayList<C7094n> instancesInfo;

    /* renamed from: c, reason: from kotlin metadata */
    private boolean isOneFlow;

    /* renamed from: d, reason: from kotlin metadata */
    private String instanceId;

    /* renamed from: e, reason: from kotlin metadata */
    private boolean isEncryptedResponse;

    /* renamed from: f, reason: from kotlin metadata */
    private Map<String, Object> bidders;

    /* renamed from: g, reason: from kotlin metadata */
    private List<String> nonBidders;

    /* renamed from: h, reason: from kotlin metadata */
    private int sessionDepth;

    /* renamed from: i, reason: from kotlin metadata */
    private C7058k auctionHistory;

    /* renamed from: j, reason: from kotlin metadata */
    private IronSourceSegment segment;

    /* renamed from: k, reason: from kotlin metadata */
    private String waterfallString;

    /* renamed from: l, reason: from kotlin metadata */
    private ISBannerSize bannerSize;

    /* renamed from: m, reason: from kotlin metadata */
    private boolean isDemandOnly;

    /* renamed from: n, reason: from kotlin metadata */
    private boolean testSuiteLaunched;

    /* renamed from: o, reason: from kotlin metadata */
    private boolean useTestAds;

    public C7096o(IronSource.AD_UNIT adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.adUnit = adUnit;
        this.instancesInfo = new ArrayList<>();
        this.instanceId = "";
        this.bidders = new HashMap();
        this.nonBidders = new ArrayList();
        this.sessionDepth = -1;
        this.waterfallString = "";
    }

    /* renamed from: a */
    public static /* synthetic */ C7096o m22168a(C7096o c7096o, IronSource.AD_UNIT ad_unit, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            ad_unit = c7096o.adUnit;
        }
        return c7096o.m22172a(ad_unit);
    }

    @Deprecated(message = "Use instancesInfo instead")
    /* renamed from: f */
    public static /* synthetic */ void m22169f() {
    }

    @Deprecated(message = "Use instancesInfo instead")
    /* renamed from: j */
    public static /* synthetic */ void m22170j() {
    }

    /* renamed from: a, reason: from getter */
    public final IronSource.AD_UNIT getAdUnit() {
        return this.adUnit;
    }

    /* renamed from: a */
    public final C7096o m22172a(IronSource.AD_UNIT adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        return new C7096o(adUnit);
    }

    /* renamed from: a */
    public final void m22173a(int i2) {
        this.sessionDepth = i2;
    }

    /* renamed from: a */
    public final void m22174a(ISBannerSize iSBannerSize) {
        this.bannerSize = iSBannerSize;
    }

    /* renamed from: a */
    public final void m22175a(IronSourceSegment ironSourceSegment) {
        this.segment = ironSourceSegment;
    }

    /* renamed from: a */
    public final void m22176a(C7058k c7058k) {
        this.auctionHistory = c7058k;
    }

    /* renamed from: a */
    public final void m22177a(C7094n instanceInfo) {
        Intrinsics.checkNotNullParameter(instanceInfo, "instanceInfo");
        this.instancesInfo.add(instanceInfo);
    }

    /* renamed from: a */
    public final void m22178a(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.instanceId = str;
    }

    /* renamed from: a */
    public final void m22179a(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.nonBidders = list;
    }

    /* renamed from: a */
    public final void m22180a(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.bidders = map;
    }

    /* renamed from: a */
    public final void m22181a(boolean z) {
        this.isDemandOnly = z;
    }

    /* renamed from: b */
    public final IronSource.AD_UNIT m22182b() {
        return this.adUnit;
    }

    /* renamed from: b */
    public final void m22183b(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.waterfallString = str;
    }

    /* renamed from: b */
    public final void m22184b(boolean z) {
        this.isEncryptedResponse = z;
    }

    /* renamed from: c, reason: from getter */
    public final C7058k getAuctionHistory() {
        return this.auctionHistory;
    }

    /* renamed from: c */
    public final void m22186c(boolean z) {
        this.isOneFlow = z;
    }

    /* renamed from: d, reason: from getter */
    public final ISBannerSize getBannerSize() {
        return this.bannerSize;
    }

    /* renamed from: d */
    public final void m22188d(boolean z) {
        this.testSuiteLaunched = z;
    }

    /* renamed from: e */
    public final Map<String, Object> m22189e() {
        return this.bidders;
    }

    /* renamed from: e */
    public final void m22190e(boolean z) {
        this.useTestAds = z;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof C7096o) && this.adUnit == ((C7096o) other).adUnit;
    }

    /* renamed from: g, reason: from getter */
    public final String getInstanceId() {
        return this.instanceId;
    }

    /* renamed from: h */
    public final ArrayList<C7094n> m22192h() {
        return this.instancesInfo;
    }

    public int hashCode() {
        return this.adUnit.hashCode();
    }

    /* renamed from: i */
    public final List<String> m22193i() {
        return this.nonBidders;
    }

    /* renamed from: k, reason: from getter */
    public final IronSourceSegment getSegment() {
        return this.segment;
    }

    /* renamed from: l, reason: from getter */
    public final int getSessionDepth() {
        return this.sessionDepth;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getTestSuiteLaunched() {
        return this.testSuiteLaunched;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getUseTestAds() {
        return this.useTestAds;
    }

    /* renamed from: o, reason: from getter */
    public final String getWaterfallString() {
        return this.waterfallString;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getIsDemandOnly() {
        return this.isDemandOnly;
    }

    /* renamed from: q, reason: from getter */
    public final boolean getIsEncryptedResponse() {
        return this.isEncryptedResponse;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getIsOneFlow() {
        return this.isOneFlow;
    }

    public String toString() {
        return "AuctionRequestParams(adUnit=" + this.adUnit + ')';
    }
}
