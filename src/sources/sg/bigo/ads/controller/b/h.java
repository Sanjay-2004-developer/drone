package sg.bigo.ads.controller.b;

import org.json.JSONObject;
import sg.bigo.ads.api.a.j;

/* loaded from: classes4.dex */
public final class h implements j {

    /* renamed from: a, reason: collision with root package name */
    private final JSONObject f18969a;

    public h(JSONObject jSONObject) {
        this.f18969a = jSONObject;
    }

    private Object d(String str) {
        String[] split = str.split("\\.");
        if (split.length == 0) {
            return null;
        }
        JSONObject jSONObject = this.f18969a;
        for (int i2 = 0; i2 < split.length - 1; i2++) {
            jSONObject = jSONObject.optJSONObject(split[i2]);
            if (jSONObject == null) {
                return null;
            }
        }
        return jSONObject.opt(split[split.length - 1]);
    }

    @Override // sg.bigo.ads.api.a.j
    public final int a(String str) {
        Integer a2 = sg.bigo.ads.common.utils.j.a(d(str));
        if (a2 != null) {
            return a2.intValue();
        }
        return 0;
    }

    @Override // sg.bigo.ads.api.a.j
    public final float b(String str) {
        Float b2 = sg.bigo.ads.common.utils.j.b(d(str));
        if (b2 != null) {
            return b2.floatValue();
        }
        return 0.0f;
    }

    @Override // sg.bigo.ads.api.a.j
    public final boolean c(String str) {
        return a(str) == 1;
    }

    public final String toString() {
        return this.f18969a.toString();
    }
}
