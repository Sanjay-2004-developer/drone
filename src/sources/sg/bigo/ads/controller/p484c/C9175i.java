package sg.bigo.ads.controller.p484c;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import org.json.JSONObject;
import sg.bigo.ads.api.core.InterfaceC9018n;

/* renamed from: sg.bigo.ads.controller.c.i */
/* loaded from: classes4.dex */
public final class C9175i implements InterfaceC9018n.a {

    /* renamed from: a */
    private final int f26832a;

    /* renamed from: b */
    private final int f26833b;

    /* renamed from: c */
    private final String f26834c;

    /* renamed from: d */
    private final String f26835d;

    public C9175i(JSONObject jSONObject) {
        this.f26832a = jSONObject.optInt("w");
        this.f26833b = jSONObject.optInt(ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME);
        this.f26834c = jSONObject.optString("url");
        this.f26835d = jSONObject.optString("md5");
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n.a
    /* renamed from: a */
    public final String mo30226a() {
        return this.f26834c;
    }
}
