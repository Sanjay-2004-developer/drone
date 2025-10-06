package com.ironsource.mediationsdk.events;

import androidx.core.app.NotificationCompat;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.p312c.C7354f;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(m29323d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0014J\u0012\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\tH\u0014J\b\u0010\b\u001a\u00020\u000bH\u0014J\u0018\u0010\u0012\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010H\u0014J\u0012\u0010\u0013\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u0012\u0010\u0014\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\u0017"}, m29324d2 = {"Lcom/ironsource/mediationsdk/events/h;", "Lcom/ironsource/mediationsdk/events/b;", "Lcom/ironsource/eventsmodule/b;", NotificationCompat.CATEGORY_EVENT, "", "j", CampaignEx.JSON_KEY_AD_K, "currentEvent", "d", "", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "", C7354f.f19060a, "eventId", "", "e", "Ljava/util/ArrayList;", "combinedEventList", "a", "g", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.events.h */
/* loaded from: classes3.dex */
public final class C7037h extends AbstractC7031b {

    /* renamed from: P */
    public static final C7037h f15747P;

    static {
        C7037h c7037h = new C7037h();
        f15747P = c7037h;
        c7037h.f15675H = "outcome";
        c7037h.f15674G = 0;
        c7037h.f15676I = IronSourceConstants.PIXEL_EVENT_TYPE;
        c7037h.m21466e();
    }

    private C7037h() {
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: a */
    protected void mo21455a(ArrayList<C6924b> combinedEventList) {
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: c */
    protected int mo21460c(C6924b event) {
        return 1;
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: d */
    protected void mo21463d() {
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: d */
    protected boolean mo21464d(C6924b currentEvent) {
        return true;
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: e */
    protected String mo21465e(int eventId) {
        return "";
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: f */
    protected void mo21468f(C6924b event) {
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: g */
    protected boolean mo21469g(C6924b event) {
        return false;
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: h */
    protected boolean mo21471h(C6924b event) {
        return false;
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: j */
    protected boolean mo21472j(C6924b event) {
        return false;
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: k */
    protected boolean mo21473k(C6924b event) {
        return false;
    }
}
