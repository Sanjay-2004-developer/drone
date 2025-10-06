package com.ironsource.mediationsdk.events;

import androidx.core.app.NotificationCompat;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0014J\u0012\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\tH\u0014J\b\u0010\b\u001a\u00020\u000bH\u0014J\u0018\u0010\u0012\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010H\u0014J\u0012\u0010\u0013\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u0012\u0010\u0014\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\u0017"}, d2 = {"Lcom/ironsource/mediationsdk/events/h;", "Lcom/ironsource/mediationsdk/events/b;", "Lcom/ironsource/eventsmodule/b;", NotificationCompat.CATEGORY_EVENT, "", "j", CampaignEx.JSON_KEY_AD_K, "currentEvent", "d", "", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "", com.mbridge.msdk.c.f.f12324a, "eventId", "", "e", "Ljava/util/ArrayList;", "combinedEventList", "a", "g", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "<init>", "()V", "mediationsdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class h extends b {
    public static final h P;

    static {
        h hVar = new h();
        P = hVar;
        hVar.H = "outcome";
        hVar.G = 0;
        hVar.I = IronSourceConstants.PIXEL_EVENT_TYPE;
        hVar.e();
    }

    private h() {
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected void a(ArrayList<com.ironsource.eventsmodule.b> combinedEventList) {
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected int c(com.ironsource.eventsmodule.b event) {
        return 1;
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected void d() {
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected boolean d(com.ironsource.eventsmodule.b currentEvent) {
        return true;
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected String e(int eventId) {
        return "";
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected void f(com.ironsource.eventsmodule.b event) {
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected boolean g(com.ironsource.eventsmodule.b event) {
        return false;
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected boolean h(com.ironsource.eventsmodule.b event) {
        return false;
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected boolean j(com.ironsource.eventsmodule.b event) {
        return false;
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected boolean k(com.ironsource.eventsmodule.b event) {
        return false;
    }
}
