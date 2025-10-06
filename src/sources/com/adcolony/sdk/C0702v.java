package com.adcolony.sdk;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.adcolony.sdk.C0666e0;
import com.adcolony.sdk.C0687n0;
import com.adcolony.sdk.C0688o;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: com.adcolony.sdk.v */
/* loaded from: classes.dex */
class C0702v {

    /* renamed from: f */
    private static C0702v f837f;

    /* renamed from: b */
    private SQLiteDatabase f839b;

    /* renamed from: d */
    private c f841d;

    /* renamed from: a */
    private final Executor f838a = Executors.newSingleThreadExecutor();

    /* renamed from: c */
    private boolean f840c = false;

    /* renamed from: e */
    private Set<String> f842e = new HashSet();

    /* renamed from: com.adcolony.sdk.v$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C0670f1 f843a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC0706x f844b;

        /* renamed from: c */
        final /* synthetic */ Context f845c;

        a(C0670f1 c0670f1, InterfaceC0706x interfaceC0706x, Context context) {
            this.f843a = c0670f1;
            this.f844b = interfaceC0706x;
            this.f845c = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0687n0 m721a = C0687n0.m721a(this.f843a);
            if (m721a != null) {
                C0702v.this.m940a(m721a, (InterfaceC0706x<C0687n0>) this.f844b, this.f845c);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.v$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f847a;

        /* renamed from: b */
        final /* synthetic */ ContentValues f848b;

        b(String str, ContentValues contentValues) {
            this.f847a = str;
            this.f848b = contentValues;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0702v.this.m944b(this.f847a, this.f848b);
        }
    }

    /* renamed from: com.adcolony.sdk.v$c */
    interface c {
        /* renamed from: a */
        void mo680a();
    }

    C0702v() {
    }

    /* renamed from: b */
    void m950b() {
        this.f842e.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized void m944b(String str, ContentValues contentValues) {
        C0690p.m778a(str, contentValues, this.f839b);
    }

    /* renamed from: a */
    public static C0702v m939a() {
        if (f837f == null) {
            synchronized (C0702v.class) {
                if (f837f == null) {
                    f837f = new C0702v();
                }
            }
        }
        return f837f;
    }

    /* renamed from: a */
    void m948a(c cVar) {
        this.f841d = cVar;
    }

    /* renamed from: a */
    void m946a(C0670f1 c0670f1, InterfaceC0706x<C0687n0> interfaceC0706x) {
        Context applicationContext = C0653a.m161c() ? C0653a.m152a().getApplicationContext() : null;
        if (applicationContext == null || c0670f1 == null) {
            return;
        }
        try {
            this.f838a.execute(new a(c0670f1, interfaceC0706x, applicationContext));
        } catch (RejectedExecutionException e2) {
            new C0666e0.a().m427a("ADCEventsRepository.open failed with: " + e2.toString()).m428a(C0666e0.f464i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m940a(C0687n0 c0687n0, InterfaceC0706x<C0687n0> interfaceC0706x, Context context) {
        try {
            SQLiteDatabase sQLiteDatabase = this.f839b;
            boolean z = false;
            if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                this.f839b = context.openOrCreateDatabase("adc_events_db", 0, null);
            }
            if (this.f839b.needUpgrade(c0687n0.m724b())) {
                if (m943a(c0687n0) && this.f841d != null) {
                    z = true;
                }
                this.f840c = z;
                if (z) {
                    this.f841d.mo680a();
                }
            } else {
                this.f840c = true;
            }
            if (this.f840c) {
                interfaceC0706x.mo678a(c0687n0);
            }
        } catch (SQLiteException e2) {
            new C0666e0.a().m427a("Database cannot be opened").m427a(e2.toString()).m428a(C0666e0.f462g);
        }
    }

    /* renamed from: a */
    private boolean m943a(C0687n0 c0687n0) {
        return new C0686n(this.f839b, c0687n0).m712b();
    }

    /* renamed from: a */
    void m947a(C0687n0.a aVar, ContentValues contentValues) {
        String str;
        long j2;
        if (aVar == null || this.f842e.contains(aVar.m732f())) {
            return;
        }
        this.f842e.add(aVar.m732f());
        int m729c = aVar.m729c();
        C0687n0.d m733g = aVar.m733g();
        if (m733g != null) {
            j2 = contentValues.getAsLong(m733g.m739a()).longValue() - m733g.m740b();
            str = m733g.m739a();
        } else {
            str = null;
            j2 = -1;
        }
        C0690p.m777a(m729c, j2, str, aVar.m732f(), this.f839b);
    }

    /* renamed from: a */
    void m949a(String str, ContentValues contentValues) {
        if (this.f840c) {
            try {
                this.f838a.execute(new b(str, contentValues));
            } catch (RejectedExecutionException e2) {
                new C0666e0.a().m427a("ADCEventsRepository.saveEvent failed with: " + e2.toString()).m428a(C0666e0.f464i);
            }
        }
    }

    /* renamed from: a */
    C0688o.b m945a(C0687n0 c0687n0, long j2) {
        if (this.f840c) {
            return C0688o.m741a(c0687n0, this.f839b, this.f838a, j2);
        }
        return null;
    }
}
