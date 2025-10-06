package com.bytedance.sdk.openadsdk.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2139a;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.p221b.C2710d;
import com.bytedance.sdk.openadsdk.p221b.C2730h;
import com.bytedance.sdk.openadsdk.p221b.C2735m;
import com.bytedance.sdk.openadsdk.p221b.C2736n;
import com.bytedance.sdk.openadsdk.p278n.C3155b;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DBHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.f */
/* loaded from: classes2.dex */
public class C2895f {

    /* renamed from: c */
    private static final Object f10970c = new Object();

    /* renamed from: a */
    private c f10971a;

    /* renamed from: b */
    private Context f10972b;

    C2895f(Context context) {
        try {
            this.f10972b = context == null ? C2985o.m16723a() : context.getApplicationContext();
            if (this.f10971a == null) {
                this.f10971a = new c();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public Context m15659c() {
        Context context = this.f10972b;
        return context == null ? C2985o.m16723a() : context;
    }

    /* compiled from: DBHelper.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.f$c */
    public class c {

        /* renamed from: b */
        private SQLiteDatabase f10979b = null;

        public c() {
        }

        /* renamed from: e */
        private synchronized void m15666e() {
            try {
                synchronized (C2895f.f10970c) {
                    SQLiteDatabase sQLiteDatabase = this.f10979b;
                    if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                        C2895f c2895f = C2895f.this;
                        SQLiteDatabase writableDatabase = c2895f.new a(c2895f.m15659c()).getWritableDatabase();
                        this.f10979b = writableDatabase;
                        writableDatabase.setLockingEnabled(false);
                    }
                }
            } finally {
            }
        }

        /* renamed from: a */
        public SQLiteDatabase m15672a() {
            m15666e();
            return this.f10979b;
        }

        /* renamed from: a */
        public synchronized void m15673a(String str) throws SQLException {
            try {
                m15666e();
                this.f10979b.execSQL(str);
            } catch (Throwable th) {
                if (m15667f()) {
                    throw th;
                }
            }
        }

        /* renamed from: a */
        public synchronized Cursor m15671a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            Cursor cursor;
            try {
                m15666e();
                cursor = this.f10979b.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                C2528l.m13490e("DBHelper", th.getMessage());
                b bVar = new b();
                if (m15667f()) {
                    throw th;
                }
                cursor = bVar;
            }
            return cursor;
        }

        /* renamed from: a */
        public synchronized int m15668a(String str, ContentValues contentValues, String str2, String[] strArr) {
            int i2;
            try {
                m15666e();
                i2 = this.f10979b.update(str, contentValues, str2, strArr);
            } catch (Exception e2) {
                C2528l.m13490e("DBHelper", e2.getMessage());
                if (m15667f()) {
                    throw e2;
                }
                i2 = 0;
            }
            return i2;
        }

        /* renamed from: a */
        public synchronized long m15670a(String str, String str2, ContentValues contentValues) {
            long j2;
            try {
                m15666e();
                j2 = this.f10979b.replace(str, str2, contentValues);
            } catch (Exception e2) {
                C2528l.m13490e("DBHelper", e2.getMessage());
                if (m15667f()) {
                    throw e2;
                }
                j2 = -1;
            }
            return j2;
        }

        /* renamed from: a */
        public synchronized int m15669a(String str, String str2, String[] strArr) {
            int i2;
            try {
                m15666e();
                i2 = this.f10979b.delete(str, str2, strArr);
            } catch (Exception e2) {
                C2528l.m13490e("DBHelper", e2.getMessage());
                if (m15667f()) {
                    throw e2;
                }
                i2 = 0;
            }
            return i2;
        }

        /* renamed from: b */
        public synchronized void m15674b() {
            m15666e();
            SQLiteDatabase sQLiteDatabase = this.f10979b;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.beginTransaction();
        }

        /* renamed from: c */
        public synchronized void m15675c() {
            m15666e();
            SQLiteDatabase sQLiteDatabase = this.f10979b;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.setTransactionSuccessful();
        }

        /* renamed from: d */
        public synchronized void m15676d() {
            m15666e();
            SQLiteDatabase sQLiteDatabase = this.f10979b;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        }

        /* renamed from: f */
        private synchronized boolean m15667f() {
            boolean z;
            SQLiteDatabase sQLiteDatabase = this.f10979b;
            if (sQLiteDatabase != null) {
                z = sQLiteDatabase.inTransaction();
            }
            return z;
        }
    }

    /* compiled from: DBHelper.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.f$a */
    private class a extends SQLiteOpenHelper {

        /* renamed from: a */
        final Context f10973a;

        public a(Context context) {
            super(context, "ttopensdk.db", (SQLiteDatabase.CursorFactory) null, 7);
            this.f10973a = context;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                m15661a(sQLiteDatabase, this.f10973a);
            } catch (Throwable th) {
                C2528l.m13490e("DBHelper", th.getMessage());
            }
        }

        /* renamed from: a */
        private void m15661a(SQLiteDatabase sQLiteDatabase, Context context) {
            C2528l.m13477b("DBHelper", "initDB........");
            sQLiteDatabase.execSQL(C2710d.m14280a());
            sQLiteDatabase.execSQL(C2730h.m14381c());
            sQLiteDatabase.execSQL(C2736n.m14433a());
            sQLiteDatabase.execSQL(C2735m.m14431a());
            sQLiteDatabase.execSQL(C3155b.m18188a());
            sQLiteDatabase.execSQL(C2139a.m11241c());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            if (i2 > i3) {
                try {
                    m15662b(sQLiteDatabase);
                    m15661a(sQLiteDatabase, C2895f.this.f10972b);
                    C2528l.m13477b("DBHelper", "onUpgrade...Reverse installation. Database reset and create table.....");
                } catch (Throwable th) {
                    C2528l.m13485d(th.getMessage());
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            try {
                C2528l.m13477b("DBHelper", "onUpgrade....Database version upgrade.....old:" + i2 + ",new:" + i3);
                if (i2 <= i3) {
                    m15661a(sQLiteDatabase, C2895f.this.f10972b);
                } else {
                    m15662b(sQLiteDatabase);
                    m15661a(sQLiteDatabase, C2895f.this.f10972b);
                    C2528l.m13477b("DBHelper", "onUpgrade...Reverse installation. Database reset and create table.....");
                }
                switch (i2) {
                    case 1:
                        C2528l.m13477b("DBHelper", "onUpgrade.....perform table creation.....");
                        m15660a(sQLiteDatabase);
                        break;
                    case 2:
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'ad_video_info';");
                        m15660a(sQLiteDatabase);
                        break;
                    case 3:
                        sQLiteDatabase.execSQL(C2736n.m14433a());
                        m15660a(sQLiteDatabase);
                        break;
                    case 4:
                        sQLiteDatabase.execSQL(C2139a.m11241c());
                        m15660a(sQLiteDatabase);
                        break;
                    case 5:
                        sQLiteDatabase.execSQL(C2735m.m14431a());
                        m15660a(sQLiteDatabase);
                        break;
                    case 6:
                        m15660a(sQLiteDatabase);
                        break;
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: a */
        private void m15660a(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(C2710d.m14281b());
            sQLiteDatabase.execSQL(C2730h.m14382d());
            sQLiteDatabase.execSQL(C2736n.m14434b());
            sQLiteDatabase.execSQL(C2735m.m14432b());
        }

        /* renamed from: b */
        private void m15662b(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> m15663c = m15663c(sQLiteDatabase);
            if (m15663c == null || m15663c.size() <= 0) {
                return;
            }
            Iterator<String> it = m15663c.iterator();
            while (it.hasNext()) {
                sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x002d, code lost:
        
            if (r1 != null) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x003a, code lost:
        
            r1.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0038, code lost:
        
            if (r1 == null) goto L22;
         */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private java.util.ArrayList<java.lang.String> m15663c(android.database.sqlite.SQLiteDatabase r4) {
            /*
                r3 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1 = 0
                java.lang.String r2 = "select name from sqlite_master where type='table' order by name"
                android.database.Cursor r1 = r4.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L37
                if (r1 == 0) goto L2d
            Le:
                boolean r4 = r1.moveToNext()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L37
                if (r4 == 0) goto L2d
                r4 = 0
                java.lang.String r4 = r1.getString(r4)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L37
                java.lang.String r2 = "android_metadata"
                boolean r2 = r4.equals(r2)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L37
                if (r2 != 0) goto Le
                java.lang.String r2 = "sqlite_sequence"
                boolean r2 = r4.equals(r2)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L37
                if (r2 != 0) goto Le
                r0.add(r4)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L37
                goto Le
            L2d:
                if (r1 == 0) goto L3d
                goto L3a
            L30:
                r4 = move-exception
                if (r1 == 0) goto L36
                r1.close()
            L36:
                throw r4
            L37:
                if (r1 == 0) goto L3d
            L3a:
                r1.close()
            L3d:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.C2895f.a.m15663c(android.database.sqlite.SQLiteDatabase):java.util.ArrayList");
        }
    }

    /* renamed from: a */
    public c mo15629a() {
        return this.f10971a;
    }

    /* compiled from: DBHelper.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.f$b */
    private class b extends AbstractCursor {
        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i2) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i2) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i2) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i2) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i2) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i2) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i2) {
            return true;
        }

        private b() {
        }
    }
}
