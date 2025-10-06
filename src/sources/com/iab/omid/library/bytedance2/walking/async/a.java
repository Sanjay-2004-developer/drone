package com.iab.omid.library.bytedance2.walking.async;

import com.iab.omid.library.bytedance2.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class a extends b {

    /* renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f8456c;

    /* renamed from: d, reason: collision with root package name */
    protected final JSONObject f8457d;

    /* renamed from: e, reason: collision with root package name */
    protected final long f8458e;

    public a(b.InterfaceC0201b interfaceC0201b, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(interfaceC0201b);
        this.f8456c = new HashSet<>(hashSet);
        this.f8457d = jSONObject;
        this.f8458e = j2;
    }
}
