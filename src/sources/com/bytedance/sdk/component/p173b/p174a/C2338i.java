package com.bytedance.sdk.component.p173b.p174a;

import java.nio.charset.Charset;

/* compiled from: MediaType.java */
/* renamed from: com.bytedance.sdk.component.b.a.i */
/* loaded from: classes2.dex */
public final class C2338i {

    /* renamed from: a */
    private String f7984a;

    /* renamed from: b */
    private String f7985b;

    private C2338i(String str) {
        this.f7984a = str;
    }

    /* renamed from: a */
    public static C2338i m12429a(String str) {
        return new C2338i(str);
    }

    /* renamed from: a */
    public String m12430a() {
        return this.f7984a;
    }

    /* renamed from: a */
    public Charset m12431a(Charset charset) {
        try {
            String str = this.f7985b;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
