package com.ironsource.sdk;

import com.ironsource.sdk.constants.C7198a;
import java.util.HashMap;
import java.util.Map;
import p442q.InterfaceC8905a;

/* renamed from: com.ironsource.sdk.b */
/* loaded from: classes3.dex */
public class C7196b {

    /* renamed from: a */
    private final boolean f17367a;

    /* renamed from: b */
    private String f17368b;

    /* renamed from: c */
    private String f17369c;

    /* renamed from: d */
    private boolean f17370d;

    /* renamed from: e */
    private C7191a f17371e;

    /* renamed from: f */
    private Map<String, String> f17372f;

    /* renamed from: g */
    private InterfaceC8905a f17373g;

    /* renamed from: h */
    private boolean f17374h;

    C7196b(String str, String str2, boolean z, boolean z2, boolean z3, Map<String, String> map, InterfaceC8905a interfaceC8905a, C7191a c7191a) {
        this.f17368b = str;
        this.f17369c = str2;
        this.f17367a = z;
        this.f17370d = z2;
        this.f17372f = map;
        this.f17373g = interfaceC8905a;
        this.f17371e = c7191a;
        this.f17374h = z3;
    }

    /* renamed from: a */
    public Map<String, String> m23050a() {
        HashMap hashMap = new HashMap();
        hashMap.put("instanceId", this.f17368b);
        hashMap.put("instanceName", this.f17369c);
        hashMap.put("rewarded", Boolean.toString(this.f17367a));
        hashMap.put("inAppBidding", Boolean.toString(this.f17370d));
        hashMap.put("isOneFlow", Boolean.toString(this.f17374h));
        hashMap.put(C7198a.f17398q, String.valueOf(2));
        C7191a c7191a = this.f17371e;
        hashMap.put("width", c7191a != null ? Integer.toString(c7191a.m22977c()) : "0");
        C7191a c7191a2 = this.f17371e;
        hashMap.put("height", c7191a2 != null ? Integer.toString(c7191a2.m22975a()) : "0");
        C7191a c7191a3 = this.f17371e;
        hashMap.put("label", c7191a3 != null ? c7191a3.m22976b() : "");
        hashMap.put(C7198a.f17402u, Boolean.toString(m23056g()));
        Map<String, String> map = this.f17372f;
        if (map != null) {
            hashMap.putAll(map);
        }
        return hashMap;
    }

    /* renamed from: b */
    public final InterfaceC8905a m23051b() {
        return this.f17373g;
    }

    /* renamed from: c */
    public Map<String, String> m23052c() {
        return this.f17372f;
    }

    /* renamed from: d */
    public String m23053d() {
        return this.f17368b;
    }

    /* renamed from: e */
    public String m23054e() {
        return this.f17369c;
    }

    /* renamed from: f */
    public C7191a m23055f() {
        return this.f17371e;
    }

    /* renamed from: g */
    public boolean m23056g() {
        return m23055f() != null && m23055f().m22978d();
    }

    /* renamed from: h */
    public boolean m23057h() {
        return this.f17370d;
    }

    /* renamed from: i */
    public boolean m23058i() {
        return m23057h() || m23059j();
    }

    /* renamed from: j */
    public boolean m23059j() {
        return this.f17374h;
    }

    /* renamed from: k */
    public boolean m23060k() {
        return this.f17367a;
    }
}
