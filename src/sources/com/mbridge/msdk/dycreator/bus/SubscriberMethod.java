package com.mbridge.msdk.dycreator.bus;

import java.lang.reflect.Method;

/* loaded from: classes3.dex */
final class SubscriberMethod {

    /* renamed from: a */
    final Method f19762a;

    /* renamed from: b */
    final ThreadMode f19763b;

    /* renamed from: c */
    final Class<?> f19764c;

    /* renamed from: d */
    String f19765d;

    SubscriberMethod(Method method, ThreadMode threadMode, Class<?> cls) {
        this.f19762a = method;
        this.f19763b = threadMode;
        this.f19764c = cls;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SubscriberMethod)) {
            return false;
        }
        m24747a();
        return this.f19765d.equals(((SubscriberMethod) obj).f19765d);
    }

    /* renamed from: a */
    private synchronized void m24747a() {
        if (this.f19765d == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f19762a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f19762a.getName());
            sb.append('(');
            sb.append(this.f19764c.getName());
            this.f19765d = sb.toString();
        }
    }

    public final int hashCode() {
        return this.f19762a.hashCode();
    }
}
