package com.bytedance.sdk.component.d.d;

import android.graphics.Bitmap;

/* compiled from: DecoderVisitor.java */
/* loaded from: classes2.dex */
public class e extends a {

    /* renamed from: a, reason: collision with root package name */
    private byte[] f3584a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.sdk.component.d.f f3585b;

    @Override // com.bytedance.sdk.component.d.d.i
    public String a() {
        return "decode";
    }

    public e(byte[] bArr, com.bytedance.sdk.component.d.f fVar) {
        this.f3584a = bArr;
        this.f3585b = fVar;
    }

    @Override // com.bytedance.sdk.component.d.d.i
    public void a(com.bytedance.sdk.component.d.c.c cVar) {
        com.bytedance.sdk.component.d.c.f s2 = cVar.s();
        try {
            Bitmap a2 = s2.a(cVar).a(this.f3584a);
            if (a2 != null) {
                cVar.a(new m(a2, this.f3585b, false));
                s2.a(cVar.t()).a(cVar.e(), a2);
            } else {
                a(1002, "decode failed bitmap null", null, cVar);
            }
        } catch (Throwable th) {
            a(1002, "decode failed:" + th.getMessage(), th, cVar);
        }
    }

    private void a(int i2, String str, Throwable th, com.bytedance.sdk.component.d.c.c cVar) {
        if (this.f3585b == null) {
            cVar.a(new k());
        } else {
            cVar.a(new h(i2, str, th));
        }
    }
}
