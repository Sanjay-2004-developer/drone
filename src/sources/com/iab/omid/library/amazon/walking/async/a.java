package com.iab.omid.library.amazon.walking.async;

import com.iab.omid.library.amazon.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class a extends b {

    /* renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f8023c;

    /* renamed from: d, reason: collision with root package name */
    protected final JSONObject f8024d;

    /* renamed from: e, reason: collision with root package name */
    protected final long f8025e;

    public a(b.InterfaceC0191b interfaceC0191b, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(interfaceC0191b);
        this.f8023c = new HashSet<>(hashSet);
        this.f8024d = jSONObject;
        this.f8025e = j2;
    }
}
