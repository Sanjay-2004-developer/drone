package com.bytedance.sdk.component.adexpress.dynamic.c;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.dynamic.c.a;
import com.bytedance.sdk.component.utils.l;
import com.ironsource.environment.n;
import java.util.Iterator;
import java.util.List;

/* compiled from: DynamicCanvas.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public com.bytedance.sdk.component.adexpress.dynamic.b.b f2729a;

    /* renamed from: b, reason: collision with root package name */
    protected com.bytedance.sdk.component.adexpress.dynamic.c.a f2730b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.dynamic.b.h f2731c;

    /* renamed from: d, reason: collision with root package name */
    private a f2732d;

    /* compiled from: DynamicCanvas.java */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        float f2733a;

        /* renamed from: b, reason: collision with root package name */
        float f2734b;

        /* renamed from: c, reason: collision with root package name */
        float f2735c;

        a() {
        }
    }

    public d(double d2, int i2, double d3, String str, m mVar) {
        this.f2730b = new com.bytedance.sdk.component.adexpress.dynamic.c.a(d2, i2, d3, str, mVar);
    }

    public void a(a aVar) {
        this.f2732d = aVar;
    }

    public void a() {
        this.f2730b.a();
    }

    public void a(com.bytedance.sdk.component.adexpress.dynamic.b.h hVar, float f2, float f3) {
        if (hVar != null) {
            this.f2731c = hVar;
        }
        com.bytedance.sdk.component.adexpress.dynamic.b.h hVar2 = this.f2731c;
        float h2 = hVar2.h();
        float i2 = hVar2.i();
        float f4 = TextUtils.equals(hVar2.j().e().z(), "fixed") ? i2 : 65536.0f;
        this.f2730b.a();
        this.f2730b.c(hVar2, h2, f4);
        a.c a2 = this.f2730b.a(hVar2);
        com.bytedance.sdk.component.adexpress.dynamic.b.b bVar = new com.bytedance.sdk.component.adexpress.dynamic.b.b();
        bVar.f2646a = f2;
        bVar.f2647b = f3;
        if (a2 != null) {
            h2 = a2.f2727a;
        }
        bVar.f2648c = h2;
        if (a2 != null) {
            i2 = a2.f2728b;
        }
        bVar.f2649d = i2;
        bVar.f2650e = n.y;
        bVar.f2654i = 1280.0f;
        bVar.f2651f = hVar2;
        bVar.f2651f.c(bVar.f2646a);
        bVar.f2651f.d(bVar.f2647b);
        bVar.f2651f.e(bVar.f2648c);
        bVar.f2651f.f(bVar.f2649d);
        com.bytedance.sdk.component.adexpress.dynamic.b.b a3 = a(bVar, 0.0f);
        this.f2729a = a3;
        a(a3);
    }

    public void a(com.bytedance.sdk.component.adexpress.dynamic.b.b bVar) {
        if (bVar == null) {
            return;
        }
        l.b("DynamicCanvas", "native parser: type = " + bVar.f2651f.j().b() + "; width = " + bVar.f2648c + "; height = " + bVar.f2649d + "; x = " + bVar.f2646a + "; y = " + bVar.f2647b);
        List<List<com.bytedance.sdk.component.adexpress.dynamic.b.b>> list = bVar.f2652g;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (List<com.bytedance.sdk.component.adexpress.dynamic.b.b> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.b.b> it = list2.iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0205  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.adexpress.dynamic.b.b a(com.bytedance.sdk.component.adexpress.dynamic.b.b r37, float r38) {
        /*
            Method dump skipped, instructions count: 1013
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.c.d.a(com.bytedance.sdk.component.adexpress.dynamic.b.b, float):com.bytedance.sdk.component.adexpress.dynamic.b.b");
    }

    private com.bytedance.sdk.component.adexpress.dynamic.b.i a(com.bytedance.sdk.component.adexpress.dynamic.b.f fVar, a.c cVar, a.c cVar2) {
        float aj = fVar.aj();
        float al = fVar.al();
        float ak = fVar.ak();
        float am = fVar.am();
        boolean aa = fVar.aa();
        boolean ab = fVar.ab();
        boolean ac = fVar.ac();
        boolean ad = fVar.ad();
        if (!aa) {
            if (ab) {
                aj = ((this.f2732d.f2733a != 0.0f ? this.f2732d.f2733a : cVar.f2727a) - ak) - cVar2.f2727a;
            } else {
                aj = 0.0f;
            }
        }
        if (!ac) {
            if (ad) {
                al = ((this.f2732d.f2734b != 0.0f ? this.f2732d.f2734b : cVar.f2728b) - am) - cVar2.f2728b;
            } else {
                al = 0.0f;
            }
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.b.i(aj, al);
    }

    private com.bytedance.sdk.component.adexpress.dynamic.b.i a(com.bytedance.sdk.component.adexpress.dynamic.b.b bVar, com.bytedance.sdk.component.adexpress.dynamic.b.f fVar, float f2, float f3) {
        float f4;
        float f5;
        float f6 = bVar.f2646a;
        float f7 = bVar.f2647b;
        float aj = fVar.aj();
        float al = fVar.al();
        float ak = fVar.ak();
        float am = fVar.am();
        boolean aa = fVar.aa();
        boolean ab = fVar.ab();
        boolean ac = fVar.ac();
        boolean ad = fVar.ad();
        String Z = fVar.Z();
        float f8 = bVar.f2648c;
        float f9 = bVar.f2649d;
        if (TextUtils.equals(Z, "0")) {
            if (aa) {
                f6 = bVar.f2646a + aj;
            } else if (ab) {
                f6 = ((bVar.f2646a + f8) - ak) - f2;
            }
            if (ac) {
                f5 = bVar.f2647b;
                f7 = f5 + al;
            } else if (ad) {
                f4 = bVar.f2647b;
                f7 = ((f4 + f9) - am) - f3;
            }
        } else if (TextUtils.equals(Z, "1")) {
            f6 = bVar.f2646a + ((f8 - f2) / 2.0f);
            if (ac) {
                f5 = bVar.f2647b;
                f7 = f5 + al;
            } else if (ad) {
                f4 = bVar.f2647b;
                f7 = ((f4 + f9) - am) - f3;
            }
        } else if (TextUtils.equals(Z, "2")) {
            f7 = bVar.f2647b + ((f9 - f3) / 2.0f);
            if (aa) {
                f6 = bVar.f2646a + aj;
            } else if (ab) {
                f6 = ((bVar.f2646a + f8) - ak) - f2;
            }
        } else if (TextUtils.equals(Z, "3")) {
            f6 = bVar.f2646a + ((f8 - f2) / 2.0f);
            f7 = bVar.f2647b + ((f9 - f3) / 2.0f);
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.b.i(f6, f7);
    }
}
