package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.api.C1924c;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1926b;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p125e.InterfaceC1931a;
import com.bytedance.sdk.component.adexpress.p165c.C2166a;
import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.p179d.InterfaceC2401h;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2517a;
import com.bytedance.sdk.component.utils.C2521e;
import com.bytedance.sdk.component.utils.C2522f;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.p232d.C2771a;
import com.bytedance.sdk.openadsdk.component.p233e.C2773a;
import com.bytedance.sdk.openadsdk.component.p235g.C2779a;
import com.bytedance.sdk.openadsdk.core.C2855b;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.InterfaceC2986p;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;
import com.bytedance.sdk.openadsdk.core.model.C2929b;
import com.bytedance.sdk.openadsdk.core.model.C2941n;
import com.bytedance.sdk.openadsdk.core.model.C2946s;
import com.bytedance.sdk.openadsdk.core.model.C2949v;
import com.bytedance.sdk.openadsdk.core.video.p252a.C3010b;
import com.bytedance.sdk.openadsdk.core.video.p255d.C3018a;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.p277d.C3144d;
import com.bytedance.sdk.openadsdk.p216a.C2564b;
import com.bytedance.sdk.openadsdk.p221b.C2686a;
import com.bytedance.sdk.openadsdk.p259f.C3065b;
import com.bytedance.sdk.openadsdk.p259f.C3067d;
import com.bytedance.sdk.openadsdk.p268k.C3100a;
import com.bytedance.sdk.openadsdk.p268k.p269a.C3102b;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3163ab;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3175j;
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
/* renamed from: com.bytedance.sdk.openadsdk.component.f */
/* loaded from: classes2.dex */
public class C2775f {

    /* renamed from: a */
    private static volatile C2775f f9996a;

    /* renamed from: b */
    private final C2564b f9997b;

    /* renamed from: c */
    private final InterfaceC2986p<C2686a> f9998c;

    /* renamed from: d */
    private final Context f9999d;

    /* renamed from: e */
    private final Map<String, AtomicInteger> f10000e = new ConcurrentHashMap();

    /* compiled from: TTAppOpenAdCacheManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.f$b */
    public interface b {
        /* renamed from: a */
        void mo14658a();

        /* renamed from: a */
        void mo14659a(C3102b c3102b);
    }

    /* compiled from: TTAppOpenAdCacheManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.f$c */
    interface c {
        /* renamed from: a */
        void mo14656a();

        /* renamed from: a */
        void mo14657a(int i2, String str);
    }

    /* compiled from: TTAppOpenAdCacheManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.f$d */
    public interface d {
        /* renamed from: a */
        void mo14602a();

        /* renamed from: a */
        void mo14603a(Bitmap bitmap);
    }

    private C2775f(Context context) {
        if (context != null) {
            this.f9999d = context.getApplicationContext();
        } else {
            this.f9999d = C2985o.m16723a();
        }
        this.f9997b = new C2564b(10, 8, true);
        this.f9998c = C2985o.m16726c();
    }

    /* renamed from: a */
    public static C2775f m14628a(Context context) {
        if (f9996a == null) {
            synchronized (C2775f.class) {
                if (f9996a == null) {
                    f9996a = new C2775f(context);
                }
            }
        }
        return f9996a;
    }

    /* renamed from: a */
    public static void m14632a(AbstractC2944q abstractC2944q, d dVar) {
        m14633a(abstractC2944q, dVar, 0);
    }

