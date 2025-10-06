package com.iab.omid.library.applovin.walking;

import com.iab.omid.library.applovin.walking.async.b;
import com.iab.omid.library.applovin.walking.async.d;
import com.iab.omid.library.applovin.walking.async.e;
import com.iab.omid.library.applovin.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b implements b.InterfaceC0195b {

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f8160a;

    /* renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.applovin.walking.async.c f8161b;

    public b(com.iab.omid.library.applovin.walking.async.c cVar) {
        this.f8161b = cVar;
    }

    @Override // com.iab.omid.library.applovin.walking.async.b.InterfaceC0195b
    public JSONObject a() {
        return this.f8160a;
    }

    @Override // com.iab.omid.library.applovin.walking.async.b.InterfaceC0195b
    public void a(JSONObject jSONObject) {
        this.f8160a = jSONObject;
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f8161b.b(new e(this, hashSet, jSONObject, j2));
    }

    public void b() {
        this.f8161b.b(new d(this));
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f8161b.b(new f(this, hashSet, jSONObject, j2));
    }
}
