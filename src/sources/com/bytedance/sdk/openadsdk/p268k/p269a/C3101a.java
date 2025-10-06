package com.bytedance.sdk.openadsdk.p268k.p269a;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.p165c.C2166a;
import com.bytedance.sdk.component.p179d.InterfaceC2401h;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p259f.C3065b;
import com.bytedance.sdk.openadsdk.p259f.C3067d;
import com.bytedance.sdk.openadsdk.p268k.C3100a;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;

/* compiled from: GifLoader.java */
/* renamed from: com.bytedance.sdk.openadsdk.k.a.a */
/* loaded from: classes2.dex */
public class C3101a {

    /* compiled from: GifLoader.java */
    /* renamed from: com.bytedance.sdk.openadsdk.k.a.a$a */
    public interface a {
        /* renamed from: a */
        void mo17812a();

        /* renamed from: a */
        void mo17813a(int i2, String str, Throwable th);

        /* renamed from: a */
        void mo17814a(String str, C3102b c3102b);
    }

    /* renamed from: a */
    protected void mo17808a() {
    }

    /* renamed from: a */
    public void m17811a(C3100a c3100a, final a aVar, int i2, int i3, ImageView.ScaleType scaleType, String str, final int i4, AbstractC2944q abstractC2944q) {
        C3067d.m17704a(c3100a.f12646a).mo12676a(c3100a.f12647b).mo12670a(i2).mo12678b(i3).mo12682d(C3165ad.m18387d(C2985o.m16723a())).mo12680c(C3165ad.m18382c(C2985o.m16723a())).mo12679b(str).mo12671a(Bitmap.Config.RGB_565).mo12672a(scaleType).mo12677a(!TextUtils.isEmpty(str)).mo12673a(new InterfaceC2401h() { // from class: com.bytedance.sdk.openadsdk.k.a.a.2
            @Override // com.bytedance.sdk.component.p179d.InterfaceC2401h
            /* renamed from: a */
            public Bitmap mo12077a(Bitmap bitmap) {
                return i4 <= 0 ? bitmap : C2166a.m11553a(C2985o.m16723a(), bitmap, i4);
            }
        }).mo12668a(new C3065b(abstractC2944q, c3100a.f12646a, new InterfaceC2408o() { // from class: com.bytedance.sdk.openadsdk.k.a.a.1
            @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
            /* renamed from: a */
            public void mo12076a(InterfaceC2404k interfaceC2404k) {
                C3101a.this.mo17810a(interfaceC2404k, aVar);
            }

            @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
            /* renamed from: a */
            public void mo12075a(int i5, String str2, Throwable th) {
                C3101a.this.m17809a(i5, str2, th, aVar);
            }
        }));
        mo17808a();
    }

    /* renamed from: a */
    protected void mo17810a(InterfaceC2404k interfaceC2404k, a aVar) {
        if (aVar != null) {
            Object mo12690b = interfaceC2404k.mo12690b();
            int m17807a = m17807a(interfaceC2404k);
            if (mo12690b instanceof byte[]) {
                aVar.mo17814a(interfaceC2404k.mo12688a(), new C3102b((byte[]) mo12690b, m17807a));
            } else {
                if (mo12690b instanceof Bitmap) {
                    aVar.mo17814a(interfaceC2404k.mo12688a(), new C3102b((Bitmap) mo12690b, interfaceC2404k.mo12691c() instanceof Bitmap ? (Bitmap) interfaceC2404k.mo12691c() : null, m17807a));
                } else {
                    aVar.mo17813a(0, "not bitmap or gif result!", null);
                }
            }
        }
        if (aVar != null) {
            aVar.mo17812a();
        }
    }

    /* renamed from: a */
    private int m17807a(InterfaceC2404k interfaceC2404k) {
        Object obj;
        Map<String, String> mo12692d = interfaceC2404k.mo12692d();
        if (mo12692d == null || (obj = mo12692d.get(CampaignEx.JSON_KEY_IMAGE_SIZE)) == null || !(obj instanceof Integer)) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }

    /* renamed from: a */
    protected void m17809a(int i2, String str, Throwable th, a aVar) {
        if (aVar != null) {
            aVar.mo17813a(i2, str, th);
        }
    }
}
