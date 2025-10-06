package sg.bigo.ads.controller.c;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import org.json.JSONObject;
import sg.bigo.ads.api.core.i;

/* loaded from: classes4.dex */
public final class h implements i.b {

    /* renamed from: a, reason: collision with root package name */
    private final int f18995a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18996b;

    /* renamed from: c, reason: collision with root package name */
    private final String f18997c;

    public h(JSONObject jSONObject) {
        this.f18995a = jSONObject.optInt("w");
        this.f18996b = jSONObject.optInt(ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME);
        this.f18997c = jSONObject.optString("data");
    }

    @Override // sg.bigo.ads.api.core.i.b
    public final int a() {
        return this.f18995a;
    }

    @Override // sg.bigo.ads.api.core.i.b
    public final int b() {
        return this.f18996b;
    }

    @Override // sg.bigo.ads.api.core.i.b
    public final String c() {
        return this.f18997c;
    }
}
