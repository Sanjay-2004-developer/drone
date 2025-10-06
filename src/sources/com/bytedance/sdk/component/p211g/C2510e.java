package com.bytedance.sdk.component.p211g;

/* compiled from: TTBaseExecutor.java */
/* renamed from: com.bytedance.sdk.component.g.e */
/* loaded from: classes2.dex */
public class C2510e {

    /* renamed from: a */
    private static InterfaceC2515j f8685a = new InterfaceC2515j() { // from class: com.bytedance.sdk.component.g.e.1
        @Override // com.bytedance.sdk.component.p211g.InterfaceC2515j
        public ThreadFactoryC2514i createThreadFactory(int i2, String str) {
            return new ThreadFactoryC2514i(i2, str);
        }
    };

    /* renamed from: a */
    public static void m13392a(InterfaceC2515j interfaceC2515j) {
        f8685a = interfaceC2515j;
    }

    /* renamed from: a */
    public static InterfaceC2515j m13391a() {
        return f8685a;
    }
}
