package sg.bigo.ads.controller.p484c;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import org.json.JSONObject;
import sg.bigo.ads.api.core.InterfaceC9013i;

/* renamed from: sg.bigo.ads.controller.c.h */
/* loaded from: classes4.dex */
public final class C9174h implements InterfaceC9013i.b {

    /* renamed from: a */
    private final int f26829a;

    /* renamed from: b */
    private final int f26830b;

    /* renamed from: c */
    private final String f26831c;

    public C9174h(JSONObject jSONObject) {
        this.f26829a = jSONObject.optInt("w");
        this.f26830b = jSONObject.optInt(ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME);
        this.f26831c = jSONObject.optString("data");
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9013i.b
    /* renamed from: a */
    public final int mo30167a() {
        return this.f26829a;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9013i.b
    /* renamed from: b */
    public final int mo30168b() {
        return this.f26830b;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9013i.b
    /* renamed from: c */
    public final String mo30169c() {
        return this.f26831c;
    }
}
