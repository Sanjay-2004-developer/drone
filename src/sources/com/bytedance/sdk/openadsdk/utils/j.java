package com.bytedance.sdk.openadsdk.utils;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.k.a.a;

/* compiled from: ImageBytesHelper.java */
/* loaded from: classes2.dex */
public class j {

    /* compiled from: ImageBytesHelper.java */
    public interface a {
        void a();

        void a(com.bytedance.sdk.openadsdk.k.a.b bVar);

        void b();
    }

    public static void a(com.bytedance.sdk.openadsdk.k.a aVar, int i2, int i3, a aVar2, String str) {
        a(aVar, i2, i3, aVar2, str, 0);
    }

    public static void a(com.bytedance.sdk.openadsdk.k.a aVar, int i2, int i3, final a aVar2, String str, int i4) {
        com.bytedance.sdk.component.utils.l.e("splashLoadAd", " getImageBytes url " + aVar);
        com.bytedance.sdk.openadsdk.k.c.a().c().a(aVar, new a.InterfaceC0151a() { // from class: com.bytedance.sdk.openadsdk.utils.j.1
            @Override // com.bytedance.sdk.openadsdk.k.a.a.InterfaceC0151a
            public void a(String str2, com.bytedance.sdk.openadsdk.k.a.b bVar) {
                a aVar3;
                if (bVar.d() && (aVar3 = a.this) != null) {
                    aVar3.a(bVar);
                    return;
                }
                a aVar4 = a.this;
                if (aVar4 != null) {
                    aVar4.a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.k.a.a.InterfaceC0151a
            public void a(int i5, String str2, Throwable th) {
                a aVar3 = a.this;
                if (aVar3 != null) {
                    aVar3.a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.k.a.a.InterfaceC0151a
            public void a() {
                a aVar3 = a.this;
                if (aVar3 != null) {
                    aVar3.b();
                }
            }
        }, i2, i3, ImageView.ScaleType.CENTER_INSIDE, str, i4, null);
    }

    public static Drawable a(byte[] bArr, int i2) {
        if (bArr == null || bArr.length <= 0) {
            return new ColorDrawable(0);
        }
        try {
            return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
        } catch (Throwable unused) {
            return new ColorDrawable(0);
        }
    }
}
