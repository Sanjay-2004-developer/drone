package com.bykv.p106vk.openvk.preload.p127a.p129b;

import com.bykv.p106vk.openvk.preload.p127a.C1991l;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC1987h;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p132b.AbstractC1965b;
import com.bykv.p106vk.openvk.preload.p127a.p133c.C1978a;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* compiled from: ConstructorConstructor.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.c */
/* loaded from: classes.dex */
public final class C1967c {

    /* renamed from: a */
    private final Map<Type, InterfaceC1987h<?>> f6352a;

    /* renamed from: b */
    private final AbstractC1965b f6353b = AbstractC1965b.m10809a();

    public C1967c(Map<Type, InterfaceC1987h<?>> map) {
        this.f6352a = map;
    }

    /* renamed from: a */
    private <T> InterfaceC1973i<T> m10813a(Class<? super T> cls) {
        try {
            final Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f6353b.mo10808a(declaredConstructor);
            }
            return new InterfaceC1973i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.8
                @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i
                /* renamed from: a */
                public final T mo10815a() {
                    try {
                        return (T) declaredConstructor.newInstance(null);
                    } catch (IllegalAccessException e2) {
                        throw new AssertionError(e2);
                    } catch (InstantiationException e3) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e3);
                    } catch (InvocationTargetException e4) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e4.getTargetException());
                    }
                }
            };
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final String toString() {
        return this.f6352a.toString();
    }

    /* renamed from: a */
    public final <T> InterfaceC1973i<T> m10814a(C1978a<T> c1978a) {
        InterfaceC1973i<T> interfaceC1973i;
        final Type type = c1978a.f6428c;
        final Class<? super T> cls = c1978a.f6427b;
        final InterfaceC1987h<?> interfaceC1987h = this.f6352a.get(type);
        if (interfaceC1987h != null) {
            return new InterfaceC1973i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.1
                @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i
                /* renamed from: a */
                public final T mo10815a() {
                    return (T) interfaceC1987h.m10898a();
                }
            };
        }
        final InterfaceC1987h<?> interfaceC1987h2 = this.f6352a.get(cls);
        if (interfaceC1987h2 != null) {
            return new InterfaceC1973i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.7
                @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i
                /* renamed from: a */
                public final T mo10815a() {
                    return (T) interfaceC1987h2.m10898a();
                }
            };
        }
        InterfaceC1973i<T> m10813a = m10813a(cls);
        if (m10813a != null) {
            return m10813a;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                interfaceC1973i = new InterfaceC1973i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.9
                    @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i
                    /* renamed from: a */
                    public final T mo10815a() {
                        return (T) new TreeSet();
                    }
                };
            } else if (EnumSet.class.isAssignableFrom(cls)) {
                interfaceC1973i = new InterfaceC1973i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.10
                    @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i
                    /* renamed from: a */
                    public final T mo10815a() {
                        Type type2 = type;
                        if (type2 instanceof ParameterizedType) {
                            Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                            if (type3 instanceof Class) {
                                return (T) EnumSet.noneOf((Class) type3);
                            }
                            throw new C1991l("Invalid EnumSet type: " + type.toString());
                        }
                        throw new C1991l("Invalid EnumSet type: " + type.toString());
                    }
                };
            } else if (Set.class.isAssignableFrom(cls)) {
                interfaceC1973i = new InterfaceC1973i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.11
                    @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i
                    /* renamed from: a */
                    public final T mo10815a() {
                        return (T) new LinkedHashSet();
                    }
                };
            } else if (Queue.class.isAssignableFrom(cls)) {
                interfaceC1973i = new InterfaceC1973i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.12
                    @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i
                    /* renamed from: a */
                    public final T mo10815a() {
                        return (T) new ArrayDeque();
                    }
                };
            } else {
                interfaceC1973i = new InterfaceC1973i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.13
                    @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i
                    /* renamed from: a */
                    public final T mo10815a() {
                        return (T) new ArrayList();
                    }
                };
            }
        } else if (!Map.class.isAssignableFrom(cls)) {
            interfaceC1973i = null;
        } else if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
            interfaceC1973i = new InterfaceC1973i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.14
                @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i
                /* renamed from: a */
                public final T mo10815a() {
                    return (T) new ConcurrentSkipListMap();
                }
            };
        } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
            interfaceC1973i = new InterfaceC1973i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.2
                @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i
                /* renamed from: a */
                public final T mo10815a() {
                    return (T) new ConcurrentHashMap();
                }
            };
        } else if (SortedMap.class.isAssignableFrom(cls)) {
            interfaceC1973i = new InterfaceC1973i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.3
                @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i
                /* renamed from: a */
                public final T mo10815a() {
                    return (T) new TreeMap();
                }
            };
        } else if ((type instanceof ParameterizedType) && !String.class.isAssignableFrom(C1978a.m10851a(((ParameterizedType) type).getActualTypeArguments()[0]).f6427b)) {
            interfaceC1973i = new InterfaceC1973i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.4
                @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i
                /* renamed from: a */
                public final T mo10815a() {
                    return (T) new LinkedHashMap();
                }
            };
        } else {
            interfaceC1973i = new InterfaceC1973i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.5
                @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i
                /* renamed from: a */
                public final T mo10815a() {
                    return (T) new C1972h();
                }
            };
        }
        return interfaceC1973i != null ? interfaceC1973i : new InterfaceC1973i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.6

            /* renamed from: d */
            private final AbstractC1976l f6370d = AbstractC1976l.m10847a();

            @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i
            /* renamed from: a */
            public final T mo10815a() {
                try {
                    return (T) this.f6370d.mo10849a(cls);
                } catch (Exception e2) {
                    throw new RuntimeException("Unable to invoke no-args constructor for " + type + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e2);
                }
            }
        };
    }
}
