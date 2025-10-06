package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.e.a;
import com.bytedance.sdk.component.d.h;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.s;
import com.bytedance.sdk.openadsdk.core.model.v;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.j;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TTAppOpenAdCacheManager.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static volatile f f5143a;

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.a.b f5144b;

    /* renamed from: c, reason: collision with root package name */
    private final p<com.bytedance.sdk.openadsdk.b.a> f5145c;

    /* renamed from: d, reason: collision with root package name */
    private final Context f5146d;

    /* renamed from: e, reason: collision with root package name */
    private final Map<String, AtomicInteger> f5147e = new ConcurrentHashMap();

    /* compiled from: TTAppOpenAdCacheManager.java */
    public interface b {
        void a();

        void a(com.bytedance.sdk.openadsdk.k.a.b bVar);
    }

    /* compiled from: TTAppOpenAdCacheManager.java */
    interface c {
        void a();

        void a(int i2, String str);
    }

    /* compiled from: TTAppOpenAdCacheManager.java */
    public interface d {
        void a();

        void a(Bitmap bitmap);
    }

    private f(Context context) {
        if (context != null) {
            this.f5146d = context.getApplicationContext();
        } else {
            this.f5146d = o.a();
        }
        this.f5144b = new com.bytedance.sdk.openadsdk.a.b(10, 8, true);
        this.f5145c = o.c();
    }

    public static f a(Context context) {
        if (f5143a == null) {
            synchronized (f.class) {
                if (f5143a == null) {
                    f5143a = new f(context);
                }
            }
        }
        return f5143a;
    }

    public static void a(q qVar, d dVar) {
        a(qVar, dVar, 0);
    }

    public static void a(q qVar, final d dVar, final int i2) {
        String j2 = qVar.K().j();
        if (TextUtils.isEmpty(j2)) {
            return;
        }
        com.bytedance.sdk.openadsdk.f.d.a(j2).a(qVar.K().c()).b(qVar.K().b()).d(ad.d(o.a())).c(ad.c(o.a())).a(u.BITMAP).a(new h() { // from class: com.bytedance.sdk.openadsdk.component.f.2
            @Override // com.bytedance.sdk.component.d.h
            public Bitmap a(Bitmap bitmap) {
                return i2 <= 0 ? bitmap : com.bytedance.sdk.component.adexpress.c.a.a(o.a(), bitmap, i2);
            }
        }).a(new com.bytedance.sdk.openadsdk.f.b(qVar, j2, new com.bytedance.sdk.component.d.o<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.component.f.1
            @Override // com.bytedance.sdk.component.d.o
            public void a(k<Bitmap> kVar) {
                if (kVar != null && kVar.b() != null && kVar.c() != null) {
                    d dVar2 = d.this;
                    if (dVar2 != null) {
                        dVar2.a(kVar.b());
                        return;
                    }
                    return;
                }
                d dVar3 = d.this;
                if (dVar3 != null) {
                    dVar3.a();
                }
            }

            @Override // com.bytedance.sdk.component.d.o
            public void a(int i3, String str, Throwable th) {
                d dVar2 = d.this;
                if (dVar2 != null) {
                    dVar2.a();
                }
            }
        }));
    }

    public void a(final AdSlot adSlot) {
        if (adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        AtomicInteger atomicInteger = this.f5147e.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        }
        l.a("TTAppOpenAdCacheManager", "local Requesting:", atomicInteger);
        int c2 = atomicInteger.get() + c(adSlot);
        if (c2 >= 1) {
            l.a("TTAppOpenAdCacheManager", Integer.valueOf(c2), ",The number of preloads exceeds the limit ", 1);
            return;
        }
        atomicInteger.incrementAndGet();
        this.f5147e.put(adSlot.getCodeId(), atomicInteger);
        final v vVar = new v();
        vVar.a(ab.a());
        s sVar = new s();
        sVar.f6433h = vVar;
        sVar.f6429d = 2;
        sVar.f6431f = 2;
        this.f5145c.a(adSlot, sVar, 3, new p.a() { // from class: com.bytedance.sdk.openadsdk.component.f.3
            @Override // com.bytedance.sdk.openadsdk.core.p.a
            public void a(int i2, String str) {
                l.b("TTAppOpenAdCacheManager", "cache Load App OpenAd From Network fail");
                f.this.b(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.core.p.a
            public void a(com.bytedance.sdk.openadsdk.core.model.a aVar, com.bytedance.sdk.openadsdk.core.model.b bVar) {
                l.b("TTAppOpenAdCacheManager", "cache Load App Open Ad From Network success");
                if (aVar == null || aVar.c() == null || aVar.c().size() == 0) {
                    l.b("TTAppOpenAdCacheManager", "material is null");
                    bVar.a(-3);
                    com.bytedance.sdk.openadsdk.core.model.b.a(bVar);
                    return;
                }
                q qVar = aVar.c().get(0);
                if (qVar != null && qVar.br()) {
                    com.bytedance.sdk.openadsdk.component.e.a aVar2 = new com.bytedance.sdk.openadsdk.component.e.a(qVar.aZ(), qVar);
                    f.this.a(aVar2);
                    com.bytedance.sdk.openadsdk.component.d.a.a(aVar2.b(), 1, vVar);
                    f.this.b(adSlot);
                    return;
                }
                if (q.c(qVar)) {
                    f.this.a(qVar, adSlot, vVar);
                } else {
                    f.this.b(qVar, adSlot, vVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(AdSlot adSlot) {
        AtomicInteger atomicInteger = this.f5147e.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        } else {
            atomicInteger.decrementAndGet();
        }
        this.f5147e.put(adSlot.getCodeId(), atomicInteger);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final q qVar, final AdSlot adSlot, final v vVar) {
        final int aZ = qVar.aZ();
        a(qVar, adSlot, vVar, new c() { // from class: com.bytedance.sdk.openadsdk.component.f.4
            @Override // com.bytedance.sdk.openadsdk.component.f.c
            public void a() {
                com.bytedance.sdk.openadsdk.component.e.a aVar = new com.bytedance.sdk.openadsdk.component.e.a(aZ, qVar);
                f.this.a(aVar);
                com.bytedance.sdk.openadsdk.component.d.a.a(aVar.b(), 1, vVar);
                f.this.b(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.f.c
            public void a(int i2, String str) {
                f.this.b(adSlot);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final q qVar, final AdSlot adSlot, final v vVar) {
        final int aZ = qVar.aZ();
        a(qVar, vVar, new b() { // from class: com.bytedance.sdk.openadsdk.component.f.5
            @Override // com.bytedance.sdk.openadsdk.component.f.b
            public void a(com.bytedance.sdk.openadsdk.k.a.b bVar) {
                com.bytedance.sdk.openadsdk.component.e.a aVar = new com.bytedance.sdk.openadsdk.component.e.a(aZ, qVar);
                f.this.a(aVar);
                com.bytedance.sdk.openadsdk.component.d.a.a(aVar.b(), 1, vVar);
                f.this.b(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.f.b
            public void a() {
                f.this.b(adSlot);
            }
        });
    }

    public void a(final q qVar, AdSlot adSlot, final v vVar, final c cVar) {
        final ab a2 = ab.a();
        final int aZ = qVar.aZ();
        com.bykv.vk.openvk.component.video.api.c.b K = qVar.K();
        String k2 = K.k();
        String n2 = K.n();
        if (TextUtils.isEmpty(n2)) {
            n2 = com.bytedance.sdk.component.utils.e.a(k2);
        }
        final File a3 = com.bytedance.sdk.openadsdk.component.g.a.a(n2);
        if (a3.exists()) {
            l.b("TTAppOpenAdCacheManager", "The video cache exists locally, use the cache directly");
            com.bytedance.sdk.openadsdk.component.g.a.a(a3);
            a(aZ);
            long c2 = a2.c();
            if (vVar != null) {
                vVar.a(c2);
                vVar.a(1);
            }
            cVar.a();
            a(qVar, (d) null);
            return;
        }
        if (o.d().y(String.valueOf(aZ)) && !com.bytedance.sdk.component.utils.o.d(o.a())) {
            cVar.a(100, "OnlyWifi");
            return;
        }
        com.bytedance.sdk.openadsdk.core.video.a.b a4 = q.a(a3.getParent(), qVar);
        a4.a("material_meta", qVar);
        a4.a("ad_slot", adSlot);
        com.bytedance.sdk.openadsdk.core.video.d.a.a(a4, new a.InterfaceC0099a() { // from class: com.bytedance.sdk.openadsdk.component.f.6
            @Override // com.bykv.vk.openvk.component.video.api.e.a.InterfaceC0099a
            public void b(com.bykv.vk.openvk.component.video.api.c.c cVar2, int i2) {
            }

            @Override // com.bykv.vk.openvk.component.video.api.e.a.InterfaceC0099a
            public void a(com.bykv.vk.openvk.component.video.api.c.c cVar2, int i2) {
                l.b("TTAppOpenAdCacheManager", "Video file caching success");
                f.this.a(aZ);
                long c3 = a2.c();
                com.bytedance.sdk.openadsdk.component.d.a.b(qVar, c3, true);
                v vVar2 = vVar;
                if (vVar2 != null) {
                    vVar2.a(c3);
                    vVar.a(2);
                }
                cVar.a();
                f.a(qVar, (d) null);
            }

            @Override // com.bykv.vk.openvk.component.video.api.e.a.InterfaceC0099a
            public void a(com.bykv.vk.openvk.component.video.api.c.c cVar2, int i2, String str) {
                l.b("TTAppOpenAdCacheManager", "Video file caching failed");
                long c3 = a2.c();
                com.bytedance.sdk.openadsdk.component.d.a.b(qVar, c3, false);
                v vVar2 = vVar;
                if (vVar2 != null) {
                    vVar2.a(c3);
                }
                cVar.a(i2, str);
                try {
                    if (a3.exists() && a3.isFile()) {
                        com.bytedance.sdk.component.utils.f.c(a3);
                    }
                } catch (Throwable unused) {
                }
            }
        });
        if (Build.VERSION.SDK_INT < 23) {
            a(new File(com.bykv.vk.openvk.component.video.api.c.a().getCacheDir(), "proxy_cache"));
            a(aZ);
            long c3 = a2.c();
            com.bytedance.sdk.openadsdk.component.d.a.b(qVar, c3, true);
            if (vVar != null) {
                vVar.a(c3);
                vVar.a(2);
            }
            cVar.a();
            a(qVar, (d) null);
        }
    }

    public void a(final q qVar, final v vVar, final b bVar) {
        final ab a2 = ab.a();
        final int aZ = qVar.aZ();
        n nVar = qVar.Q().get(0);
        String g2 = nVar.g();
        String a3 = nVar.a();
        int b2 = nVar.b();
        int c2 = nVar.c();
        File b3 = com.bytedance.sdk.openadsdk.component.g.a.b(TextUtils.isEmpty(g2) ? com.bytedance.sdk.component.utils.e.a(a3) : g2);
        if (a(a3, g2)) {
            l.b("TTAppOpenAdCacheManager", "The image cache exists locally, directly use the cache");
            c(aZ);
            long c3 = a2.c();
            if (vVar != null) {
                vVar.a(c3);
                vVar.a(1);
            }
            bVar.a(null);
            return;
        }
        j.a(new com.bytedance.sdk.openadsdk.k.a(a3, nVar.g()), b2, c2, new j.a() { // from class: com.bytedance.sdk.openadsdk.component.f.7
            @Override // com.bytedance.sdk.openadsdk.utils.j.a
            public void a(com.bytedance.sdk.openadsdk.k.a.b bVar2) {
                if (bVar2.d()) {
                    l.b("TTAppOpenAdCacheManager", "Image loaded successfully");
                    f.this.c(aZ);
                    long c4 = a2.c();
                    com.bytedance.sdk.openadsdk.component.d.a.a(qVar, c4, true);
                    v vVar2 = vVar;
                    if (vVar2 != null) {
                        vVar2.a(c4);
                        vVar.a(2);
                    }
                    bVar.a(bVar2);
                    return;
                }
                com.bytedance.sdk.openadsdk.component.d.a.a(qVar, a2.c(), false);
                bVar.a();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.j.a
            public void a() {
                l.b("TTAppOpenAdCacheManager", "Image loading failed");
                com.bytedance.sdk.openadsdk.component.d.a.a(qVar, a2.c(), false);
                bVar.a();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.j.a
            public void b() {
                l.b("TTAppOpenAdCacheManager", "Image caching success");
            }
        }, b3.getParent());
    }

    public void a(int i2) {
        com.bytedance.sdk.openadsdk.multipro.d.d.a("tt_openad", "video_has_cached" + i2, (Boolean) true);
    }

    public boolean b(int i2) {
        return com.bytedance.sdk.openadsdk.multipro.d.d.a("tt_openad", "video_has_cached" + i2, false);
    }

    public void c(int i2) {
        com.bytedance.sdk.openadsdk.multipro.d.d.a("tt_openad", "image_has_cached" + i2, (Boolean) true);
    }

    public boolean d(int i2) {
        return com.bytedance.sdk.openadsdk.multipro.d.d.a("tt_openad", "image_has_cached" + i2, false);
    }

    public void a(com.bytedance.sdk.openadsdk.component.e.a aVar) {
        if (aVar.b() != null) {
            com.bytedance.sdk.openadsdk.multipro.d.d.a("tt_openad", "material_expiration_time" + aVar.a(), Long.valueOf(aVar.b().ag()));
            b(aVar);
        }
    }

    public q e(int i2) {
        long a2 = com.bytedance.sdk.openadsdk.multipro.d.d.a("tt_openad", "material_expiration_time" + i2, -1L);
        q f2 = f(i2);
        if (System.currentTimeMillis() / 1000 < a2 && f2 != null) {
            return f2;
        }
        if (f2 == null && a2 == -1) {
            return null;
        }
        g(i2);
        if (f2 == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.component.d.a.a(f2);
        return null;
    }

    public q f(int i2) {
        String str;
        String b2 = com.bytedance.sdk.openadsdk.multipro.d.d.b("tt_openad_materialMeta", "material" + i2, null);
        if (!TextUtils.isEmpty(b2)) {
            try {
                str = com.bytedance.sdk.component.utils.a.c(new JSONObject(b2).optString("message"));
            } catch (JSONException e2) {
                l.e("TTAppOpenAdCacheManager", e2.getMessage());
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    q a2 = com.bytedance.sdk.openadsdk.core.b.a(new JSONObject(str));
                    if (a2 != null) {
                        return a2;
                    }
                } catch (JSONException e3) {
                    l.e("TTAppOpenAdCacheManager", e3.getMessage());
                }
            }
        }
        return null;
    }

    private void b(com.bytedance.sdk.openadsdk.component.e.a aVar) {
        aa.a(new a(aVar), 5);
    }

    public String a(q qVar) {
        if (qVar != null && qVar.K() != null && !TextUtils.isEmpty(qVar.K().k())) {
            String k2 = qVar.K().k();
            String n2 = qVar.K().n();
            if (TextUtils.isEmpty(n2)) {
                n2 = com.bytedance.sdk.component.utils.e.a(k2);
            }
            File a2 = com.bytedance.sdk.openadsdk.component.g.a.a(n2);
            if (a2.exists() && a2.isFile()) {
                return a2.getAbsolutePath();
            }
        }
        return null;
    }

    public boolean b(q qVar) {
        if (qVar == null || qVar.Q() == null || qVar.Q().size() == 0 || TextUtils.isEmpty(qVar.Q().get(0).a())) {
            return false;
        }
        n nVar = qVar.Q().get(0);
        return a(nVar.a(), nVar.g());
    }

    public boolean a(String str, String str2) {
        boolean z;
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = com.bytedance.sdk.component.utils.e.a(str);
            }
            File b2 = com.bytedance.sdk.openadsdk.component.g.a.b(str2);
            InputStream a2 = com.bytedance.sdk.openadsdk.f.d.a(str, str2);
            if (a2 != null) {
                try {
                    a2.close();
                } catch (IOException e2) {
                    l.e("TTAppOpenAdCacheManager", e2.getMessage());
                }
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (com.bytedance.sdk.openadsdk.f.d.a(str, str2, b2.getParent())) {
                    return true;
                }
                if (new File(b2.getPath() + ".0").exists()) {
                    return true;
                }
            }
            return z;
        } catch (Exception e3) {
            l.e("TTAppOpenAdCacheManager", e3.getMessage());
            return false;
        }
    }

    public void a(File file) {
        try {
            this.f5144b.a(file);
        } catch (IOException e2) {
            l.c("TTAppOpenAdCacheManager", "trimFileCache fail", e2);
        }
    }

    public void g(int i2) {
        com.bytedance.sdk.openadsdk.multipro.d.d.a("tt_openad_materialMeta", "material" + i2);
        com.bytedance.sdk.openadsdk.multipro.d.d.a("tt_openad", "material_expiration_time" + i2);
        com.bytedance.sdk.openadsdk.multipro.d.d.a("tt_openad", "video_has_cached" + i2);
        com.bytedance.sdk.openadsdk.multipro.d.d.a("tt_openad", "image_has_cached" + i2);
    }

    public void a() {
        File[] listFiles;
        try {
            com.bytedance.sdk.openadsdk.multipro.d.d.a("tt_openad_materialMeta");
            com.bytedance.sdk.openadsdk.multipro.d.d.a("tt_openad");
        } catch (Throwable unused) {
        }
        try {
            File cacheDir = this.f5146d.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (listFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.f.8
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    if (file == null) {
                        return false;
                    }
                    String name = file.getName();
                    return name.contains("openad_image_cache") || name.contains("openad_video_cache");
                }
            })) == null) {
                return;
            }
            for (File file : listFiles) {
                try {
                    com.bytedance.sdk.component.utils.f.c(file);
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
        }
    }

    public String b() {
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return name + "/openad_image_cache/";
        }
        return name + "//openad_image_cache/";
    }

    private int c(AdSlot adSlot) {
        long a2 = com.bytedance.sdk.openadsdk.multipro.d.d.a("tt_openad", "material_expiration_time" + adSlot.getCodeId(), -1L);
        Object[] objArr = new Object[2];
        objArr[0] = "local cache number : ";
        objArr[1] = Integer.valueOf(a2 == -1 ? 0 : 1);
        l.a("TTAppOpenAdCacheManager", objArr);
        return a2 == -1 ? 0 : 1;
    }

    /* compiled from: TTAppOpenAdCacheManager.java */
    private class a extends com.bytedance.sdk.component.g.h {

        /* renamed from: b, reason: collision with root package name */
        private final com.bytedance.sdk.openadsdk.component.e.a f5178b;

        public a(com.bytedance.sdk.openadsdk.component.e.a aVar) {
            super("App Open Ad Write Cache");
            this.f5178b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.bytedance.sdk.openadsdk.multipro.d.d.a("tt_openad_materialMeta", "material" + this.f5178b.a(), com.bytedance.sdk.component.utils.a.a(this.f5178b.b().ao()).toString());
            } catch (Throwable unused) {
            }
        }
    }
}
