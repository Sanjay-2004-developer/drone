package com.iab.omid.library.mmadbridge.walking;

import com.iab.omid.library.mmadbridge.walking.async.b;
import com.iab.omid.library.mmadbridge.walking.async.d;
import com.iab.omid.library.mmadbridge.walking.async.e;
import com.iab.omid.library.mmadbridge.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b implements b.InterfaceC0207b {

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f8715a;

    /* renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.mmadbridge.walking.async.c f8716b;

    public b(com.iab.omid.library.mmadbridge.walking.async.c cVar) {
        this.f8716b = cVar;
    }

    @Override // com.iab.omid.library.mmadbridge.walking.async.b.InterfaceC0207b
    public JSONObject a() {
        return this.f8715a;
    }

    @Override // com.iab.omid.library.mmadbridge.walking.async.b.InterfaceC0207b
    public void a(JSONObject jSONObject) {
        this.f8715a = jSONObject;
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f8716b.b(new e(this, hashSet, jSONObject, j2));
    }

    public void b() {
        this.f8716b.b(new d(this));
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f8716b.b(new f(this, hashSet, jSONObject, j2));
    }
}
