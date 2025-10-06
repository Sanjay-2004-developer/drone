package com.ironsource.sdk.data;

import com.ironsource.sdk.C7196b;
import java.util.HashMap;
import java.util.Map;
import p442q.InterfaceC8905a;

/* renamed from: com.ironsource.sdk.data.c */
/* loaded from: classes3.dex */
public class C7245c {

    /* renamed from: i */
    public static final int f18310i = 0;

    /* renamed from: j */
    public static final int f18311j = 1;

    /* renamed from: k */
    public static final int f18312k = 2;

    /* renamed from: l */
    public static final int f18313l = 3;

    /* renamed from: m */
    public static final int f18314m = -1;

    /* renamed from: a */
    private String f18315a;

    /* renamed from: b */
    private String f18316b;

    /* renamed from: c */
    private int f18317c;

    /* renamed from: d */
    private Map<String, String> f18318d;

    /* renamed from: e */
    private int f18319e;

    /* renamed from: f */
    private boolean f18320f;

    /* renamed from: g */
    private InterfaceC8905a f18321g;

    /* renamed from: h */
    private C7196b f18322h;

    public C7245c(C7196b c7196b) {
        this(c7196b.m23053d(), c7196b.m23054e(), c7196b.m23050a(), c7196b.m23051b());
        this.f18322h = c7196b;
    }

    public C7245c(String str, String str2, Map<String, String> map, InterfaceC8905a interfaceC8905a) {
        this.f18317c = -1;
        this.f18316b = str;
        this.f18315a = str2;
        this.f18318d = map;
        this.f18321g = interfaceC8905a;
        this.f18319e = 0;
        this.f18320f = false;
        this.f18322h = null;
    }

    /* renamed from: a */
    public void m23508a() {
        this.f18321g = null;
        Map<String, String> map = this.f18318d;
        if (map != null) {
            map.clear();
        }
        this.f18318d = null;
    }

    /* renamed from: a */
    public void m23509a(boolean z) {
        this.f18320f = z;
    }

    /* renamed from: a */
    public boolean m23510a(int i2) {
        return this.f18317c == i2;
    }

    /* renamed from: b */
    public Map<String, String> m23511b() {
        HashMap hashMap = new HashMap();
        hashMap.put("demandSourceId", this.f18316b);
        hashMap.put("demandSourceName", this.f18315a);
        Map<String, String> map = this.f18318d;
        if (map != null) {
            hashMap.putAll(map);
        }
        return hashMap;
    }

    /* renamed from: b */
    public synchronized void m23512b(int i2) {
        this.f18319e = i2;
    }

    /* renamed from: c */
    public C7196b m23513c() {
        return this.f18322h;
    }

    /* renamed from: c */
    public void m23514c(int i2) {
        this.f18317c = i2;
    }

    /* renamed from: d */
    public boolean m23515d() {
        return this.f18320f;
    }

    /* renamed from: e */
    public int m23516e() {
        return this.f18319e;
    }

    /* renamed from: f */
    public String m23517f() {
        return this.f18315a;
    }

    /* renamed from: g */
    public Map<String, String> m23518g() {
        return this.f18318d;
    }

    /* renamed from: h */
    public String m23519h() {
        return this.f18316b;
    }

    /* renamed from: i */
    public InterfaceC8905a m23520i() {
        return this.f18321g;
    }

    /* renamed from: j */
    public int m23521j() {
        return this.f18317c;
    }

    /* renamed from: k */
    public boolean m23522k() {
        Map<String, String> map = this.f18318d;
        if (map == null || !map.containsKey("rewarded")) {
            return false;
        }
        return Boolean.parseBoolean(this.f18318d.get("rewarded"));
    }
}
