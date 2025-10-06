package com.bytedance.sdk.component.e.a.f;

import com.bytedance.sdk.component.e.a.i;

/* compiled from: MyTrack.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile b f3802a;

    public static b a() {
        if (f3802a == null) {
            synchronized (b.class) {
                if (f3802a == null) {
                    f3802a = new c(i.g().f(), new f(i.g().f()));
                }
            }
        }
        return f3802a;
    }
}
