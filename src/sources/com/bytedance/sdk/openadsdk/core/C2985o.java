package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import android.view.ViewConfiguration;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.settings.C3000k;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e;
import com.bytedance.sdk.openadsdk.p221b.C2686a;
import com.bytedance.sdk.openadsdk.p221b.p222a.C2690d;
import com.bytedance.sdk.openadsdk.p264j.p267c.C3098b;
import com.bytedance.sdk.openadsdk.p264j.p267c.InterfaceC3097a;
import java.lang.reflect.Method;

/* compiled from: InternalContainer.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.o */
/* loaded from: classes2.dex */
public class C2985o {

    /* renamed from: a */
    private static volatile Context f11778a = null;

    /* renamed from: b */
    private static volatile InterfaceC2986p<C2686a> f11779b = null;

    /* renamed from: c */
    private static int f11780c = -1;

    /* renamed from: a */
    public static Context m16723a() {
        if (f11778a == null) {
            m16724a(null);
        }
        return f11778a;
    }

    /* renamed from: a */
    public static void m16724a(Context context) {
        if (f11778a == null) {
            synchronized (C2985o.class) {
                if (f11778a == null) {
                    if (context != null) {
                        f11778a = context;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            f11778a = applicationContext;
                        }
                        return;
                    }
                    try {
                        Application m16729a = a.m16729a();
                        if (m16729a != null) {
                            f11778a = m16729a;
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public static int m16725b() {
        Context m16723a;
        if (f11780c < 0 && (m16723a = m16723a()) != null) {
            f11780c = ViewConfiguration.get(m16723a).getScaledTouchSlop();
        }
        return f11780c;
    }

    /* renamed from: c */
    public static InterfaceC2986p<C2686a> m16726c() {
        if (f11779b == null) {
            synchronized (C2985o.class) {
                if (f11779b == null) {
                    f11779b = new C2987q(f11778a);
                }
            }
        }
        return f11779b;
    }

    /* renamed from: d */
    public static InterfaceC2994e m16727d() {
        return C3004o.m16961aj();
    }

    /* renamed from: e */
    public static InterfaceC3097a m16728e() {
        if (!C3000k.m16932a()) {
            return C3098b.m17805a();
        }
        return C2690d.m14167a();
    }

    /* compiled from: InternalContainer.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.o$a */
    private static class a {

        /* renamed from: a */
        private static volatile Application f11781a;

        /* renamed from: a */
        public static Application m16729a() {
            return f11781a;
        }

        static {
            try {
                Object m16730b = m16730b();
                f11781a = (Application) m16730b.getClass().getMethod("getApplication", new Class[0]).invoke(m16730b, new Object[0]);
                C2528l.m13490e("MyApplication", "application get success");
            } catch (Throwable th) {
                C2528l.m13483c("MyApplication", "application get failed", th);
            }
        }

        /* renamed from: b */
        private static Object m16730b() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
                method.setAccessible(true);
                return method.invoke(null, new Object[0]);
            } catch (Throwable th) {
                C2528l.m13483c("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }
}
