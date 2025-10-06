package com.iab.omid.library.bytedance2.walking;

import com.iab.omid.library.bytedance2.walking.async.AbstractAsyncTaskC6684b;
import com.iab.omid.library.bytedance2.walking.async.AsyncTaskC6686d;
import com.iab.omid.library.bytedance2.walking.async.AsyncTaskC6687e;
import com.iab.omid.library.bytedance2.walking.async.AsyncTaskC6688f;
import com.iab.omid.library.bytedance2.walking.async.C6685c;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bytedance2.walking.b */
/* loaded from: classes3.dex */
public class C6689b implements AbstractAsyncTaskC6684b.b {

    /* renamed from: a */
    private JSONObject f14157a;

    /* renamed from: b */
    private final C6685c f14158b;

    public C6689b(C6685c c6685c) {
        this.f14158b = c6685c;
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.AbstractAsyncTaskC6684b.b
    /* renamed from: a */
    public JSONObject mo19782a() {
        return this.f14157a;
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.AbstractAsyncTaskC6684b.b
    /* renamed from: a */
    public void mo19783a(JSONObject jSONObject) {
        this.f14157a = jSONObject;
    }

    /* renamed from: a */
    public void m19791a(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f14158b.m19785b(new AsyncTaskC6687e(this, hashSet, jSONObject, j2));
    }

    /* renamed from: b */
    public void m19792b() {
        this.f14158b.m19785b(new AsyncTaskC6686d(this));
    }

    /* renamed from: b */
    public void m19793b(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f14158b.m19785b(new AsyncTaskC6688f(this, hashSet, jSONObject, j2));
    }
}
