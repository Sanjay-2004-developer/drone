package com.adcolony.sdk;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes.dex */
class f0 {

    /* renamed from: e, reason: collision with root package name */
    static final SimpleDateFormat f372e = new SimpleDateFormat("yyyyMMdd'T'HHmmss.SSSZ", Locale.US);

    /* renamed from: a, reason: collision with root package name */
    private Date f373a;

    /* renamed from: b, reason: collision with root package name */
    private int f374b;

    /* renamed from: c, reason: collision with root package name */
    private b0 f375c;

    /* renamed from: d, reason: collision with root package name */
    protected String f376d;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        protected f0 f377a = new f0();

        a() {
        }

        a a(int i2) {
            this.f377a.f374b = i2;
            return this;
        }

        a a(b0 b0Var) {
            this.f377a.f375c = b0Var;
            return this;
        }

        a a(String str) {
            this.f377a.f376d = str;
            return this;
        }

        f0 a() {
            if (this.f377a.f373a == null) {
                this.f377a.f373a = new Date(System.currentTimeMillis());
            }
            return this.f377a;
        }
    }

    f0() {
    }

    String b() {
        int i2 = this.f374b;
        return i2 != -1 ? i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? "UNKNOWN LOG LEVEL" : "Debug" : "Info" : "Warn" : "Error" : "Fatal";
    }

    String c() {
        return this.f376d;
    }

    String d() {
        return f372e.format(this.f373a);
    }

    public String toString() {
        return d() + " " + b() + "/" + a().a() + ": " + c();
    }

    b0 a() {
        return this.f375c;
    }
}
