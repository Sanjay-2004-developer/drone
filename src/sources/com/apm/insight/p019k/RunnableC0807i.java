package com.apm.insight.p019k;

import android.content.Context;
import com.apm.insight.C0790i;
import com.apm.insight.entity.C0773b;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p008b.C0756g;
import com.apm.insight.p018j.C0797d;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0827p;
import com.apm.insight.p020l.C0828q;
import com.apm.insight.runtime.C0872p;
import com.apm.insight.runtime.C0875s;

/* renamed from: com.apm.insight.k.i */
/* loaded from: classes.dex */
public final class RunnableC0807i implements Runnable {

    /* renamed from: a */
    private Context f1302a;

    private RunnableC0807i(Context context) {
        this.f1302a = context;
    }

    /* renamed from: a */
    public static void m1600a(Context context) {
        m1601a(context, 0);
    }

    /* renamed from: a */
    public static void m1601a(Context context, int i2) {
        C0872p.m2145b().m2197a(new RunnableC0807i(context), i2);
    }

    /* renamed from: a */
    public static boolean m1602a() {
        return C0800b.m1525a().m1548c() || !C0812a.m1631b(C0790i.m1486g());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C0756g.m1208a(this.f1302a).m1210a().m1186f();
        } catch (Throwable unused) {
        }
        try {
            if (C0812a.m1631b(this.f1302a)) {
                C0800b.m1525a().m1546a(C0827p.m1770b(this.f1302a));
            } else {
                NativeImpl.m1867i();
            }
            C0875s.m2157a().m2168a(C0790i.m1466a().m2048b(), C0773b.m1356b());
            if (C0872p.m2145b().m2194a() == null) {
            }
        } catch (Throwable th) {
            try {
                C0828q.m1779b(th);
            } finally {
                C0875s.m2157a().m2168a(C0790i.m1466a().m2048b(), C0773b.m1356b());
                if (C0872p.m2145b().m2194a() != null) {
                    C0797d.m1511a(C0872p.m2145b().m2194a(), this.f1302a).m1512a();
                }
            }
        }
    }
}
