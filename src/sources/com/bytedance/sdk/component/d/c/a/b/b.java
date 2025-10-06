package com.bytedance.sdk.component.d.c.a.b;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.d.q;

/* compiled from: LruCountBitmapCache.java */
/* loaded from: classes2.dex */
public class b implements q {

    /* renamed from: a, reason: collision with root package name */
    private int f3462a;

    /* renamed from: b, reason: collision with root package name */
    private int f3463b;

    /* renamed from: c, reason: collision with root package name */
    private int f3464c;

    /* renamed from: d, reason: collision with root package name */
    private com.bytedance.sdk.component.d.c.a.c<String, Bitmap> f3465d;

    public b(int i2, int i3) {
        this.f3464c = i2;
        this.f3462a = i3;
        this.f3465d = new com.bytedance.sdk.component.d.c.a.c<String, Bitmap>(i2) { // from class: com.bytedance.sdk.component.d.c.a.b.b.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.bytedance.sdk.component.d.c.a.c
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int b(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return b.a(bitmap);
            }
        };
    }

    @Override // com.bytedance.sdk.component.d.a
    public boolean a(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return false;
        }
        this.f3465d.a(str, bitmap);
        return true;
    }

    @Override // com.bytedance.sdk.component.d.a
    public Bitmap a(String str) {
        return this.f3465d.a((com.bytedance.sdk.component.d.c.a.c<String, Bitmap>) str);
    }

    @Override // com.bytedance.sdk.component.d.a
    public boolean b(String str) {
        return this.f3465d.a((com.bytedance.sdk.component.d.c.a.c<String, Bitmap>) str) != null;
    }

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
