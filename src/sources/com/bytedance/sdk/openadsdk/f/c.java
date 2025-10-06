package com.bytedance.sdk.openadsdk.f;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.o;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.aa;
import java.lang.ref.WeakReference;

/* compiled from: ImageLoaderToViewWrapper.java */
/* loaded from: classes2.dex */
public class c implements o<Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference<ImageView> f7274a;

    /* renamed from: b, reason: collision with root package name */
    private final String f7275b = "ImageLoaderToViewWrapper";

    @Override // com.bytedance.sdk.component.d.o
    public void a(int i2, String str, Throwable th) {
    }

    public static o a(q qVar, String str, ImageView imageView) {
        return new b(qVar, str, new c(imageView));
    }

    private c(ImageView imageView) {
        this.f7274a = new WeakReference<>(imageView);
    }

    @Override // com.bytedance.sdk.component.d.o
    public void a(k<Bitmap> kVar) {
        final ImageView imageView = this.f7274a.get();
        if (imageView == null || !(kVar.b() instanceof Bitmap)) {
            return;
        }
        final Bitmap b2 = kVar.b();
        if (aa.e()) {
            imageView.setImageBitmap(b2);
        } else {
            l.c().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.f.c.1
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(b2);
                }
            });
        }
    }
}
