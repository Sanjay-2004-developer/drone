package com.iab.omid.library.vungle.walking;

import com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC6822b;
import com.iab.omid.library.vungle.walking.async.AsyncTaskC6824d;
import com.iab.omid.library.vungle.walking.async.AsyncTaskC6825e;
import com.iab.omid.library.vungle.walking.async.AsyncTaskC6826f;
import com.iab.omid.library.vungle.walking.async.C6823c;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.walking.b */
/* loaded from: classes3.dex */
public class C6827b implements AbstractAsyncTaskC6822b.b {

    /* renamed from: a */
    private JSONObject f14535a;

    /* renamed from: b */
    private final C6823c f14536b;

    public C6827b(C6823c c6823c) {
        this.f14536b = c6823c;
    }

    @Override // com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC6822b.b
    /* renamed from: a */
    public JSONObject mo20487a() {
        return this.f14535a;
    }

    @Override // com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC6822b.b
    /* renamed from: a */
    public void mo20488a(JSONObject jSONObject) {
        this.f14535a = jSONObject;
    }

    /* renamed from: a */
    public void m20496a(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f14536b.m20490b(new AsyncTaskC6825e(this, hashSet, jSONObject, j2));
    }

    /* renamed from: b */
    public void m20497b() {
        this.f14536b.m20490b(new AsyncTaskC6824d(this));
    }

    /* renamed from: b */
    public void m20498b(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f14536b.m20490b(new AsyncTaskC6826f(this, hashSet, jSONObject, j2));
    }
}
