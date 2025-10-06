package com.bytedance.sdk.component.d.c.a.b;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.d.q;

/* compiled from: MemoryCacheWrapper.java */
/* loaded from: classes2.dex */
public class d implements q {

    /* renamed from: a, reason: collision with root package name */
    private final q f3472a;

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.sdk.component.d.c.a.b f3473b;

    public d(q qVar) {
        this(qVar, null);
    }

    public d(q qVar, com.bytedance.sdk.component.d.c.a.b bVar) {
        this.f3472a = qVar;
        this.f3473b = bVar;
    }

    @Override // com.bytedance.sdk.component.d.a
    public boolean a(String str, Bitmap bitmap) {
        boolean a2 = this.f3472a.a(str, bitmap);
        com.bytedance.sdk.component.d.c.a.b bVar = this.f3473b;
        if (bVar != null) {
            bVar.a(str, Boolean.valueOf(a2));
        }
        return a2;
    }

    @Override // com.bytedance.sdk.component.d.a
    public Bitmap a(String str) {
        Bitmap a2 = this.f3472a.a(str);
        com.bytedance.sdk.component.d.c.a.b bVar = this.f3473b;
        if (bVar != null) {
            bVar.b(str, a2);
        }
        return a2;
    }

    @Override // com.bytedance.sdk.component.d.a
    public boolean b(String str) {
        return this.f3472a.b(str);
    }
}
