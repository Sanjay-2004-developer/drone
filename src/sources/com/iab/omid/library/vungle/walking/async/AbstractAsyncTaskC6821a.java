package com.iab.omid.library.vungle.walking.async;

import com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC6822b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.walking.async.a */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6821a extends AbstractAsyncTaskC6822b {

    /* renamed from: c */
    protected final HashSet<String> f14526c;

    /* renamed from: d */
    protected final JSONObject f14527d;

    /* renamed from: e */
    protected final long f14528e;

    public AbstractAsyncTaskC6821a(AbstractAsyncTaskC6822b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar);
        this.f14526c = new HashSet<>(hashSet);
        this.f14527d = jSONObject;
        this.f14528e = j2;
    }
}
