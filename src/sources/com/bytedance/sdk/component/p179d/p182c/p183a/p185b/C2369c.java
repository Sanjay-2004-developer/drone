package com.bytedance.sdk.component.p179d.p182c.p183a.p185b;

import com.bytedance.sdk.component.p179d.InterfaceC2411r;
import com.bytedance.sdk.component.p179d.p182c.p183a.C2372c;

/* compiled from: LruCountRawCache.java */
/* renamed from: com.bytedance.sdk.component.d.c.a.b.c */
/* loaded from: classes2.dex */
public class C2369c implements InterfaceC2411r {

    /* renamed from: a */
    private int f8109a;

    /* renamed from: b */
    private int f8110b;

    /* renamed from: c */
    private int f8111c;

    /* renamed from: d */
    private C2372c<String, byte[]> f8112d;

    public C2369c(int i2, int i3) {
        this.f8111c = i2;
        this.f8109a = i3;
        this.f8112d = new C2372c<String, byte[]>(i2) { // from class: com.bytedance.sdk.component.d.c.a.b.c.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.bytedance.sdk.component.p179d.p182c.p183a.C2372c
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int mo12579b(String str, byte[] bArr) {
                if (bArr == null) {
                    return 0;
                }
                return bArr.length;
            }
        };
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2349a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo12482a(String str, byte[] bArr) {
        if (str == null || bArr == null) {
            return false;
        }
        this.f8112d.m12584a(str, bArr);
        return true;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2349a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] mo12481a(String str) {
        return this.f8112d.m12583a((C2372c<String, byte[]>) str);
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2349a
    /* renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo12483b(String str) {
        return this.f8112d.m12583a((C2372c<String, byte[]>) str) != null;
    }
}
