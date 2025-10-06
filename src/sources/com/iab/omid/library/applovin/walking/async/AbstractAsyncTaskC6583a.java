package com.iab.omid.library.applovin.walking.async;

import com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC6584b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.walking.async.a */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6583a extends AbstractAsyncTaskC6584b {

    /* renamed from: c */
    protected final HashSet<String> f13843c;

    /* renamed from: d */
    protected final JSONObject f13844d;

    /* renamed from: e */
    protected final long f13845e;

    public AbstractAsyncTaskC6583a(AbstractAsyncTaskC6584b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar);
        this.f13843c = new HashSet<>(hashSet);
        this.f13844d = jSONObject;
        this.f13845e = j2;
    }
}
