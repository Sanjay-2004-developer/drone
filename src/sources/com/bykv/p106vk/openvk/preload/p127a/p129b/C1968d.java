package com.bykv.p106vk.openvk.preload.p127a.p129b;

import com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t;
import com.bykv.p106vk.openvk.preload.p127a.C1985f;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC1946b;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u;
import com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1944d;
import com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1945e;
import com.bykv.p106vk.openvk.preload.p127a.p133c.C1978a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Excluder.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.d */
/* loaded from: classes.dex */
public final class C1968d implements InterfaceC2000u, Cloneable {

    /* renamed from: a */
    public static final C1968d f6377a = new C1968d();

    /* renamed from: e */
    public boolean f6381e;

    /* renamed from: b */
    public double f6378b = -1.0d;

    /* renamed from: c */
    public int f6379c = 136;

    /* renamed from: d */
    public boolean f6380d = true;

    /* renamed from: f */
    public List<InterfaceC1946b> f6382f = Collections.emptyList();

    /* renamed from: g */
    public List<InterfaceC1946b> f6383g = Collections.emptyList();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1968d clone() {
        try {
            return (C1968d) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    /* renamed from: a */
    public final boolean m10823a(Class<?> cls) {
        if (this.f6378b == -1.0d || m10822a((InterfaceC1944d) cls.getAnnotation(InterfaceC1944d.class), (InterfaceC1945e) cls.getAnnotation(InterfaceC1945e.class))) {
            return (!this.f6380d && m10820c(cls)) || m10819b(cls);
        }
        return true;
    }

    /* renamed from: a */
    public final boolean m10824a(boolean z) {
        Iterator<InterfaceC1946b> it = (z ? this.f6382f : this.f6383g).iterator();
        while (it.hasNext()) {
            if (it.next().m10727b()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m10819b(Class<?> cls) {
        if (Enum.class.isAssignableFrom(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    /* renamed from: c */
    public static boolean m10820c(Class<?> cls) {
        return cls.isMemberClass() && !m10821d(cls);
    }

    /* renamed from: d */
    private static boolean m10821d(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    /* renamed from: a */
    public final boolean m10822a(InterfaceC1944d interfaceC1944d, InterfaceC1945e interfaceC1945e) {
        return m10817a(interfaceC1944d) && m10818a(interfaceC1945e);
    }

    /* renamed from: a */
    private boolean m10817a(InterfaceC1944d interfaceC1944d) {
        return interfaceC1944d == null || interfaceC1944d.m10724a() <= this.f6378b;
    }

    /* renamed from: a */
    private boolean m10818a(InterfaceC1945e interfaceC1945e) {
        return interfaceC1945e == null || interfaceC1945e.m10725a() > this.f6378b;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u
    /* renamed from: a */
    public final <T> AbstractC1999t<T> mo10730a(final C1985f c1985f, final C1978a<T> c1978a) {
        boolean m10823a = m10823a(c1978a.f6427b);
        final boolean z = m10823a || m10824a(true);
        final boolean z2 = m10823a || m10824a(false);
        if (z || z2) {
            return new AbstractC1999t<T>() { // from class: com.bykv.vk.openvk.preload.a.b.d.1

                /* renamed from: f */
                private AbstractC1999t<T> f6389f;

                @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
                /* renamed from: a */
                public final T mo10716a(C1980a c1980a) throws IOException {
                    if (z2) {
                        c1980a.mo10755o();
                        return null;
                    }
                    return m10825b().mo10716a(c1980a);
                }

                @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
                /* renamed from: a */
                public final void mo10717a(C1982c c1982c, T t) throws IOException {
                    if (z) {
                        c1982c.mo10769e();
                    } else {
                        m10825b().mo10717a(c1982c, t);
                    }
                }

                /* renamed from: b */
                private AbstractC1999t<T> m10825b() {
                    AbstractC1999t<T> abstractC1999t = this.f6389f;
                    if (abstractC1999t != null) {
                        return abstractC1999t;
                    }
                    AbstractC1999t<T> m10893a = c1985f.m10893a(C1968d.this, c1978a);
                    this.f6389f = m10893a;
                    return m10893a;
                }
            };
        }
        return null;
    }
}
