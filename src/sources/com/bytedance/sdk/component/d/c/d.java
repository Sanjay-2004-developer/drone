package com.bytedance.sdk.component.d.c;

import com.bytedance.sdk.component.d.k;
import java.util.Map;

/* compiled from: ImageResponse.java */
/* loaded from: classes2.dex */
public class d<T> implements k {

    /* renamed from: a, reason: collision with root package name */
    private String f3544a;

    /* renamed from: b, reason: collision with root package name */
    private String f3545b;

    /* renamed from: c, reason: collision with root package name */
    private T f3546c;

    /* renamed from: d, reason: collision with root package name */
    private T f3547d;

    /* renamed from: e, reason: collision with root package name */
    private int f3548e;

    /* renamed from: f, reason: collision with root package name */
    private int f3549f;

    /* renamed from: g, reason: collision with root package name */
    private Map<String, String> f3550g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f3551h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f3552i;

    /* renamed from: j, reason: collision with root package name */
    private com.bytedance.sdk.component.d.g f3553j;

    /* renamed from: k, reason: collision with root package name */
    private int f3554k;

    public d a(c cVar, T t) {
        this.f3546c = t;
        this.f3544a = cVar.e();
        this.f3545b = cVar.a();
        this.f3548e = cVar.b();
        this.f3549f = cVar.c();
        this.f3552i = cVar.o();
        this.f3553j = cVar.p();
        this.f3554k = cVar.q();
        return this;
    }

    public d a(c cVar, T t, Map<String, String> map, boolean z) {
        this.f3550g = map;
        this.f3551h = z;
        return a(cVar, t);
    }

    @Override // com.bytedance.sdk.component.d.k
    public String a() {
        return this.f3545b;
    }

    @Override // com.bytedance.sdk.component.d.k
    public T b() {
        return this.f3546c;
    }

    @Override // com.bytedance.sdk.component.d.k
    public T c() {
        return this.f3547d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.d.k
    public void a(Object obj) {
        this.f3547d = this.f3546c;
        this.f3546c = obj;
    }

    @Override // com.bytedance.sdk.component.d.k
    public Map<String, String> d() {
        return this.f3550g;
    }

    @Override // com.bytedance.sdk.component.d.k
    public boolean e() {
        return this.f3552i;
    }

    @Override // com.bytedance.sdk.component.d.k
    public int f() {
        return this.f3554k;
    }
}
