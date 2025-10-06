package com.adcolony.sdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.adcolony.sdk.C0666e0;
import com.adcolony.sdk.C0687n0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.adcolony.sdk.o */
/* loaded from: classes.dex */
class C0688o {

    /* renamed from: com.adcolony.sdk.o$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C0687n0 f673a;

        /* renamed from: b */
        final /* synthetic */ SQLiteDatabase f674b;

        /* renamed from: c */
        final /* synthetic */ b f675c;

        /* renamed from: d */
        final /* synthetic */ CountDownLatch f676d;

        a(C0687n0 c0687n0, SQLiteDatabase sQLiteDatabase, b bVar, CountDownLatch countDownLatch) {
            this.f673a = c0687n0;
            this.f674b = sQLiteDatabase;
            this.f675c = bVar;
            this.f676d = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (C0687n0.a aVar : this.f673a.m723a()) {
                for (Map.Entry<String, String> entry : aVar.m731e().entrySet()) {
                    c m742a = C0688o.m742a(entry.getValue(), this.f674b);
                    if (m742a != null) {
                        this.f675c.m744a(aVar.m730d(), entry.getKey(), m742a);
                    }
                }
            }
            C0689o0.m767c().m772a(this.f675c);
            this.f676d.countDown();
        }
    }

    /* renamed from: com.adcolony.sdk.o$b */
    static class b {

        /* renamed from: a */
        private final int f677a;

        /* renamed from: b */
        private final Map<String, ArrayList<a>> f678b;

        /* renamed from: com.adcolony.sdk.o$b$a */
        static class a {

            /* renamed from: a */
            private final String f679a;

            /* renamed from: b */
            private final c f680b;

            /* synthetic */ a(String str, c cVar, a aVar) {
                this(str, cVar);
            }

            /* renamed from: a */
            String m747a() {
                return this.f679a;
            }

            /* renamed from: b */
            c m748b() {
                return this.f680b;
            }

            private a(String str, c cVar) {
                this.f679a = str;
                this.f680b = cVar;
            }
        }

        /* synthetic */ b(int i2, a aVar) {
            this(i2);
        }

        /* renamed from: b */
        C0670f1 m746b() {
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m327b(m323b, "version", m745a());
            for (Map.Entry<String, ArrayList<a>> entry : this.f678b.entrySet()) {
                C0670f1 m323b2 = C0660c0.m323b();
                Iterator<a> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    a next = it.next();
                    C0667e1 m309a = C0660c0.m309a();
                    Iterator<String> it2 = next.m748b().m755a(Character.valueOf(AbstractJsonLexerKt.COMMA)).iterator();
                    while (it2.hasNext()) {
                        m309a.m435b(it2.next());
                    }
                    C0660c0.m318a(m323b2, next.m747a(), m309a);
                }
                C0660c0.m319a(m323b, entry.getKey(), m323b2);
            }
            return m323b;
        }

        private b(int i2) {
            this.f678b = new ConcurrentHashMap();
            this.f677a = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m744a(String str, String str2, c cVar) {
            ArrayList<a> arrayList;
            a aVar = new a(str2, cVar, null);
            if (!this.f678b.containsKey(str) || (arrayList = this.f678b.get(str)) == null) {
                this.f678b.put(str, new ArrayList<>(Collections.singletonList(aVar)));
            } else {
                arrayList.add(aVar);
            }
        }

        /* renamed from: a */
        int m745a() {
            return this.f677a;
        }
    }

    /* renamed from: com.adcolony.sdk.o$c */
    static class c {

        /* renamed from: a */
        private final List<a> f681a = new ArrayList();

        /* renamed from: b */
        private final List<ContentValues> f682b = new ArrayList();

        /* renamed from: com.adcolony.sdk.o$c$a */
        static class a {

            /* renamed from: a */
            private final int f683a;

            /* renamed from: b */
            private final String f684b;

            /* renamed from: c */
            private final int f685c;

            /* synthetic */ a(int i2, String str, int i3, a aVar) {
                this(i2, str, i3);
            }

            /* renamed from: c */
            int m761c() {
                return this.f685c;
            }

            private a(int i2, String str, int i3) {
                this.f683a = i2;
                this.f684b = str;
                this.f685c = i3;
            }

            /* renamed from: a */
            int m759a() {
                return this.f683a;
            }

            /* renamed from: b */
            String m760b() {
                return this.f684b;
            }
        }

        c() {
        }

        /* renamed from: b */
        int m756b(int i2) {
            if (i2 < 0 || i2 >= this.f681a.size()) {
                return -1;
            }
            return this.f681a.get(i2).m761c();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            while (true) {
                String str = "\n";
                if (i2 >= this.f681a.size()) {
                    break;
                }
                sb.append(this.f681a.get(i2).f684b);
                if (i2 != this.f681a.size() - 1) {
                    str = " | ";
                }
                sb.append(str);
                i2++;
            }
            for (ContentValues contentValues : this.f682b) {
                int i3 = 0;
                while (i3 < this.f681a.size()) {
                    sb.append(contentValues.getAsString(m753a(i3)));
                    sb.append(i3 == this.f681a.size() + (-1) ? "\n" : " | ");
                    i3++;
                }
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m749a(int i2, String str, int i3) {
            this.f681a.add(new a(i2, str, i3, null));
        }

        /* renamed from: a */
        String m753a(int i2) {
            if (i2 < 0 || i2 >= this.f681a.size()) {
                return null;
            }
            return this.f681a.get(i2).m760b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m750a(Cursor cursor) {
            ContentValues contentValues = new ContentValues();
            for (a aVar : this.f681a) {
                int i2 = aVar.f685c;
                if (i2 == 1) {
                    contentValues.put(aVar.m760b(), Long.valueOf(cursor.getLong(aVar.m759a())));
                } else if (i2 == 2) {
                    contentValues.put(aVar.m760b(), Double.valueOf(cursor.getDouble(aVar.m759a())));
                } else if (i2 != 4) {
                    contentValues.put(aVar.m760b(), cursor.getString(aVar.m759a()));
                } else {
                    contentValues.put(aVar.m760b(), cursor.getBlob(aVar.m759a()));
                }
            }
            this.f682b.add(contentValues);
        }

        /* renamed from: a */
        String m754a(int i2, Character ch) {
            if (i2 < 0 || i2 >= this.f682b.size()) {
                return null;
            }
            ContentValues contentValues = this.f682b.get(i2);
            StringBuilder sb = new StringBuilder();
            int i3 = 0;
            while (i3 < this.f681a.size()) {
                if (m756b(i3) == 3) {
                    sb.append("\"");
                    sb.append(contentValues.get(m753a(i3)));
                    sb.append("\"");
                } else {
                    sb.append(contentValues.getAsString(m753a(i3)));
                }
                sb.append(i3 == this.f681a.size() + (-1) ? "" : ch);
                i3++;
            }
            return sb.toString();
        }

        /* renamed from: a */
        List<String> m755a(Character ch) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.f682b.size(); i2++) {
                arrayList.add(m754a(i2, ch));
            }
            return arrayList;
        }
    }

    /* renamed from: a */
    static b m741a(C0687n0 c0687n0, SQLiteDatabase sQLiteDatabase, Executor executor, long j2) {
        b bVar = new b(c0687n0.m724b(), null);
        try {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            executor.execute(new a(c0687n0, sQLiteDatabase, bVar, countDownLatch));
            if (j2 > 0) {
                countDownLatch.await(j2, TimeUnit.MILLISECONDS);
            } else {
                countDownLatch.await();
            }
        } catch (InterruptedException | RejectedExecutionException e2) {
            new C0666e0.a().m427a("ADCDbReader.calculateFeatureVectors failed with: " + e2.toString()).m428a(C0666e0.f464i);
        }
        return bVar;
    }

    /* renamed from: a */
    static c m742a(String str, SQLiteDatabase sQLiteDatabase) {
        c cVar;
        Throwable th;
        c cVar2 = null;
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery(str, null);
            if (rawQuery != null) {
                try {
                    if (rawQuery.moveToFirst()) {
                        cVar = new c();
                        for (int i2 = 0; i2 < rawQuery.getColumnCount(); i2++) {
                            try {
                                cVar.m749a(i2, rawQuery.getColumnName(i2), rawQuery.getType(i2));
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    rawQuery.close();
                                } catch (Throwable th3) {
                                    try {
                                        th.addSuppressed(th3);
                                    } catch (SQLException e2) {
                                        e = e2;
                                        new C0666e0.a().m427a("SQLException on execute query: ").m427a(e.toString()).m428a(C0666e0.f464i);
                                        return cVar;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        new C0666e0.a().m427a("Error on execute query: ").m427a(th.toString()).m428a(C0666e0.f464i);
                                        return cVar;
                                    }
                                }
                                throw th;
                            }
                        }
                        do {
                            cVar.m750a(rawQuery);
                        } while (rawQuery.moveToNext());
                        cVar2 = cVar;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    cVar = null;
                }
            }
            if (rawQuery == null) {
                return cVar2;
            }
            rawQuery.close();
            return cVar2;
        } catch (SQLException e3) {
            e = e3;
            cVar = cVar2;
        } catch (Throwable th6) {
            th = th6;
            cVar = cVar2;
        }
    }
}
