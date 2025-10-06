package com.iab.omid.library.applovin.walking;

import com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC6584b;
import com.iab.omid.library.applovin.walking.async.AsyncTaskC6586d;
import com.iab.omid.library.applovin.walking.async.AsyncTaskC6587e;
import com.iab.omid.library.applovin.walking.async.AsyncTaskC6588f;
import com.iab.omid.library.applovin.walking.async.C6585c;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.walking.b */
/* loaded from: classes3.dex */
public class C6589b implements AbstractAsyncTaskC6584b.b {

    /* renamed from: a */
    private JSONObject f13852a;

    /* renamed from: b */
    private final C6585c f13853b;

    public C6589b(C6585c c6585c) {
        this.f13853b = c6585c;
    }

    @Override // com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC6584b.b
    /* renamed from: a */
    public JSONObject mo19433a() {
        return this.f13852a;
    }

    @Override // com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC6584b.b
    /* renamed from: a */
    public void mo19434a(JSONObject jSONObject) {
        this.f13852a = jSONObject;
    }

    /* renamed from: a */
    public void m19442a(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f13853b.m19436b(new AsyncTaskC6587e(this, hashSet, jSONObject, j2));
    }

    /* renamed from: b */
    public void m19443b() {
        this.f13853b.m19436b(new AsyncTaskC6586d(this));
    }

    /* renamed from: b */
    public void m19444b(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f13853b.m19436b(new AsyncTaskC6588f(this, hashSet, jSONObject, j2));
    }
}
