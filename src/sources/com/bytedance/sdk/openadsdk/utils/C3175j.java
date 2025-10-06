package com.bytedance.sdk.openadsdk.utils;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.p268k.C3100a;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.p268k.p269a.C3101a;
import com.bytedance.sdk.openadsdk.p268k.p269a.C3102b;

/* compiled from: ImageBytesHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.j */
/* loaded from: classes2.dex */
public class C3175j {

    /* compiled from: ImageBytesHelper.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.j$a */
    public interface a {
        /* renamed from: a */
        void mo14599a();

        /* renamed from: a */
        void mo14600a(C3102b c3102b);

        /* renamed from: b */
        void mo14601b();
    }

    /* renamed from: a */
    public static void m18429a(C3100a c3100a, int i2, int i3, a aVar, String str) {
        m18430a(c3100a, i2, i3, aVar, str, 0);
    }

    /* renamed from: a */
    public static void m18430a(C3100a c3100a, int i2, int i3, final a aVar, String str, int i4) {
        C2528l.m13490e("splashLoadAd", " getImageBytes url " + c3100a);
        C3105c.m17819a().m17825c().m17811a(c3100a, new C3101a.a() { // from class: com.bytedance.sdk.openadsdk.utils.j.1
            @Override // com.bytedance.sdk.openadsdk.p268k.p269a.C3101a.a
            /* renamed from: a */
            public void mo17814a(String str2, C3102b c3102b) {
                a aVar2;
                if (c3102b.m17818d() && (aVar2 = a.this) != null) {
                    aVar2.mo14600a(c3102b);
                    return;
                }
                a aVar3 = a.this;
                if (aVar3 != null) {
                    aVar3.mo14599a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.p268k.p269a.C3101a.a
            /* renamed from: a */
            public void mo17813a(int i5, String str2, Throwable th) {
                a aVar2 = a.this;
                if (aVar2 != null) {
                    aVar2.mo14599a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.p268k.p269a.C3101a.a
            /* renamed from: a */
            public void mo17812a() {
                a aVar2 = a.this;
                if (aVar2 != null) {
                    aVar2.mo14601b();
                }
            }
        }, i2, i3, ImageView.ScaleType.CENTER_INSIDE, str, i4, null);
    }

    /* renamed from: a */
    public static Drawable m18428a(byte[] bArr, int i2) {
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
