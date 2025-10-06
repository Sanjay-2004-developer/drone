package com.bytedance.sdk.component.a;

import android.text.TextUtils;

/* compiled from: Js2JavaCall.java */
/* loaded from: classes2.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    public final int f2319a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2320b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2321c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2322d;

    /* renamed from: e, reason: collision with root package name */
    public final String f2323e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2324f;

    /* renamed from: g, reason: collision with root package name */
    public final String f2325g;

    /* renamed from: h, reason: collision with root package name */
    public final String f2326h;

    public static a a() {
        return new a();
    }

    public static q a(String str, int i2) {
        return new q(str, i2);
    }

    private q(String str, int i2) {
        this.f2320b = null;
        this.f2321c = null;
        this.f2322d = null;
        this.f2323e = null;
        this.f2324f = str;
        this.f2325g = null;
        this.f2319a = i2;
        this.f2326h = null;
    }

    private q(a aVar) {
        this.f2320b = aVar.f2327a;
        this.f2321c = aVar.f2328b;
        this.f2322d = aVar.f2329c;
        this.f2323e = aVar.f2330d;
        this.f2324f = aVar.f2331e;
        this.f2325g = aVar.f2332f;
        this.f2319a = 1;
        this.f2326h = aVar.f2333g;
    }

    public static boolean a(q qVar) {
        return qVar == null || qVar.f2319a != 1 || TextUtils.isEmpty(qVar.f2322d) || TextUtils.isEmpty(qVar.f2323e);
    }

    public String toString() {
        return "methodName: " + this.f2322d + ", params: " + this.f2323e + ", callbackId: " + this.f2324f + ", type: " + this.f2321c + ", version: " + this.f2320b + ", ";
    }

    /* compiled from: Js2JavaCall.java */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f2327a;

        /* renamed from: b, reason: collision with root package name */
        private String f2328b;

        /* renamed from: c, reason: collision with root package name */
        private String f2329c;

        /* renamed from: d, reason: collision with root package name */
        private String f2330d;

        /* renamed from: e, reason: collision with root package name */
        private String f2331e;

        /* renamed from: f, reason: collision with root package name */
        private String f2332f;

        /* renamed from: g, reason: collision with root package name */
        private String f2333g;

        private a() {
        }

        public a a(String str) {
            this.f2327a = str;
            return this;
        }

        public a b(String str) {
            this.f2328b = str;
            return this;
        }

        public a c(String str) {
            this.f2329c = str;
            return this;
        }

        public a d(String str) {
            this.f2330d = str;
            return this;
        }

        public a e(String str) {
            this.f2331e = str;
            return this;
        }

        public a f(String str) {
            this.f2332f = str;
            return this;
        }

        public a g(String str) {
            this.f2333g = str;
            return this;
        }

        public q a() {
            return new q(this);
        }
    }
}
