package com.bytedance.sdk.openadsdk.j.c;

/* compiled from: LogUploaderImplEmpty.java */
/* loaded from: classes2.dex */
class c implements a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile c f7366a;

    @Override // com.bytedance.sdk.openadsdk.j.c.a
    public void a() {
    }

    @Override // com.bytedance.sdk.openadsdk.j.c.a
    public void a(com.bytedance.sdk.openadsdk.j.a aVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.j.c.a
    public void a(com.bytedance.sdk.openadsdk.j.a aVar, boolean z) {
    }

    public static c b() {
        if (f7366a == null) {
            synchronized (c.class) {
                if (f7366a == null) {
                    f7366a = new c();
                }
            }
        }
        return f7366a;
    }

    private c() {
    }
}
