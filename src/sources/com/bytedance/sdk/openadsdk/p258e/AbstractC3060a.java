package com.bytedance.sdk.openadsdk.p258e;

import android.util.SparseArray;
import com.bytedance.sdk.component.utils.C2528l;
import java.lang.reflect.Method;

/* compiled from: BaseHook.java */
/* renamed from: com.bytedance.sdk.openadsdk.e.a */
/* loaded from: classes2.dex */
public abstract class AbstractC3060a implements InterfaceC3062c {

    /* renamed from: a */
    private final SparseArray<Method> f12538a;

    /* renamed from: b */
    private Object f12539b;

    /* renamed from: a */
    public abstract String mo17698a();

    @Override // com.bytedance.sdk.openadsdk.p258e.InterfaceC3062c
    /* renamed from: a */
    public <T> T mo17697a(int i2, Object... objArr) {
        Object obj;
        Method method = this.f12538a.get(i2);
        if (method == null || (obj = this.f12539b) == null) {
            C2528l.m13486d(mo17698a(), "call method " + i2 + " failed for null ");
            return null;
        }
        try {
            if (obj instanceof Class) {
                return (T) method.invoke(null, objArr);
            }
            return (T) method.invoke(obj, objArr);
        } catch (Throwable th) {
            C2528l.m13486d(mo17698a(), "call method " + i2 + " failed: " + th.getMessage());
            return null;
        }
    }
}
