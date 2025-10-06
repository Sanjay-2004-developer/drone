package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RitInfo.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.r */
/* loaded from: classes2.dex */
public class C2988r {

    /* renamed from: a */
    public static ConcurrentHashMap<Integer, C2988r> f11827a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private String f11828b = "";

    /* renamed from: c */
    private String f11829c = "";

    /* renamed from: d */
    private int f11830d;

    /* renamed from: e */
    private int f11831e;

    /* renamed from: f */
    private String f11832f;

    /* renamed from: a */
    public String m16784a() {
        return this.f11832f;
    }

    /* renamed from: b */
    public String m16787b() {
        return this.f11828b;
    }

    /* renamed from: c */
    public String m16789c() {
        return this.f11829c;
    }

    /* renamed from: d */
    public int m16790d() {
        return this.f11830d;
    }

    /* renamed from: a */
    public void m16785a(int i2) {
        this.f11830d = i2;
    }

    /* renamed from: e */
    public int m16791e() {
        return this.f11831e;
    }

    /* renamed from: b */
    public void m16788b(int i2) {
        this.f11831e = i2;
    }

    /* renamed from: f */
    private void m16783f() {
        this.f11828b = "";
        this.f11829c = "";
        this.f11830d = 0;
        this.f11831e = 0;
    }

    /* renamed from: a */
    public void m16786a(AbstractC2944q abstractC2944q) {
        if (abstractC2944q != null) {
            String mo16336bc = abstractC2944q.mo16336bc();
            if (!TextUtils.isEmpty(mo16336bc)) {
                this.f11832f = mo16336bc;
            }
            String mo16241P = abstractC2944q.mo16241P();
            if (TextUtils.isEmpty(mo16241P) && abstractC2944q.mo16320at()) {
                mo16241P = abstractC2944q.mo16321au().m15702i();
            }
            if (!TextUtils.isEmpty(mo16241P)) {
                String[] split = mo16241P.split("/");
                if (split.length >= 3) {
                    this.f11828b = split[2];
                }
            }
            if (abstractC2944q.mo16301aa() == null || TextUtils.isEmpty(abstractC2944q.mo16301aa().m16019c())) {
                return;
            }
            this.f11829c = abstractC2944q.mo16301aa().m16019c();
        }
    }

    /* renamed from: b */
    public static void m16780b(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null || TextUtils.isEmpty(abstractC2944q.mo16303ac())) {
            return;
        }
        Integer valueOf = Integer.valueOf(abstractC2944q.mo16300aZ());
        if (valueOf.intValue() == 0) {
            return;
        }
        if (f11827a == null) {
            f11827a = new ConcurrentHashMap<>();
        }
        C2988r c2988r = f11827a.containsKey(valueOf) ? f11827a.get(valueOf) : null;
        if (c2988r == null) {
            c2988r = new C2988r();
        }
        String mo16336bc = abstractC2944q.mo16336bc();
        if (TextUtils.isEmpty(mo16336bc) || !mo16336bc.equals(c2988r.m16784a())) {
            c2988r.m16783f();
            c2988r.m16786a(abstractC2944q);
            f11827a.put(valueOf, c2988r);
        }
    }

    /* renamed from: c */
    public static void m16781c(int i2) {
        C2988r c2988r;
        if (i2 == 0) {
            return;
        }
        if (f11827a == null) {
            f11827a = new ConcurrentHashMap<>();
        }
        if (!f11827a.containsKey(Integer.valueOf(i2)) || (c2988r = f11827a.get(Integer.valueOf(i2))) == null) {
            return;
        }
        c2988r.m16788b(1);
    }

    /* renamed from: c */
    public static void m16782c(AbstractC2944q abstractC2944q) {
        C2988r c2988r;
        if (abstractC2944q == null) {
            return;
        }
        Integer valueOf = Integer.valueOf(abstractC2944q.mo16300aZ());
        if (valueOf.intValue() == 0) {
            return;
        }
        if (f11827a == null) {
            f11827a = new ConcurrentHashMap<>();
        }
        if (!f11827a.containsKey(valueOf) || (c2988r = f11827a.get(valueOf)) == null) {
            return;
        }
        c2988r.m16785a(1);
    }
}
