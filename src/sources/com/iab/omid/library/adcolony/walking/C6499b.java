package com.iab.omid.library.adcolony.walking;

import com.iab.omid.library.adcolony.walking.p292a.AbstractAsyncTaskC6494b;
import com.iab.omid.library.adcolony.walking.p292a.AsyncTaskC6496d;
import com.iab.omid.library.adcolony.walking.p292a.AsyncTaskC6497e;
import com.iab.omid.library.adcolony.walking.p292a.AsyncTaskC6498f;
import com.iab.omid.library.adcolony.walking.p292a.C6495c;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.adcolony.walking.b */
/* loaded from: classes3.dex */
public class C6499b implements AbstractAsyncTaskC6494b.b {

    /* renamed from: a */
    private JSONObject f13598a;

    /* renamed from: b */
    private final C6495c f13599b;

    public C6499b(C6495c c6495c) {
        this.f13599b = c6495c;
    }

    /* renamed from: a */
    public void m18973a() {
        this.f13599b.m18967b(new AsyncTaskC6496d(this));
    }

    @Override // com.iab.omid.library.adcolony.walking.p292a.AbstractAsyncTaskC6494b.b
    /* renamed from: a */
    public void mo18964a(JSONObject jSONObject) {
        this.f13598a = jSONObject;
    }

    /* renamed from: a */
    public void m18974a(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f13599b.m18967b(new AsyncTaskC6498f(this, hashSet, jSONObject, j2));
    }

    @Override // com.iab.omid.library.adcolony.walking.p292a.AbstractAsyncTaskC6494b.b
    /* renamed from: b */
    public JSONObject mo18965b() {
        return this.f13598a;
    }

    /* renamed from: b */
    public void m18975b(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f13599b.m18967b(new AsyncTaskC6497e(this, hashSet, jSONObject, j2));
    }
}
