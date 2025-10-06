package com.bytedance.sdk.component.widget.p214a;

/* compiled from: BaseAdapterInstance.java */
/* renamed from: com.bytedance.sdk.component.widget.a.a */
/* loaded from: classes2.dex */
public class C2547a {

    /* renamed from: b */
    private static volatile C2547a f8778b;

    /* renamed from: a */
    private volatile InterfaceC2548b f8779a;

    private C2547a() {
    }

    /* renamed from: a */
    public static C2547a m13606a() {
        if (f8778b == null) {
            synchronized (C2547a.class) {
                if (f8778b == null) {
                    f8778b = new C2547a();
                }
            }
        }
        return f8778b;
    }

    /* renamed from: a */
    public void m13607a(InterfaceC2548b interfaceC2548b) {
        this.f8779a = interfaceC2548b;
    }

    /* renamed from: b */
    public InterfaceC2548b m13608b() {
        return this.f8779a;
    }
}
