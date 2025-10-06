package com.bytedance.sdk.component.d.b;

import com.bytedance.sdk.component.d.f;
import com.bytedance.sdk.component.d.g;
import java.util.Map;

/* compiled from: HttpResponse.java */
/* loaded from: classes2.dex */
public class d<T> implements f {

    /* renamed from: a, reason: collision with root package name */
    Map<String, String> f3400a;

    /* renamed from: b, reason: collision with root package name */
    private int f3401b;

    /* renamed from: c, reason: collision with root package name */
    private T f3402c;

    /* renamed from: d, reason: collision with root package name */
    private String f3403d;

    /* renamed from: e, reason: collision with root package name */
    private g f3404e;

    public d(int i2, T t, String str) {
        this.f3401b = i2;
        this.f3402c = t;
        this.f3403d = str;
    }

    public d(int i2, T t, String str, Map<String, String> map) {
        this(i2, t, str);
        this.f3400a = map;
    }

    @Override // com.bytedance.sdk.component.d.f
    public g a() {
        return this.f3404e;
    }

    public void a(g gVar) {
        this.f3404e = gVar;
    }

    @Override // com.bytedance.sdk.component.d.f
    public int b() {
        return this.f3401b;
    }

    @Override // com.bytedance.sdk.component.d.f
    public T c() {
        return this.f3402c;
    }

    @Override // com.bytedance.sdk.component.d.f
    public String d() {
        return this.f3403d;
    }

    @Override // com.bytedance.sdk.component.d.f
    public Map<String, String> e() {
        return this.f3400a;
    }
}
