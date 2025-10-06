package com.adcolony.sdk;

import android.content.ContentValues;
import com.adcolony.sdk.C0666e0;
import com.adcolony.sdk.C0687n0;
import com.adcolony.sdk.C0688o;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* renamed from: com.adcolony.sdk.o0 */
/* loaded from: classes.dex */
class C0689o0 {

    /* renamed from: e */
    private static C0689o0 f686e;

    /* renamed from: a */
    private C0687n0 f687a;

    /* renamed from: b */
    private final ExecutorService f688b = C0711z0.m1088h();

    /* renamed from: c */
    private C0688o.b f689c = null;

    /* renamed from: d */
    private boolean f690d = false;

    /* renamed from: com.adcolony.sdk.o0$a */
    class a implements InterfaceC0706x<C0688o.b> {

        /* renamed from: a */
        final /* synthetic */ C0688o.b[] f691a;

        /* renamed from: b */
        final /* synthetic */ CountDownLatch f692b;

        a(C0689o0 c0689o0, C0688o.b[] bVarArr, CountDownLatch countDownLatch) {
            this.f691a = bVarArr;
            this.f692b = countDownLatch;
        }

        @Override // com.adcolony.sdk.InterfaceC0706x
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo678a(C0688o.b bVar) {
            this.f691a[0] = bVar;
            this.f692b.countDown();
        }
    }

    /* renamed from: com.adcolony.sdk.o0$b */
    class b implements InterfaceC0706x<C0688o.b> {
        b(C0689o0 c0689o0) {
        }

        @Override // com.adcolony.sdk.InterfaceC0706x
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo678a(C0688o.b bVar) {
        }
    }

    /* renamed from: com.adcolony.sdk.o0$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC0706x f693a;

        /* renamed from: b */
        final /* synthetic */ long f694b;

        c(InterfaceC0706x interfaceC0706x, long j2) {
            this.f693a = interfaceC0706x;
            this.f694b = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f693a.mo678a(C0689o0.this.f690d ? C0689o0.this.f689c : C0702v.m939a().m945a(C0689o0.this.f687a, this.f694b));
        }
    }

    C0689o0() {
    }

    /* renamed from: d */
    void m776d() {
        this.f690d = false;
    }

    /* renamed from: c */
    static C0689o0 m767c() {
        if (f686e == null) {
            synchronized (C0689o0.class) {
                if (f686e == null) {
                    f686e = new C0689o0();
                }
            }
        }
        return f686e;
    }

    /* renamed from: a */
    void m771a(C0687n0 c0687n0) {
        this.f687a = c0687n0;
    }

    /* renamed from: b */
    C0688o.b m775b() {
        return this.f689c;
    }

    /* renamed from: a */
    void m770a(C0675h0 c0675h0) {
        C0670f1 m537a;
        C0670f1 m491n;
        String m493p;
        C0687n0.a m722a;
        if (this.f687a == null || (m537a = c0675h0.m537a()) == null || (m491n = m537a.m491n("payload")) == null || (m722a = this.f687a.m722a((m493p = m491n.m493p("request_type")))) == null) {
            return;
        }
        m763a(m493p, m491n, m722a);
    }

    /* renamed from: a */
    private void m763a(String str, C0670f1 c0670f1, C0687n0.a aVar) {
        try {
            ContentValues m762a = m762a(c0670f1, aVar);
            C0702v.m939a().m949a(aVar.m732f(), m762a);
            C0702v.m939a().m947a(aVar, m762a);
            m776d();
        } catch (NullPointerException | NumberFormatException e2) {
            e2.printStackTrace();
            new C0666e0.a().m427a("Error parsing event:" + str + " ").m427a(c0670f1.toString()).m427a("Schema version: " + this.f687a.m724b() + " ").m427a(" e: ").m427a(e2.toString()).m428a(C0666e0.f462g);
        }
    }

    /* renamed from: a */
    static ContentValues m762a(C0670f1 c0670f1, C0687n0.a aVar) throws NumberFormatException, NullPointerException {
        ContentValues contentValues = new ContentValues();
        for (C0687n0.b bVar : aVar.m727a()) {
            Object m492o = c0670f1.m492o(bVar.m735b());
            if (m492o != null) {
                if (m492o instanceof Boolean) {
                    contentValues.put(bVar.m735b(), (Boolean) m492o);
                } else if (m492o instanceof Long) {
                    contentValues.put(bVar.m735b(), (Long) m492o);
                } else if (m492o instanceof Double) {
                    contentValues.put(bVar.m735b(), (Double) m492o);
                } else if (m492o instanceof Number) {
                    Number number = (Number) m492o;
                    if (number.doubleValue() == number.longValue() && "INTEGER".equalsIgnoreCase(bVar.m736c())) {
                        contentValues.put(bVar.m735b(), Long.valueOf(number.longValue()));
                    } else {
                        contentValues.put(bVar.m735b(), Double.valueOf(number.doubleValue()));
                    }
                } else if (m492o instanceof String) {
                    contentValues.put(bVar.m735b(), (String) m492o);
                }
            }
        }
        return contentValues;
    }

    /* renamed from: a */
    C0688o.b m768a(long j2) {
        C0688o.b[] bVarArr = new C0688o.b[1];
        CountDownLatch countDownLatch = new CountDownLatch(1);
        m774a(new a(this, bVarArr, countDownLatch), j2);
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
        }
        return bVarArr[0];
    }

    /* renamed from: a */
    void m769a() {
        m773a(new b(this));
    }

    /* renamed from: a */
    void m773a(InterfaceC0706x<C0688o.b> interfaceC0706x) {
        m774a(interfaceC0706x, -1L);
    }

    /* renamed from: a */
    void m774a(InterfaceC0706x<C0688o.b> interfaceC0706x, long j2) {
        if (this.f687a == null) {
            interfaceC0706x.mo678a(null);
        } else if (this.f690d) {
            interfaceC0706x.mo678a(this.f689c);
        } else {
            if (C0711z0.m1059a(this.f688b, new c(interfaceC0706x, j2))) {
                return;
            }
            new C0666e0.a().m427a("Execute ADCOdtEventsListener.calculateFeatureVectors failed").m428a(C0666e0.f464i);
        }
    }

    /* renamed from: a */
    void m772a(C0688o.b bVar) {
        this.f689c = bVar;
        this.f690d = true;
    }
}
