package com.iab.omid.library.amazon.walking;

import com.iab.omid.library.amazon.walking.async.b;
import com.iab.omid.library.amazon.walking.async.d;
import com.iab.omid.library.amazon.walking.async.e;
import com.iab.omid.library.amazon.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b implements b.InterfaceC0191b {

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f8032a;

    /* renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.amazon.walking.async.c f8033b;

    public b(com.iab.omid.library.amazon.walking.async.c cVar) {
        this.f8033b = cVar;
    }

    @Override // com.iab.omid.library.amazon.walking.async.b.InterfaceC0191b
    public JSONObject a() {
        return this.f8032a;
    }

    @Override // com.iab.omid.library.amazon.walking.async.b.InterfaceC0191b
    public void a(JSONObject jSONObject) {
        this.f8032a = jSONObject;
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f8033b.b(new e(this, hashSet, jSONObject, j2));
    }

    public void b() {
        this.f8033b.b(new d(this));
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f8033b.b(new f(this, hashSet, jSONObject, j2));
    }
}
