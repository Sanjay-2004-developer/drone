package com.ironsource.mediationsdk.adunit.waterfall;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u0003B\u0015\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8F¢\u0006\u0006\u001a\u0004\b\b\u0010\f¨\u0006\u0010"}, m29324d2 = {"Lcom/ironsource/mediationsdk/adunit/waterfall/g;", "Lcom/ironsource/mediationsdk/adunit/smash/bases/c;", "Smash", "", "", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "b", "Lcom/ironsource/mediationsdk/adunit/waterfall/h;", "a", "Lcom/ironsource/mediationsdk/adunit/waterfall/h;", "smashPicker", "", "()Ljava/util/List;", "smashesToLoad", "<init>", "(Lcom/ironsource/mediationsdk/adunit/waterfall/h;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.adunit.waterfall.g */
/* loaded from: classes3.dex */
public final class C6980g<Smash extends AbstractC6970c<?>> {

    /* renamed from: a, reason: from kotlin metadata */
    private final AbstractC6981h<Smash> smashPicker;

    public C6980g(AbstractC6981h<Smash> smashPicker) {
        Intrinsics.checkNotNullParameter(smashPicker, "smashPicker");
        this.smashPicker = smashPicker;
    }

    /* renamed from: a */
    public final List<Smash> m21122a() {
        return this.smashPicker.m21129c();
    }

    /* renamed from: b */
    public final boolean m21123b() {
        return this.smashPicker.m21129c().isEmpty() && this.smashPicker.m21128a().isEmpty();
    }

    /* renamed from: c */
    public final boolean m21124c() {
        return this.smashPicker.m21130d() == 0;
    }
}
