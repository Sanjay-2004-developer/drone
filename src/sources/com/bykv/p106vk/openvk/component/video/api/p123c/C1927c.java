package com.bykv.p106vk.openvk.component.video.api.p123c;

import android.os.Build;
import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.api.C1924c;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: VideoUrlModel.java */
/* renamed from: com.bykv.vk.openvk.component.video.api.c.c */
/* loaded from: classes.dex */
public class C1927c implements Serializable {

    /* renamed from: a */
    public String f6169a;

    /* renamed from: b */
    public int f6170b;

    /* renamed from: d */
    public int f6172d;

    /* renamed from: e */
    private C1926b f6173e;

    /* renamed from: f */
    private C1926b f6174f;

    /* renamed from: g */
    private String f6175g;

    /* renamed from: k */
    private String f6179k;

    /* renamed from: l */
    private int f6180l;

    /* renamed from: m */
    private int f6181m;

    /* renamed from: n */
    private String f6182n;

    /* renamed from: o */
    private long f6183o;

    /* renamed from: p */
    private boolean f6184p;

    /* renamed from: q */
    private boolean f6185q;

    /* renamed from: r */
    private int f6186r;

    /* renamed from: s */
    private int f6187s;

    /* renamed from: h */
    private int f6176h = 204800;

    /* renamed from: i */
    private int f6177i = 0;

    /* renamed from: j */
    private int f6178j = 0;

    /* renamed from: c */
    public final HashMap<String, Object> f6171c = new HashMap<>();

    /* renamed from: t */
    private int f6188t = 10000;

    /* renamed from: u */
    private int f6189u = 10000;

    /* renamed from: v */
    private int f6190v = 10000;

    /* renamed from: w */
    private int f6191w = 0;

    /* renamed from: x */
    private JSONObject f6192x = new JSONObject();

    public C1927c(String str, C1926b c1926b, C1926b c1926b2, int i2, int i3) {
        this.f6186r = 0;
        this.f6187s = 0;
        this.f6175g = str;
        this.f6173e = c1926b;
        this.f6174f = c1926b2;
        this.f6186r = i2;
        this.f6187s = i3;
    }

    /* renamed from: a */
    public int m10578a() {
        return this.f6192x.optInt("pitaya_cache_size", 0);
    }

    /* renamed from: b */
    public String m10584b() {
        return this.f6175g;
    }

    /* renamed from: a */
    public void m10581a(String str) {
        this.f6175g = str;
    }

    /* renamed from: c */
    public int m10587c() {
        if (m10603k()) {
            return this.f6174f.m10569o();
        }
        C1926b c1926b = this.f6173e;
        if (c1926b != null) {
            return c1926b.m10569o();
        }
        return 0;
    }

    /* renamed from: d */
    public boolean m10592d() {
        return this.f6185q;
    }

    /* renamed from: b */
    public void m10586b(String str) {
        this.f6179k = str;
    }

    /* renamed from: e */
    public int m10593e() {
        return this.f6180l;
    }

    /* renamed from: a */
    public void m10579a(int i2) {
        this.f6180l = i2;
    }

    /* renamed from: f */
    public int m10596f() {
        return this.f6181m;
    }

    /* renamed from: b */
    public void m10585b(int i2) {
        this.f6181m = i2;
    }

    /* renamed from: c */
    public void m10589c(String str) {
        this.f6182n = str;
    }

    /* renamed from: g */
    public long m10598g() {
        return this.f6183o;
    }

    /* renamed from: a */
    public void m10580a(long j2) {
        this.f6183o = j2;
    }

    /* renamed from: h */
    public boolean m10600h() {
        return this.f6184p;
    }

    /* renamed from: a */
    public void m10583a(boolean z) {
        this.f6184p = z;
    }

    /* renamed from: i */
    public long m10601i() {
        if (m10603k()) {
            return this.f6174f.m10551e();
        }
        C1926b c1926b = this.f6173e;
        if (c1926b != null) {
            return c1926b.m10551e();
        }
        return 0L;
    }

    /* renamed from: j */
    public boolean m10602j() {
        if (m10603k()) {
            return this.f6174f.m10576v();
        }
        C1926b c1926b = this.f6173e;
        if (c1926b != null) {
            return c1926b.m10576v();
        }
        return true;
    }

    /* renamed from: d */
    public void m10591d(String str) {
        this.f6169a = str;
    }

    /* renamed from: c */
    public void m10588c(int i2) {
        this.f6170b = i2;
    }

    /* renamed from: k */
    public boolean m10603k() {
        C1926b c1926b;
        if (this.f6187s == 1 && (c1926b = this.f6174f) != null && !TextUtils.isEmpty(c1926b.m10565k())) {
            if (C1924c.m10532f() == 2) {
                if (Build.VERSION.SDK_INT >= 26) {
                    return true;
                }
            } else if (this.f6186r == 1) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public float m10604l() {
        if (m10603k()) {
            return this.f6174f.m10559h();
        }
        C1926b c1926b = this.f6173e;
        if (c1926b != null) {
            return c1926b.m10559h();
        }
        return -1.0f;
    }

    /* renamed from: m */
    public String m10605m() {
        if (m10603k()) {
            return this.f6174f.m10565k();
        }
        C1926b c1926b = this.f6173e;
        if (c1926b != null) {
            return c1926b.m10565k();
        }
        return null;
    }

    /* renamed from: n */
    public String m10606n() {
        if (m10603k()) {
            return this.f6174f.m10568n();
        }
        C1926b c1926b = this.f6173e;
        if (c1926b != null) {
            return c1926b.m10568n();
        }
        return null;
    }

    /* renamed from: o */
    public int m10607o() {
        return this.f6186r;
    }

    /* renamed from: a */
    public synchronized void m10582a(String str, Object obj) {
        this.f6171c.put(str, obj);
    }

    /* renamed from: e */
    public synchronized Object m10594e(String str) {
        return this.f6171c.get(str);
    }

    /* renamed from: p */
    public int m10608p() {
        return this.f6188t;
    }

    /* renamed from: d */
    public void m10590d(int i2) {
        this.f6188t = i2;
    }

    /* renamed from: q */
    public int m10609q() {
        return this.f6189u;
    }

    /* renamed from: e */
    public void m10595e(int i2) {
        this.f6189u = i2;
    }

    /* renamed from: r */
    public int m10610r() {
        return this.f6190v;
    }

    /* renamed from: f */
    public void m10597f(int i2) {
        this.f6190v = i2;
    }

    /* renamed from: s */
    public int m10611s() {
        return this.f6191w;
    }

    /* renamed from: g */
    public void m10599g(int i2) {
        this.f6191w = i2;
    }

    /* renamed from: t */
    public C1926b m10612t() {
        return this.f6173e;
    }

    /* renamed from: u */
    public C1926b m10613u() {
        return this.f6174f;
    }
}
