package com.adcolony.sdk;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.adcolony.sdk.C0666e0;
import com.adcolony.sdk.C0687n0;
import com.ironsource.sdk.constants.C7199b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* renamed from: com.adcolony.sdk.n */
/* loaded from: classes.dex */
class C0686n {

    /* renamed from: a */
    private final SQLiteDatabase f650a;

    /* renamed from: b */
    private final C0687n0 f651b;

    C0686n(SQLiteDatabase sQLiteDatabase, C0687n0 c0687n0) {
        this.f650a = sQLiteDatabase;
        this.f651b = c0687n0;
    }

    /* renamed from: a */
    private void m700a(C0687n0.a aVar, List<String> list) {
        m702a(aVar.m732f(), "manager_tmp_table");
        m707c(aVar);
        m703a("manager_tmp_table", aVar.m732f(), list);
        m706b("manager_tmp_table");
    }

    /* renamed from: c */
    private void m708c(C0687n0.c cVar, String str) {
        ArrayList<String[]> m713c = m713c(cVar.m738b());
        boolean z = true;
        if (cVar.m737a().length == m713c.size()) {
            boolean z2 = false;
            for (int i2 = 0; i2 < cVar.m737a().length; i2++) {
                if (!Objects.equals(cVar.m737a()[i2], m713c.get(i2)[2])) {
                    z2 = true;
                }
            }
            z = z2;
        }
        if (z) {
            m701a(cVar.m738b());
            m705b(cVar, str);
        }
    }

    /* renamed from: d */
    private void m709d(C0687n0.a aVar) {
        List<C0687n0.c> m728b = aVar.m728b();
        ArrayList<String> m714d = m714d(aVar.m732f());
        for (C0687n0.c cVar : m728b) {
            if (m714d.contains(cVar.m738b())) {
                m708c(cVar, aVar.m732f());
            } else {
                m705b(cVar, aVar.m732f());
            }
            m714d.remove(cVar.m738b());
        }
        Iterator<String> it = m714d.iterator();
        while (it.hasNext()) {
            m701a(it.next());
        }
    }

    /* renamed from: e */
    private void m710e(C0687n0.a aVar) {
        boolean z;
        boolean z2;
        ArrayList<a> m717g = m717g(aVar.m732f());
        ArrayList arrayList = new ArrayList();
        boolean z3 = false;
        for (C0687n0.b bVar : aVar.m727a()) {
            int size = m717g.size() - 1;
            while (true) {
                if (size < 0) {
                    z = false;
                    z2 = false;
                    break;
                }
                a aVar2 = m717g.get(size);
                if (Objects.equals(aVar2.m719a(), bVar.m735b())) {
                    arrayList.add(bVar.m735b());
                    z = aVar2.m720a(bVar);
                    m717g.remove(size);
                    z2 = true;
                    break;
                }
                size--;
            }
            if (!z2 || !z) {
                z3 = true;
            }
        }
        if (m717g.size() > 0) {
            z3 = true;
        }
        if (!z3) {
            m709d(aVar);
        } else {
            m700a(aVar, arrayList);
            m704b(aVar);
        }
    }

    /* renamed from: b */
    boolean m712b() {
        int version = this.f650a.getVersion();
        this.f650a.beginTransaction();
        boolean z = false;
        try {
            try {
                List<C0687n0.a> m723a = this.f651b.m723a();
                ArrayList<String> m711a = m711a();
                for (C0687n0.a aVar : m723a) {
                    if (m711a.contains(aVar.m732f())) {
                        m710e(aVar);
                    } else {
                        m707c(aVar);
                        m704b(aVar);
                    }
                    m711a.remove(aVar.m732f());
                }
                Iterator<String> it = m711a.iterator();
                while (it.hasNext()) {
                    m706b(it.next());
                }
                this.f650a.setVersion(this.f651b.m724b());
                this.f650a.setTransactionSuccessful();
                z = true;
                new C0666e0.a().m427a("Success upgrading database from ").m425a(version).m427a(" to ").m425a(this.f651b.m724b()).m428a(C0666e0.f460e);
            } catch (SQLException e2) {
                new C0666e0.a().m427a("Upgrading database from ").m425a(version).m427a(" to ").m425a(this.f651b.m724b()).m427a("caused: ").m427a(e2.toString()).m428a(C0666e0.f462g);
            }
            return z;
        } finally {
            this.f650a.endTransaction();
        }
    }

    /* renamed from: f */
    ArrayList<String> m716f(String str) {
        Cursor rawQuery = this.f650a.rawQuery("SELECT name FROM sqlite_master  WHERE type='" + str + "' ORDER BY name", null);
        ArrayList<String> arrayList = new ArrayList<>();
        if (rawQuery != null && rawQuery.moveToFirst()) {
            do {
                arrayList.add(rawQuery.getString(0));
            } while (rawQuery.moveToNext());
        }
        rawQuery.close();
        return arrayList;
    }

