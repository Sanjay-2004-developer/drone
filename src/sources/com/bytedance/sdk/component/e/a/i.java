package com.bytedance.sdk.component.e.a;

import android.content.Context;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: LogInternalManager.java */
/* loaded from: classes2.dex */
public class i {

    /* renamed from: j, reason: collision with root package name */
    private static volatile com.bytedance.sdk.component.e.a.e.a f3821j;

    /* renamed from: m, reason: collision with root package name */
    private static i f3822m;

    /* renamed from: a, reason: collision with root package name */
    private volatile Context f3823a;

    /* renamed from: b, reason: collision with root package name */
    private volatile com.bytedance.sdk.component.e.a.d.b.a f3824b;

    /* renamed from: c, reason: collision with root package name */
    private volatile com.bytedance.sdk.component.e.a.d.b.a f3825c;

    /* renamed from: d, reason: collision with root package name */
    private volatile com.bytedance.sdk.component.e.a.d.b.a f3826d;

    /* renamed from: e, reason: collision with root package name */
    private volatile com.bytedance.sdk.component.e.a.d.b.a f3827e;

    /* renamed from: f, reason: collision with root package name */
    private volatile com.bytedance.sdk.component.e.a.d.b.a f3828f;

    /* renamed from: g, reason: collision with root package name */
    private volatile com.bytedance.sdk.component.e.a.a.e f3829g;

    /* renamed from: h, reason: collision with root package name */
    private volatile boolean f3830h;

    /* renamed from: i, reason: collision with root package name */
    private volatile f f3831i;

    /* renamed from: k, reason: collision with root package name */
    private volatile com.bytedance.sdk.component.e.a.b.c f3832k;

    /* renamed from: l, reason: collision with root package name */
    private volatile Map<Integer, com.bytedance.sdk.component.e.a.b.c> f3833l;

    /* renamed from: n, reason: collision with root package name */
    private final AtomicBoolean f3834n = new AtomicBoolean(false);

    public boolean a() {
        return this.f3834n.get();
    }

    public void a(boolean z) {
        this.f3834n.set(z);
    }

    public boolean b() {
        return this.f3830h;
    }

    public void b(boolean z) {
        this.f3830h = z;
    }

    public Map<Integer, com.bytedance.sdk.component.e.a.b.c> c() {
        return this.f3833l;
    }

    public com.bytedance.sdk.component.e.a.a.e d() {
        return this.f3829g;
    }

    public static com.bytedance.sdk.component.e.a.e.a e() {
        if (f3821j == null) {
            synchronized (i.class) {
                if (f3821j == null) {
                    f3821j = new com.bytedance.sdk.component.e.a.e.b();
                }
            }
        }
        return f3821j;
    }

    public void a(com.bytedance.sdk.component.e.a.a.e eVar) {
        this.f3829g = eVar;
    }

    public Context f() {
        return this.f3823a;
    }

    public void a(Context context) {
        this.f3823a = context;
    }

    private i() {
    }

    public static synchronized i g() {
        i iVar;
        synchronized (i.class) {
            if (f3822m == null) {
                f3822m = new i();
            }
            iVar = f3822m;
        }
        return iVar;
    }

    public void a(com.bytedance.sdk.component.e.a.b.c cVar) {
        this.f3832k = cVar;
    }

    public com.bytedance.sdk.component.e.a.b.c h() {
        return this.f3832k;
    }

    public void i() {
        com.bytedance.sdk.component.e.a.b.d.f3739a.b();
    }

    public com.bytedance.sdk.component.e.a.d.b.a j() {
        return this.f3828f;
    }

    public void a(com.bytedance.sdk.component.e.a.d.b.a aVar) {
        this.f3828f = aVar;
    }

    public void k() {
        com.bytedance.sdk.component.e.a.b.d.f3739a.c();
    }

    public void a(com.bytedance.sdk.component.e.a.d.a aVar) {
        if (aVar == null) {
            return;
        }
        aVar.a(System.currentTimeMillis());
        com.bytedance.sdk.component.e.a.b.d.f3739a.a(aVar, aVar.d());
    }

    public void a(String str) {
        com.bytedance.sdk.component.e.a.f.a.a().a(str);
    }

    public void a(String str, List<String> list, boolean z, Map<String, String> map) {
        com.bytedance.sdk.component.e.a.f.a.a().a(str, list, z, map);
    }

    public void b(com.bytedance.sdk.component.e.a.d.b.a aVar) {
        this.f3824b = aVar;
    }

    public com.bytedance.sdk.component.e.a.d.b.a l() {
        return this.f3824b;
    }

    public void c(com.bytedance.sdk.component.e.a.d.b.a aVar) {
        this.f3825c = aVar;
    }

    public com.bytedance.sdk.component.e.a.d.b.a m() {
        return this.f3825c;
    }

    public void d(com.bytedance.sdk.component.e.a.d.b.a aVar) {
        this.f3826d = aVar;
    }

    public com.bytedance.sdk.component.e.a.d.b.a n() {
        return this.f3826d;
    }

    public com.bytedance.sdk.component.e.a.d.b.a o() {
        return this.f3827e;
    }

    public void e(com.bytedance.sdk.component.e.a.d.b.a aVar) {
        this.f3827e = aVar;
    }

    public void a(f fVar) {
        this.f3831i = fVar;
    }

    public f p() {
        return this.f3831i;
    }
}
