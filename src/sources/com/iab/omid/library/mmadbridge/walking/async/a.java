package com.iab.omid.library.mmadbridge.walking.async;

import com.iab.omid.library.mmadbridge.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class a extends b {

    /* renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f8706c;

    /* renamed from: d, reason: collision with root package name */
    protected final JSONObject f8707d;

    /* renamed from: e, reason: collision with root package name */
    protected final long f8708e;

    public a(b.InterfaceC0207b interfaceC0207b, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(interfaceC0207b);
        this.f8706c = new HashSet<>(hashSet);
        this.f8707d = jSONObject;
        this.f8708e = j2;
    }
}
