package com.iab.omid.library.bigosg.p301h;

import com.iab.omid.library.bigosg.p301h.p302a.AbstractAsyncTaskC6639b;
import com.iab.omid.library.bigosg.p301h.p302a.AsyncTaskC6641d;
import com.iab.omid.library.bigosg.p301h.p302a.C6640c;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bigosg.h.c */
/* loaded from: classes3.dex */
public final class C6645c implements AbstractAsyncTaskC6639b.b {

    /* renamed from: a */
    final C6640c f14031a;

    /* renamed from: b */
    private JSONObject f14032b;

    public C6645c(C6640c c6640c) {
        this.f14031a = c6640c;
    }

    @Override // com.iab.omid.library.bigosg.p301h.p302a.AbstractAsyncTaskC6639b.b
    /* renamed from: a */
    public final JSONObject mo19552a() {
        return this.f14032b;
    }

    @Override // com.iab.omid.library.bigosg.p301h.p302a.AbstractAsyncTaskC6639b.b
    /* renamed from: a */
    public final void mo19553a(JSONObject jSONObject) {
        this.f14032b = jSONObject;
    }

    /* renamed from: b */
    public final void m19558b() {
        this.f14031a.m19555a(new AsyncTaskC6641d(this));
    }
}