    /* renamed from: g */
    ArrayList<a> m717g(String str) {
        ArrayList<a> arrayList = new ArrayList<>();
        Iterator<String[]> it = m715e("PRAGMA table_info(" + str + ")").iterator();
        while (it.hasNext()) {
            a m718a = a.m718a(it.next());
            if (m718a != null) {
                arrayList.add(m718a);
            }
        }
        return arrayList;
    }

    /* renamed from: com.adcolony.sdk.n$a */
    static class a {

        /* renamed from: a */
        private final String f652a;

        /* renamed from: b */
        private final String f653b;

        /* renamed from: c */
        private final String f654c;

        private a(String[] strArr) {
            this.f652a = strArr[1];
            this.f653b = strArr[2];
            this.f654c = strArr[4];
        }

        /* renamed from: a */
        static a m718a(String[] strArr) {
            if (strArr.length >= 5) {
                return new a(strArr);
            }
            return null;
        }

        /* renamed from: a */
        boolean m720a(C0687n0.b bVar) {
            return Objects.equals(this.f652a, bVar.m735b()) && Objects.equals(this.f653b, bVar.m736c()) && Objects.equals(this.f654c, bVar.m734a());
        }

        /* renamed from: a */
        String m719a() {
            return this.f652a;
        }
    }

    /* renamed from: a */
    private void m701a(String str) {
        this.f650a.execSQL("DROP INDEX " + str);
    }

    /* renamed from: a */
    private String m698a(C0687n0.a aVar) {
        String obj;
        StringBuilder sb = new StringBuilder("CREATE TABLE ");
        sb.append(aVar.m732f());
        sb.append(" (");
        for (int i2 = 0; i2 < aVar.m727a().size(); i2++) {
            C0687n0.b bVar = aVar.m727a().get(i2);
            sb.append(bVar.m735b());
            sb.append(" ");
            sb.append(bVar.m736c());
            if (bVar.m734a() != null) {
                if (bVar.m734a() instanceof Boolean) {
                    obj = ((Boolean) bVar.m734a()).booleanValue() ? "1" : "0";
                } else if (bVar.m734a() instanceof String) {
                    obj = "'" + bVar.m734a() + "'";
                } else {
                    obj = bVar.m734a().toString();
                }
                sb.append(" DEFAULT ");
                sb.append(obj);
            }
            if (i2 < aVar.m727a().size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: d */
    ArrayList<String> m714d(String str) {
        ArrayList<String[]> m715e = m715e("PRAGMA index_list(" + str + ")");
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<String[]> it = m715e.iterator();
        while (it.hasNext()) {
            String[] next = it.next();
            if (next.length >= 3) {
                arrayList.add(next[1]);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    private void m707c(C0687n0.a aVar) {
        this.f650a.execSQL(m698a(aVar));
    }

    /* renamed from: c */
    ArrayList<String[]> m713c(String str) {
        return m715e("PRAGMA index_info(" + str + ")");
    }

    /* renamed from: a */
    private String m699a(C0687n0.c cVar, String str) {
        return "CREATE INDEX " + cVar.m738b() + " ON " + str + "(" + TextUtils.join(", ", cVar.m737a()) + ")";
    }

    /* renamed from: a */
    private void m702a(String str, String str2) {
        this.f650a.execSQL("ALTER TABLE " + str + " RENAME TO " + str2);
    }

    /* renamed from: a */
    private void m703a(String str, String str2, List<String> list) {
        String join = TextUtils.join(", ", list);
        this.f650a.execSQL("INSERT INTO " + str2 + " (" + join + ") SELECT " + join + " FROM " + str);
    }

    /* renamed from: e */
    ArrayList<String[]> m715e(String str) {
        Cursor rawQuery = this.f650a.rawQuery(str, null);
        ArrayList<String[]> arrayList = new ArrayList<>();
        if (rawQuery != null && rawQuery.moveToFirst()) {
            do {
                int columnCount = rawQuery.getColumnCount();
                String[] strArr = new String[columnCount];
                for (int i2 = 0; i2 < columnCount; i2++) {
                    strArr[i2] = rawQuery.getString(i2);
                }
                arrayList.add(strArr);
            } while (rawQuery.moveToNext());
        }
        rawQuery.close();
        return arrayList;
    }

    /* renamed from: a */
    ArrayList<String> m711a() {
        ArrayList<String> m716f = m716f(C7199b.f17719O);
        for (int size = m716f.size() - 1; size >= 0; size--) {
            String str = m716f.get(size);
            if (str.startsWith("android_") || str.startsWith("sqlite_")) {
                m716f.remove(size);
            }
        }
        return m716f;
    }

    /* renamed from: b */
    private void m704b(C0687n0.a aVar) {
        Iterator<C0687n0.c> it = aVar.m728b().iterator();
        while (it.hasNext()) {
            m705b(it.next(), aVar.m732f());
        }
    }

    /* renamed from: b */
    private void m705b(C0687n0.c cVar, String str) {
        this.f650a.execSQL(m699a(cVar, str));
    }

    /* renamed from: b */
    private void m706b(String str) {
        this.f650a.execSQL("DROP TABLE " + str);
    }
}
