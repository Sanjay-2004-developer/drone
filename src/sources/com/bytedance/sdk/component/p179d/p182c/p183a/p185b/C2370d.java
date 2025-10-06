package com.bytedance.sdk.component.p179d.p182c.p183a.p185b;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.p179d.InterfaceC2410q;
import com.bytedance.sdk.component.p179d.p182c.p183a.InterfaceC2366b;

/* compiled from: MemoryCacheWrapper.java */
/* renamed from: com.bytedance.sdk.component.d.c.a.b.d */
/* loaded from: classes2.dex */
public class C2370d implements InterfaceC2410q {

    /* renamed from: a */
    private final InterfaceC2410q f8114a;

    /* renamed from: b */
    private final InterfaceC2366b f8115b;

    public C2370d(InterfaceC2410q interfaceC2410q) {
        this(interfaceC2410q, null);
    }

    public C2370d(InterfaceC2410q interfaceC2410q, InterfaceC2366b interfaceC2366b) {
        this.f8114a = interfaceC2410q;
        this.f8115b = interfaceC2366b;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2349a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo12482a(String str, Bitmap bitmap) {
        boolean a2 = this.f8114a.mo12482a(str, bitmap);
        InterfaceC2366b interfaceC2366b = this.f8115b;
        if (interfaceC2366b != null) {
            interfaceC2366b.m12573a(str, Boolean.valueOf(a2));
        }
        return a2;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2349a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Bitmap mo12481a(String str) {
        Bitmap a2 = this.f8114a.mo12481a(str);
        InterfaceC2366b interfaceC2366b = this.f8115b;
        if (interfaceC2366b != null) {
            interfaceC2366b.m12574b(str, a2);
        }
        return a2;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2349a
    /* renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo12483b(String str) {
        return this.f8114a.mo12483b(str);
    }
}
