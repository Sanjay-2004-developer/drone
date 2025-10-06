package com.bytedance.sdk.component.widget.a;

/* compiled from: BaseAdapterInstance.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    private static volatile a f4073b;

    /* renamed from: a, reason: collision with root package name */
    private volatile b f4074a;

    private a() {
    }

    public static a a() {
        if (f4073b == null) {
            synchronized (a.class) {
                if (f4073b == null) {
                    f4073b = new a();
                }
            }
        }
        return f4073b;
    }

    public void a(b bVar) {
        this.f4074a = bVar;
    }

    public b b() {
        return this.f4074a;
    }
}
