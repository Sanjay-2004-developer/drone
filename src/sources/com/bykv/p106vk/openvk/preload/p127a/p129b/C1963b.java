package com.bykv.p106vk.openvk.preload.p127a.p129b;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;
import okhttp3.HttpUrl;

/* compiled from: $Gson$Types.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.b */
/* loaded from: classes.dex */
public final class C1963b {

    /* renamed from: a */
    static final Type[] f6341a = new Type[0];

    /* renamed from: f */
    private static GenericArrayType m10807f(Type type) {
        return new a(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.bykv.vk.openvk.preload.a.b.b$a] */
    /* renamed from: a */
    public static Type m10795a(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.isArray()) {
                cls = new a(m10795a((Type) cls.getComponentType()));
            }
            return cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    /* renamed from: b */
    public static Class<?> m10801b(Type type) {
        while (!(type instanceof Class)) {
            if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                C1947a.m10729a(rawType instanceof Class);
                return (Class) rawType;
            }
            if (type instanceof GenericArrayType) {
                return Array.newInstance(m10801b(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
            }
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (type instanceof WildcardType) {
                type = ((WildcardType) type).getUpperBounds()[0];
            } else {
                throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
            }
        }
        return (Class) type;
    }

    /* renamed from: a */
    public static boolean m10800a(Type type, Type type2) {
        while (type != type2) {
            if (type instanceof Class) {
                return type.equals(type2);
            }
            if (type instanceof ParameterizedType) {
                if (!(type2 instanceof ParameterizedType)) {
                    return false;
                }
                ParameterizedType parameterizedType = (ParameterizedType) type;
                ParameterizedType parameterizedType2 = (ParameterizedType) type2;
                Type ownerType = parameterizedType.getOwnerType();
                Type ownerType2 = parameterizedType2.getOwnerType();
                return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
            }
            if (type instanceof GenericArrayType) {
                if (!(type2 instanceof GenericArrayType)) {
                    return false;
                }
                type = ((GenericArrayType) type).getGenericComponentType();
                type2 = ((GenericArrayType) type2).getGenericComponentType();
            } else {
                if (type instanceof WildcardType) {
                    if (!(type2 instanceof WildcardType)) {
                        return false;
                    }
                    WildcardType wildcardType = (WildcardType) type;
                    WildcardType wildcardType2 = (WildcardType) type2;
                    return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
                }
                if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
                    return false;
                }
                TypeVariable typeVariable = (TypeVariable) type;
                TypeVariable typeVariable2 = (TypeVariable) type2;
                return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
            }
        }
        return true;
    }

    /* renamed from: a */
    static int m10794a(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    /* renamed from: c */
    public static String m10804c(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* renamed from: a */
    private static Type m10797a(Type type, Class<?> cls, Class<?> cls2) {
        Class<?> superclass;
        Type genericSuperclass;
        while (cls2 != cls) {
            if (cls2.isInterface()) {
                Class<?>[] interfaces = cls.getInterfaces();
                int length = interfaces.length;
                for (int i2 = 0; i2 < length; i2++) {
                    Class<?> cls3 = interfaces[i2];
                    if (cls3 == cls2) {
                        return cls.getGenericInterfaces()[i2];
                    }
                    if (cls2.isAssignableFrom(cls3)) {
                        genericSuperclass = cls.getGenericInterfaces()[i2];
                        superclass = interfaces[i2];
                        break;
                    }
                }
            }
            if (!cls.isInterface()) {
                while (cls != Object.class) {
                    superclass = cls.getSuperclass();
                    if (superclass == cls2) {
                        return cls.getGenericSuperclass();
                    }
                    if (cls2.isAssignableFrom(superclass)) {
                        genericSuperclass = cls.getGenericSuperclass();
                        Type type2 = genericSuperclass;
                        cls = superclass;
                        type = type2;
                    } else {
                        cls = superclass;
                    }
                }
            }
            return cls2;
        }
        return type;
    }

    /* renamed from: b */
    private static Type m10802b(Type type, Class<?> cls, Class<?> cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        C1947a.m10729a(cls2.isAssignableFrom(cls));
        return m10798a(type, cls, m10797a(type, cls, cls2));
    }

    /* renamed from: d */
    public static Type m10805d(Type type) {
        if (type instanceof GenericArrayType) {
            return ((GenericArrayType) type).getGenericComponentType();
        }
        return ((Class) type).getComponentType();
    }

    /* renamed from: a */
    public static Type m10796a(Type type, Class<?> cls) {
        Type m10802b = m10802b(type, cls, Collection.class);
        if (m10802b instanceof WildcardType) {
            m10802b = ((WildcardType) m10802b).getUpperBounds()[0];
        }
        if (m10802b instanceof ParameterizedType) {
            return ((ParameterizedType) m10802b).getActualTypeArguments()[0];
        }
        return Object.class;
    }

    /* renamed from: b */
    public static Type[] m10803b(Type type, Class<?> cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type m10802b = m10802b(type, cls, Map.class);
        return m10802b instanceof ParameterizedType ? ((ParameterizedType) m10802b).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    /* renamed from: a */
    public static Type m10798a(Type type, Class<?> cls, Type type2) {
        return m10799a(type, cls, type2, new HashSet());
    }

    /* renamed from: a */
    private static Type m10799a(Type type, Class<?> cls, Type type2, Collection<TypeVariable> collection) {
        TypeVariable typeVariable;
        do {
            int i2 = 0;
            if (type2 instanceof TypeVariable) {
                typeVariable = (TypeVariable) type2;
                if (collection.contains(typeVariable)) {
                    return type2;
                }
                collection.add(typeVariable);
                GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
                Class cls2 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
                if (cls2 != null) {
                    Type m10797a = m10797a(type, cls, (Class<?>) cls2);
                    if (m10797a instanceof ParameterizedType) {
                        TypeVariable[] typeParameters = cls2.getTypeParameters();
                        int length = typeParameters.length;
                        while (i2 < length) {
                            if (typeVariable.equals(typeParameters[i2])) {
                                type2 = ((ParameterizedType) m10797a).getActualTypeArguments()[i2];
                            } else {
                                i2++;
                            }
                        }
                        throw new NoSuchElementException();
                    }
                }
                type2 = typeVariable;
            } else {
                if (type2 instanceof Class) {
                    Class cls3 = (Class) type2;
                    if (cls3.isArray()) {
                        Class<?> componentType = cls3.getComponentType();
                        Type m10799a = m10799a(type, cls, componentType, collection);
                        return componentType == m10799a ? cls3 : m10807f(m10799a);
                    }
                }
                if (type2 instanceof GenericArrayType) {
                    GenericArrayType genericArrayType = (GenericArrayType) type2;
                    Type genericComponentType = genericArrayType.getGenericComponentType();
                    Type m10799a2 = m10799a(type, cls, genericComponentType, collection);
                    return genericComponentType == m10799a2 ? genericArrayType : m10807f(m10799a2);
                }
                if (type2 instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type2;
                    Type ownerType = parameterizedType.getOwnerType();
                    Type m10799a3 = m10799a(type, cls, ownerType, collection);
                    boolean z = m10799a3 != ownerType;
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    int length2 = actualTypeArguments.length;
                    while (i2 < length2) {
                        Type m10799a4 = m10799a(type, cls, actualTypeArguments[i2], collection);
                        if (m10799a4 != actualTypeArguments[i2]) {
                            if (!z) {
                                actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                z = true;
                            }
                            actualTypeArguments[i2] = m10799a4;
                        }
                        i2++;
                    }
                    return z ? new b(m10799a3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
                }
                boolean z2 = type2 instanceof WildcardType;
                Type type3 = type2;
                if (z2) {
                    WildcardType wildcardType = (WildcardType) type2;
                    Type[] lowerBounds = wildcardType.getLowerBounds();
                    Type[] upperBounds = wildcardType.getUpperBounds();
                    if (lowerBounds.length == 1) {
                        Type m10799a5 = m10799a(type, cls, lowerBounds[0], collection);
                        type3 = wildcardType;
                        if (m10799a5 != lowerBounds[0]) {
                            return new c(new Type[]{Object.class}, m10799a5 instanceof WildcardType ? ((WildcardType) m10799a5).getLowerBounds() : new Type[]{m10799a5});
                        }
                    } else {
                        type3 = wildcardType;
                        if (upperBounds.length == 1) {
                            Type m10799a6 = m10799a(type, cls, upperBounds[0], collection);
                            type3 = wildcardType;
                            if (m10799a6 != upperBounds[0]) {
                                return new c(m10799a6 instanceof WildcardType ? ((WildcardType) m10799a6).getUpperBounds() : new Type[]{m10799a6}, f6341a);
                            }
                        }
                    }
                }
                return type3;
            }
        } while (type2 != typeVariable);
        return type2;
    }

    /* renamed from: e */
    static void m10806e(Type type) {
        C1947a.m10729a(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    /* compiled from: $Gson$Types.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.b.b$b */
    static final class b implements Serializable, ParameterizedType {

        /* renamed from: a */
        private final Type f6344a;

        /* renamed from: b */
        private final Type f6345b;

        /* renamed from: c */
        private final Type[] f6346c;

        public b(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z = true;
                boolean z2 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
                if (type == null && !z2) {
                    z = false;
                }
                C1947a.m10729a(z);
            }
            this.f6344a = type == null ? null : C1963b.m10795a(type);
            this.f6345b = C1963b.m10795a(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.f6346c = typeArr2;
            int length = typeArr2.length;
            for (int i2 = 0; i2 < length; i2++) {
                C1947a.m10728a(this.f6346c[i2]);
                C1963b.m10806e(this.f6346c[i2]);
                Type[] typeArr3 = this.f6346c;
                typeArr3[i2] = C1963b.m10795a(typeArr3[i2]);
            }
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type[] getActualTypeArguments() {
            return (Type[]) this.f6346c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getRawType() {
            return this.f6345b;
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getOwnerType() {
            return this.f6344a;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C1963b.m10800a(this, (ParameterizedType) obj);
        }

        public final int hashCode() {
            return (Arrays.hashCode(this.f6346c) ^ this.f6345b.hashCode()) ^ C1963b.m10794a((Object) this.f6344a);
        }

        public final String toString() {
            int length = this.f6346c.length;
            if (length == 0) {
                return C1963b.m10804c(this.f6345b);
            }
            StringBuilder sb = new StringBuilder((length + 1) * 30);
            sb.append(C1963b.m10804c(this.f6345b));
            sb.append("<");
            sb.append(C1963b.m10804c(this.f6346c[0]));
            for (int i2 = 1; i2 < length; i2++) {
                sb.append(", ");
                sb.append(C1963b.m10804c(this.f6346c[i2]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    /* compiled from: $Gson$Types.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.b.b$a */
    static final class a implements Serializable, GenericArrayType {

        /* renamed from: a */
        private final Type f6342a;

        public a(Type type) {
            this.f6342a = C1963b.m10795a(type);
        }

        @Override // java.lang.reflect.GenericArrayType
        public final Type getGenericComponentType() {
            return this.f6342a;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C1963b.m10800a(this, (GenericArrayType) obj);
        }

        public final int hashCode() {
            return this.f6342a.hashCode();
        }

        public final String toString() {
            return C1963b.m10804c(this.f6342a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
    }

    /* compiled from: $Gson$Types.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.b.b$c */
    static final class c implements Serializable, WildcardType {

        /* renamed from: a */
        private final Type f6350a;

        /* renamed from: b */
        private final Type f6351b;

        public c(Type[] typeArr, Type[] typeArr2) {
            C1947a.m10729a(typeArr2.length <= 1);
            C1947a.m10729a(typeArr.length == 1);
            if (typeArr2.length == 1) {
                C1947a.m10728a(typeArr2[0]);
                C1963b.m10806e(typeArr2[0]);
                C1947a.m10729a(typeArr[0] == Object.class);
                this.f6351b = C1963b.m10795a(typeArr2[0]);
                this.f6350a = Object.class;
                return;
            }
            C1947a.m10728a(typeArr[0]);
            C1963b.m10806e(typeArr[0]);
            this.f6351b = null;
            this.f6350a = C1963b.m10795a(typeArr[0]);
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getUpperBounds() {
            return new Type[]{this.f6350a};
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getLowerBounds() {
            Type type = this.f6351b;
            return type != null ? new Type[]{type} : C1963b.f6341a;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C1963b.m10800a(this, (WildcardType) obj);
        }

        public final int hashCode() {
            Type type = this.f6351b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f6350a.hashCode() + 31);
        }

        public final String toString() {
            if (this.f6351b != null) {
                return "? super " + C1963b.m10804c(this.f6351b);
            }
            if (this.f6350a == Object.class) {
                return "?";
            }
            return "? extends " + C1963b.m10804c(this.f6350a);
        }
    }
}
