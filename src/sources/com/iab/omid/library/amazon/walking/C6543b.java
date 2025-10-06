package com.iab.omid.library.amazon.walking;

import com.iab.omid.library.amazon.walking.async.AbstractAsyncTaskC6538b;
import com.iab.omid.library.amazon.walking.async.AsyncTaskC6540d;
import com.iab.omid.library.amazon.walking.async.AsyncTaskC6541e;
import com.iab.omid.library.amazon.walking.async.AsyncTaskC6542f;
import com.iab.omid.library.amazon.walking.async.C6539c;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.amazon.walking.b */
/* loaded from: classes3.dex */
public class C6543b implements AbstractAsyncTaskC6538b.b {

    /* renamed from: a */
    private JSONObject f13724a;

    /* renamed from: b */
    private final C6539c f13725b;

    public C6543b(C6539c c6539c) {
        this.f13725b = c6539c;
    }

    @Override // com.iab.omid.library.amazon.walking.async.AbstractAsyncTaskC6538b.b
    /* renamed from: a */
    public JSONObject mo19199a() {
        return this.f13724a;
    }

    @Override // com.iab.omid.library.amazon.walking.async.AbstractAsyncTaskC6538b.b
    /* renamed from: a */
    public void mo19200a(JSONObject jSONObject) {
        this.f13724a = jSONObject;
    }

    /* renamed from: a */
    public void m19208a(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f13725b.m19202b(new AsyncTaskC6541e(this, hashSet, jSONObject, j2));
    }

    /* renamed from: b */
    public void m19209b() {
        this.f13725b.m19202b(new AsyncTaskC6540d(this));
    }

    /* renamed from: b */
    public void m19210b(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f13725b.m19202b(new AsyncTaskC6542f(this, hashSet, jSONObject, j2));
    }
}
