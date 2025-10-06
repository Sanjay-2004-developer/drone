package com.bytedance.sdk.component.f;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.sdk.component.b.a.h;
import com.bytedance.sdk.component.b.a.k;
import com.bytedance.sdk.component.f.b.d;
import com.bytedance.sdk.component.f.c.f;
import com.bytedance.sdk.component.f.c.g;
import com.bytedance.sdk.component.f.d.c;
import com.bytedance.sdk.component.utils.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* compiled from: NetClient.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private k f3835a;

    /* renamed from: b, reason: collision with root package name */
    private f f3836b;

    /* renamed from: c, reason: collision with root package name */
    private int f3837c;

    private a(C0124a c0124a) {
        k.a b2 = new k.a().a(c0124a.f3838a, TimeUnit.MILLISECONDS).c(c0124a.f3840c, TimeUnit.MILLISECONDS).b(c0124a.f3839b, TimeUnit.MILLISECONDS);
        if (c0124a.f3841d) {
            f fVar = new f();
            this.f3836b = fVar;
            b2.a(fVar);
        }
        if (c0124a.f3842e != null && c0124a.f3842e.size() > 0) {
            Iterator<h> it = c0124a.f3842e.iterator();
            while (it.hasNext()) {
                b2.a(it.next());
            }
        }
        if (c0124a.f3844g != null) {
            b2.a(c0124a.f3844g);
        }
        b2.a(c0124a.f3843f);
        this.f3835a = b2.a();
    }

    public void a(Context context, boolean z, com.bytedance.sdk.component.f.c.b bVar) {
        if (context == null) {
            throw new IllegalArgumentException("tryInitAdTTNet context is null");
        }
        if (bVar == null) {
            throw new IllegalArgumentException("tryInitAdTTNet ITTAdNetDepend is null");
        }
        int a2 = bVar.a();
        this.f3837c = a2;
        f fVar = this.f3836b;
        if (fVar != null) {
            fVar.a(a2);
        }
        g.a().a(this.f3837c).a(z);
        g.a().a(this.f3837c).a(bVar);
        g.a().a(this.f3837c).a(context, q.a(context));
    }

    public void a(Context context, boolean z) {
        com.bytedance.sdk.component.f.c.a.b(true);
        if (a(context) || (!q.a(context) && z)) {
            g.a().a(this.f3837c, context).d();
            g.a().a(this.f3837c, context).a();
        }
        if (q.a(context)) {
            g.a().a(this.f3837c, context).d();
            g.a().a(this.f3837c, context).a();
        }
    }

    public static void a() {
        c.a(c.a.DEBUG);
    }

    public d b() {
        return new d(this.f3835a);
    }

    public com.bytedance.sdk.component.f.b.b c() {
        return new com.bytedance.sdk.component.f.b.b(this.f3835a);
    }

    public com.bytedance.sdk.component.f.b.a d() {
        return new com.bytedance.sdk.component.f.b.a(this.f3835a);
    }

    private static boolean a(Context context) {
        String b2 = q.b(context);
        return b2 != null && (b2.endsWith(":push") || b2.endsWith(":pushservice"));
    }

    public k e() {
        return this.f3835a;
    }

    /* compiled from: NetClient.java */
    /* renamed from: com.bytedance.sdk.component.f.a$a, reason: collision with other inner class name */
    public static final class C0124a {

        /* renamed from: f, reason: collision with root package name */
        private Set<String> f3843f;

        /* renamed from: g, reason: collision with root package name */
        private Bundle f3844g;

        /* renamed from: d, reason: collision with root package name */
        boolean f3841d = true;

        /* renamed from: e, reason: collision with root package name */
        final List<h> f3842e = new ArrayList();

        /* renamed from: a, reason: collision with root package name */
        int f3838a = 10000;

        /* renamed from: b, reason: collision with root package name */
        int f3839b = 10000;

        /* renamed from: c, reason: collision with root package name */
        int f3840c = 10000;

        public C0124a a(long j2, TimeUnit timeUnit) {
            this.f3838a = a("timeout", j2, timeUnit);
            return this;
        }

        public C0124a b(long j2, TimeUnit timeUnit) {
            this.f3839b = a("timeout", j2, timeUnit);
            return this;
        }

        public C0124a c(long j2, TimeUnit timeUnit) {
            this.f3840c = a("timeout", j2, timeUnit);
            return this;
        }

        public C0124a a(boolean z) {
            this.f3841d = z;
            return this;
        }

        private static int a(String str, long j2, TimeUnit timeUnit) {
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

        public a a() {
            return new a(this);
        }
    }
}
