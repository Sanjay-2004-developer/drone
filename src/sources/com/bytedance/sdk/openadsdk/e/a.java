package com.bytedance.sdk.openadsdk.e;

import android.util.SparseArray;
import com.bytedance.sdk.component.utils.l;
import java.lang.reflect.Method;

/* compiled from: BaseHook.java */
/* loaded from: classes2.dex */
public abstract class a implements c {

    /* renamed from: a, reason: collision with root package name */
    private final SparseArray<Method> f7259a;

    /* renamed from: b, reason: collision with root package name */
    private Object f7260b;

    public abstract String a();

    @Override // com.bytedance.sdk.openadsdk.e.c
    public <T> T a(int i2, Object... objArr) {
        Object obj;
        Method method = this.f7259a.get(i2);
        if (method == null || (obj = this.f7260b) == null) {
            l.d(a(), "call method " + i2 + " failed for null ");
            return null;
        }
        try {
            if (obj instanceof Class) {
                return (T) method.invoke(null, objArr);
            }
            return (T) method.invoke(obj, objArr);
        } catch (Throwable th) {
            l.d(a(), "call method " + i2 + " failed: " + th.getMessage());
            return null;
        }
    }
}
