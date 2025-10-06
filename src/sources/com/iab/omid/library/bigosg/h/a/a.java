package com.iab.omid.library.bigosg.h.a;

import com.iab.omid.library.bigosg.h.a.b;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class a extends b {

    /* renamed from: a, reason: collision with root package name */
    protected final HashSet<String> f8320a;

    /* renamed from: b, reason: collision with root package name */
    protected final JSONObject f8321b;

    /* renamed from: c, reason: collision with root package name */
    protected final long f8322c;

    public a(b.InterfaceC0198b interfaceC0198b, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(interfaceC0198b);
        this.f8320a = new HashSet<>(hashSet);
        this.f8321b = jSONObject;
        this.f8322c = j2;
    }
}
