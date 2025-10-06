package com.adcolony.sdk;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
class n0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f512a;

    /* renamed from: b, reason: collision with root package name */
    private final List<a> f513b = new ArrayList();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f514a;

        /* renamed from: b, reason: collision with root package name */
        private final String f515b;

        /* renamed from: c, reason: collision with root package name */
        private final int f516c;

        /* renamed from: d, reason: collision with root package name */
        private final String[] f517d;

        /* renamed from: e, reason: collision with root package name */
        private final String[] f518e;

        /* renamed from: f, reason: collision with root package name */
        private final List<b> f519f = new ArrayList();

        /* renamed from: g, reason: collision with root package name */
        private final List<c> f520g = new ArrayList();

        /* renamed from: h, reason: collision with root package name */
        private final d f521h;

        /* renamed from: i, reason: collision with root package name */
        private final Map<String, String> f522i;

        a(f1 f1Var) throws JSONException {
            this.f514a = f1Var.e("stream");
            this.f515b = f1Var.e("table_name");
            this.f516c = f1Var.a("max_rows", 10000);
            e1 l2 = f1Var.l("event_types");
            this.f517d = l2 != null ? c0.a(l2) : new String[0];
            e1 l3 = f1Var.l("request_types");
            this.f518e = l3 != null ? c0.a(l3) : new String[0];
            for (f1 f1Var2 : c0.b(f1Var.c("columns"))) {
                this.f519f.add(new b(f1Var2));
            }
            for (f1 f1Var3 : c0.b(f1Var.c("indexes"))) {
                this.f520g.add(new c(f1Var3, this.f515b));
            }
            f1 n2 = f1Var.n("ttl");
            this.f521h = n2 != null ? new d(n2) : null;
            this.f522i = f1Var.m("queries").f();
        }

        int c() {
            return this.f516c;
        }

        String d() {
            return this.f514a;
        }

        Map<String, String> e() {
            return this.f522i;
        }

        String f() {
            return this.f515b;
        }

        d g() {
            return this.f521h;
        }

        List<b> a() {
            return this.f519f;
        }

        List<c> b() {
            return this.f520g;
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        private final String f523a;

        /* renamed from: b, reason: collision with root package name */
        private final String f524b;

        /* renamed from: c, reason: collision with root package name */
        private final Object f525c;

        b(f1 f1Var) throws JSONException {
            this.f523a = f1Var.e("name");
            this.f524b = f1Var.e("type");
            this.f525c = f1Var.o("default");
        }

        Object a() {
            return this.f525c;
        }

        String b() {
            return this.f523a;
        }

        String c() {
            return this.f524b;
        }
    }

    static class c {

        /* renamed from: a, reason: collision with root package name */
        private final String f526a;

        /* renamed from: b, reason: collision with root package name */
        private final String[] f527b;

        c(f1 f1Var, String str) throws JSONException {
            this.f526a = str + "_" + f1Var.e("name");
            this.f527b = c0.a(f1Var.c("columns"));
        }

        String[] a() {
            return this.f527b;
        }

        String b() {
            return this.f526a;
        }
    }

    static class d {

        /* renamed from: a, reason: collision with root package name */
        private final long f528a;

        /* renamed from: b, reason: collision with root package name */
        private final String f529b;

        d(f1 f1Var) throws JSONException {
            this.f528a = f1Var.d("seconds");
            this.f529b = f1Var.e("column");
        }

        String a() {
            return this.f529b;
        }

        long b() {
            return this.f528a;
        }
    }

    n0(f1 f1Var) throws JSONException {
        this.f512a = f1Var.b("version");
        for (f1 f1Var2 : c0.b(f1Var.c(IjkMediaMeta.IJKM_KEY_STREAMS))) {
            this.f513b.add(new a(f1Var2));
        }
    }

    static n0 a(f1 f1Var) {
        try {
            return new n0(f1Var);
        } catch (JSONException unused) {
            return null;
        }
    }

    int b() {
        return this.f512a;
    }

    List<a> a() {
        return this.f513b;
    }

    a a(String str) {
        if (str.isEmpty()) {
            return null;
        }
        for (a aVar : this.f513b) {
            for (String str2 : aVar.f517d) {
                if (str.equals(str2)) {
                    return aVar;
                }
            }
            for (String str3 : aVar.f518e) {
                if (str.equals(str3)) {
                    return aVar;
                }
            }
        }
        return null;
    }
}
