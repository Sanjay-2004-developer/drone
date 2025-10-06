package com.iab.omid.library.ironsrc.walking;

import com.iab.omid.library.ironsrc.walking.async.AbstractAsyncTaskC6730b;
import com.iab.omid.library.ironsrc.walking.async.AsyncTaskC6732d;
import com.iab.omid.library.ironsrc.walking.async.AsyncTaskC6733e;
import com.iab.omid.library.ironsrc.walking.async.AsyncTaskC6734f;
import com.iab.omid.library.ironsrc.walking.async.C6731c;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.ironsrc.walking.b */
/* loaded from: classes3.dex */
public class C6735b implements AbstractAsyncTaskC6730b.b {

    /* renamed from: a */
    private JSONObject f14282a;

    /* renamed from: b */
    private final C6731c f14283b;

    public C6735b(C6731c c6731c) {
        this.f14283b = c6731c;
    }

    @Override // com.iab.omid.library.ironsrc.walking.async.AbstractAsyncTaskC6730b.b
    /* renamed from: a */
    public JSONObject mo20017a() {
        return this.f14282a;
    }

    @Override // com.iab.omid.library.ironsrc.walking.async.AbstractAsyncTaskC6730b.b
    /* renamed from: a */
    public void mo20018a(JSONObject jSONObject) {
        this.f14282a = jSONObject;
    }

    /* renamed from: a */
    public void m20026a(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f14283b.m20020b(new AsyncTaskC6733e(this, hashSet, jSONObject, j2));
    }

    /* renamed from: b */
    public void m20027b() {
        this.f14283b.m20020b(new AsyncTaskC6732d(this));
    }

    /* renamed from: b */
    public void m20028b(JSONObject jSONObject, HashSet<String> hashSet, long j2) {
        this.f14283b.m20020b(new AsyncTaskC6734f(this, hashSet, jSONObject, j2));
    }
}
