package com.facebook.ads.redexgen.p284X;

import java.lang.reflect.Proxy;

/* renamed from: com.facebook.ads.redexgen.X.5A */
/* loaded from: assets/audience_network.dex */
public final class C36255A {
    public static <T> T A00(T impl, Class<T> clazz) {
        ClassLoader classLoader = impl.getClass().getClassLoader();
        return clazz.cast(Proxy.newProxyInstance(classLoader, new Class[]{clazz}, new C362459(impl, classLoader)));
    }
}
