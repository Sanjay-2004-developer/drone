package com.bytedance.sdk.component.p189e.p190a.p204f;

import com.bytedance.sdk.component.p189e.p190a.C2480i;

/* compiled from: MyTrack.java */
/* renamed from: com.bytedance.sdk.component.e.a.f.a */
/* loaded from: classes2.dex */
public class C2471a {

    /* renamed from: a */
    private static volatile InterfaceC2472b f8500a;

    /* renamed from: a */
    public static InterfaceC2472b m13137a() {
        if (f8500a == null) {
            synchronized (InterfaceC2472b.class) {
                if (f8500a == null) {
                    f8500a = new C2473c(C2480i.m13173g().m13192f(), new C2476f(C2480i.m13173g().m13192f()));
                }
            }
        }
        return f8500a;
    }
}
