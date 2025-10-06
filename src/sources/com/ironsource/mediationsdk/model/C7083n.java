package com.ironsource.mediationsdk.model;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.utils.C7142d;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.p312c.C7354f;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Metadata(m29323d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 E2\u00020\u0001:\u0001\u0005Bg\u0012\u0006\u0010\u001d\u001a\u00020\u0018\u0012\u0006\u0010#\u001a\u00020\u001e\u0012\u0006\u0010&\u001a\u00020\t\u0012\u0006\u0010>\u001a\u00020\u0011\u0012\u0006\u00105\u001a\u000200\u0012\u0006\u0010/\u001a\u00020\u0018\u0012\u0006\u0010?\u001a\u00020\t\u0012\u0006\u0010@\u001a\u00020\u001e\u0012\u0006\u0010A\u001a\u00020\t\u0012\u0006\u0010B\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\bC\u0010DJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010\b\u001a\u00020\u0006H\u0016R\u001a\u0010\r\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0005\u0010\u0016R\"\u0010\u001d\u001a\u00020\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u000e\u0010\u001b\"\u0004\b\u0005\u0010\u001cR\"\u0010#\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0012\u0010!\"\u0004\b\u0005\u0010\"R\"\u0010&\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010\n\u001a\u0004\b\u0005\u0010\f\"\u0004\b\u0005\u0010%R$\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u00020'j\b\u0012\u0004\u0012\u00020\u0002`(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\"\u0010/\u001a\u00020\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001a\u001a\u0004\b$\u0010\u001b\"\u0004\b\u000e\u0010\u001cR\"\u00105\u001a\u0002008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b\u0019\u00103\"\u0004\b\u0005\u00104R\"\u00106\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b+\u0010\f\"\u0004\b\u000e\u0010%R\"\u00107\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010 \u001a\u0004\b.\u0010!\"\u0004\b\u000e\u0010\"R\"\u00109\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u0010\n\u001a\u0004\b1\u0010\f\"\u0004\b\u0012\u0010%R\"\u0010;\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b:\u0010\n\u001a\u0004\b8\u0010\f\"\u0004\b\u0019\u0010%R\u0013\u0010=\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u001f\u0010<¨\u0006F"}, m29324d2 = {"Lcom/ironsource/mediationsdk/model/n;", "", "Lcom/ironsource/mediationsdk/model/o;", "placement", "", "a", "", "placementName", "toString", "", "Z", "l", "()Z", "mThreadPerManager", "b", CampaignEx.JSON_KEY_AD_K, "mSharedManagersThread", "Lcom/ironsource/mediationsdk/model/e;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Lcom/ironsource/mediationsdk/model/e;", "g", "()Lcom/ironsource/mediationsdk/model/e;", "(Lcom/ironsource/mediationsdk/model/e;)V", "eventsConfigurations", "", "d", "I", "()I", "(I)V", "adaptersSmartLoadAmount", "", "e", "J", "()J", "(J)V", "adaptersSmartLoadTimeoutInMills", C7354f.f19060a, "(Z)V", "adapterAdvancedLoading", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "mPlacements", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "Lcom/ironsource/mediationsdk/model/o;", "mDefaultPlacement", "i", "delayLoadFailure", "Lcom/ironsource/mediationsdk/utils/d;", "j", "Lcom/ironsource/mediationsdk/utils/d;", "()Lcom/ironsource/mediationsdk/utils/d;", "(Lcom/ironsource/mediationsdk/utils/d;)V", "auctionSettings", "mCollectBiddingDataAsyncEnabled", "mCollectBiddingDataTimeout", ApsMetricsDataMap.APSMETRICS_FIELD_METRICS, "mProvidersParallelInit", "n", "mWaitUntilAllProvidersFinishInit", "()Lcom/ironsource/mediationsdk/model/o;", "defaultPlacement", "events", "collectBiddingDataAsyncEnabled", "collectBiddingDataTimeout", "providersParallelInit", "waitUntilAllProvidersFinishInit", "<init>", "(IJZLcom/ironsource/mediationsdk/model/e;Lcom/ironsource/mediationsdk/utils/d;IZJZZZZ)V", "o", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.model.n */
/* loaded from: classes3.dex */
public final class C7083n {

    /* renamed from: p */
    private static final int f16252p = 0;

    /* renamed from: a, reason: from kotlin metadata */
    private final boolean mThreadPerManager;

    /* renamed from: b, reason: from kotlin metadata */
    private final boolean mSharedManagersThread;

    /* renamed from: c, reason: from kotlin metadata */
    private C7074e eventsConfigurations;

    /* renamed from: d, reason: from kotlin metadata */
    private int adaptersSmartLoadAmount;

    /* renamed from: e, reason: from kotlin metadata */
    private long adaptersSmartLoadTimeoutInMills;

    /* renamed from: f, reason: from kotlin metadata */
    private boolean adapterAdvancedLoading;

    /* renamed from: g, reason: from kotlin metadata */
    private final ArrayList<C7084o> mPlacements;

    /* renamed from: h, reason: from kotlin metadata */
    private C7084o mDefaultPlacement;

    /* renamed from: i, reason: from kotlin metadata */
    private int delayLoadFailure;

    /* renamed from: j, reason: from kotlin metadata */
    private C7142d auctionSettings;

    /* renamed from: k, reason: from kotlin metadata */
    private boolean mCollectBiddingDataAsyncEnabled;

    /* renamed from: l, reason: from kotlin metadata */
    private long mCollectBiddingDataTimeout;

    /* renamed from: m, reason: from kotlin metadata */
    private boolean mProvidersParallelInit;

    /* renamed from: n, reason: from kotlin metadata */
    private boolean mWaitUntilAllProvidersFinishInit;

    public C7083n(int i2, long j2, boolean z, C7074e events, C7142d auctionSettings, int i3, boolean z2, long j3, boolean z3, boolean z4, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(auctionSettings, "auctionSettings");
        this.mThreadPerManager = z5;
        this.mSharedManagersThread = z6;
        this.mPlacements = new ArrayList<>();
        this.adaptersSmartLoadAmount = i2;
        this.adaptersSmartLoadTimeoutInMills = j2;
        this.adapterAdvancedLoading = z;
        this.eventsConfigurations = events;
        this.delayLoadFailure = i3;
        this.auctionSettings = auctionSettings;
        this.mCollectBiddingDataAsyncEnabled = z2;
        this.mCollectBiddingDataTimeout = j3;
        this.mProvidersParallelInit = z3;
        this.mWaitUntilAllProvidersFinishInit = z4;
    }

    /* renamed from: a */
    public final C7084o m22028a(String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Iterator<C7084o> it = this.mPlacements.iterator();
        while (it.hasNext()) {
            C7084o next = it.next();
            if (Intrinsics.areEqual(next.getPlacementName(), placementName)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m22029a(int i2) {
        this.adaptersSmartLoadAmount = i2;
    }

    /* renamed from: a */
    public final void m22030a(long j2) {
        this.adaptersSmartLoadTimeoutInMills = j2;
    }

    /* renamed from: a */
    public final void m22031a(C7074e c7074e) {
        Intrinsics.checkNotNullParameter(c7074e, "<set-?>");
        this.eventsConfigurations = c7074e;
    }

    /* renamed from: a */
    public final void m22032a(C7084o placement) {
        if (placement != null) {
            this.mPlacements.add(placement);
            if (this.mDefaultPlacement == null || placement.getCom.ironsource.sdk.constants.a.i java.lang.String() == 0) {
                this.mDefaultPlacement = placement;
            }
        }
    }

    /* renamed from: a */
    public final void m22033a(C7142d c7142d) {
        Intrinsics.checkNotNullParameter(c7142d, "<set-?>");
        this.auctionSettings = c7142d;
    }

    /* renamed from: a */
    public final void m22034a(boolean z) {
        this.adapterAdvancedLoading = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAdapterAdvancedLoading() {
        return this.adapterAdvancedLoading;
    }

    /* renamed from: b, reason: from getter */
    public final int getAdaptersSmartLoadAmount() {
        return this.adaptersSmartLoadAmount;
    }

    /* renamed from: b */
    public final void m22037b(int i2) {
        this.delayLoadFailure = i2;
    }

    /* renamed from: b */
    public final void m22038b(long j2) {
        this.mCollectBiddingDataTimeout = j2;
    }

    /* renamed from: b */
    public final void m22039b(boolean z) {
        this.mCollectBiddingDataAsyncEnabled = z;
    }

    /* renamed from: c, reason: from getter */
    public final long getAdaptersSmartLoadTimeoutInMills() {
        return this.adaptersSmartLoadTimeoutInMills;
    }

    /* renamed from: c */
    public final void m22041c(boolean z) {
        this.mProvidersParallelInit = z;
    }

    /* renamed from: d, reason: from getter */
    public final C7142d getAuctionSettings() {
        return this.auctionSettings;
    }

    /* renamed from: d */
    public final void m22043d(boolean z) {
        this.mWaitUntilAllProvidersFinishInit = z;
    }

    /* renamed from: e */
    public final C7084o m22044e() {
        Iterator<C7084o> it = this.mPlacements.iterator();
        while (it.hasNext()) {
            C7084o next = it.next();
            if (next.getIsDefault()) {
                return next;
            }
        }
        return this.mDefaultPlacement;
    }

    /* renamed from: f, reason: from getter */
    public final int getDelayLoadFailure() {
        return this.delayLoadFailure;
    }

    /* renamed from: g, reason: from getter */
    public final C7074e getEventsConfigurations() {
        return this.eventsConfigurations;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getMCollectBiddingDataAsyncEnabled() {
        return this.mCollectBiddingDataAsyncEnabled;
    }

    /* renamed from: i, reason: from getter */
    public final long getMCollectBiddingDataTimeout() {
        return this.mCollectBiddingDataTimeout;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getMProvidersParallelInit() {
        return this.mProvidersParallelInit;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getMSharedManagersThread() {
        return this.mSharedManagersThread;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getMThreadPerManager() {
        return this.mThreadPerManager;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getMWaitUntilAllProvidersFinishInit() {
        return this.mWaitUntilAllProvidersFinishInit;
    }

    public String toString() {
        return "NativeAdConfigurations{parallelLoad=" + this.adaptersSmartLoadAmount + ", bidderExclusive=" + this.adapterAdvancedLoading + AbstractJsonLexerKt.END_OBJ;
    }
}
