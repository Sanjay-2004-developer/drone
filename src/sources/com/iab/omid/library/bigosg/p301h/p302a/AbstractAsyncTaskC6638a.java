package com.iab.omid.library.bigosg.p301h.p302a;

import com.iab.omid.library.bigosg.p301h.p302a.AbstractAsyncTaskC6639b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bigosg.h.a.a */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6638a extends AbstractAsyncTaskC6639b {

    /* renamed from: a */
    protected final HashSet<String> f14012a;

    /* renamed from: b */
    protected final JSONObject f14013b;

    /* renamed from: c */
    protected final long f14014c;

    public AbstractAsyncTaskC6638a(AbstractAsyncTaskC6639b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar);
        this.f14012a = new HashSet<>(hashSet);
        this.f14013b = jSONObject;
        this.f14014c = j2;
    }
}
