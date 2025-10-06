package com.iab.omid.library.mmadbridge.walking;

import com.iab.omid.library.mmadbridge.walking.async.AbstractAsyncTaskC6776b;
import com.iab.omid.library.mmadbridge.walking.async.AsyncTaskC6778d;
import com.iab.omid.library.mmadbridge.walking.async.AsyncTaskC6779e;
import com.iab.omid.library.mmadbridge.walking.async.AsyncTaskC6780f;
import com.iab.omid.library.mmadbridge.walking.async.C6777c;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.mmadbridge.walking.b */
/* loaded from: classes3.dex */
public class C6781b implements AbstractAsyncTaskC6776b.b {

    /* renamed from: a */
    private JSONObject f14407a;

    /* renamed from: b */
    private final C6777c f14408b;

    public C6781b(C6777c c6777c) {
        this.f14408b = c6777c;
    }

    @Override // com.iab.omid.library.mmadbridge.walking.async.AbstractAsyncTaskC6776b.b
    /* renamed from: a */
    public JSONObject mo20252a() {
        return this.f14407a;
    }

    @Override // com.iab.omid.library.mmadbridge.walking.async.AbstractAsyncTaskC6776b.b
    /* renamed from: a */
    public void mo20253a(JSONObject jSONObject) {
        this.f14407a = jSONObject;
    }

    /* renamed from: a */
    public void m20261a(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f14408b.m20255b(new AsyncTaskC6779e(this, hashSet, jSONObject, j2));
    }

    /* renamed from: b */
    public void m20262b() {
        this.f14408b.m20255b(new AsyncTaskC6778d(this));
    }

    /* renamed from: b */
    public void m20263b(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f14408b.m20255b(new AsyncTaskC6780f(this, hashSet, jSONObject, j2));
    }
}
