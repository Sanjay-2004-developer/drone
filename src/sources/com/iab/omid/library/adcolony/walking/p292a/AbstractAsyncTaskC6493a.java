package com.iab.omid.library.adcolony.walking.p292a;

import com.iab.omid.library.adcolony.walking.p292a.AbstractAsyncTaskC6494b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.adcolony.walking.a.a */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6493a extends AbstractAsyncTaskC6494b {

    /* renamed from: a */
    protected final HashSet<String> f13587a;

    /* renamed from: b */
    protected final JSONObject f13588b;

    /* renamed from: c */
    protected final long f13589c;

    public AbstractAsyncTaskC6493a(AbstractAsyncTaskC6494b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar);
        this.f13587a = new HashSet<>(hashSet);
        this.f13588b = jSONObject;
        this.f13589c = j2;
    }
}
