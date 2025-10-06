package com.bytedance.sdk.component.p179d.p182c;

import com.bytedance.sdk.component.p179d.InterfaceC2400g;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import java.util.Map;

/* compiled from: ImageResponse.java */
/* renamed from: com.bytedance.sdk.component.d.c.d */
/* loaded from: classes2.dex */
public class C2379d<T> implements InterfaceC2404k {

    /* renamed from: a */
    private String f8200a;

    /* renamed from: b */
    private String f8201b;

    /* renamed from: c */
    private T f8202c;

    /* renamed from: d */
    private T f8203d;

    /* renamed from: e */
    private int f8204e;

    /* renamed from: f */
    private int f8205f;

    /* renamed from: g */
    private Map<String, String> f8206g;

    /* renamed from: h */
    private boolean f8207h;

    /* renamed from: i */
    private boolean f8208i;

    /* renamed from: j */
    private InterfaceC2400g f8209j;

    /* renamed from: k */
    private int f8210k;

    /* renamed from: a */
    public C2379d m12686a(C2375c c2375c, T t) {
        this.f8202c = t;
        this.f8200a = c2375c.mo12622e();
        this.f8201b = c2375c.mo12611a();
        this.f8204e = c2375c.mo12618b();
        this.f8205f = c2375c.mo12620c();
        this.f8208i = c2375c.m12632o();
        this.f8209j = c2375c.m12633p();
        this.f8210k = c2375c.m12634q();
        return this;
    }

    /* renamed from: a */
    public C2379d m12687a(C2375c c2375c, T t, Map<String, String> map, boolean z) {
        this.f8206g = map;
        this.f8207h = z;
        return m12686a(c2375c, t);
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2404k
    /* renamed from: a */
    public String mo12688a() {
        return this.f8201b;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2404k
    /* renamed from: b */
    public T mo12690b() {
        return this.f8202c;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2404k
    /* renamed from: c */
    public T mo12691c() {
        return this.f8203d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.p179d.InterfaceC2404k
    /* renamed from: a */
    public void mo12689a(Object obj) {
        this.f8203d = this.f8202c;
        this.f8202c = obj;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2404k
    /* renamed from: d */
    public Map<String, String> mo12692d() {
        return this.f8206g;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2404k
    /* renamed from: e */
    public boolean mo12693e() {
        return this.f8208i;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2404k
    /* renamed from: f */
    public int mo12694f() {
        return this.f8210k;
    }
}
