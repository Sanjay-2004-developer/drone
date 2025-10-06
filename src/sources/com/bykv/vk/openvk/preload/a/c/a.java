package com.bykv.vk.openvk.preload.a.c;

import com.bykv.vk.openvk.preload.a.b.b;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* compiled from: TypeToken.java */
/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: b, reason: collision with root package name */
    public final Class<? super T> f1927b;

    /* renamed from: c, reason: collision with root package name */
    public final Type f1928c;

    /* renamed from: d, reason: collision with root package name */
    final int f1929d;

    protected a() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        Type a2 = b.a(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        this.f1928c = a2;
        this.f1927b = (Class<? super T>) b.b(a2);
        this.f1929d = a2.hashCode();
    }

    private a(Type type) {
        Type a2 = b.a((Type) com.bykv.vk.openvk.preload.a.b.a.a(type));
        this.f1928c = a2;
        this.f1927b = (Class<? super T>) b.b(a2);
        this.f1929d = a2.hashCode();
    }

    public final int hashCode() {
        return this.f1929d;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && b.a(this.f1928c, ((a) obj).f1928c);
    }

    public final String toString() {
        return b.c(this.f1928c);
    }

    public static a<?> a(Type type) {
        return new a<>(type);
    }

    public static <T> a<T> a(Class<T> cls) {
        return new a<>(cls);
    }
}
