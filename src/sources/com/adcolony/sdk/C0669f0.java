package com.adcolony.sdk;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.adcolony.sdk.f0 */
/* loaded from: classes.dex */
class C0669f0 {

    /* renamed from: e */
    static final SimpleDateFormat f470e = new SimpleDateFormat("yyyyMMdd'T'HHmmss.SSSZ", Locale.US);

    /* renamed from: a */
    private Date f471a;

    /* renamed from: b */
    private int f472b;

    /* renamed from: c */
    private C0657b0 f473c;

    /* renamed from: d */
    protected String f474d;

    /* renamed from: com.adcolony.sdk.f0$a */
    static class a {

        /* renamed from: a */
        protected C0669f0 f475a = new C0669f0();

        a() {
        }

        /* renamed from: a */
        a m453a(int i2) {
            this.f475a.f472b = i2;
            return this;
        }

        /* renamed from: a */
        a m454a(C0657b0 c0657b0) {
            this.f475a.f473c = c0657b0;
            return this;
        }

        /* renamed from: a */
        a m455a(String str) {
            this.f475a.f474d = str;
            return this;
        }

        /* renamed from: a */
        C0669f0 m456a() {
            if (this.f475a.f471a == null) {
                this.f475a.f471a = new Date(System.currentTimeMillis());
            }
            return this.f475a;
        }
    }

    C0669f0() {
    }

    /* renamed from: b */
    String m450b() {
        int i2 = this.f472b;
        return i2 != -1 ? i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? "UNKNOWN LOG LEVEL" : "Debug" : "Info" : "Warn" : "Error" : "Fatal";
    }

    /* renamed from: c */
    String m451c() {
        return this.f474d;
    }

    /* renamed from: d */
    String m452d() {
        return f470e.format(this.f471a);
    }

    public String toString() {
        return m452d() + " " + m450b() + "/" + m449a().m234a() + ": " + m451c();
    }

    /* renamed from: a */
    C0657b0 m449a() {
        return this.f473c;
    }
}
