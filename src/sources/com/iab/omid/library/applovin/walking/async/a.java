package com.iab.omid.library.applovin.walking.async;

import com.iab.omid.library.applovin.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class a extends b {

    /* renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f8151c;

    /* renamed from: d, reason: collision with root package name */
    protected final JSONObject f8152d;

    /* renamed from: e, reason: collision with root package name */
    protected final long f8153e;

    public a(b.InterfaceC0195b interfaceC0195b, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(interfaceC0195b);
        this.f8151c = new HashSet<>(hashSet);
        this.f8152d = jSONObject;
        this.f8153e = j2;
    }
}
