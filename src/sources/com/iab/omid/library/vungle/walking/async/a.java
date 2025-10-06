package com.iab.omid.library.vungle.walking.async;

import com.iab.omid.library.vungle.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class a extends b {

    /* renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f8834c;

    /* renamed from: d, reason: collision with root package name */
    protected final JSONObject f8835d;

    /* renamed from: e, reason: collision with root package name */
    protected final long f8836e;

    public a(b.InterfaceC0211b interfaceC0211b, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(interfaceC0211b);
        this.f8834c = new HashSet<>(hashSet);
        this.f8835d = jSONObject;
        this.f8836e = j2;
    }
}
