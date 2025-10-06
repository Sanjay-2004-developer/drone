package com.ironsource.eventsTracker;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private String f9024a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f9025b;

    /* renamed from: c, reason: collision with root package name */
    private String f9026c;

    /* renamed from: d, reason: collision with root package name */
    private d f9027d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f9028e;

    /* renamed from: f, reason: collision with root package name */
    private ArrayList<Pair<String, String>> f9029f;

    /* renamed from: com.ironsource.eventsTracker.a$a, reason: collision with other inner class name */
    public static class C0216a {

        /* renamed from: a, reason: collision with root package name */
        private String f9030a;

        /* renamed from: d, reason: collision with root package name */
        private d f9033d;

        /* renamed from: b, reason: collision with root package name */
        private boolean f9031b = false;

        /* renamed from: c, reason: collision with root package name */
        private String f9032c = "POST";

        /* renamed from: e, reason: collision with root package name */
        private boolean f9034e = false;

        /* renamed from: f, reason: collision with root package name */
        private ArrayList<Pair<String, String>> f9035f = new ArrayList<>();

        public C0216a(String str) {
            this.f9030a = "";
            if (str == null || str.isEmpty()) {
                return;
            }
            this.f9030a = str;
        }

        public C0216a a(Pair<String, String> pair) {
            this.f9035f.add(pair);
            return this;
        }

        public C0216a a(d dVar) {
            this.f9033d = dVar;
            return this;
        }

        public C0216a a(List<Pair<String, String>> list) {
            this.f9035f.addAll(list);
            return this;
        }

        public C0216a a(boolean z) {
            this.f9034e = z;
            return this;
        }

        public a a() {
            return new a(this);
        }

        public C0216a b() {
            this.f9032c = "GET";
            return this;
        }

        public C0216a b(boolean z) {
            this.f9031b = z;
            return this;
        }

        public C0216a c() {
            this.f9032c = "POST";
            return this;
        }
    }

    a(C0216a c0216a) {
        this.f9028e = false;
        this.f9024a = c0216a.f9030a;
        this.f9025b = c0216a.f9031b;
        this.f9026c = c0216a.f9032c;
        this.f9027d = c0216a.f9033d;
        this.f9028e = c0216a.f9034e;
        if (c0216a.f9035f != null) {
            this.f9029f = new ArrayList<>(c0216a.f9035f);
        }
    }

    public boolean a() {
        return this.f9025b;
    }

    public String b() {
        return this.f9024a;
    }

    public d c() {
        return this.f9027d;
    }

    public ArrayList<Pair<String, String>> d() {
        return new ArrayList<>(this.f9029f);
    }

    public String e() {
        return this.f9026c;
    }

    public boolean f() {
        return this.f9028e;
    }
}
