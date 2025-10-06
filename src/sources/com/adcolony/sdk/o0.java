package com.adcolony.sdk;

import android.content.ContentValues;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.n0;
import com.adcolony.sdk.o;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
class o0 {

    /* renamed from: e, reason: collision with root package name */
    private static o0 f543e;

    /* renamed from: a, reason: collision with root package name */
    private n0 f544a;

    /* renamed from: b, reason: collision with root package name */
    private final ExecutorService f545b = z0.h();

    /* renamed from: c, reason: collision with root package name */
    private o.b f546c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f547d = false;

    class a implements x<o.b> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ o.b[] f548a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f549b;

        a(o0 o0Var, o.b[] bVarArr, CountDownLatch countDownLatch) {
            this.f548a = bVarArr;
            this.f549b = countDownLatch;
        }

        @Override // com.adcolony.sdk.x
        public void a(o.b bVar) {
            this.f548a[0] = bVar;
            this.f549b.countDown();
        }
    }

    class b implements x<o.b> {
        b(o0 o0Var) {
        }

        @Override // com.adcolony.sdk.x
        public void a(o.b bVar) {
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f550a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f551b;

        c(x xVar, long j2) {
            this.f550a = xVar;
            this.f551b = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f550a.a(o0.this.f547d ? o0.this.f546c : v.a().a(o0.this.f544a, this.f551b));
        }
    }

    o0() {
    }

    void d() {
        this.f547d = false;
    }

    static o0 c() {
        if (f543e == null) {
            synchronized (o0.class) {
                if (f543e == null) {
                    f543e = new o0();
                }
            }
        }
        return f543e;
    }

    void a(n0 n0Var) {
        this.f544a = n0Var;
    }

    o.b b() {
        return this.f546c;
    }

    void a(h0 h0Var) {
        f1 a2;
        f1 n2;
        String p2;
        n0.a a3;
        if (this.f544a == null || (a2 = h0Var.a()) == null || (n2 = a2.n("payload")) == null || (a3 = this.f544a.a((p2 = n2.p("request_type")))) == null) {
            return;
        }
        a(p2, n2, a3);
    }

    private void a(String str, f1 f1Var, n0.a aVar) {
        try {
            ContentValues a2 = a(f1Var, aVar);
            v.a().a(aVar.f(), a2);
            v.a().a(aVar, a2);
            d();
        } catch (NullPointerException | NumberFormatException e2) {
            e2.printStackTrace();
            new e0.a().a("Error parsing event:" + str + " ").a(f1Var.toString()).a("Schema version: " + this.f544a.b() + " ").a(" e: ").a(e2.toString()).a(e0.f364g);
        }
    }

    static ContentValues a(f1 f1Var, n0.a aVar) throws NumberFormatException, NullPointerException {
        ContentValues contentValues = new ContentValues();
        for (n0.b bVar : aVar.a()) {
            Object o2 = f1Var.o(bVar.b());
            if (o2 != null) {
                if (o2 instanceof Boolean) {
                    contentValues.put(bVar.b(), (Boolean) o2);
                } else if (o2 instanceof Long) {
                    contentValues.put(bVar.b(), (Long) o2);
                } else if (o2 instanceof Double) {
                    contentValues.put(bVar.b(), (Double) o2);
                } else if (o2 instanceof Number) {
                    Number number = (Number) o2;
                    if (number.doubleValue() == number.longValue() && "INTEGER".equalsIgnoreCase(bVar.c())) {
                        contentValues.put(bVar.b(), Long.valueOf(number.longValue()));
                    } else {
                        contentValues.put(bVar.b(), Double.valueOf(number.doubleValue()));
                    }
                } else if (o2 instanceof String) {
                    contentValues.put(bVar.b(), (String) o2);
                }
            }
        }
        return contentValues;
    }

    o.b a(long j2) {
        o.b[] bVarArr = new o.b[1];
        CountDownLatch countDownLatch = new CountDownLatch(1);
        a(new a(this, bVarArr, countDownLatch), j2);
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
        }
        return bVarArr[0];
    }

    void a() {
        a(new b(this));
    }

    void a(x<o.b> xVar) {
        a(xVar, -1L);
    }

    void a(x<o.b> xVar, long j2) {
        if (this.f544a == null) {
            xVar.a(null);
        } else if (this.f547d) {
            xVar.a(this.f546c);
        } else {
            if (z0.a(this.f545b, new c(xVar, j2))) {
                return;
            }
            new e0.a().a("Execute ADCOdtEventsListener.calculateFeatureVectors failed").a(e0.f366i);
        }
    }

    void a(o.b bVar) {
        this.f546c = bVar;
        this.f547d = true;
    }
}
