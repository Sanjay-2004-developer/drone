package com.bytedance.sdk.component.e.a.a.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.i;
import java.util.List;
import org.json.JSONObject;

/* compiled from: DBHelper.java */
/* loaded from: classes2.dex */
class b {

    /* renamed from: a, reason: collision with root package name */
    private C0122b f3639a;

    /* renamed from: b, reason: collision with root package name */
    private Context f3640b;

    b(Context context) {
        try {
            this.f3640b = context.getApplicationContext();
            if (this.f3639a == null) {
                this.f3639a = new C0122b();
            }
        } catch (Throwable unused) {
        }
    }

    /* compiled from: DBHelper.java */
    /* renamed from: com.bytedance.sdk.component.e.a.a.a.b$b, reason: collision with other inner class name */
    public class C0122b {

        /* renamed from: b, reason: collision with root package name */
        private volatile SQLiteDatabase f3643b = null;

        public C0122b() {
        }

        private void a() {
            boolean b2;
            try {
                if (this.f3643b == null || !this.f3643b.isOpen()) {
                    synchronized (this) {
                        if (this.f3643b == null || !this.f3643b.isOpen()) {
                            this.f3643b = i.g().d().a(i.g().f());
                            this.f3643b.setLockingEnabled(false);
                            com.bytedance.sdk.component.e.a.c.c.a("---------------DB CREATE  SUCCESS------------");
                        }
                    }
                }
            } finally {
                if (!b2) {
                }
            }
        }

        public void a(String str) throws SQLException {
            boolean b2;
            try {
                a();
                this.f3643b.execSQL(str);
            } finally {
                if (!b2) {
                }
            }
        }

        public Cursor a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            try {
                a();
                return this.f3643b.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                th.printStackTrace();
                a aVar = new a();
                if (b()) {
                    throw th;
                }
                return aVar;
            }
        }

        public int a(String str, ContentValues contentValues, String str2, String[] strArr) {
            try {
                a();
                return this.f3643b.update(str, contentValues, str2, strArr);
            } catch (Exception e2) {
                e2.printStackTrace();
                if (b()) {
                    throw e2;
                }
                return 0;
            }
        }

        public long a(String str, String str2, ContentValues contentValues) {
            try {
                a();
                return this.f3643b.insert(str, str2, contentValues);
            } catch (Exception e2) {
                e2.printStackTrace();
                if (b()) {
                    throw e2;
                }
                return -1L;
            }
        }

        public synchronized void a(String str, String str2, List<com.bytedance.sdk.component.e.a.d.a> list) {
            SQLiteDatabase sQLiteDatabase;
            JSONObject g2;
            try {
                try {
                    a();
                    this.f3643b.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        com.bytedance.sdk.component.e.a.d.a aVar = list.get(i2);
                        if (aVar != null && (g2 = aVar.g()) != null) {
                            contentValues.put("id", aVar.c());
                            String b2 = i.g().p().b(g2.toString());
                            if (!TextUtils.isEmpty(b2)) {
                                contentValues.put("value", b2);
                                contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
                                contentValues.put("retry", (Integer) 0);
                                contentValues.put("encrypt", (Integer) 1);
                                if (com.bytedance.sdk.component.e.a.c.a.d() && aVar.j() > 0 && (aVar.d() == 0 || aVar.d() == 3)) {
                                    contentValues.put("channel", Integer.valueOf(aVar.j()));
                                }
                                this.f3643b.insert(str, str2, contentValues);
                            }
                            contentValues.clear();
                        }
                    }
                    this.f3643b.setTransactionSuccessful();
                    com.bytedance.sdk.component.e.a.c.c.b("DBHelper", str + " insert list size=" + list.size());
                } catch (Exception e2) {
                    com.bytedance.sdk.component.e.a.c.c.b("DBHelper", str + " insert list error=" + list.size());
                    e2.printStackTrace();
                    if (b()) {
                        throw e2;
                    }
                    if (this.f3643b != null) {
                        sQLiteDatabase = this.f3643b;
                    }
                }
                if (this.f3643b != null) {
                    sQLiteDatabase = this.f3643b;
                    sQLiteDatabase.endTransaction();
                }
            } catch (Throwable th) {
                if (this.f3643b != null) {
                    this.f3643b.endTransaction();
                }
                throw th;
            }
        }

        public int a(String str, String str2, String[] strArr) {
            try {
                a();
                return this.f3643b.delete(str, str2, strArr);
            } catch (Exception e2) {
                e2.printStackTrace();
                if (b()) {
                    throw e2;
                }
                return 0;
            }
        }

        private boolean b() {
            SQLiteDatabase sQLiteDatabase = this.f3643b;
            return sQLiteDatabase != null && sQLiteDatabase.inTransaction();
        }
    }

    public C0122b a() {
        return this.f3639a;
    }

    /* compiled from: DBHelper.java */
    private class a extends AbstractCursor {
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

        private a() {
        }
    }
}
