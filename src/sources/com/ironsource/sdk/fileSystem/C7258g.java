package com.ironsource.sdk.fileSystem;

import com.ironsource.sdk.constants.C7198a;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.fileSystem.g */
/* loaded from: classes3.dex */
public class C7258g {

    /* renamed from: a */
    private final JSONObject f18399a;

    public C7258g(JSONObject jSONObject) {
        this.f18399a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    /* renamed from: a */
    public boolean m23572a() {
        return this.f18399a.optBoolean("uxt", false);
    }

    /* renamed from: b */
    public boolean m23573b() {
        return this.f18399a.optBoolean(C7198a.a.f17416m, false);
    }

    /* renamed from: c */
    public boolean m23574c() {
        return this.f18399a.optBoolean(C7198a.a.f17417n, false);
    }

    /* renamed from: d */
    public boolean m23575d() {
        return this.f18399a.optBoolean(C7198a.a.f17413j, false);
    }

    /* renamed from: e */
    public boolean m23576e() {
        return this.f18399a.optBoolean(C7198a.a.f17415l, false);
    }
}
