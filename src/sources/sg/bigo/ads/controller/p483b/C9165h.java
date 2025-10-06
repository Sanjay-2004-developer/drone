package sg.bigo.ads.controller.p483b;

import org.json.JSONObject;
import sg.bigo.ads.api.p454a.InterfaceC9000j;
import sg.bigo.ads.common.utils.C9125j;

/* renamed from: sg.bigo.ads.controller.b.h */
/* loaded from: classes4.dex */
public final class C9165h implements InterfaceC9000j {

    /* renamed from: a */
    private final JSONObject f26767a;

    public C9165h(JSONObject jSONObject) {
        this.f26767a = jSONObject;
    }

    /* renamed from: d */
    private Object m30893d(String str) {
        String[] split = str.split("\\.");
        if (split.length == 0) {
            return null;
        }
        JSONObject jSONObject = this.f26767a;
        for (int i2 = 0; i2 < split.length - 1; i2++) {
            jSONObject = jSONObject.optJSONObject(split[i2]);
            if (jSONObject == null) {
                return null;
            }
        }
        return jSONObject.opt(split[split.length - 1]);
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC9000j
    /* renamed from: a */
    public final int mo30028a(String str) {
        Integer m30745a = C9125j.m30745a(m30893d(str));
        if (m30745a != null) {
            return m30745a.intValue();
        }
        return 0;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC9000j
    /* renamed from: b */
    public final float mo30029b(String str) {
        Float m30747b = C9125j.m30747b(m30893d(str));
        if (m30747b != null) {
            return m30747b.floatValue();
        }
        return 0.0f;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC9000j
    /* renamed from: c */
    public final boolean mo30030c(String str) {
        return mo30028a(str) == 1;
    }

    public final String toString() {
        return this.f26767a.toString();
    }
}
