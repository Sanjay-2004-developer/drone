package com.iab.omid.library.amazon.walking.async;

import com.iab.omid.library.amazon.walking.async.AbstractAsyncTaskC6538b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.amazon.walking.async.a */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6537a extends AbstractAsyncTaskC6538b {

    /* renamed from: c */
    protected final HashSet<String> f13715c;

    /* renamed from: d */
    protected final JSONObject f13716d;

    /* renamed from: e */
    protected final long f13717e;

    public AbstractAsyncTaskC6537a(AbstractAsyncTaskC6538b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar);
        this.f13715c = new HashSet<>(hashSet);
        this.f13716d = jSONObject;
        this.f13717e = j2;
    }
}
