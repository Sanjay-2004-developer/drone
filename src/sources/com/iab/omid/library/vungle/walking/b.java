package com.iab.omid.library.vungle.walking;

import com.iab.omid.library.vungle.walking.async.b;
import com.iab.omid.library.vungle.walking.async.d;
import com.iab.omid.library.vungle.walking.async.e;
import com.iab.omid.library.vungle.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b implements b.InterfaceC0211b {

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f8843a;

    /* renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.vungle.walking.async.c f8844b;

    public b(com.iab.omid.library.vungle.walking.async.c cVar) {
        this.f8844b = cVar;
    }

    @Override // com.iab.omid.library.vungle.walking.async.b.InterfaceC0211b
    public JSONObject a() {
        return this.f8843a;
    }

    @Override // com.iab.omid.library.vungle.walking.async.b.InterfaceC0211b
    public void a(JSONObject jSONObject) {
        this.f8843a = jSONObject;
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f8844b.b(new e(this, hashSet, jSONObject, j2));
    }

    public void b() {
        this.f8844b.b(new d(this));
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f8844b.b(new f(this, hashSet, jSONObject, j2));
    }
}
