package com.ironsource.mediationsdk.adunit.waterfall;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B%\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m29324d2 = {"Lcom/ironsource/mediationsdk/adunit/waterfall/b;", "Lcom/ironsource/mediationsdk/adunit/smash/bases/c;", "Smash", "Lcom/ironsource/mediationsdk/adunit/waterfall/h;", "smash", "", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "(Lcom/ironsource/mediationsdk/adunit/smash/bases/c;)V", "", "maxSmashesToLoad", "", C7043g.f15824p0, "", C7043g.f15805g, "<init>", "(IZLjava/util/List;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.adunit.waterfall.b */
/* loaded from: classes3.dex */
public final class C6975b<Smash extends AbstractC6970c<?>> extends AbstractC6981h<Smash> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6975b(int i2, boolean z, List<? extends Smash> waterfall) {
        super(i2, z, waterfall);
        Intrinsics.checkNotNullParameter(waterfall, "waterfall");
    }

    @Override // com.ironsource.mediationsdk.adunit.waterfall.AbstractC6981h
    /* renamed from: c */
    public void mo21104c(Smash smash) {
        Intrinsics.checkNotNullParameter(smash, "smash");
        IronLog.INTERNAL.verbose(smash.m21084g().name() + " - Smash " + smash.m21088k() + " is ready to load");
        smash.m21077a(true);
        m21129c().add(smash);
    }
}
