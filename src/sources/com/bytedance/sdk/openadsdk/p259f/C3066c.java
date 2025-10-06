package com.bytedance.sdk.openadsdk.p259f;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import java.lang.ref.WeakReference;

/* compiled from: ImageLoaderToViewWrapper.java */
/* renamed from: com.bytedance.sdk.openadsdk.f.c */
/* loaded from: classes2.dex */
public class C3066c implements InterfaceC2408o<Bitmap> {

    /* renamed from: a */
    private final WeakReference<ImageView> f12553a;

    /* renamed from: b */
    private final String f12554b = "ImageLoaderToViewWrapper";

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
    /* renamed from: a */
    public void mo12075a(int i2, String str, Throwable th) {
    }

    /* renamed from: a */
    public static InterfaceC2408o m17702a(AbstractC2944q abstractC2944q, String str, ImageView imageView) {
        return new C3065b(abstractC2944q, str, new C3066c(imageView));
    }

    private C3066c(ImageView imageView) {
        this.f12553a = new WeakReference<>(imageView);
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
    /* renamed from: a */
    public void mo12076a(InterfaceC2404k<Bitmap> interfaceC2404k) {
        final ImageView imageView = this.f12553a.get();
        if (imageView == null || !(interfaceC2404k.mo12690b() instanceof Bitmap)) {
            return;
        }
        final Bitmap mo12690b = interfaceC2404k.mo12690b();
        if (C3162aa.m18262e()) {
            imageView.setImageBitmap(mo12690b);
        } else {
            C2926l.m15961c().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.f.c.1
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(mo12690b);
                }
            });
        }
    }
}
