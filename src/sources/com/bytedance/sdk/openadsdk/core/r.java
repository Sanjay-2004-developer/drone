package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RitInfo.java */
/* loaded from: classes2.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public static ConcurrentHashMap<Integer, r> f6720a = new ConcurrentHashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private String f6721b = "";

    /* renamed from: c, reason: collision with root package name */
    private String f6722c = "";

    /* renamed from: d, reason: collision with root package name */
    private int f6723d;

    /* renamed from: e, reason: collision with root package name */
    private int f6724e;

    /* renamed from: f, reason: collision with root package name */
    private String f6725f;

    public String a() {
        return this.f6725f;
    }

    public String b() {
        return this.f6721b;
    }

    public String c() {
        return this.f6722c;
    }

    public int d() {
        return this.f6723d;
    }

    public void a(int i2) {
        this.f6723d = i2;
    }

    public int e() {
        return this.f6724e;
    }

    public void b(int i2) {
        this.f6724e = i2;
    }

    private void f() {
        this.f6721b = "";
        this.f6722c = "";
        this.f6723d = 0;
        this.f6724e = 0;
    }

    public void a(com.bytedance.sdk.openadsdk.core.model.q qVar) {
        if (qVar != null) {
            String bc = qVar.bc();
            if (!TextUtils.isEmpty(bc)) {
                this.f6725f = bc;
            }
            String P = qVar.P();
            if (TextUtils.isEmpty(P) && qVar.at()) {
                P = qVar.au().i();
            }
            if (!TextUtils.isEmpty(P)) {
                String[] split = P.split("/");
                if (split.length >= 3) {
                    this.f6721b = split[2];
                }
            }
            if (qVar.aa() == null || TextUtils.isEmpty(qVar.aa().c())) {
                return;
            }
            this.f6722c = qVar.aa().c();
        }
    }

    public static void b(com.bytedance.sdk.openadsdk.core.model.q qVar) {
        if (qVar == null || TextUtils.isEmpty(qVar.ac())) {
            return;
        }
        Integer valueOf = Integer.valueOf(qVar.aZ());
        if (valueOf.intValue() == 0) {
            return;
        }
        if (f6720a == null) {
            f6720a = new ConcurrentHashMap<>();
        }
        r rVar = f6720a.containsKey(valueOf) ? f6720a.get(valueOf) : null;
        if (rVar == null) {
            rVar = new r();
        }
        String bc = qVar.bc();
        if (TextUtils.isEmpty(bc) || !bc.equals(rVar.a())) {
            rVar.f();
            rVar.a(qVar);
            f6720a.put(valueOf, rVar);
        }
    }

    public static void c(int i2) {
        r rVar;
        if (i2 == 0) {
            return;
        }
        if (f6720a == null) {
            f6720a = new ConcurrentHashMap<>();
        }
        if (!f6720a.containsKey(Integer.valueOf(i2)) || (rVar = f6720a.get(Integer.valueOf(i2))) == null) {
            return;
        }
        rVar.b(1);
    }

    public static void c(com.bytedance.sdk.openadsdk.core.model.q qVar) {
        r rVar;
        if (qVar == null) {
            return;
        }
        Integer valueOf = Integer.valueOf(qVar.aZ());
        if (valueOf.intValue() == 0) {
            return;
        }
        if (f6720a == null) {
            f6720a = new ConcurrentHashMap<>();
        }
        if (!f6720a.containsKey(valueOf) || (rVar = f6720a.get(valueOf)) == null) {
            return;
        }
        rVar.a(1);
    }
}
