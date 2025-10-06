package com.adcolony.sdk;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.n0;
import com.adcolony.sdk.o;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
class v {

    /* renamed from: f, reason: collision with root package name */
    private static v f694f;

    /* renamed from: b, reason: collision with root package name */
    private SQLiteDatabase f696b;

    /* renamed from: d, reason: collision with root package name */
    private c f698d;

    /* renamed from: a, reason: collision with root package name */
    private final Executor f695a = Executors.newSingleThreadExecutor();

    /* renamed from: c, reason: collision with root package name */
    private boolean f697c = false;

    /* renamed from: e, reason: collision with root package name */
    private Set<String> f699e = new HashSet();

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f1 f700a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ x f701b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f702c;

        a(f1 f1Var, x xVar, Context context) {
            this.f700a = f1Var;
            this.f701b = xVar;
            this.f702c = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            n0 a2 = n0.a(this.f700a);
            if (a2 != null) {
                v.this.a(a2, (x<n0>) this.f701b, this.f702c);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f704a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ContentValues f705b;

        b(String str, ContentValues contentValues) {
            this.f704a = str;
            this.f705b = contentValues;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.b(this.f704a, this.f705b);
        }
    }

    interface c {
        void a();
    }

    v() {
    }

    void b() {
        this.f699e.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(String str, ContentValues contentValues) {
        p.a(str, contentValues, this.f696b);
    }

    public static v a() {
        if (f694f == null) {
            synchronized (v.class) {
                if (f694f == null) {
                    f694f = new v();
                }
            }
        }
        return f694f;
    }

    void a(c cVar) {
        this.f698d = cVar;
    }

    void a(f1 f1Var, x<n0> xVar) {
        Context applicationContext = com.adcolony.sdk.a.c() ? com.adcolony.sdk.a.a().getApplicationContext() : null;
        if (applicationContext == null || f1Var == null) {
            return;
        }
        try {
            this.f695a.execute(new a(f1Var, xVar, applicationContext));
        } catch (RejectedExecutionException e2) {
            new e0.a().a("ADCEventsRepository.open failed with: " + e2.toString()).a(e0.f366i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(n0 n0Var, x<n0> xVar, Context context) {
        try {
            SQLiteDatabase sQLiteDatabase = this.f696b;
            boolean z = false;
            if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                this.f696b = context.openOrCreateDatabase("adc_events_db", 0, null);
            }
            if (this.f696b.needUpgrade(n0Var.b())) {
                if (a(n0Var) && this.f698d != null) {
                    z = true;
                }
                this.f697c = z;
                if (z) {
                    this.f698d.a();
                }
            } else {
                this.f697c = true;
            }
            if (this.f697c) {
                xVar.a(n0Var);
            }
        } catch (SQLiteException e2) {
            new e0.a().a("Database cannot be opened").a(e2.toString()).a(e0.f364g);
        }
    }

    private boolean a(n0 n0Var) {
        return new n(this.f696b, n0Var).b();
    }

    void a(n0.a aVar, ContentValues contentValues) {
        String str;
        long j2;
        if (aVar == null || this.f699e.contains(aVar.f())) {
            return;
        }
        this.f699e.add(aVar.f());
        int c2 = aVar.c();
        n0.d g2 = aVar.g();
        if (g2 != null) {
            j2 = contentValues.getAsLong(g2.a()).longValue() - g2.b();
            str = g2.a();
        } else {
            str = null;
            j2 = -1;
        }
        p.a(c2, j2, str, aVar.f(), this.f696b);
    }

    void a(String str, ContentValues contentValues) {
        if (this.f697c) {
            try {
                this.f695a.execute(new b(str, contentValues));
            } catch (RejectedExecutionException e2) {
                new e0.a().a("ADCEventsRepository.saveEvent failed with: " + e2.toString()).a(e0.f366i);
            }
        }
    }

    o.b a(n0 n0Var, long j2) {
        if (this.f697c) {
            return o.a(n0Var, this.f696b, this.f695a, j2);
        }
        return null;
    }
}
