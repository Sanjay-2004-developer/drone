package com.bytedance.sdk.openadsdk.h.a;

import com.bytedance.sdk.component.a.r;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.x;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: InteractiveFinishMethod.java */
/* loaded from: classes2.dex */
public class d extends com.bytedance.sdk.component.a.e<JSONObject, JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference<x> f7295a;

    public static void a(r rVar, x xVar) {
        rVar.a("interactiveFinish", new d(xVar));
    }

    @Override // com.bytedance.sdk.component.a.e
    public JSONObject a(JSONObject jSONObject, com.bytedance.sdk.component.a.f fVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<x> weakReference = this.f7295a;
        if (weakReference != null && weakReference.get() != null) {
            x xVar = this.f7295a.get();
            q c2 = xVar.c();
            try {
                boolean z = true;
                int i2 = 0;
                if (jSONObject.optInt("finish", 1) != 1) {
                    z = false;
                }
                int optInt = jSONObject.optInt("reduce_duration", -1);
                int ax = c2 != null ? c2.ax() : 0;
                if (optInt >= 0 && ax >= 0) {
                    optInt = Math.min(optInt, ax);
                } else if (optInt < 0) {
                    optInt = ax >= 0 ? ax : 0;
                }
                if (z) {
                    xVar.c(optInt);
                } else {
                    i2 = -1;
                }
                jSONObject2.put("code", i2);
                jSONObject2.put("reduce_duration", optInt);
            } catch (JSONException e2) {
                l.e("InteractiveFinishMethod", e2.getMessage());
            }
        }
        return jSONObject2;
    }

    public d(x xVar) {
        this.f7295a = new WeakReference<>(xVar);
    }
}
