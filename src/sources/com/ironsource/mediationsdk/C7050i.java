package com.ironsource.mediationsdk;

import android.content.Context;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.environment.C6905n;
import com.ironsource.mediationsdk.C7048h;
import com.ironsource.mediationsdk.auction.C6984c;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.mediationsdk.utils.C7142d;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u000b\u0012\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J \u0010\u0007\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u0007\u001a\u00020\u000bH\u0016R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, m29324d2 = {"Lcom/ironsource/mediationsdk/i;", "Lcom/ironsource/mediationsdk/j;", "Landroid/content/Context;", "context", "Lcom/ironsource/mediationsdk/o;", "auctionRequestParams", "Lorg/json/JSONObject;", "a", "Lcom/ironsource/mediationsdk/e;", "auctionListener", "Lcom/ironsource/mediationsdk/h$a;", "", "Lcom/ironsource/mediationsdk/utils/d;", "Lcom/ironsource/mediationsdk/utils/d;", C7043g.f15803f, "b", "Z", "isOneToken", "", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Ljava/lang/String;", C6905n.f14840j0, "<init>", "(Lcom/ironsource/mediationsdk/utils/d;ZLjava/lang/String;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.i */
/* loaded from: classes3.dex */
public final class C7050i implements InterfaceC7056j {

    /* renamed from: a, reason: from kotlin metadata */
    private final C7142d settings;

    /* renamed from: b, reason: from kotlin metadata */
    private final boolean isOneToken;

    /* renamed from: c, reason: from kotlin metadata */
    private final String sessionId;

    public C7050i(C7142d settings, boolean z, String sessionId) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.settings = settings;
        this.isOneToken = z;
        this.sessionId = sessionId;
    }

    /* renamed from: a */
    private final JSONObject m21741a(Context context, C7096o auctionRequestParams) throws JSONException {
        new JSONObject();
        if (this.isOneToken) {
            JSONObject m21509a = C7043g.m21499c().m21509a(auctionRequestParams);
            Intrinsics.checkNotNullExpressionValue(m21509a, "getInstance().enrichToke…low(auctionRequestParams)");
            return m21509a;
        }
        IronSourceSegment segment = auctionRequestParams.getSegment();
        JSONObject m21508a = C7043g.m21499c().m21508a(context, auctionRequestParams.m22189e(), auctionRequestParams.m22193i(), auctionRequestParams.getAuctionHistory(), auctionRequestParams.getSessionDepth(), this.sessionId, this.settings, auctionRequestParams.getCom.ironsource.mediationsdk.adunit.smash.b.u java.lang.String(), segment != null ? segment.toJson() : null, auctionRequestParams.getTestSuiteLaunched(), auctionRequestParams.getUseTestAds());
        Intrinsics.checkNotNullExpressionValue(m21508a, "getInstance().enrichToke….useTestAds\n            )");
        m21508a.put("adUnit", auctionRequestParams.m22182b());
        m21508a.put(C7043g.f15814k0, auctionRequestParams.getIsEncryptedResponse() ? "false" : C7069a.f16126e);
        if (auctionRequestParams.getIsDemandOnly()) {
            m21508a.put("isDemandOnly", 1);
        }
        if (!auctionRequestParams.getIsOneFlow()) {
            return m21508a;
        }
        m21508a.put("isOneFlow", 1);
        return m21508a;
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7056j
    /* renamed from: a */
    public C7048h.a mo21742a(Context context, C7096o auctionRequestParams, InterfaceC7027e auctionListener) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(auctionRequestParams, "auctionRequestParams");
        Intrinsics.checkNotNullParameter(auctionListener, "auctionListener");
        JSONObject m21741a = m21741a(context, auctionRequestParams);
        String m22590a = this.settings.m22590a(auctionRequestParams.getIsDemandOnly());
        return auctionRequestParams.getIsDemandOnly() ? new C6984c(auctionListener, new URL(m22590a), m21741a, auctionRequestParams.getIsEncryptedResponse(), this.settings.m22597g(), this.settings.m22603m(), this.settings.m22604n(), this.settings.m22605o(), this.settings.m22594d()) : new C7048h.a(auctionListener, new URL(m22590a), m21741a, auctionRequestParams.getIsEncryptedResponse(), this.settings.m22597g(), this.settings.m22603m(), this.settings.m22604n(), this.settings.m22605o(), this.settings.m22594d());
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7056j
    /* renamed from: a */
    public boolean mo21743a() {
        return this.settings.m22597g() > 0;
    }
}
