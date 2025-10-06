package com.bytedance.sdk.component.p189e.p190a.p191a.p192a;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2455a;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import java.util.List;
import org.json.JSONObject;

/* compiled from: DBHelper.java */
/* renamed from: com.bytedance.sdk.component.e.a.a.a.b */
/* loaded from: classes2.dex */
class C2425b {

    /* renamed from: a */
    private b f8295a;

    /* renamed from: b */
    private Context f8296b;

    C2425b(Context context) {
        try {
            this.f8296b = context.getApplicationContext();
            if (this.f8295a == null) {
                this.f8295a = new b();
            }
        } catch (Throwable unused) {
        }
    }

    /* compiled from: DBHelper.java */
    /* renamed from: com.bytedance.sdk.component.e.a.a.a.b$b */
    public class b {

        /* renamed from: b */
        private volatile SQLiteDatabase f8299b = null;

        public b() {
        }

        /* renamed from: a */
        private void m12817a() {
            boolean m12818b;
            try {
                if (this.f8299b == null || !this.f8299b.isOpen()) {
                    synchronized (this) {
                        if (this.f8299b == null || !this.f8299b.isOpen()) {
                            this.f8299b = C2480i.m13173g().m13189d().mo12834a(C2480i.m13173g().m13192f());
                            this.f8299b.setLockingEnabled(false);
                            C2457c.m13041a("---------------DB CREATE  SUCCESS------------");
                        }
                    }
                }
            } finally {
                if (!m12818b) {
                }
            }
        }

        /* renamed from: a */
        public void m12823a(String str) throws SQLException {
            boolean m12818b;
            try {
                m12817a();
                this.f8299b.execSQL(str);
            } finally {
                if (!m12818b) {
                }
            }
        }

        /* renamed from: a */
        public Cursor m12822a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            try {
                m12817a();
                return this.f8299b.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                th.printStackTrace();
                a aVar = new a();
                if (m12818b()) {
                    throw th;
                }
                return aVar;
            }
        }

        /* renamed from: a */
        public int m12819a(String str, ContentValues contentValues, String str2, String[] strArr) {
            try {
                m12817a();
                return this.f8299b.update(str, contentValues, str2, strArr);
            } catch (Exception e2) {
                e2.printStackTrace();
                if (m12818b()) {
                    throw e2;
                }
                return 0;
            }
        }

        /* renamed from: a */
        public long m12821a(String str, String str2, ContentValues contentValues) {
            try {
                m12817a();
                return this.f8299b.insert(str, str2, contentValues);
            } catch (Exception e2) {
                e2.printStackTrace();
                if (m12818b()) {
                    throw e2;
                }
                return -1L;
            }
        }

        /* renamed from: a */
        public synchronized void m12824a(String str, String str2, List<InterfaceC2459a> list) {
            SQLiteDatabase sQLiteDatabase;
            JSONObject mo13086g;
            try {
                try {
                    m12817a();
                    this.f8299b.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        InterfaceC2459a interfaceC2459a = list.get(i2);
                        if (interfaceC2459a != null && (mo13086g = interfaceC2459a.mo13086g()) != null) {
                            contentValues.put("id", interfaceC2459a.mo13081c());
                            String mo13122b = C2480i.m13173g().m13201p().mo13122b(mo13086g.toString());
                            if (!TextUtils.isEmpty(mo13122b)) {
                                contentValues.put("value", mo13122b);
                                contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
                                contentValues.put("retry", (Integer) 0);
                                contentValues.put("encrypt", (Integer) 1);
                                if (C2455a.m13030d() && interfaceC2459a.mo13089j() > 0 && (interfaceC2459a.mo13083d() == 0 || interfaceC2459a.mo13083d() == 3)) {
                                    contentValues.put("channel", Integer.valueOf(interfaceC2459a.mo13089j()));
                                }
                                this.f8299b.insert(str, str2, contentValues);
                            }
                            contentValues.clear();
                        }
                    }
                    this.f8299b.setTransactionSuccessful();
                    C2457c.m13044b("DBHelper", str + " insert list size=" + list.size());
                } catch (Exception e2) {
                    C2457c.m13044b("DBHelper", str + " insert list error=" + list.size());
                    e2.printStackTrace();
                    if (m12818b()) {
                        throw e2;
                    }
                    if (this.f8299b != null) {
                        sQLiteDatabase = this.f8299b;
                    }
                }
                if (this.f8299b != null) {
                    sQLiteDatabase = this.f8299b;
                    sQLiteDatabase.endTransaction();
                }
            } catch (Throwable th) {
                if (this.f8299b != null) {
                    this.f8299b.endTransaction();
                }
                throw th;
            }
        }

        /* renamed from: a */
        public int m12820a(String str, String str2, String[] strArr) {
            try {
                m12817a();
                return this.f8299b.delete(str, str2, strArr);
            } catch (Exception e2) {
                e2.printStackTrace();
                if (m12818b()) {
                    throw e2;
                }
                return 0;
            }
        }

        /* renamed from: b */
        private boolean m12818b() {
            SQLiteDatabase sQLiteDatabase = this.f8299b;
            return sQLiteDatabase != null && sQLiteDatabase.inTransaction();
        }
    }

    /* renamed from: a */
    public b mo12785a() {
        return this.f8295a;
    }

    /* compiled from: DBHelper.java */
    /* renamed from: com.bytedance.sdk.component.e.a.a.a.b$a */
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
