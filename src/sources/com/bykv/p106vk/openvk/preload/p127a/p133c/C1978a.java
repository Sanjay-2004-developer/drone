package com.bykv.p106vk.openvk.preload.p127a.p133c;

import com.bykv.p106vk.openvk.preload.p127a.p129b.C1947a;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1963b;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* compiled from: TypeToken.java */
/* renamed from: com.bykv.vk.openvk.preload.a.c.a */
/* loaded from: classes.dex */
public class C1978a<T> {

    /* renamed from: b */
    public final Class<? super T> f6427b;

    /* renamed from: c */
    public final Type f6428c;

    /* renamed from: d */
    final int f6429d;

    protected C1978a() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        Type m10795a = C1963b.m10795a(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        this.f6428c = m10795a;
        this.f6427b = (Class<? super T>) C1963b.m10801b(m10795a);
        this.f6429d = m10795a.hashCode();
    }

    private C1978a(Type type) {
        Type m10795a = C1963b.m10795a((Type) C1947a.m10728a(type));
        this.f6428c = m10795a;
        this.f6427b = (Class<? super T>) C1963b.m10801b(m10795a);
        this.f6429d = m10795a.hashCode();
    }

    public final int hashCode() {
        return this.f6429d;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1978a) && C1963b.m10800a(this.f6428c, ((C1978a) obj).f6428c);
    }

    public final String toString() {
        return C1963b.m10804c(this.f6428c);
    }

    /* renamed from: a */
    public static C1978a<?> m10851a(Type type) {
        return new C1978a<>(type);
    }

    /* renamed from: a */
    public static <T> C1978a<T> m10850a(Class<T> cls) {
        return new C1978a<>(cls);
    }
}
