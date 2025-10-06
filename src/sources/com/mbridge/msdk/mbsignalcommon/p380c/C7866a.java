package com.mbridge.msdk.mbsignalcommon.p380c;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: Mapping.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.c.a */
/* loaded from: classes3.dex */
public final class C7866a {

    /* renamed from: a */
    private static a f21872a;

    /* compiled from: Mapping.java */
    /* renamed from: com.mbridge.msdk.mbsignalcommon.c.a$a */
    public interface a {
        /* renamed from: a */
        boolean m27024a(b.a aVar);
    }

    /* compiled from: Mapping.java */
    /* renamed from: com.mbridge.msdk.mbsignalcommon.c.a$b */
    public static abstract class b {

        /* compiled from: Mapping.java */
        /* renamed from: com.mbridge.msdk.mbsignalcommon.c.a$b$a */
        public static class a extends Throwable {

            /* renamed from: a */
            private Class<?> f21873a;

            /* renamed from: b */
            private String f21874b;

            public a(String str) {
                super(str);
            }

            public a(Exception exc) {
                super(exc);
            }

            @Override // java.lang.Throwable
            public final String toString() {
                if (getCause() == null) {
                    return super.toString();
                }
                return getClass().getName() + ": " + getCause();
            }

            /* renamed from: a */
            public final void m27025a(Class<?> cls) {
                this.f21873a = cls;
            }

            /* renamed from: a */
            public final void m27026a(String str) {
                this.f21874b = str;
            }
        }
    }

    /* compiled from: Mapping.java */
    /* renamed from: com.mbridge.msdk.mbsignalcommon.c.a$d */
    public static class d {

        /* renamed from: a */
        protected final Method f21876a;

        /* renamed from: a */
        public final Object m27028a(Object obj, Object... objArr) throws IllegalArgumentException, InvocationTargetException {
            try {
                return this.f21876a.invoke(obj, objArr);
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
                return null;
            }
        }

        d(Class<?> cls, String str, Class<?>[] clsArr, int i2) throws b.a {
            Method method = null;
            if (cls == null) {
                return;
            }
            while (cls != Object.class) {
                try {
                    method = cls.getDeclaredMethod(str, clsArr);
                    break;
                } catch (NoSuchMethodException e2) {
                    e2.printStackTrace();
                    cls = cls.getSuperclass();
                } catch (SecurityException e3) {
                    try {
                        try {
                            e3.printStackTrace();
                            cls = cls.getSuperclass();
                        } catch (Exception e4) {
                            b.a aVar = new b.a(e4);
                            aVar.m27025a(cls);
                            aVar.m27026a(str);
                            C7866a.m27023b(aVar);
                        }
                    } finally {
                        this.f21876a = method;
                    }
                }
            }
            if (i2 > 0 && (method.getModifiers() & i2) != i2) {
                C7866a.m27023b(new b.a(method + " does not match modifiers: " + i2));
            }
            method.setAccessible(true);
        }

        /* renamed from: a */
        public final Method m27029a() {
            return this.f21876a;
        }
    }

    /* compiled from: Mapping.java */
    /* renamed from: com.mbridge.msdk.mbsignalcommon.c.a$c */
    public static class c<C> {

        /* renamed from: a */
        protected Class<C> f21875a;

        /* renamed from: a */
        public final d m27027a(String str, Class<?>... clsArr) throws b.a {
            return new d(this.f21875a, str, clsArr, 0);
        }

        public c(Class<C> cls) {
            this.f21875a = cls;
        }
    }

    /* renamed from: a */
    public static <T> c<T> m27021a(ClassLoader classLoader, String str) throws b.a {
        try {
            return new c<>(classLoader.loadClass(str));
        } catch (Exception e2) {
            m27023b(new b.a(e2));
            return new c<>(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m27023b(b.a aVar) throws b.a {
        a aVar2 = f21872a;
        if (aVar2 == null) {
            throw aVar;
        }
        if (!aVar2.m27024a(aVar)) {
            throw aVar;
        }
    }
}