    /* renamed from: a */
    public static void m14633a(AbstractC2944q abstractC2944q, final d dVar, final int i2) {
        String m10563j = abstractC2944q.mo16236K().m10563j();
        if (TextUtils.isEmpty(m10563j)) {
            return;
        }
        C3067d.m17704a(m10563j).mo12670a(abstractC2944q.mo16236K().m10545c()).mo12678b(abstractC2944q.mo16236K().m10542b()).mo12682d(C3165ad.m18387d(C2985o.m16723a())).mo12680c(C3165ad.m18382c(C2985o.m16723a())).mo12675a(EnumC2414u.BITMAP).mo12673a(new InterfaceC2401h() { // from class: com.bytedance.sdk.openadsdk.component.f.2
            @Override // com.bytedance.sdk.component.p179d.InterfaceC2401h
            /* renamed from: a */
            public Bitmap mo12077a(Bitmap bitmap) {
                return i2 <= 0 ? bitmap : C2166a.m11553a(C2985o.m16723a(), bitmap, i2);
            }
        }).mo12668a(new C3065b(abstractC2944q, m10563j, new InterfaceC2408o<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.component.f.1
            @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
            /* renamed from: a */
            public void mo12076a(InterfaceC2404k<Bitmap> interfaceC2404k) {
                if (interfaceC2404k != null && interfaceC2404k.mo12690b() != null && interfaceC2404k.mo12691c() != null) {
                    d dVar2 = d.this;
                    if (dVar2 != null) {
                        dVar2.mo14603a(interfaceC2404k.mo12690b());
                        return;
                    }
                    return;
                }
                d dVar3 = d.this;
                if (dVar3 != null) {
                    dVar3.mo14602a();
                }
            }

            @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
            /* renamed from: a */
            public void mo12075a(int i3, String str, Throwable th) {
                d dVar2 = d.this;
                if (dVar2 != null) {
                    dVar2.mo14602a();
                }
            }
        }));
    }

    /* renamed from: a */
    public void m14642a(final AdSlot adSlot) {
        if (adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        AtomicInteger atomicInteger = this.f10000e.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        }
        C2528l.m13473a("TTAppOpenAdCacheManager", "local Requesting:", atomicInteger);
        int m14638c = atomicInteger.get() + m14638c(adSlot);
        if (m14638c >= 1) {
            C2528l.m13473a("TTAppOpenAdCacheManager", Integer.valueOf(m14638c), ",The number of preloads exceeds the limit ", 1);
            return;
        }
        atomicInteger.incrementAndGet();
        this.f10000e.put(adSlot.getCodeId(), atomicInteger);
        final C2949v c2949v = new C2949v();
        c2949v.m16491a(C3163ab.m18265a());
        C2946s c2946s = new C2946s();
        c2946s.f11419h = c2949v;
        c2946s.f11415d = 2;
        c2946s.f11417f = 2;
        this.f9998c.mo16734a(adSlot, c2946s, 3, new InterfaceC2986p.a() { // from class: com.bytedance.sdk.openadsdk.component.f.3
            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p.a
            /* renamed from: a */
            public void mo14582a(int i2, String str) {
                C2528l.m13477b("TTAppOpenAdCacheManager", "cache Load App OpenAd From Network fail");
                C2775f.this.m14634b(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p.a
            /* renamed from: a */
            public void mo14583a(C2928a c2928a, C2929b c2929b) {
                C2528l.m13477b("TTAppOpenAdCacheManager", "cache Load App Open Ad From Network success");
                if (c2928a == null || c2928a.m15986c() == null || c2928a.m15986c().size() == 0) {
                    C2528l.m13477b("TTAppOpenAdCacheManager", "material is null");
                    c2929b.m16003a(-3);
                    C2929b.m16001a(c2929b);
                    return;
                }
                AbstractC2944q abstractC2944q = c2928a.m15986c().get(0);
                if (abstractC2944q != null && abstractC2944q.mo16351br()) {
                    C2773a c2773a = new C2773a(abstractC2944q.mo16300aZ(), abstractC2944q);
                    C2775f.this.m14643a(c2773a);
                    C2771a.m14612a(c2773a.m14620b(), 1, c2949v);
                    C2775f.this.m14634b(adSlot);
                    return;
                }
                if (AbstractC2944q.m16212c(abstractC2944q)) {
                    C2775f.this.m14631a(abstractC2944q, adSlot, c2949v);
                } else {
                    C2775f.this.m14637b(abstractC2944q, adSlot, c2949v);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m14634b(AdSlot adSlot) {
        AtomicInteger atomicInteger = this.f10000e.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        } else {
            atomicInteger.decrementAndGet();
        }
        this.f10000e.put(adSlot.getCodeId(), atomicInteger);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14631a(final AbstractC2944q abstractC2944q, final AdSlot adSlot, final C2949v c2949v) {
        final int mo16300aZ = abstractC2944q.mo16300aZ();
        m14644a(abstractC2944q, adSlot, c2949v, new c() { // from class: com.bytedance.sdk.openadsdk.component.f.4
            @Override // com.bytedance.sdk.openadsdk.component.C2775f.c
            /* renamed from: a */
            public void mo14656a() {
                C2773a c2773a = new C2773a(mo16300aZ, abstractC2944q);
                C2775f.this.m14643a(c2773a);
                C2771a.m14612a(c2773a.m14620b(), 1, c2949v);
                C2775f.this.m14634b(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.C2775f.c
            /* renamed from: a */
            public void mo14657a(int i2, String str) {
                C2775f.this.m14634b(adSlot);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m14637b(final AbstractC2944q abstractC2944q, final AdSlot adSlot, final C2949v c2949v) {
        final int mo16300aZ = abstractC2944q.mo16300aZ();
        m14645a(abstractC2944q, c2949v, new b() { // from class: com.bytedance.sdk.openadsdk.component.f.5
            @Override // com.bytedance.sdk.openadsdk.component.C2775f.b
            /* renamed from: a */
            public void mo14659a(C3102b c3102b) {
                C2773a c2773a = new C2773a(mo16300aZ, abstractC2944q);
                C2775f.this.m14643a(c2773a);
                C2771a.m14612a(c2773a.m14620b(), 1, c2949v);
                C2775f.this.m14634b(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.C2775f.b
            /* renamed from: a */
            public void mo14658a() {
                C2775f.this.m14634b(adSlot);
            }
        });
    }

    /* renamed from: a */
    public void m14644a(final AbstractC2944q abstractC2944q, AdSlot adSlot, final C2949v c2949v, final c cVar) {
        final C3163ab m18265a = C3163ab.m18265a();
        final int mo16300aZ = abstractC2944q.mo16300aZ();
        C1926b mo16236K = abstractC2944q.mo16236K();
        String m10565k = mo16236K.m10565k();
        String m10568n = mo16236K.m10568n();
        if (TextUtils.isEmpty(m10568n)) {
            m10568n = C2521e.m13443a(m10565k);
        }
        final File m14689a = C2779a.m14689a(m10568n);
        if (m14689a.exists()) {
            C2528l.m13477b("TTAppOpenAdCacheManager", "The video cache exists locally, use the cache directly");
            C2779a.m14692a(m14689a);
            m14641a(mo16300aZ);
            long m18268c = m18265a.m18268c();
            if (c2949v != null) {
                c2949v.m16490a(m18268c);
                c2949v.m16489a(1);
            }
            cVar.mo14656a();
            m14632a(abstractC2944q, (d) null);
            return;
        }
        if (C2985o.m16727d().mo16926y(String.valueOf(mo16300aZ)) && !C2531o.m13510d(C2985o.m16723a())) {
            cVar.mo14657a(100, "OnlyWifi");
            return;
        }
        C3010b m16205a = AbstractC2944q.m16205a(m14689a.getParent(), abstractC2944q);
        m16205a.m10582a("material_meta", abstractC2944q);
        m16205a.m10582a("ad_slot", adSlot);
        C3018a.m17178a(m16205a, new InterfaceC1931a.a() { // from class: com.bytedance.sdk.openadsdk.component.f.6
            @Override // com.bykv.p106vk.openvk.component.video.api.p125e.InterfaceC1931a.a
            /* renamed from: b */
            public void mo10681b(C1927c c1927c, int i2) {
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.p125e.InterfaceC1931a.a
            /* renamed from: a */
            public void mo10679a(C1927c c1927c, int i2) {
                C2528l.m13477b("TTAppOpenAdCacheManager", "Video file caching success");
                C2775f.this.m14641a(mo16300aZ);
                long m18268c2 = m18265a.m18268c();
                C2771a.m14618b(abstractC2944q, m18268c2, true);
                C2949v c2949v2 = c2949v;
                if (c2949v2 != null) {
                    c2949v2.m16490a(m18268c2);
                    c2949v.m16489a(2);
                }
                cVar.mo14656a();
                C2775f.m14632a(abstractC2944q, (d) null);
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.p125e.InterfaceC1931a.a
            /* renamed from: a */
            public void mo10680a(C1927c c1927c, int i2, String str) {
                C2528l.m13477b("TTAppOpenAdCacheManager", "Video file caching failed");
                long m18268c2 = m18265a.m18268c();
                C2771a.m14618b(abstractC2944q, m18268c2, false);
                C2949v c2949v2 = c2949v;
                if (c2949v2 != null) {
                    c2949v2.m16490a(m18268c2);
                }
                cVar.mo14657a(i2, str);
                try {
                    if (m14689a.exists() && m14689a.isFile()) {
                        C2522f.m13452c(m14689a);
                    }
                } catch (Throwable unused) {
                }
            }
        });
        if (Build.VERSION.SDK_INT < 23) {
            m14646a(new File(C1924c.m10523a().getCacheDir(), "proxy_cache"));
            m14641a(mo16300aZ);
            long m18268c2 = m18265a.m18268c();
            C2771a.m14618b(abstractC2944q, m18268c2, true);
            if (c2949v != null) {
                c2949v.m16490a(m18268c2);
                c2949v.m16489a(2);
            }
            cVar.mo14656a();
            m14632a(abstractC2944q, (d) null);
        }
    }

    /* renamed from: a */
    public void m14645a(final AbstractC2944q abstractC2944q, final C2949v c2949v, final b bVar) {
        final C3163ab m18265a = C3163ab.m18265a();
        final int mo16300aZ = abstractC2944q.mo16300aZ();
        C2941n c2941n = abstractC2944q.mo16242Q().get(0);
        String m16144g = c2941n.m16144g();
        String m16133a = c2941n.m16133a();
        int m16137b = c2941n.m16137b();
        int m16140c = c2941n.m16140c();
        File m14694b = C2779a.m14694b(TextUtils.isEmpty(m16144g) ? C2521e.m13443a(m16133a) : m16144g);
        if (m14647a(m16133a, m16144g)) {
            C2528l.m13477b("TTAppOpenAdCacheManager", "The image cache exists locally, directly use the cache");
            m14651c(mo16300aZ);
            long m18268c = m18265a.m18268c();
            if (c2949v != null) {
                c2949v.m16490a(m18268c);
                c2949v.m16489a(1);
            }
            bVar.mo14659a(null);
            return;
        }
        C3175j.m18429a(new C3100a(m16133a, c2941n.m16144g()), m16137b, m16140c, new C3175j.a() { // from class: com.bytedance.sdk.openadsdk.component.f.7
            @Override // com.bytedance.sdk.openadsdk.utils.C3175j.a
            /* renamed from: a */
            public void mo14600a(C3102b c3102b) {
                if (c3102b.m17818d()) {
                    C2528l.m13477b("TTAppOpenAdCacheManager", "Image loaded successfully");
                    C2775f.this.m14651c(mo16300aZ);
                    long m18268c2 = m18265a.m18268c();
                    C2771a.m14615a(abstractC2944q, m18268c2, true);
                    C2949v c2949v2 = c2949v;
                    if (c2949v2 != null) {
                        c2949v2.m16490a(m18268c2);
                        c2949v.m16489a(2);
                    }
                    bVar.mo14659a(c3102b);
                    return;
                }
                C2771a.m14615a(abstractC2944q, m18265a.m18268c(), false);
                bVar.mo14658a();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.C3175j.a
            /* renamed from: a */
            public void mo14599a() {
                C2528l.m13477b("TTAppOpenAdCacheManager", "Image loading failed");
                C2771a.m14615a(abstractC2944q, m18265a.m18268c(), false);
                bVar.mo14658a();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.C3175j.a
            /* renamed from: b */
            public void mo14601b() {
                C2528l.m13477b("TTAppOpenAdCacheManager", "Image caching success");
            }
        }, m14694b.getParent());
    }

    /* renamed from: a */
    public void m14641a(int i2) {
        C3144d.m18135a("tt_openad", "video_has_cached" + i2, (Boolean) true);
    }

    /* renamed from: b */
    public boolean m14649b(int i2) {
        return C3144d.m18141a("tt_openad", "video_has_cached" + i2, false);
    }

    /* renamed from: c */
    public void m14651c(int i2) {
        C3144d.m18135a("tt_openad", "image_has_cached" + i2, (Boolean) true);
    }

    /* renamed from: d */
    public boolean m14652d(int i2) {
        return C3144d.m18141a("tt_openad", "image_has_cached" + i2, false);
    }

    /* renamed from: a */
    public void m14643a(C2773a c2773a) {
        if (c2773a.m14620b() != null) {
            C3144d.m18137a("tt_openad", "material_expiration_time" + c2773a.m14619a(), Long.valueOf(c2773a.m14620b().mo16307ag()));
            m14635b(c2773a);
        }
    }

    /* renamed from: e */
    public AbstractC2944q m14653e(int i2) {
        long m18132a = C3144d.m18132a("tt_openad", "material_expiration_time" + i2, -1L);
        AbstractC2944q m14654f = m14654f(i2);
        if (System.currentTimeMillis() / 1000 < m18132a && m14654f != null) {
            return m14654f;
        }
        if (m14654f == null && m18132a == -1) {
            return null;
        }
        m14655g(i2);
        if (m14654f == null) {
            return null;
        }
        C2771a.m14610a(m14654f);
        return null;
    }

    /* renamed from: f */
    public AbstractC2944q m14654f(int i2) {
        String str;
        String m18143b = C3144d.m18143b("tt_openad_materialMeta", "material" + i2, null);
        if (!TextUtils.isEmpty(m18143b)) {
            try {
                str = C2517a.m13429c(new JSONObject(m18143b).optString("message"));
            } catch (JSONException e2) {
                C2528l.m13490e("TTAppOpenAdCacheManager", e2.getMessage());
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    AbstractC2944q m15447a = C2855b.m15447a(new JSONObject(str));
                    if (m15447a != null) {
                        return m15447a;
                    }
                } catch (JSONException e3) {
                    C2528l.m13490e("TTAppOpenAdCacheManager", e3.getMessage());
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m14635b(C2773a c2773a) {
        C3162aa.m18252a(new a(c2773a), 5);
    }

    /* renamed from: a */
    public String m14639a(AbstractC2944q abstractC2944q) {
        if (abstractC2944q != null && abstractC2944q.mo16236K() != null && !TextUtils.isEmpty(abstractC2944q.mo16236K().m10565k())) {
            String m10565k = abstractC2944q.mo16236K().m10565k();
            String m10568n = abstractC2944q.mo16236K().m10568n();
            if (TextUtils.isEmpty(m10568n)) {
                m10568n = C2521e.m13443a(m10565k);
            }
            File m14689a = C2779a.m14689a(m10568n);
            if (m14689a.exists() && m14689a.isFile()) {
                return m14689a.getAbsolutePath();
            }
        }
        return null;
    }

    /* renamed from: b */
    public boolean m14650b(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null || abstractC2944q.mo16242Q() == null || abstractC2944q.mo16242Q().size() == 0 || TextUtils.isEmpty(abstractC2944q.mo16242Q().get(0).m16133a())) {
            return false;
        }
        C2941n c2941n = abstractC2944q.mo16242Q().get(0);
        return m14647a(c2941n.m16133a(), c2941n.m16144g());
    }

    /* renamed from: a */
    public boolean m14647a(String str, String str2) {
        boolean z;
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = C2521e.m13443a(str);
            }
            File m14694b = C2779a.m14694b(str2);
            InputStream m17706a = C3067d.m17706a(str, str2);
            if (m17706a != null) {
                try {
                    m17706a.close();
                } catch (IOException e2) {
                    C2528l.m13490e("TTAppOpenAdCacheManager", e2.getMessage());
                }
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (C3067d.m17707a(str, str2, m14694b.getParent())) {
                    return true;
                }
                if (new File(m14694b.getPath() + ".0").exists()) {
                    return true;
                }
            }
            return z;
        } catch (Exception e3) {
            C2528l.m13490e("TTAppOpenAdCacheManager", e3.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public void m14646a(File file) {
        try {
            this.f9997b.m13669a(file);
        } catch (IOException e2) {
            C2528l.m13483c("TTAppOpenAdCacheManager", "trimFileCache fail", e2);
        }
    }

    /* renamed from: g */
    public void m14655g(int i2) {
        C3144d.m18134a("tt_openad_materialMeta", "material" + i2);
        C3144d.m18134a("tt_openad", "material_expiration_time" + i2);
        C3144d.m18134a("tt_openad", "video_has_cached" + i2);
        C3144d.m18134a("tt_openad", "image_has_cached" + i2);
    }

    /* renamed from: a */
    public void m14640a() {
        File[] listFiles;
        try {
            C3144d.m18133a("tt_openad_materialMeta");
            C3144d.m18133a("tt_openad");
        } catch (Throwable unused) {
        }
        try {
            File cacheDir = this.f9999d.getCacheDir();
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
                    C2522f.m13452c(file);
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
        }
    }

    /* renamed from: b */
    public String m14648b() {
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (C3136b.m18071c()) {
            return name + "/openad_image_cache/";
        }
        return name + "//openad_image_cache/";
    }

    /* renamed from: c */
    private int m14638c(AdSlot adSlot) {
        long m18132a = C3144d.m18132a("tt_openad", "material_expiration_time" + adSlot.getCodeId(), -1L);
        Object[] objArr = new Object[2];
        objArr[0] = "local cache number : ";
        objArr[1] = Integer.valueOf(m18132a == -1 ? 0 : 1);
        C2528l.m13473a("TTAppOpenAdCacheManager", objArr);
        return m18132a == -1 ? 0 : 1;
    }

    /* compiled from: TTAppOpenAdCacheManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.f$a */
    private class a extends AbstractRunnableC2513h {

        /* renamed from: b */
        private final C2773a f10031b;

        public a(C2773a c2773a) {
            super("App Open Ad Write Cache");
            this.f10031b = c2773a;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C3144d.m18139a("tt_openad_materialMeta", "material" + this.f10031b.m14619a(), C2517a.m13426a(this.f10031b.m14620b().mo16315ao()).toString());
            } catch (Throwable unused) {
            }
        }
    }
}
