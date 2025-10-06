package com.adcolony.sdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.n0;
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

/* loaded from: classes.dex */
class o {

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0 f530a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ SQLiteDatabase f531b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f532c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f533d;

        a(n0 n0Var, SQLiteDatabase sQLiteDatabase, b bVar, CountDownLatch countDownLatch) {
            this.f530a = n0Var;
            this.f531b = sQLiteDatabase;
            this.f532c = bVar;
            this.f533d = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (n0.a aVar : this.f530a.a()) {
                for (Map.Entry<String, String> entry : aVar.e().entrySet()) {
                    c a2 = o.a(entry.getValue(), this.f531b);
                    if (a2 != null) {
                        this.f532c.a(aVar.d(), entry.getKey(), a2);
                    }
                }
            }
            o0.c().a(this.f532c);
            this.f533d.countDown();
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        private final int f534a;

        /* renamed from: b, reason: collision with root package name */
        private final Map<String, ArrayList<a>> f535b;

        static class a {

            /* renamed from: a, reason: collision with root package name */
            private final String f536a;

            /* renamed from: b, reason: collision with root package name */
            private final c f537b;

            /* synthetic */ a(String str, c cVar, a aVar) {
                this(str, cVar);
            }

            String a() {
                return this.f536a;
            }

            c b() {
                return this.f537b;
            }

            private a(String str, c cVar) {
                this.f536a = str;
                this.f537b = cVar;
            }
        }

        /* synthetic */ b(int i2, a aVar) {
            this(i2);
        }

        f1 b() {
            f1 b2 = c0.b();
            c0.b(b2, "version", a());
            for (Map.Entry<String, ArrayList<a>> entry : this.f535b.entrySet()) {
                f1 b3 = c0.b();
                Iterator<a> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    a next = it.next();
                    e1 a2 = c0.a();
                    Iterator<String> it2 = next.b().a(Character.valueOf(AbstractJsonLexerKt.COMMA)).iterator();
                    while (it2.hasNext()) {
                        a2.b(it2.next());
                    }
                    c0.a(b3, next.a(), a2);
                }
                c0.a(b2, entry.getKey(), b3);
            }
            return b2;
        }

        private b(int i2) {
            this.f535b = new ConcurrentHashMap();
            this.f534a = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str, String str2, c cVar) {
            ArrayList<a> arrayList;
            a aVar = new a(str2, cVar, null);
            if (!this.f535b.containsKey(str) || (arrayList = this.f535b.get(str)) == null) {
                this.f535b.put(str, new ArrayList<>(Collections.singletonList(aVar)));
            } else {
                arrayList.add(aVar);
            }
        }

        int a() {
            return this.f534a;
        }
    }

    static class c {

        /* renamed from: a, reason: collision with root package name */
        private final List<a> f538a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private final List<ContentValues> f539b = new ArrayList();

        static class a {

            /* renamed from: a, reason: collision with root package name */
            private final int f540a;

            /* renamed from: b, reason: collision with root package name */
            private final String f541b;

            /* renamed from: c, reason: collision with root package name */
            private final int f542c;

            /* synthetic */ a(int i2, String str, int i3, a aVar) {
                this(i2, str, i3);
            }

            int c() {
                return this.f542c;
            }

            private a(int i2, String str, int i3) {
                this.f540a = i2;
                this.f541b = str;
                this.f542c = i3;
            }

            int a() {
                return this.f540a;
            }

            String b() {
                return this.f541b;
            }
        }

        c() {
        }

        int b(int i2) {
            if (i2 < 0 || i2 >= this.f538a.size()) {
                return -1;
            }
            return this.f538a.get(i2).c();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            while (true) {
                String str = "\n";
                if (i2 >= this.f538a.size()) {
                    break;
                }
                sb.append(this.f538a.get(i2).f541b);
                if (i2 != this.f538a.size() - 1) {
                    str = " | ";
                }
                sb.append(str);
                i2++;
            }
            for (ContentValues contentValues : this.f539b) {
                int i3 = 0;
                while (i3 < this.f538a.size()) {
                    sb.append(contentValues.getAsString(a(i3)));
                    sb.append(i3 == this.f538a.size() + (-1) ? "\n" : " | ");
                    i3++;
                }
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i2, String str, int i3) {
            this.f538a.add(new a(i2, str, i3, null));
        }

        String a(int i2) {
            if (i2 < 0 || i2 >= this.f538a.size()) {
                return null;
            }
            return this.f538a.get(i2).b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Cursor cursor) {
            ContentValues contentValues = new ContentValues();
            for (a aVar : this.f538a) {
                int i2 = aVar.f542c;
                if (i2 == 1) {
                    contentValues.put(aVar.b(), Long.valueOf(cursor.getLong(aVar.a())));
                } else if (i2 == 2) {
                    contentValues.put(aVar.b(), Double.valueOf(cursor.getDouble(aVar.a())));
                } else if (i2 != 4) {
                    contentValues.put(aVar.b(), cursor.getString(aVar.a()));
                } else {
                    contentValues.put(aVar.b(), cursor.getBlob(aVar.a()));
                }
            }
            this.f539b.add(contentValues);
        }

        String a(int i2, Character ch) {
            if (i2 < 0 || i2 >= this.f539b.size()) {
                return null;
            }
            ContentValues contentValues = this.f539b.get(i2);
            StringBuilder sb = new StringBuilder();
            int i3 = 0;
            while (i3 < this.f538a.size()) {
                if (b(i3) == 3) {
                    sb.append("\"");
                    sb.append(contentValues.get(a(i3)));
                    sb.append("\"");
                } else {
                    sb.append(contentValues.getAsString(a(i3)));
                }
                sb.append(i3 == this.f538a.size() + (-1) ? "" : ch);
                i3++;
            }
            return sb.toString();
        }

        List<String> a(Character ch) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.f539b.size(); i2++) {
                arrayList.add(a(i2, ch));
            }
            return arrayList;
        }
    }

    static b a(n0 n0Var, SQLiteDatabase sQLiteDatabase, Executor executor, long j2) {
        b bVar = new b(n0Var.b(), null);
        try {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            executor.execute(new a(n0Var, sQLiteDatabase, bVar, countDownLatch));
            if (j2 > 0) {
                countDownLatch.await(j2, TimeUnit.MILLISECONDS);
            } else {
                countDownLatch.await();
            }
        } catch (InterruptedException | RejectedExecutionException e2) {
            new e0.a().a("ADCDbReader.calculateFeatureVectors failed with: " + e2.toString()).a(e0.f366i);
        }
        return bVar;
    }

    static c a(String str, SQLiteDatabase sQLiteDatabase) {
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
                                cVar.a(i2, rawQuery.getColumnName(i2), rawQuery.getType(i2));
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    rawQuery.close();
                                } catch (Throwable th3) {
                                    try {
                                        th.addSuppressed(th3);
                                    } catch (SQLException e2) {
                                        e = e2;
                                        new e0.a().a("SQLException on execute query: ").a(e.toString()).a(e0.f366i);
                                        return cVar;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        new e0.a().a("Error on execute query: ").a(th.toString()).a(e0.f366i);
                                        return cVar;
                                    }
                                }
                                throw th;
                            }
                        }
                        do {
                            cVar.a(rawQuery);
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
