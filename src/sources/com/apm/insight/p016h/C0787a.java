package com.apm.insight.p016h;

import android.util.Log;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.apm.insight.h.a */
/* loaded from: classes.dex */
public class C0787a {

    /* renamed from: a */
    private static final Map<Class<?>, Class<?>> f1186a;

    /* renamed from: com.apm.insight.h.a$a */
    public static class a<T> {

        /* renamed from: a */
        public final Class<? extends T> f1187a;

        /* renamed from: b */
        public final T f1188b;
    }

    static {
        HashMap hashMap = new HashMap();
        f1186a = hashMap;
        hashMap.put(Boolean.class, Boolean.TYPE);
        hashMap.put(Byte.class, Byte.TYPE);
        hashMap.put(Character.class, Character.TYPE);
        hashMap.put(Short.class, Short.TYPE);
        hashMap.put(Integer.class, Integer.TYPE);
        hashMap.put(Float.class, Float.TYPE);
        hashMap.put(Long.class, Long.TYPE);
        hashMap.put(Double.class, Double.TYPE);
        hashMap.put(Boolean.TYPE, Boolean.TYPE);
        hashMap.put(Byte.TYPE, Byte.TYPE);
        hashMap.put(Character.TYPE, Character.TYPE);
        hashMap.put(Short.TYPE, Short.TYPE);
        hashMap.put(Integer.TYPE, Integer.TYPE);
        hashMap.put(Float.TYPE, Float.TYPE);
        hashMap.put(Long.TYPE, Long.TYPE);
        hashMap.put(Double.TYPE, Double.TYPE);
    }

    /* renamed from: a */
    public static <T> T m1447a(Class<?> cls, String str, Object... objArr) {
        return (T) m1449a(cls, str, m1452a(objArr)).invoke(null, m1453b(objArr));
    }

    /* renamed from: a */
    public static <T> T m1448a(String str, String str2, Object... objArr) {
        try {
            return (T) m1447a(Class.forName(str), str2, objArr);
        } catch (Exception e2) {
            Log.w("JavaCalls", "Meet exception when call Method '" + str2 + "' in " + str, e2);
            return null;
        }
    }

    /* renamed from: a */
    private static Method m1449a(Class<?> cls, String str, Class<?>... clsArr) {
        Method m1450a = m1450a(cls.getDeclaredMethods(), str, clsArr);
        if (m1450a != null) {
            m1450a.setAccessible(true);
            return m1450a;
        }
        if (cls.getSuperclass() != null) {
            return m1449a((Class<?>) cls.getSuperclass(), str, clsArr);
        }
        throw new NoSuchMethodException();
    }

    /* renamed from: a */
    private static Method m1450a(Method[] methodArr, String str, Class<?>[] clsArr) {
        if (str == null) {
            throw new NullPointerException("Method name must not be null.");
        }
        for (Method method : methodArr) {
            if (method.getName().equals(str) && m1451a(method.getParameterTypes(), clsArr)) {
                return method;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m1451a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr == null) {
            return clsArr2 == null || clsArr2.length == 0;
        }
        if (clsArr2 == null) {
            return clsArr.length == 0;
        }
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i2 = 0; i2 < clsArr.length; i2++) {
            if (!clsArr[i2].isAssignableFrom(clsArr2[i2])) {
                Map<Class<?>, Class<?>> map = f1186a;
                if (!map.containsKey(clsArr[i2]) || !map.get(clsArr[i2]).equals(map.get(clsArr2[i2]))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    private static Class<?>[] m1452a(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj == null || !(obj instanceof a)) {
                clsArr[i2] = obj == null ? null : obj.getClass();
            } else {
                clsArr[i2] = ((a) obj).f1187a;
            }
        }
        return clsArr;
    }

    /* renamed from: b */
    private static Object[] m1453b(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Object[] objArr2 = new Object[objArr.length];
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj == null || !(obj instanceof a)) {
                objArr2[i2] = obj;
            } else {
                objArr2[i2] = ((a) obj).f1188b;
            }
        }
        return objArr2;
    }
}
