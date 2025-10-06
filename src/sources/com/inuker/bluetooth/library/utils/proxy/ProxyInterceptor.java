package com.inuker.bluetooth.library.utils.proxy;

import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public interface ProxyInterceptor {
    boolean onIntercept(Object obj, Method method, Object[] objArr);
}
