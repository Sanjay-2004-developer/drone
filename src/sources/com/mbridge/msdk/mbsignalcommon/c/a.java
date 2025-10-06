package com.mbridge.msdk.mbsignalcommon.c;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: Mapping.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static InterfaceC0278a f14886a;

    /* compiled from: Mapping.java */
    /* renamed from: com.mbridge.msdk.mbsignalcommon.c.a$a, reason: collision with other inner class name */
    public interface InterfaceC0278a {
        boolean a(b.C0279a c0279a);
    }

    /* compiled from: Mapping.java */
    public static abstract class b {

        /* compiled from: Mapping.java */
        /* renamed from: com.mbridge.msdk.mbsignalcommon.c.a$b$a, reason: collision with other inner class name */
        public static class C0279a extends Throwable {

            /* renamed from: a, reason: collision with root package name */
            private Class<?> f14887a;

            /* renamed from: b, reason: collision with root package name */
            private String f14888b;

            public C0279a(String str) {
                super(str);
            }

            public C0279a(Exception exc) {
                super(exc);
            }

            @Override // java.lang.Throwable
            public final String toString() {
                if (getCause() == null) {
                    return super.toString();
                }
                return getClass().getName() + ": " + getCause();
            }

            public final void a(Class<?> cls) {
                this.f14887a = cls;
            }

            public final void a(String str) {
                this.f14888b = str;
            }
        }
    }

    /* compiled from: Mapping.java */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        protected final Method f14890a;

        public final Object a(Object obj, Object... objArr) throws IllegalArgumentException, InvocationTargetException {
            try {
                return this.f14890a.invoke(obj, objArr);
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
                return null;
            }
        }

        d(Class<?> cls, String str, Class<?>[] clsArr, int i2) throws b.C0279a {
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
                            b.C0279a c0279a = new b.C0279a(e4);
                            c0279a.a(cls);
                            c0279a.a(str);
                            a.b(c0279a);
                        }
                    } finally {
                        this.f14890a = method;
                    }
                }
            }
            if (i2 > 0 && (method.getModifiers() & i2) != i2) {
                a.b(new b.C0279a(method + " does not match modifiers: " + i2));
            }
            method.setAccessible(true);
        }

        public final Method a() {
            return this.f14890a;
        }
    }

    /* compiled from: Mapping.java */
    public static class c<C> {

        /* renamed from: a, reason: collision with root package name */
        protected Class<C> f14889a;

        public final d a(String str, Class<?>... clsArr) throws b.C0279a {
            return new d(this.f14889a, str, clsArr, 0);
        }

        public c(Class<C> cls) {
            this.f14889a = cls;
        }
    }

    public static <T> c<T> a(ClassLoader classLoader, String str) throws b.C0279a {
        try {
            return new c<>(classLoader.loadClass(str));
        } catch (Exception e2) {
            b(new b.C0279a(e2));
            return new c<>(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(b.C0279a c0279a) throws b.C0279a {
        InterfaceC0278a interfaceC0278a = f14886a;
        if (interfaceC0278a == null) {
            throw c0279a;
        }
        if (!interfaceC0278a.a(c0279a)) {
            throw c0279a;
        }
    }
}
