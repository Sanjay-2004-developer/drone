package com.ironsource.mediationsdk.impressionData;

import android.content.Context;
import com.amazon.device.ads.DtbConstants;
import com.ironsource.environment.C6905n;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.C7041f0;
import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.C7044g0;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.C7072c;
import com.ironsource.mediationsdk.model.C7079j;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.server.InterfaceC7117a;
import com.ironsource.mediationsdk.utils.C7140b;
import com.ironsource.mediationsdk.utils.InterfaceC7148j;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002J*\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0016\u0010\u0013\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0018"}, m29324d2 = {"Lcom/ironsource/mediationsdk/impressionData/a;", "Lcom/ironsource/mediationsdk/utils/j;", "Lorg/json/JSONObject;", "b", "", "dataSource", "impressionData", "", "a", "", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "adUnits", "", "revived", "Lcom/ironsource/mediationsdk/model/j;", C7043g.f15809i, "reason", "d", "Z", "isExternalArmEventsEnabled", "Ljava/lang/String;", "externalArmEventsUrl", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.impressionData.a */
/* loaded from: classes3.dex */
public final class C7052a implements InterfaceC7148j {

    /* renamed from: a, reason: from kotlin metadata */
    private boolean isExternalArmEventsEnabled = true;

    /* renamed from: b, reason: from kotlin metadata */
    private String externalArmEventsUrl = C7053b.f16033j;

    @Metadata(m29323d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, m29324d2 = {"com/ironsource/mediationsdk/impressionData/a$a", "Lcom/ironsource/mediationsdk/server/a;", "", "requestSucceeded", "", "a", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.impressionData.a$a */
    public static final class a implements InterfaceC7117a {
        a() {
        }

        @Override // com.ironsource.mediationsdk.server.InterfaceC7117a
        /* renamed from: a */
        public void mo21796a(boolean requestSucceeded) {
            if (requestSucceeded) {
                return;
            }
            IronLog.API.error("failed to send impression data");
        }
    }

    /* renamed from: b */
    private final JSONObject m21794b() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(C6905n.f14858p0, DtbConstants.NATIVE_OS_NAME);
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        if (applicationContext != null) {
            jSONObject.put("deviceType", IronSourceUtils.getDeviceType(applicationContext));
            C7041f0 ironSourceAdvId = IronSourceUtils.getIronSourceAdvId(applicationContext);
            if (ironSourceAdvId != null) {
                jSONObject.put(C6905n.f14815b, ironSourceAdvId.m21491c());
                jSONObject.put(C6905n.f14838i1, ironSourceAdvId.m21492d());
            }
        }
        String m21681p = C7044g0.m21602o().m21681p();
        if (m21681p != null) {
            jSONObject.put("applicationKey", m21681p);
        }
        return jSONObject;
    }

    @Override // com.ironsource.mediationsdk.utils.InterfaceC7148j
    /* renamed from: a */
    public void mo21621a() {
    }

    /* renamed from: a */
    public final void m21795a(String dataSource, JSONObject impressionData) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(impressionData, "impressionData");
        if (!this.isExternalArmEventsEnabled) {
            IronLog.INTERNAL.verbose("disabled from server");
            return;
        }
        try {
            JSONObject m21794b = m21794b();
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("externalMediationSource", dataSource);
            jSONObject.putOpt("externalMediationData", impressionData);
            jSONObject.putOpt("clientParams", m21794b);
            IronLog.API.info("impressionData: " + jSONObject);
            HttpFunctions.sendPostRequest(this.externalArmEventsUrl, jSONObject.toString(), new a());
        } catch (Exception e2) {
            IronLog.API.error("exception " + e2.getMessage() + " sending impression data");
            e2.printStackTrace();
        }
    }

    @Override // com.ironsource.mediationsdk.utils.InterfaceC7148j
    /* renamed from: a */
    public void mo21646a(List<IronSource.AD_UNIT> adUnits, boolean revived, C7079j configurations) {
        if (configurations != null) {
            C7072c applicationConfigurations = configurations.getApplicationConfigurations();
            C7140b m21900e = applicationConfigurations != null ? applicationConfigurations.m21900e() : null;
            Intrinsics.checkNotNull(m21900e);
            this.isExternalArmEventsEnabled = m21900e.getIsExternalArmEventsEnabled();
            this.externalArmEventsUrl = configurations.getApplicationConfigurations().m21900e().getExternalArmEventsUrl();
        }
    }

    @Override // com.ironsource.mediationsdk.utils.InterfaceC7148j
    /* renamed from: d */
    public void mo21665d(String reason) {
    }
}
