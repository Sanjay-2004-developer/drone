package com.iab.omid.library.bytedance2.walking;

import com.iab.omid.library.bytedance2.walking.async.b;
import com.iab.omid.library.bytedance2.walking.async.d;
import com.iab.omid.library.bytedance2.walking.async.e;
import com.iab.omid.library.bytedance2.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b implements b.InterfaceC0201b {

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f8465a;

    /* renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.bytedance2.walking.async.c f8466b;

    public b(com.iab.omid.library.bytedance2.walking.async.c cVar) {
        this.f8466b = cVar;
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.b.InterfaceC0201b
    public JSONObject a() {
        return this.f8465a;
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.b.InterfaceC0201b
    public void a(JSONObject jSONObject) {
        this.f8465a = jSONObject;
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f8466b.b(new e(this, hashSet, jSONObject, j2));
    }

    public void b() {
        this.f8466b.b(new d(this));
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f8466b.b(new f(this, hashSet, jSONObject, j2));
    }
}
