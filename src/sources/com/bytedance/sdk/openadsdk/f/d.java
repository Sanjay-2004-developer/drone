package com.bytedance.sdk.openadsdk.f;

import android.content.Context;
import com.bytedance.sdk.component.b.a.f;
import com.bytedance.sdk.component.b.a.k;
import com.bytedance.sdk.component.b.a.m;
import com.bytedance.sdk.component.d.c.e;
import com.bytedance.sdk.component.d.j;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.z;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ImageLoaderWrapper.java */
/* loaded from: classes2.dex */
public class d {
    public static j a(String str) {
        return a.b(str);
    }

    public static j a(n nVar) {
        return a.b(nVar);
    }

    public static InputStream a(String str, String str2) {
        return a.b(str, str2);
    }

    public static boolean a(String str, String str2, String str3) {
        return a.b(str, str2, str3);
    }

    public static com.bytedance.sdk.component.d.n a() {
        return a.f7279a;
    }

    /* compiled from: ImageLoaderWrapper.java */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final com.bytedance.sdk.component.d.n f7279a = a(o.a());

        private static com.bytedance.sdk.component.d.n a(Context context) {
            return com.bytedance.sdk.component.d.c.b.a(context, new e.a().a(new com.bytedance.sdk.component.d.c.a.a(Math.max(Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 83886080), 10485760), 41943040L, new File(CacheDirFactory.getImageCacheDir()))).a(aa.b()).a(new com.bytedance.sdk.component.d.d() { // from class: com.bytedance.sdk.openadsdk.f.d.a.1
                @Override // com.bytedance.sdk.component.d.d
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public com.bytedance.sdk.component.d.b.d a(com.bytedance.sdk.component.d.e eVar) {
                    k e2 = com.bytedance.sdk.openadsdk.k.c.a().b().e();
                    m b2 = new m.a().a(eVar.a()).a().b();
                    com.bytedance.sdk.component.b.a.o oVar = null;
                    com.bytedance.sdk.component.d.b.e eVar2 = eVar.c() ? new com.bytedance.sdk.component.d.b.e() : null;
                    if (eVar2 != null) {
                        eVar2.a(System.currentTimeMillis());
                    }
                    try {
                        oVar = e2.a(b2).a();
                        if (eVar2 != null) {
                            eVar2.b(System.currentTimeMillis());
                        }
                        Map<String, String> a2 = a(eVar, oVar);
                        byte[] d2 = oVar.f().d();
                        if (eVar2 != null) {
                            eVar2.c(System.currentTimeMillis());
                        }
                        com.bytedance.sdk.component.d.b.d dVar = new com.bytedance.sdk.component.d.b.d(oVar.c(), d2, "", a2);
                        dVar.a(eVar2);
                        return dVar;
                    } catch (Throwable th) {
                        try {
                            return a(eVar2, th);
                        } finally {
                            com.bytedance.sdk.component.d.c.c.b.a(oVar);
                        }
                    }
                }

                private Map<String, String> a(com.bytedance.sdk.component.d.e eVar, com.bytedance.sdk.component.b.a.o oVar) {
                    if (!eVar.b()) {
                        return null;
                    }
                    f g2 = oVar.g();
                    HashMap hashMap = new HashMap();
                    int a2 = g2.a();
                    for (int i2 = 0; i2 < a2; i2++) {
                        String a3 = g2.a(i2);
                        String b2 = g2.b(i2);
                        if (a3 != null) {
                            hashMap.put(a3, b2);
                        }
                    }
                    return hashMap;
                }

                private com.bytedance.sdk.component.d.b.d a(com.bytedance.sdk.component.d.b.e eVar, Throwable th) {
                    l.d("ImageLoaderWrapper", th.getMessage());
                    if (eVar != null) {
                        eVar.c(System.currentTimeMillis());
                    }
                    com.bytedance.sdk.component.d.b.d dVar = new com.bytedance.sdk.component.d.b.d(98765, th, "net failed");
                    dVar.a(eVar);
                    return dVar;
                }
            }).a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static j b(String str) {
            return a(f7279a.a(str).d(ad.d(o.a())).c(ad.c(o.a())));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static j b(n nVar) {
            return a(f7279a.a(nVar.a()).a(nVar.b()).b(nVar.c()).d(ad.d(o.a())).c(ad.c(o.a())).a(nVar.g()));
        }

        private static j a(j jVar) {
            return z.a() ? jVar.a(new e()) : jVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static InputStream b(String str, String str2) {
            return f7279a.a(str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean b(String str, String str2, String str3) {
            return f7279a.a(str, str2, str3);
        }
    }
}
