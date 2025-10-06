package com.apm.insight.p011e.p013b;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.C0761c;
import com.apm.insight.p020l.C0828q;
import java.util.HashMap;

/* renamed from: com.apm.insight.e.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC0770a<T> {

    /* renamed from: a */
    protected final String f1112a = "_id";

    /* renamed from: b */
    protected final String f1113b;

    protected AbstractC0770a(String str) {
        this.f1113b = str;
    }

    /* renamed from: a */
    protected abstract ContentValues mo1280a(T t);

    /* renamed from: a */
    protected abstract HashMap<String, String> mo1281a();

    /* renamed from: a */
    public void m1282a(SQLiteDatabase sQLiteDatabase) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("CREATE TABLE ");
            sb.append(this.f1113b);
            sb.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, ");
            HashMap<String, String> mo1281a = mo1281a();
            if (mo1281a != null) {
                for (String str : mo1281a.keySet()) {
                    sb.append(str);
                    sb.append(" ");
                    sb.append(mo1281a.get(str));
                    sb.append(",");
                }
                sb.delete(sb.length() - 1, sb.length());
                sb.append(")");
                sQLiteDatabase.execSQL(sb.toString());
            }
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
        }
    }

    /* renamed from: a */
    public void mo1283a(SQLiteDatabase sQLiteDatabase, T t) {
        if (sQLiteDatabase == null || t == null) {
            return;
        }
        try {
            sQLiteDatabase.insert(this.f1113b, null, mo1280a((AbstractC0770a<T>) t));
        } catch (Throwable th) {
            C0828q.m1779b(th);
        }
    }
}
