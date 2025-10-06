package com.bytedance.sdk.component.b.a;

/* compiled from: Protocol.java */
/* loaded from: classes2.dex */
public enum l {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");


    /* renamed from: e, reason: collision with root package name */
    private final String f3363e;

    l(String str) {
        this.f3363e = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f3363e;
    }
}
