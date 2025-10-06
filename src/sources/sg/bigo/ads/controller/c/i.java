package sg.bigo.ads.controller.c;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import org.json.JSONObject;
import sg.bigo.ads.api.core.n;

/* loaded from: classes4.dex */
public final class i implements n.a {

    /* renamed from: a, reason: collision with root package name */
    private final int f18998a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18999b;

    /* renamed from: c, reason: collision with root package name */
    private final String f19000c;

    /* renamed from: d, reason: collision with root package name */
    private final String f19001d;

    public i(JSONObject jSONObject) {
        this.f18998a = jSONObject.optInt("w");
        this.f18999b = jSONObject.optInt(ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME);
        this.f19000c = jSONObject.optString("url");
        this.f19001d = jSONObject.optString("md5");
    }

    @Override // sg.bigo.ads.api.core.n.a
    public final String a() {
        return this.f19000c;
    }
}
