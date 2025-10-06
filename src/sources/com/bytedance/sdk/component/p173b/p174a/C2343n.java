package com.bytedance.sdk.component.p173b.p174a;

/* compiled from: RequestBody.java */
/* renamed from: com.bytedance.sdk.component.b.a.n */
/* loaded from: classes2.dex */
public class C2343n {

    /* renamed from: c */
    public C2338i f8014c;

    /* renamed from: d */
    public String f8015d;

    /* renamed from: e */
    public byte[] f8016e;

    /* renamed from: f */
    public a f8017f;

    /* compiled from: RequestBody.java */
    /* renamed from: com.bytedance.sdk.component.b.a.n$a */
    public enum a {
        STRING_TYPE,
        BYTE_ARRAY_TYPE
    }

    public C2343n() {
    }

    /* renamed from: a */
    public String m12460a() {
        return this.f8015d;
    }

    public C2343n(C2338i c2338i, String str, a aVar) {
        this.f8014c = c2338i;
        this.f8015d = str;
        this.f8017f = aVar;
    }

    public C2343n(C2338i c2338i, byte[] bArr, a aVar) {
        this.f8014c = c2338i;
        this.f8016e = bArr;
        this.f8017f = aVar;
    }

    /* renamed from: a */
    public static C2343n m12458a(C2338i c2338i, String str) {
        return new C2343n(c2338i, str, a.STRING_TYPE);
    }

    /* renamed from: a */
    public static C2343n m12459a(C2338i c2338i, byte[] bArr) {
        return new C2343n(c2338i, bArr, a.BYTE_ARRAY_TYPE);
    }
}
