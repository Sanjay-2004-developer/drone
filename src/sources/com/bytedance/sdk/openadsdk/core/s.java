package com.bytedance.sdk.openadsdk.core;

/* compiled from: SingleAppData.java */
/* loaded from: classes2.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    private static s f6726a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.model.a f6727b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.model.q f6728c;

    /* renamed from: d, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.apiImpl.d.a f6729d;

    /* renamed from: e, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.apiImpl.b.b f6730e;

    /* renamed from: f, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.apiImpl.c.b f6731f;

    private s() {
    }

    public static s a() {
        if (f6726a == null) {
            f6726a = new s();
        }
        return f6726a;
    }

    public com.bytedance.sdk.openadsdk.core.model.q b() {
        return this.f6728c;
    }

    public void a(com.bytedance.sdk.openadsdk.core.model.q qVar) {
        this.f6728c = qVar;
    }

    public com.bytedance.sdk.openadsdk.apiImpl.d.a c() {
        return this.f6729d;
    }

    public com.bytedance.sdk.openadsdk.apiImpl.b.b d() {
        return this.f6730e;
    }

    public com.bytedance.sdk.openadsdk.apiImpl.c.b e() {
        return this.f6731f;
    }

    public void a(com.bytedance.sdk.openadsdk.apiImpl.b.b bVar) {
        this.f6730e = bVar;
    }

    public void a(com.bytedance.sdk.openadsdk.apiImpl.d.a aVar) {
        this.f6729d = aVar;
    }

    public void a(com.bytedance.sdk.openadsdk.apiImpl.c.b bVar) {
        this.f6731f = bVar;
    }

    public void f() {
        this.f6728c = null;
        this.f6727b = null;
        this.f6729d = null;
        this.f6730e = null;
        this.f6731f = null;
    }

    public com.bytedance.sdk.openadsdk.core.model.a g() {
        return this.f6727b;
    }

    public void a(com.bytedance.sdk.openadsdk.core.model.a aVar) {
        this.f6727b = aVar;
    }
}
