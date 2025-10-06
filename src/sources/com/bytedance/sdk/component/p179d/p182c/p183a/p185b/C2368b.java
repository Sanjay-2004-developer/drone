package com.bytedance.sdk.component.p179d.p182c.p183a.p185b;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.p179d.InterfaceC2410q;
import com.bytedance.sdk.component.p179d.p182c.p183a.C2372c;

/* compiled from: LruCountBitmapCache.java */
/* renamed from: com.bytedance.sdk.component.d.c.a.b.b */
/* loaded from: classes2.dex */
public class C2368b implements InterfaceC2410q {

    /* renamed from: a */
    private int f8104a;

    /* renamed from: b */
    private int f8105b;

    /* renamed from: c */
    private int f8106c;

    /* renamed from: d */
    private C2372c<String, Bitmap> f8107d;

    public C2368b(int i2, int i3) {
        this.f8106c = i2;
        this.f8104a = i3;
        this.f8107d = new C2372c<String, Bitmap>(i2) { // from class: com.bytedance.sdk.component.d.c.a.b.b.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.bytedance.sdk.component.p179d.p182c.p183a.C2372c
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int mo12579b(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return C2368b.m12577a(bitmap);
            }
        };
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2349a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo12482a(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return false;
        }
        this.f8107d.m12584a(str, bitmap);
        return true;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2349a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Bitmap mo12481a(String str) {
        return this.f8107d.m12583a((C2372c<String, Bitmap>) str);
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2349a
    /* renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo12483b(String str) {
        return this.f8107d.m12583a((C2372c<String, Bitmap>) str) != null;
    }

    /* renamed from: a */
    public static int m12577a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
