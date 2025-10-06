package com.iab.omid.library.ironsrc.walking.async;

import com.iab.omid.library.ironsrc.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class a extends b {

    /* renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f8581c;

    /* renamed from: d, reason: collision with root package name */
    protected final JSONObject f8582d;

    /* renamed from: e, reason: collision with root package name */
    protected final long f8583e;

    public a(b.InterfaceC0204b interfaceC0204b, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(interfaceC0204b);
        this.f8581c = new HashSet<>(hashSet);
        this.f8582d = jSONObject;
        this.f8583e = j2;
    }
}
