package com.bytedance.sdk.component.p206f;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2340k;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2337h;
import com.bytedance.sdk.component.p206f.p208b.C2484a;
import com.bytedance.sdk.component.p206f.p208b.C2485b;
import com.bytedance.sdk.component.p206f.p208b.C2487d;
import com.bytedance.sdk.component.p206f.p209c.C2488a;
import com.bytedance.sdk.component.p206f.p209c.C2493f;
import com.bytedance.sdk.component.p206f.p209c.C2494g;
import com.bytedance.sdk.component.p206f.p209c.InterfaceC2489b;
import com.bytedance.sdk.component.p206f.p210d.C2497c;
import com.bytedance.sdk.component.utils.C2533q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* compiled from: NetClient.java */
/* renamed from: com.bytedance.sdk.component.f.a */
/* loaded from: classes2.dex */
public class C2481a {

    /* renamed from: a */
    private AbstractC2340k f8533a;

    /* renamed from: b */
    private C2493f f8534b;

    /* renamed from: c */
    private int f8535c;

    private C2481a(a aVar) {
        AbstractC2340k.a m12438b = new AbstractC2340k.a().m12433a(aVar.f8536a, TimeUnit.MILLISECONDS).m12439c(aVar.f8538c, TimeUnit.MILLISECONDS).m12438b(aVar.f8537b, TimeUnit.MILLISECONDS);
        if (aVar.f8539d) {
            C2493f c2493f = new C2493f();
            this.f8534b = c2493f;
            m12438b.m12435a(c2493f);
        }
        if (aVar.f8540e != null && aVar.f8540e.size() > 0) {
            Iterator<InterfaceC2337h> it = aVar.f8540e.iterator();
            while (it.hasNext()) {
                m12438b.m12435a(it.next());
            }
        }
        if (aVar.f8542g != null) {
            m12438b.m12434a(aVar.f8542g);
        }
        m12438b.m12436a(aVar.f8541f);
        this.f8533a = m12438b.m12437a();
    }

    /* renamed from: a */
    public void m13205a(Context context, boolean z, InterfaceC2489b interfaceC2489b) {
        if (context == null) {
            throw new IllegalArgumentException("tryInitAdTTNet context is null");
        }
        if (interfaceC2489b == null) {
            throw new IllegalArgumentException("tryInitAdTTNet ITTAdNetDepend is null");
        }
        int mo13293a = interfaceC2489b.mo13293a();
        this.f8535c = mo13293a;
        C2493f c2493f = this.f8534b;
        if (c2493f != null) {
            c2493f.m13333a(mo13293a);
        }
        C2494g.m13334a().m13336a(this.f8535c).m13325a(z);
        C2494g.m13334a().m13336a(this.f8535c).m13324a(interfaceC2489b);
        C2494g.m13334a().m13336a(this.f8535c).m13321a(context, C2533q.m13517a(context));
    }

    /* renamed from: a */
    public void m13204a(Context context, boolean z) {
        C2488a.m13280b(true);
        if (m13203a(context) || (!C2533q.m13517a(context) && z)) {
            C2494g.m13334a().m13335a(this.f8535c, context).m13290d();
            C2494g.m13334a().m13335a(this.f8535c, context).m13285a();
        }
        if (C2533q.m13517a(context)) {
            C2494g.m13334a().m13335a(this.f8535c, context).m13290d();
            C2494g.m13334a().m13335a(this.f8535c, context).m13285a();
        }
    }

    /* renamed from: a */
    public static void m13202a() {
        C2497c.m13340a(C2497c.a.DEBUG);
    }

    /* renamed from: b */
    public C2487d m13206b() {
        return new C2487d(this.f8533a);
    }

    /* renamed from: c */
    public C2485b m13207c() {
        return new C2485b(this.f8533a);
    }

    /* renamed from: d */
    public C2484a m13208d() {
        return new C2484a(this.f8533a);
    }

    /* renamed from: a */
    private static boolean m13203a(Context context) {
        String m13519b = C2533q.m13519b(context);
        return m13519b != null && (m13519b.endsWith(":push") || m13519b.endsWith(":pushservice"));
    }

    /* renamed from: e */
    public AbstractC2340k m13209e() {
        return this.f8533a;
    }

    /* compiled from: NetClient.java */
    /* renamed from: com.bytedance.sdk.component.f.a$a */
    public static final class a {

        /* renamed from: f */
        private Set<String> f8541f;

        /* renamed from: g */
        private Bundle f8542g;

        /* renamed from: d */
        boolean f8539d = true;

        /* renamed from: e */
        final List<InterfaceC2337h> f8540e = new ArrayList();

        /* renamed from: a */
        int f8536a = 10000;

        /* renamed from: b */
        int f8537b = 10000;

        /* renamed from: c */
        int f8538c = 10000;

        /* renamed from: a */
        public a m13216a(long j2, TimeUnit timeUnit) {
            this.f8536a = m13213a("timeout", j2, timeUnit);
            return this;
        }

        /* renamed from: b */
        public a m13219b(long j2, TimeUnit timeUnit) {
            this.f8537b = m13213a("timeout", j2, timeUnit);
            return this;
        }

        /* renamed from: c */
        public a m13220c(long j2, TimeUnit timeUnit) {
            this.f8538c = m13213a("timeout", j2, timeUnit);
            return this;
        }

        /* renamed from: a */
        public a m13217a(boolean z) {
            this.f8539d = z;
            return this;
        }

        /* renamed from: a */
        private static int m13213a(String str, long j2, TimeUnit timeUnit) {
            if (j2 < 0) {
                throw new IllegalArgumentException(str + " < 0");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            long millis = timeUnit.toMillis(j2);
            if (millis > 2147483647L) {
                throw new IllegalArgumentException(str + " too large.");
            }
            if (millis != 0 || j2 <= 0) {
                return (int) millis;
            }
            throw new IllegalArgumentException(str + " too small.");
        }

        /* renamed from: a */
        public C2481a m13218a() {
            return new C2481a(this);
        }
    }
}
