package com.iab.omid.library.adcolony.walking;

import com.iab.omid.library.adcolony.walking.a.b;
import com.iab.omid.library.adcolony.walking.a.d;
import com.iab.omid.library.adcolony.walking.a.e;
import com.iab.omid.library.adcolony.walking.a.f;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b implements b.InterfaceC0188b {

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f7906a;

    /* renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.adcolony.walking.a.c f7907b;

    public b(com.iab.omid.library.adcolony.walking.a.c cVar) {
        this.f7907b = cVar;
    }

    public void a() {
        this.f7907b.b(new d(this));
    }

    @Override // com.iab.omid.library.adcolony.walking.a.b.InterfaceC0188b
    public void a(JSONObject jSONObject) {
        this.f7906a = jSONObject;
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f7907b.b(new f(this, hashSet, jSONObject, j2));
    }

    @Override // com.iab.omid.library.adcolony.walking.a.b.InterfaceC0188b
    public JSONObject b() {
        return this.f7906a;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f7907b.b(new e(this, hashSet, jSONObject, j2));
    }
}
