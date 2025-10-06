package com.mbridge.msdk.foundation.controller;

import java.util.HashMap;
import org.json.JSONArray;

/* compiled from: CandidateController.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f13345a;

    /* renamed from: b, reason: collision with root package name */
    private HashMap<String, com.mbridge.msdk.foundation.b.d> f13346b;

    /* compiled from: CandidateController.java */
    /* renamed from: com.mbridge.msdk.foundation.controller.a$a, reason: collision with other inner class name */
    static class C0261a {

        /* renamed from: a, reason: collision with root package name */
        static a f13347a = new a();
    }

    private a() {
        this.f13346b = new HashMap<>();
        this.f13345a = false;
    }

    public static a a() {
        return C0261a.f13347a;
    }

    public final com.mbridge.msdk.foundation.b.d a(String str, JSONArray jSONArray) {
        if (this.f13346b == null) {
            this.f13346b = new HashMap<>();
        }
        if (this.f13346b.containsKey(str)) {
            return this.f13346b.get(str);
        }
        if (this.f13346b == null) {
            this.f13346b = new HashMap<>();
        }
        if (this.f13346b.containsKey(str)) {
            return this.f13346b.get(str);
        }
        com.mbridge.msdk.foundation.b.d dVar = new com.mbridge.msdk.foundation.b.d(str, jSONArray);
        this.f13346b.put(str, dVar);
        return dVar;
    }
}
