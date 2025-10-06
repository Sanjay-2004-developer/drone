package com.ironsource.sdk.fileSystem;

import com.ironsource.sdk.constants.a;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private final JSONObject f11823a;

    public g(JSONObject jSONObject) {
        this.f11823a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    public boolean a() {
        return this.f11823a.optBoolean("uxt", false);
    }

    public boolean b() {
        return this.f11823a.optBoolean(a.C0240a.f11082m, false);
    }

    public boolean c() {
        return this.f11823a.optBoolean(a.C0240a.f11083n, false);
    }

    public boolean d() {
        return this.f11823a.optBoolean(a.C0240a.f11079j, false);
    }

    public boolean e() {
        return this.f11823a.optBoolean(a.C0240a.f11081l, false);
    }
}
