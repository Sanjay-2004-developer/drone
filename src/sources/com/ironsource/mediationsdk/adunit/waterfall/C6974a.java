package com.ironsource.mediationsdk.adunit.waterfall;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B/\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\b\b\u0002\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\t\u001a\u00020\bH\u0016R\u0016\u0010\f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m29324d2 = {"Lcom/ironsource/mediationsdk/adunit/waterfall/a;", "Lcom/ironsource/mediationsdk/adunit/smash/bases/c;", "Smash", "Lcom/ironsource/mediationsdk/adunit/waterfall/h;", "smash", "", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "(Lcom/ironsource/mediationsdk/adunit/smash/bases/c;)V", "", "e", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "Z", "isBidderReached", "", "maxSmashesToLoad", C7043g.f15824p0, "", C7043g.f15805g, "<init>", "(IZLjava/util/List;Z)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.adunit.waterfall.a */
/* loaded from: classes3.dex */
public final class C6974a<Smash extends AbstractC6970c<?>> extends AbstractC6981h<Smash> {

    /* renamed from: h, reason: from kotlin metadata */
    private boolean isBidderReached;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6974a(int i2, boolean z, List<? extends Smash> waterfall, boolean z2) {
        super(i2, z, waterfall);
        Intrinsics.checkNotNullParameter(waterfall, "waterfall");
        this.isBidderReached = z2;
    }

    public /* synthetic */ C6974a(int i2, boolean z, List list, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, z, list, (i3 & 8) != 0 ? false : z2);
    }

    @Override // com.ironsource.mediationsdk.adunit.waterfall.AbstractC6981h
    /* renamed from: c */
    public void mo21104c(Smash smash) {
        String str;
        Intrinsics.checkNotNullParameter(smash, "smash");
        if (!smash.m21096v()) {
            IronLog.INTERNAL.verbose(smash.m21084g().name() + " - Smash " + smash.mo21080c() + " (non-bidder) is ready to load");
            smash.m21077a(true);
            m21129c().add(smash);
            return;
        }
        this.isBidderReached = true;
        if (m21130d() == 0) {
            str = "Advanced Loading: Starting to load bidder " + smash.mo21080c() + ". No other instances will be loaded at the same time.";
            smash.m21077a(true);
            m21129c().add(smash);
        } else {
            str = "Advanced Loading: Won't start loading bidder " + smash.mo21080c() + " as a non bidder is being loaded";
        }
        IronLog.INTERNAL.verbose(smash.m21084g().name() + " - " + str);
        IronSourceUtils.sendAutomationLog(str);
    }

    @Override // com.ironsource.mediationsdk.adunit.waterfall.AbstractC6981h
    /* renamed from: e */
    public boolean mo21105e() {
        return super.mo21105e() || this.isBidderReached;
    }
}
