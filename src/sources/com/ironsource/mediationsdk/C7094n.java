package com.ironsource.mediationsdk;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.p312c.C7354f;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\b\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012\"\u0004\b\u0003\u0010\u0015R\"\u0010\u001a\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0003\u0010\u0019R.\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u0005\u0010\u001fR$\u0010%\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\"\u001a\u0004\b\u0017\u0010#\"\u0004\b\u0003\u0010$R.\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u0013\u0010\u001e\"\u0004\b\u0003\u0010\u001f¨\u0006*"}, m29324d2 = {"Lcom/ironsource/mediationsdk/n;", "", "", "a", "", "b", "name", "bidder", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "Z", "e", "()Z", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "i", "(Z)V", "useTestAds", "d", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "(Ljava/lang/String;)V", "plumbus", "", "Ljava/util/Map;", C7354f.f19060a, "()Ljava/util/Map;", "(Ljava/util/Map;)V", "biddingData", "Lcom/ironsource/mediationsdk/k;", "Lcom/ironsource/mediationsdk/k;", "()Lcom/ironsource/mediationsdk/k;", "(Lcom/ironsource/mediationsdk/k;)V", "auctionHistory", "", "additionalData", "<init>", "(Ljava/lang/String;Z)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.n */
/* loaded from: classes3.dex */
public final /* data */ class C7094n {

    /* renamed from: a, reason: from kotlin metadata */
    private final String name;

    /* renamed from: b, reason: from kotlin metadata */
    private final boolean bidder;

    /* renamed from: c, reason: from kotlin metadata */
    private boolean useTestAds;

    /* renamed from: d, reason: from kotlin metadata */
    private String plumbus;

    /* renamed from: e, reason: from kotlin metadata */
    private Map<String, ? extends Object> biddingData;

    /* renamed from: f, reason: from kotlin metadata */
    private C7058k auctionHistory;

    /* renamed from: g, reason: from kotlin metadata */
    private Map<String, Object> additionalData;

    public C7094n(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.bidder = z;
        this.plumbus = "";
        this.biddingData = MapsKt.emptyMap();
        this.additionalData = new HashMap();
    }

    /* renamed from: a */
    public static /* synthetic */ C7094n m22111a(C7094n c7094n, String str, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = c7094n.name;
        }
        if ((i2 & 2) != 0) {
            z = c7094n.bidder;
        }
        return c7094n.m22112a(str, z);
    }

    /* renamed from: a */
    public final C7094n m22112a(String name, boolean bidder) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new C7094n(name, bidder);
    }

    /* renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: a */
    public final void m22114a(C7058k c7058k) {
        this.auctionHistory = c7058k;
    }

    /* renamed from: a */
    public final void m22115a(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.plumbus = str;
    }

    /* renamed from: a */
    public final void m22116a(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.additionalData = map;
    }

    /* renamed from: a */
    public final void m22117a(boolean z) {
        this.useTestAds = z;
    }

    /* renamed from: b */
    public final void m22118b(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.biddingData = map;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getBidder() {
        return this.bidder;
    }

    /* renamed from: c */
    public final Map<String, Object> m22120c() {
        return this.additionalData;
    }

    /* renamed from: d, reason: from getter */
    public final C7058k getAuctionHistory() {
        return this.auctionHistory;
    }

    /* renamed from: e */
    public final boolean m22122e() {
        return this.bidder;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C7094n)) {
            return false;
        }
        C7094n c7094n = (C7094n) other;
        return Intrinsics.areEqual(this.name, c7094n.name) && this.bidder == c7094n.bidder;
    }

    /* renamed from: f */
    public final Map<String, Object> m22123f() {
        return this.biddingData;
    }

    /* renamed from: g */
    public final String m22124g() {
        return this.name;
    }

    /* renamed from: h, reason: from getter */
    public final String getPlumbus() {
        return this.plumbus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.name.hashCode() * 31;
        boolean z = this.bidder;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        return hashCode + i2;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getUseTestAds() {
        return this.useTestAds;
    }

    public String toString() {
        return "AuctionRequestInstanceInfo(name=" + this.name + ", bidder=" + this.bidder + ')';
    }
}
