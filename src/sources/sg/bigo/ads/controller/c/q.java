package sg.bigo.ads.controller.c;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import org.json.JSONObject;
import sg.bigo.ads.api.core.n;

/* loaded from: classes4.dex */
public final class q implements n.c {

    /* renamed from: a, reason: collision with root package name */
    private final int f19039a;

    /* renamed from: b, reason: collision with root package name */
    private final int f19040b;

    /* renamed from: c, reason: collision with root package name */
    private final String f19041c;

    public q(JSONObject jSONObject) {
        this.f19039a = jSONObject.optInt("w");
        this.f19040b = jSONObject.optInt(ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME);
        this.f19041c = jSONObject.optString("data");
    }

    @Override // sg.bigo.ads.api.core.n.c
    public final String a() {
        return this.f19041c;
    }
}
