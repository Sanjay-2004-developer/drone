package com.iab.omid.library.bytedance2.walking.async;

import com.iab.omid.library.bytedance2.walking.async.AbstractAsyncTaskC6684b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bytedance2.walking.async.a */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6683a extends AbstractAsyncTaskC6684b {

    /* renamed from: c */
    protected final HashSet<String> f14148c;

    /* renamed from: d */
    protected final JSONObject f14149d;

    /* renamed from: e */
    protected final long f14150e;

    public AbstractAsyncTaskC6683a(AbstractAsyncTaskC6684b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar);
        this.f14148c = new HashSet<>(hashSet);
        this.f14149d = jSONObject;
        this.f14150e = j2;
    }
}
