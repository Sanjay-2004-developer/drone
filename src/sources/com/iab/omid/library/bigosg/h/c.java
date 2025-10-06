package com.iab.omid.library.bigosg.h;

import com.iab.omid.library.bigosg.h.a.b;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class c implements b.InterfaceC0198b {

    /* renamed from: a, reason: collision with root package name */
    final com.iab.omid.library.bigosg.h.a.c f8339a;

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f8340b;

    public c(com.iab.omid.library.bigosg.h.a.c cVar) {
        this.f8339a = cVar;
    }

    @Override // com.iab.omid.library.bigosg.h.a.b.InterfaceC0198b
    public final JSONObject a() {
        return this.f8340b;
    }

    @Override // com.iab.omid.library.bigosg.h.a.b.InterfaceC0198b
    public final void a(JSONObject jSONObject) {
        this.f8340b = jSONObject;
    }

    public final void b() {
        this.f8339a.a(new com.iab.omid.library.bigosg.h.a.d(this));
    }
}
