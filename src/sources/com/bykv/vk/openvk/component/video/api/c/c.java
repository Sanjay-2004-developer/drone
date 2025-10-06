package com.bykv.vk.openvk.component.video.api.c;

import android.os.Build;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: VideoUrlModel.java */
/* loaded from: classes.dex */
public class c implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public String f1707a;

    /* renamed from: b, reason: collision with root package name */
    public int f1708b;

    /* renamed from: d, reason: collision with root package name */
    public int f1710d;

    /* renamed from: e, reason: collision with root package name */
    private b f1711e;

    /* renamed from: f, reason: collision with root package name */
    private b f1712f;

    /* renamed from: g, reason: collision with root package name */
    private String f1713g;

    /* renamed from: k, reason: collision with root package name */
    private String f1717k;

    /* renamed from: l, reason: collision with root package name */
    private int f1718l;

    /* renamed from: m, reason: collision with root package name */
    private int f1719m;

    /* renamed from: n, reason: collision with root package name */
    private String f1720n;

    /* renamed from: o, reason: collision with root package name */
    private long f1721o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f1722p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f1723q;

    /* renamed from: r, reason: collision with root package name */
    private int f1724r;

    /* renamed from: s, reason: collision with root package name */
    private int f1725s;

    /* renamed from: h, reason: collision with root package name */
    private int f1714h = 204800;

    /* renamed from: i, reason: collision with root package name */
    private int f1715i = 0;

    /* renamed from: j, reason: collision with root package name */
    private int f1716j = 0;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap<String, Object> f1709c = new HashMap<>();
    private int t = 10000;
    private int u = 10000;
    private int v = 10000;
    private int w = 0;
    private JSONObject x = new JSONObject();

    public c(String str, b bVar, b bVar2, int i2, int i3) {
        this.f1724r = 0;
        this.f1725s = 0;
        this.f1713g = str;
        this.f1711e = bVar;
        this.f1712f = bVar2;
        this.f1724r = i2;
        this.f1725s = i3;
    }

    public int a() {
        return this.x.optInt("pitaya_cache_size", 0);
    }

    public String b() {
        return this.f1713g;
    }

    public void a(String str) {
        this.f1713g = str;
    }

    public int c() {
        if (k()) {
            return this.f1712f.o();
        }
        b bVar = this.f1711e;
        if (bVar != null) {
            return bVar.o();
        }
        return 0;
    }

    public boolean d() {
        return this.f1723q;
    }

    public void b(String str) {
        this.f1717k = str;
    }

    public int e() {
        return this.f1718l;
    }

    public void a(int i2) {
        this.f1718l = i2;
    }

    public int f() {
        return this.f1719m;
    }

    public void b(int i2) {
        this.f1719m = i2;
    }

    public void c(String str) {
        this.f1720n = str;
    }

    public long g() {
        return this.f1721o;
    }

    public void a(long j2) {
        this.f1721o = j2;
    }

    public boolean h() {
        return this.f1722p;
    }

    public void a(boolean z) {
        this.f1722p = z;
    }

    public long i() {
        if (k()) {
            return this.f1712f.e();
        }
        b bVar = this.f1711e;
        if (bVar != null) {
            return bVar.e();
        }
        return 0L;
    }

    public boolean j() {
        if (k()) {
            return this.f1712f.v();
        }
        b bVar = this.f1711e;
        if (bVar != null) {
            return bVar.v();
        }
        return true;
    }

    public void d(String str) {
        this.f1707a = str;
    }

    public void c(int i2) {
        this.f1708b = i2;
    }

    public boolean k() {
        b bVar;
        if (this.f1725s == 1 && (bVar = this.f1712f) != null && !TextUtils.isEmpty(bVar.k())) {
            if (com.bykv.vk.openvk.component.video.api.c.f() == 2) {
                if (Build.VERSION.SDK_INT >= 26) {
                    return true;
                }
            } else if (this.f1724r == 1) {
                return true;
            }
        }
        return false;
    }

    public float l() {
        if (k()) {
            return this.f1712f.h();
        }
        b bVar = this.f1711e;
        if (bVar != null) {
            return bVar.h();
        }
        return -1.0f;
    }

    public String m() {
        if (k()) {
            return this.f1712f.k();
        }
        b bVar = this.f1711e;
        if (bVar != null) {
            return bVar.k();
        }
        return null;
    }

    public String n() {
        if (k()) {
            return this.f1712f.n();
        }
        b bVar = this.f1711e;
        if (bVar != null) {
            return bVar.n();
        }
        return null;
    }

    public int o() {
        return this.f1724r;
    }

    public synchronized void a(String str, Object obj) {
        this.f1709c.put(str, obj);
    }

    public synchronized Object e(String str) {
        return this.f1709c.get(str);
    }

    public int p() {
        return this.t;
    }

    public void d(int i2) {
        this.t = i2;
    }

    public int q() {
        return this.u;
    }

    public void e(int i2) {
        this.u = i2;
    }

    public int r() {
        return this.v;
    }

    public void f(int i2) {
        this.v = i2;
    }

    public int s() {
        return this.w;
    }

    public void g(int i2) {
        this.w = i2;
    }

    public b t() {
        return this.f1711e;
    }

    public b u() {
        return this.f1712f;
    }
}
