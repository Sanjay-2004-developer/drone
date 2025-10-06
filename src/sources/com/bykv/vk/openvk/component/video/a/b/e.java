package com.bykv.vk.openvk.component.video.a.b;

import android.content.Context;
import android.util.Log;
import com.bykv.vk.openvk.component.video.a.b.a.c;
import java.util.Set;

/* compiled from: Proxy.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    static volatile com.bykv.vk.openvk.component.video.a.b.a.b f1514a;

    /* renamed from: b, reason: collision with root package name */
    static volatile com.bykv.vk.openvk.component.video.a.b.a.c f1515b;

    /* renamed from: d, reason: collision with root package name */
    public static volatile boolean f1517d;

    /* renamed from: f, reason: collision with root package name */
    static volatile boolean f1519f;

    /* renamed from: i, reason: collision with root package name */
    public static volatile Integer f1522i;

    /* renamed from: j, reason: collision with root package name */
    private static volatile com.bykv.vk.openvk.component.video.a.b.b.c f1523j;

    /* renamed from: k, reason: collision with root package name */
    private static volatile Context f1524k;

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f1516c = com.bytedance.sdk.component.utils.l.d();

    /* renamed from: e, reason: collision with root package name */
    static volatile boolean f1518e = true;

    /* renamed from: g, reason: collision with root package name */
    static volatile int f1520g = 0;

    /* renamed from: h, reason: collision with root package name */
    public static volatile int f1521h = 3;

    public static Context a() {
        return f1524k;
    }

    public static void a(boolean z) {
        f1518e = z;
    }

    public static void b(boolean z) {
        f1519f = z;
    }

    public static void a(int i2) {
        f1520g = i2;
    }

    public static void a(com.bykv.vk.openvk.component.video.a.b.a.c cVar, Context context) {
        if (cVar == null || context == null) {
            throw new IllegalArgumentException("DiskLruCache and Context can't be null !!!");
        }
        f1524k = context.getApplicationContext();
        if (f1515b != null) {
            return;
        }
        com.bykv.vk.openvk.component.video.a.b.a.b bVar = f1514a;
        if (bVar != null && bVar.f1430a.getAbsolutePath().equals(cVar.f1432a.getAbsolutePath())) {
            throw new IllegalArgumentException("DiskLruCache and DiskCache can't use the same dir");
        }
        f1515b = cVar;
        f1523j = com.bykv.vk.openvk.component.video.a.b.b.c.a(context);
        f1515b.a(new c.a() { // from class: com.bykv.vk.openvk.component.video.a.b.e.1
            @Override // com.bykv.vk.openvk.component.video.a.b.a.c.a
            public void a(String str) {
                if (e.f1516c) {
                    Log.i("TAG_PROXY_DiskLruCache", "new cache created: " + str);
                }
            }

            @Override // com.bykv.vk.openvk.component.video.a.b.a.c.a
            public void a(Set<String> set) {
                e.f1523j.a(set, 0);
                if (e.f1516c) {
                    Log.i("TAG_PROXY_DiskLruCache", "cache file removed, " + set);
                }
            }
        });
        f a2 = f.a();
        a2.a(cVar);
        a2.a(f1523j);
        d c2 = d.c();
        c2.a(cVar);
        c2.a(f1523j);
    }

    public static com.bykv.vk.openvk.component.video.a.b.a.c b() {
        return f1515b;
    }

    public static com.bykv.vk.openvk.component.video.a.b.a.b c() {
        return f1514a;
    }
}
