package com.ironsource.mediationsdk;

import android.content.Context;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.h;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u000b\u0012\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J \u0010\u0007\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u0007\u001a\u00020\u000bH\u0016R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/ironsource/mediationsdk/i;", "Lcom/ironsource/mediationsdk/j;", "Landroid/content/Context;", "context", "Lcom/ironsource/mediationsdk/o;", "auctionRequestParams", "Lorg/json/JSONObject;", "a", "Lcom/ironsource/mediationsdk/e;", "auctionListener", "Lcom/ironsource/mediationsdk/h$a;", "", "Lcom/ironsource/mediationsdk/utils/d;", "Lcom/ironsource/mediationsdk/utils/d;", g.f9773f, "b", "Z", "isOneToken", "", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Ljava/lang/String;", com.ironsource.environment.n.j0, "<init>", "(Lcom/ironsource/mediationsdk/utils/d;ZLjava/lang/String;)V", "mediationsdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class i implements j {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final com.ironsource.mediationsdk.utils.d settings;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isOneToken;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String sessionId;

    public i(com.ironsource.mediationsdk.utils.d settings, boolean z, String sessionId) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.settings = settings;
        this.isOneToken = z;
        this.sessionId = sessionId;
    }

    private final JSONObject a(Context context, o auctionRequestParams) throws JSONException {
        new JSONObject();
        if (this.isOneToken) {
            JSONObject a2 = g.c().a(auctionRequestParams);
            Intrinsics.checkNotNullExpressionValue(a2, "getInstance().enrichToke…low(auctionRequestParams)");
            return a2;
        }
        IronSourceSegment segment = auctionRequestParams.getSegment();
        JSONObject a3 = g.c().a(context, auctionRequestParams.e(), auctionRequestParams.i(), auctionRequestParams.getAuctionHistory(), auctionRequestParams.getSessionDepth(), this.sessionId, this.settings, auctionRequestParams.getCom.ironsource.mediationsdk.adunit.smash.b.u java.lang.String(), segment != null ? segment.toJson() : null, auctionRequestParams.getTestSuiteLaunched(), auctionRequestParams.getUseTestAds());
        Intrinsics.checkNotNullExpressionValue(a3, "getInstance().enrichToke….useTestAds\n            )");
        a3.put("adUnit", auctionRequestParams.b());
        a3.put(g.k0, auctionRequestParams.getIsEncryptedResponse() ? "false" : com.ironsource.mediationsdk.metadata.a.f10009e);
        if (auctionRequestParams.getIsDemandOnly()) {
            a3.put("isDemandOnly", 1);
        }
        if (!auctionRequestParams.getIsOneFlow()) {
            return a3;
        }
        a3.put("isOneFlow", 1);
        return a3;
    }

    @Override // com.ironsource.mediationsdk.j
    public h.a a(Context context, o auctionRequestParams, e auctionListener) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(auctionRequestParams, "auctionRequestParams");
        Intrinsics.checkNotNullParameter(auctionListener, "auctionListener");
        JSONObject a2 = a(context, auctionRequestParams);
        String a3 = this.settings.a(auctionRequestParams.getIsDemandOnly());
        return auctionRequestParams.getIsDemandOnly() ? new com.ironsource.mediationsdk.auction.c(auctionListener, new URL(a3), a2, auctionRequestParams.getIsEncryptedResponse(), this.settings.g(), this.settings.m(), this.settings.n(), this.settings.o(), this.settings.d()) : new h.a(auctionListener, new URL(a3), a2, auctionRequestParams.getIsEncryptedResponse(), this.settings.g(), this.settings.m(), this.settings.n(), this.settings.o(), this.settings.d());
    }

    @Override // com.ironsource.mediationsdk.j
    public boolean a() {
        return this.settings.g() > 0;
    }
}
