package com.bytedance.sdk.component.d.c.a.b;

import com.bytedance.sdk.component.d.r;

/* compiled from: LruCountRawCache.java */
/* loaded from: classes2.dex */
public class c implements r {

    /* renamed from: a, reason: collision with root package name */
    private int f3467a;

    /* renamed from: b, reason: collision with root package name */
    private int f3468b;

    /* renamed from: c, reason: collision with root package name */
    private int f3469c;

    /* renamed from: d, reason: collision with root package name */
    private com.bytedance.sdk.component.d.c.a.c<String, byte[]> f3470d;

    public c(int i2, int i3) {
        this.f3469c = i2;
        this.f3467a = i3;
        this.f3470d = new com.bytedance.sdk.component.d.c.a.c<String, byte[]>(i2) { // from class: com.bytedance.sdk.component.d.c.a.b.c.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.bytedance.sdk.component.d.c.a.c
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int b(String str, byte[] bArr) {
                if (bArr == null) {
                    return 0;
                }
                return bArr.length;
            }
        };
    }

    @Override // com.bytedance.sdk.component.d.a
    public boolean a(String str, byte[] bArr) {
        if (str == null || bArr == null) {
            return false;
        }
        this.f3470d.a(str, bArr);
        return true;
    }

    @Override // com.bytedance.sdk.component.d.a
    public byte[] a(String str) {
        return this.f3470d.a((com.bytedance.sdk.component.d.c.a.c<String, byte[]>) str);
    }

    @Override // com.bytedance.sdk.component.d.a
    public boolean b(String str) {
        return this.f3470d.a((com.bytedance.sdk.component.d.c.a.c<String, byte[]>) str) != null;
    }
}
