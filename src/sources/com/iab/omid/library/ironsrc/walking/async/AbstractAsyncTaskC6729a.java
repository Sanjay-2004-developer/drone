package com.iab.omid.library.ironsrc.walking.async;

import com.iab.omid.library.ironsrc.walking.async.AbstractAsyncTaskC6730b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.ironsrc.walking.async.a */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6729a extends AbstractAsyncTaskC6730b {

    /* renamed from: c */
    protected final HashSet<String> f14273c;

    /* renamed from: d */
    protected final JSONObject f14274d;

    /* renamed from: e */
    protected final long f14275e;

    public AbstractAsyncTaskC6729a(AbstractAsyncTaskC6730b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar);
        this.f14273c = new HashSet<>(hashSet);
        this.f14274d = jSONObject;
        this.f14275e = j2;
    }
}
