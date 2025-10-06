package com.iab.omid.library.bigosg.b.a;

import com.ironsource.sdk.constants.a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f8186a = false;

    /* renamed from: b, reason: collision with root package name */
    private final Float f8187b = null;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f8188c = true;

    /* renamed from: d, reason: collision with root package name */
    private final c f8189d;

    public d(c cVar) {
        this.f8189d = cVar;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f8186a);
            if (this.f8186a) {
                jSONObject.put("skipOffset", this.f8187b);
            }
            jSONObject.put("autoPlay", this.f8188c);
            jSONObject.put(a.h.L, this.f8189d);
        } catch (JSONException e2) {
            com.iab.omid.library.bigosg.e.c.a("VastProperties: JSON error", e2);
        }
        return jSONObject;
    }
}
