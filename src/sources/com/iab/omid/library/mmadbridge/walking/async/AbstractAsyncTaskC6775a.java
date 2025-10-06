package com.iab.omid.library.mmadbridge.walking.async;

import com.iab.omid.library.mmadbridge.walking.async.AbstractAsyncTaskC6776b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.mmadbridge.walking.async.a */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6775a extends AbstractAsyncTaskC6776b {

    /* renamed from: c */
    protected final HashSet<String> f14398c;

    /* renamed from: d */
    protected final JSONObject f14399d;

    /* renamed from: e */
    protected final long f14400e;

    public AbstractAsyncTaskC6775a(AbstractAsyncTaskC6776b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar);
        this.f14398c = new HashSet<>(hashSet);
        this.f14399d = jSONObject;
        this.f14400e = j2;
    }
}
