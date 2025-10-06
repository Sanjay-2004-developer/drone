package sg.bigo.ads.controller.p484c;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import org.json.JSONObject;
import sg.bigo.ads.api.core.InterfaceC9018n;

/* renamed from: sg.bigo.ads.controller.c.q */
/* loaded from: classes4.dex */
public final class C9183q implements InterfaceC9018n.c {

    /* renamed from: a */
    private final int f26901a;

    /* renamed from: b */
    private final int f26902b;

    /* renamed from: c */
    private final String f26903c;

    public C9183q(JSONObject jSONObject) {
        this.f26901a = jSONObject.optInt("w");
        this.f26902b = jSONObject.optInt(ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME);
        this.f26903c = jSONObject.optString("data");
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n.c
    /* renamed from: a */
    public final String mo30231a() {
        return this.f26903c;
    }
}
