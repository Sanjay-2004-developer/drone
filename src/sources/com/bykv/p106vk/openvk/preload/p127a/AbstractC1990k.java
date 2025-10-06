package com.bykv.p106vk.openvk.preload.p127a;

import com.bykv.p106vk.openvk.preload.p127a.p129b.C1975k;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import java.io.IOException;
import java.io.StringWriter;

/* compiled from: JsonElement.java */
/* renamed from: com.bykv.vk.openvk.preload.a.k */
/* loaded from: classes.dex */
public abstract class AbstractC1990k {
    /* renamed from: f */
    public boolean mo10905f() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: a */
    public Number mo10899a() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: b */
    public String mo10901b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: c */
    public double mo10902c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: d */
    public long mo10903d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: e */
    public int mo10904e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C1982c c1982c = new C1982c(stringWriter);
            c1982c.f6465c = true;
            C1975k.m10846a(this, c1982c);
            return stringWriter.toString();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    /* renamed from: g */
    public final C1995p m10907g() {
        if (this instanceof C1995p) {
            return (C1995p) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: ".concat(String.valueOf(this)));
    }
}
