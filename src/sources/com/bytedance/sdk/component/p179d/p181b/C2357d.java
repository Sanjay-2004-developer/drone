package com.bytedance.sdk.component.p179d.p181b;

import com.bytedance.sdk.component.p179d.InterfaceC2399f;
import com.bytedance.sdk.component.p179d.InterfaceC2400g;
import java.util.Map;

/* compiled from: HttpResponse.java */
/* renamed from: com.bytedance.sdk.component.d.b.d */
/* loaded from: classes2.dex */
public class C2357d<T> implements InterfaceC2399f {

    /* renamed from: a */
    Map<String, String> f8042a;

    /* renamed from: b */
    private int f8043b;

    /* renamed from: c */
    private T f8044c;

    /* renamed from: d */
    private String f8045d;

    /* renamed from: e */
    private InterfaceC2400g f8046e;

    public C2357d(int i2, T t, String str) {
        this.f8043b = i2;
        this.f8044c = t;
        this.f8045d = str;
    }

    public C2357d(int i2, T t, String str, Map<String, String> map) {
        this(i2, t, str);
        this.f8042a = map;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2399f
    /* renamed from: a */
    public InterfaceC2400g mo12502a() {
        return this.f8046e;
    }

    /* renamed from: a */
    public void m12503a(InterfaceC2400g interfaceC2400g) {
        this.f8046e = interfaceC2400g;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2399f
    /* renamed from: b */
    public int mo12504b() {
        return this.f8043b;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2399f
    /* renamed from: c */
    public T mo12505c() {
        return this.f8044c;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2399f
    /* renamed from: d */
    public String mo12506d() {
        return this.f8045d;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2399f
    /* renamed from: e */
    public Map<String, String> mo12507e() {
        return this.f8042a;
    }
}
