package com.bytedance.sdk.component.p159a;

import android.text.TextUtils;

/* compiled from: Js2JavaCall.java */
/* renamed from: com.bytedance.sdk.component.a.q */
/* loaded from: classes2.dex */
public class C2124q {

    /* renamed from: a */
    public final int f6853a;

    /* renamed from: b */
    public final String f6854b;

    /* renamed from: c */
    public final String f6855c;

    /* renamed from: d */
    public final String f6856d;

    /* renamed from: e */
    public final String f6857e;

    /* renamed from: f */
    public final String f6858f;

    /* renamed from: g */
    public final String f6859g;

    /* renamed from: h */
    public final String f6860h;

    /* renamed from: a */
    public static a m11153a() {
        return new a();
    }

    /* renamed from: a */
    public static C2124q m11154a(String str, int i2) {
        return new C2124q(str, i2);
    }

    private C2124q(String str, int i2) {
        this.f6854b = null;
        this.f6855c = null;
        this.f6856d = null;
        this.f6857e = null;
        this.f6858f = str;
        this.f6859g = null;
        this.f6853a = i2;
        this.f6860h = null;
    }

    private C2124q(a aVar) {
        this.f6854b = aVar.f6861a;
        this.f6855c = aVar.f6862b;
        this.f6856d = aVar.f6863c;
        this.f6857e = aVar.f6864d;
        this.f6858f = aVar.f6865e;
        this.f6859g = aVar.f6866f;
        this.f6853a = 1;
        this.f6860h = aVar.f6867g;
    }

    /* renamed from: a */
    public static boolean m11155a(C2124q c2124q) {
        return c2124q == null || c2124q.f6853a != 1 || TextUtils.isEmpty(c2124q.f6856d) || TextUtils.isEmpty(c2124q.f6857e);
    }

    public String toString() {
        return "methodName: " + this.f6856d + ", params: " + this.f6857e + ", callbackId: " + this.f6858f + ", type: " + this.f6855c + ", version: " + this.f6854b + ", ";
    }

    /* compiled from: Js2JavaCall.java */
    /* renamed from: com.bytedance.sdk.component.a.q$a */
    public static final class a {

        /* renamed from: a */
        private String f6861a;

        /* renamed from: b */
        private String f6862b;

        /* renamed from: c */
        private String f6863c;

        /* renamed from: d */
        private String f6864d;

        /* renamed from: e */
        private String f6865e;

        /* renamed from: f */
        private String f6866f;

        /* renamed from: g */
        private String f6867g;

        private a() {
        }

        /* renamed from: a */
        public a m11163a(String str) {
            this.f6861a = str;
            return this;
        }

        /* renamed from: b */
        public a m11165b(String str) {
            this.f6862b = str;
            return this;
        }

        /* renamed from: c */
        public a m11166c(String str) {
            this.f6863c = str;
            return this;
        }

        /* renamed from: d */
        public a m11167d(String str) {
            this.f6864d = str;
            return this;
        }

        /* renamed from: e */
        public a m11168e(String str) {
            this.f6865e = str;
            return this;
        }

        /* renamed from: f */
        public a m11169f(String str) {
            this.f6866f = str;
            return this;
        }

        /* renamed from: g */
        public a m11170g(String str) {
            this.f6867g = str;
            return this;
        }

        /* renamed from: a */
        public C2124q m11164a() {
            return new C2124q(this);
        }
    }
}
