package com.iab.omid.library.ironsrc.walking;

import com.iab.omid.library.ironsrc.walking.async.b;
import com.iab.omid.library.ironsrc.walking.async.d;
import com.iab.omid.library.ironsrc.walking.async.e;
import com.iab.omid.library.ironsrc.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b implements b.InterfaceC0204b {

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f8590a;

    /* renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.ironsrc.walking.async.c f8591b;

    public b(com.iab.omid.library.ironsrc.walking.async.c cVar) {
        this.f8591b = cVar;
    }

    @Override // com.iab.omid.library.ironsrc.walking.async.b.InterfaceC0204b
    public JSONObject a() {
        return this.f8590a;
    }

    @Override // com.iab.omid.library.ironsrc.walking.async.b.InterfaceC0204b
    public void a(JSONObject jSONObject) {
        this.f8590a = jSONObject;
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f8591b.b(new e(this, hashSet, jSONObject, j2));
    }

    public void b() {
        this.f8591b.b(new d(this));
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f8591b.b(new f(this, hashSet, jSONObject, j2));
    }
}
