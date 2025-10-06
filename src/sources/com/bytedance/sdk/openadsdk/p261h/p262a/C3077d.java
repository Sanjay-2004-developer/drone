package com.bytedance.sdk.openadsdk.p261h.p262a;

import com.bytedance.sdk.component.p159a.AbstractC2112e;
import com.bytedance.sdk.component.p159a.C2113f;
import com.bytedance.sdk.component.p159a.C2125r;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C3046x;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: InteractiveFinishMethod.java */
/* renamed from: com.bytedance.sdk.openadsdk.h.a.d */
/* loaded from: classes2.dex */
public class C3077d extends AbstractC2112e<JSONObject, JSONObject> {

    /* renamed from: a */
    private final WeakReference<C3046x> f12574a;

    /* renamed from: a */
    public static void m17739a(C2125r c2125r, C3046x c3046x) {
        c2125r.m11174a("interactiveFinish", new C3077d(c3046x));
    }

    @Override // com.bytedance.sdk.component.p159a.AbstractC2112e
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo11106a(JSONObject jSONObject, C2113f c2113f) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<C3046x> weakReference = this.f12574a;
        if (weakReference != null && weakReference.get() != null) {
            C3046x c3046x = this.f12574a.get();
            AbstractC2944q m17585c = c3046x.m17585c();
            try {
                boolean z = true;
                int i2 = 0;
                if (jSONObject.optInt("finish", 1) != 1) {
                    z = false;
                }
                int optInt = jSONObject.optInt("reduce_duration", -1);
                int mo16324ax = m17585c != null ? m17585c.mo16324ax() : 0;
                if (optInt >= 0 && mo16324ax >= 0) {
                    optInt = Math.min(optInt, mo16324ax);
                } else if (optInt < 0) {
                    optInt = mo16324ax >= 0 ? mo16324ax : 0;
                }
                if (z) {
                    c3046x.m17588c(optInt);
                } else {
                    i2 = -1;
                }
                jSONObject2.put("code", i2);
                jSONObject2.put("reduce_duration", optInt);
            } catch (JSONException e2) {
                C2528l.m13490e("InteractiveFinishMethod", e2.getMessage());
            }
        }
        return jSONObject2;
    }

    public C3077d(C3046x c3046x) {
        this.f12574a = new WeakReference<>(c3046x);
    }
}
