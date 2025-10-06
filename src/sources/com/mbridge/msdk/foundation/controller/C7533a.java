package com.mbridge.msdk.foundation.controller;

import com.mbridge.msdk.foundation.p334b.C7529d;
import java.util.HashMap;
import org.json.JSONArray;

/* compiled from: CandidateController.java */
/* renamed from: com.mbridge.msdk.foundation.controller.a */
/* loaded from: classes3.dex */
public final class C7533a {

    /* renamed from: a */
    public volatile boolean f20163a;

    /* renamed from: b */
    private HashMap<String, C7529d> f20164b;

    /* compiled from: CandidateController.java */
    /* renamed from: com.mbridge.msdk.foundation.controller.a$a */
    static class a {

        /* renamed from: a */
        static C7533a f20165a = new C7533a();
    }

    private C7533a() {
        this.f20164b = new HashMap<>();
        this.f20163a = false;
    }

    /* renamed from: a */
    public static C7533a m25182a() {
        return a.f20165a;
    }

    /* renamed from: a */
    public final C7529d m25183a(String str, JSONArray jSONArray) {
        if (this.f20164b == null) {
            this.f20164b = new HashMap<>();
        }
        if (this.f20164b.containsKey(str)) {
            return this.f20164b.get(str);
        }
        if (this.f20164b == null) {
            this.f20164b = new HashMap<>();
        }
        if (this.f20164b.containsKey(str)) {
            return this.f20164b.get(str);
        }
        C7529d c7529d = new C7529d(str, jSONArray);
        this.f20164b.put(str, c7529d);
        return c7529d;
    }
}
