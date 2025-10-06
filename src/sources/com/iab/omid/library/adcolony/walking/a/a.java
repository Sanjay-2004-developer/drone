package com.iab.omid.library.adcolony.walking.a;

import com.iab.omid.library.adcolony.walking.a.b;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class a extends b {

    /* renamed from: a, reason: collision with root package name */
    protected final HashSet<String> f7895a;

    /* renamed from: b, reason: collision with root package name */
    protected final JSONObject f7896b;

    /* renamed from: c, reason: collision with root package name */
    protected final long f7897c;

    public a(b.InterfaceC0188b interfaceC0188b, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(interfaceC0188b);
        this.f7895a = new HashSet<>(hashSet);
        this.f7896b = jSONObject;
        this.f7897c = j2;
    }
}
