package com.bykv.p106vk.openvk.component.video.p107a.p111b;

import android.content.Context;
import android.util.Log;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.C1883b;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.C1884c;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p113b.C1888c;
import com.bytedance.sdk.component.utils.C2528l;
import java.util.Set;

/* compiled from: Proxy.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.b.e */
/* loaded from: classes.dex */
public class C1897e {

    /* renamed from: a */
    static volatile C1883b f5957a;

    /* renamed from: b */
    static volatile C1884c f5958b;

    /* renamed from: d */
    public static volatile boolean f5960d;

    /* renamed from: f */
    static volatile boolean f5962f;

    /* renamed from: i */
    public static volatile Integer f5965i;

    /* renamed from: j */
    private static volatile C1888c f5966j;

    /* renamed from: k */
    private static volatile Context f5967k;

    /* renamed from: c */
    public static final boolean f5959c = C2528l.m13488d();

    /* renamed from: e */
    static volatile boolean f5961e = true;

    /* renamed from: g */
    static volatile int f5963g = 0;

    /* renamed from: h */
    public static volatile int f5964h = 3;

    /* renamed from: a */
    public static Context m10250a() {
        return f5967k;
    }

    /* renamed from: a */
    public static void m10253a(boolean z) {
        f5961e = z;
    }

    /* renamed from: b */
    public static void m10255b(boolean z) {
        f5962f = z;
    }

    /* renamed from: a */
    public static void m10251a(int i2) {
        f5963g = i2;
    }

    /* renamed from: a */
    public static void m10252a(C1884c c1884c, Context context) {
        if (c1884c == null || context == null) {
            throw new IllegalArgumentException("DiskLruCache and Context can't be null !!!");
        }
        f5967k = context.getApplicationContext();
        if (f5958b != null) {
            return;
        }
        C1883b c1883b = f5957a;
        if (c1883b != null && c1883b.f5873a.getAbsolutePath().equals(c1884c.f5875a.getAbsolutePath())) {
            throw new IllegalArgumentException("DiskLruCache and DiskCache can't use the same dir");
        }
        f5958b = c1884c;
        f5966j = C1888c.m10224a(context);
        f5958b.m10198a(new C1884c.a() { // from class: com.bykv.vk.openvk.component.video.a.b.e.1
            @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.C1884c.a
            /* renamed from: a */
            public void mo10200a(String str) {
                if (C1897e.f5959c) {
                    Log.i("TAG_PROXY_DiskLruCache", "new cache created: " + str);
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.C1884c.a
            /* renamed from: a */
            public void mo10201a(Set<String> set) {
                C1897e.f5966j.m10230a(set, 0);
                if (C1897e.f5959c) {
                    Log.i("TAG_PROXY_DiskLruCache", "cache file removed, " + set);
                }
            }
        });
        C1904f m10274a = C1904f.m10274a();
        m10274a.m10292a(c1884c);
        m10274a.m10293a(f5966j);
        C1895d m10235c = C1895d.m10235c();
        m10235c.m10239a(c1884c);
        m10235c.m10240a(f5966j);
    }

    /* renamed from: b */
    public static C1884c m10254b() {
        return f5958b;
    }

    /* renamed from: c */
    public static C1883b m10256c() {
        return f5957a;
    }
}
