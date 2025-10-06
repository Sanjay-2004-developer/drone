package com.bytedance.sdk.openadsdk.k.a;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.d.h;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.f.d;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;

/* compiled from: GifLoader.java */
/* loaded from: classes2.dex */
public class a {

    /* compiled from: GifLoader.java */
    /* renamed from: com.bytedance.sdk.openadsdk.k.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0151a {
        void a();

        void a(int i2, String str, Throwable th);

        void a(String str, b bVar);
    }

    protected void a() {
    }

    public void a(com.bytedance.sdk.openadsdk.k.a aVar, final InterfaceC0151a interfaceC0151a, int i2, int i3, ImageView.ScaleType scaleType, String str, final int i4, q qVar) {
        d.a(aVar.f7367a).a(aVar.f7368b).a(i2).b(i3).d(ad.d(o.a())).c(ad.c(o.a())).b(str).a(Bitmap.Config.RGB_565).a(scaleType).a(!TextUtils.isEmpty(str)).a(new h() { // from class: com.bytedance.sdk.openadsdk.k.a.a.2
            @Override // com.bytedance.sdk.component.d.h
            public Bitmap a(Bitmap bitmap) {
                return i4 <= 0 ? bitmap : com.bytedance.sdk.component.adexpress.c.a.a(o.a(), bitmap, i4);
            }
        }).a(new com.bytedance.sdk.openadsdk.f.b(qVar, aVar.f7367a, new com.bytedance.sdk.component.d.o() { // from class: com.bytedance.sdk.openadsdk.k.a.a.1
            @Override // com.bytedance.sdk.component.d.o
            public void a(k kVar) {
                a.this.a(kVar, interfaceC0151a);
            }

            @Override // com.bytedance.sdk.component.d.o
            public void a(int i5, String str2, Throwable th) {
                a.this.a(i5, str2, th, interfaceC0151a);
            }
        }));
        a();
    }

    protected void a(k kVar, InterfaceC0151a interfaceC0151a) {
        if (interfaceC0151a != null) {
            Object b2 = kVar.b();
            int a2 = a(kVar);
            if (b2 instanceof byte[]) {
                interfaceC0151a.a(kVar.a(), new b((byte[]) b2, a2));
            } else {
                if (b2 instanceof Bitmap) {
                    interfaceC0151a.a(kVar.a(), new b((Bitmap) b2, kVar.c() instanceof Bitmap ? (Bitmap) kVar.c() : null, a2));
                } else {
                    interfaceC0151a.a(0, "not bitmap or gif result!", null);
                }
            }
        }
        if (interfaceC0151a != null) {
            interfaceC0151a.a();
        }
    }

    private int a(k kVar) {
        Object obj;
        Map<String, String> d2 = kVar.d();
        if (d2 == null || (obj = d2.get(CampaignEx.JSON_KEY_IMAGE_SIZE)) == null || !(obj instanceof Integer)) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }

    protected void a(int i2, String str, Throwable th, InterfaceC0151a interfaceC0151a) {
        if (interfaceC0151a != null) {
            interfaceC0151a.a(i2, str, th);
        }
    }
}
