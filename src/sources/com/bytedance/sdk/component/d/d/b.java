package com.bytedance.sdk.component.d.d;

import com.bytedance.sdk.component.d.u;

/* compiled from: BytesVisitor.java */
/* loaded from: classes2.dex */
public class b implements i {

    /* renamed from: a, reason: collision with root package name */
    private byte[] f3581a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.sdk.component.d.f f3582b;

    @Override // com.bytedance.sdk.component.d.d.i
    public String a() {
        return "image_type";
    }

    public b(byte[] bArr, com.bytedance.sdk.component.d.f fVar) {
        this.f3581a = bArr;
        this.f3582b = fVar;
    }

    @Override // com.bytedance.sdk.component.d.d.i
    public void a(com.bytedance.sdk.component.d.c.c cVar) {
        i mVar;
        u l2 = cVar.l();
        cVar.a(this.f3581a.length);
        int i2 = AnonymousClass1.f3583a[l2.ordinal()];
        if (i2 == 1) {
            byte[] bArr = this.f3581a;
            mVar = new m(bArr, this.f3582b, com.bytedance.sdk.component.d.c.c.a.b(bArr));
        } else if (i2 != 3) {
            boolean b2 = com.bytedance.sdk.component.d.c.c.a.b(this.f3581a);
            if (b2) {
                mVar = new m(this.f3581a, this.f3582b, b2);
            } else if (com.bytedance.sdk.component.d.c.c.a.a(this.f3581a)) {
                mVar = new e(this.f3581a, this.f3582b);
            } else {
                mVar = new m(this.f3581a, this.f3582b, b2);
            }
        } else if (com.bytedance.sdk.component.d.c.c.a.a(this.f3581a)) {
            mVar = new e(this.f3581a, this.f3582b);
        } else if (this.f3582b == null) {
            mVar = new k();
        } else {
            mVar = new h(1001, "not image format", null);
        }
        cVar.a(mVar);
    }

    /* compiled from: BytesVisitor.java */
    /* renamed from: com.bytedance.sdk.component.d.d.b$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3583a;

        static {
            int[] iArr = new int[u.values().length];
            f3583a = iArr;
            try {
                iArr[u.RAW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3583a[u.AUTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3583a[u.BITMAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}
