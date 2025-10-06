package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;

/* compiled from: InternalContainer.java */
/* loaded from: classes2.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private static volatile Context f6671a = null;

    /* renamed from: b, reason: collision with root package name */
    private static volatile p<com.bytedance.sdk.openadsdk.b.a> f6672b = null;

    /* renamed from: c, reason: collision with root package name */
    private static int f6673c = -1;

    public static Context a() {
        if (f6671a == null) {
            a(null);
        }
        return f6671a;
    }

    public static void a(Context context) {
        if (f6671a == null) {
            synchronized (o.class) {
                if (f6671a == null) {
                    if (context != null) {
                        f6671a = context;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            f6671a = applicationContext;
                        }
                        return;
                    }
                    try {
                        Application a2 = a.a();
                        if (a2 != null) {
                            f6671a = a2;
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public static int b() {
        Context a2;
        if (f6673c < 0 && (a2 = a()) != null) {
            f6673c = ViewConfiguration.get(a2).getScaledTouchSlop();
        }
        return f6673c;
    }

    public static p<com.bytedance.sdk.openadsdk.b.a> c() {
        if (f6672b == null) {
            synchronized (o.class) {
                if (f6672b == null) {
                    f6672b = new q(f6671a);
                }
            }
        }
        return f6672b;
    }

    public static com.bytedance.sdk.openadsdk.core.settings.e d() {
        return com.bytedance.sdk.openadsdk.core.settings.o.aj();
    }

    public static com.bytedance.sdk.openadsdk.j.c.a e() {
        if (!com.bytedance.sdk.openadsdk.core.settings.k.a()) {
            return com.bytedance.sdk.openadsdk.j.c.b.a();
        }
        return com.bytedance.sdk.openadsdk.b.a.d.a();
    }

    /* compiled from: InternalContainer.java */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private static volatile Application f6674a;

        public static Application a() {
            return f6674a;
        }

        static {
            try {
                Object b2 = b();
                f6674a = (Application) b2.getClass().getMethod("getApplication", new Class[0]).invoke(b2, new Object[0]);
                com.bytedance.sdk.component.utils.l.e("MyApplication", "application get success");
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.l.c("MyApplication", "application get failed", th);
            }
        }

        private static Object b() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
                method.setAccessible(true);
                return method.invoke(null, new Object[0]);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.l.c("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }
}
