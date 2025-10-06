package com.bytedance.sdk.component.b.a;

import java.nio.charset.Charset;

/* compiled from: MediaType.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private String f3342a;

    /* renamed from: b, reason: collision with root package name */
    private String f3343b;

    private i(String str) {
        this.f3342a = str;
    }

    public static i a(String str) {
        return new i(str);
    }

    public String a() {
        return this.f3342a;
    }

    public Charset a(Charset charset) {
        try {
            String str = this.f3343b;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
