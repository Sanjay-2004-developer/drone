package com.iab.omid.library.bigosg.p294b.p295a;

import com.iab.omid.library.bigosg.p298e.C6629c;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bigosg.b.a.d */
/* loaded from: classes3.dex */
public final class C6604d {

    /* renamed from: a */
    private final boolean f13878a = false;

    /* renamed from: b */
    private final Float f13879b = null;

    /* renamed from: c */
    private final boolean f13880c = true;

    /* renamed from: d */
    private final EnumC6603c f13881d;

    public C6604d(EnumC6603c enumC6603c) {
        this.f13881d = enumC6603c;
    }

    /* renamed from: a */
    public final JSONObject m19463a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f13878a);
            if (this.f13878a) {
                jSONObject.put("skipOffset", this.f13879b);
            }
            jSONObject.put("autoPlay", this.f13880c);
            jSONObject.put(C7198a.h.f17569L, this.f13881d);
        } catch (JSONException e2) {
            C6629c.m19519a("VastProperties: JSON error", e2);
        }
        return jSONObject;
    }
}
