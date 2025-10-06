package sg.bigo.ads.core.p492a;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import com.ironsource.environment.globaldata.C6894a;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.common.p457c.p458a.C9029a;
import sg.bigo.ads.common.utils.C9135t;

/* renamed from: sg.bigo.ads.core.a.l */
/* loaded from: classes4.dex */
public final class C9231l {

    /* renamed from: a */
    private static final boolean f27223a;

    static {
        C9135t.m30806a();
        f27223a = true;
    }

    /* renamed from: a */
    public static int m31037a(long j2) {
        int m30270b = C9029a.m30270b("tb_report", "mtime < " + j2 + " AND valid_date_ts = 0", null);
        C9135t.m30806a();
        return m30270b;
    }

    /* renamed from: a */
    private static String m31038a(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (String str : strArr) {
            sb.append(str);
            i2++;
            sb.append(i2 < strArr.length ? "=? AND " : "=? ");
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static List<C9232m> m31039a() {
        return m31041a(m31038a(new String[]{"status"}), new String[]{"1"});
    }

    /* renamed from: a */
    public static List<C9232m> m31040a(int i2) {
        return m31041a(m31038a(new String[]{"status", "source"}), new String[]{"0", String.valueOf(i2)});
    }

    /* renamed from: a */
    private static List<C9232m> m31041a(String str, String[] strArr) {
        Cursor m30267a = C9029a.m30267a("tb_report", str, strArr, "mtime DESC", 30);
        ArrayList arrayList = new ArrayList();
        if (m30267a == null) {
            return arrayList;
        }
        while (m30267a.moveToNext()) {
            arrayList.add(m31042a(m30267a));
        }
        m30267a.close();
        C9135t.m30806a();
        return arrayList;
    }

    /* renamed from: a */
    private static C9232m m31042a(Cursor cursor) {
        String string = cursor.getString(cursor.getColumnIndex("pkg_name"));
        if (f27223a) {
            string = new String(Base64.decode(string, 0));
        }
        C9232m c9232m = new C9232m(string, cursor.getInt(cursor.getColumnIndex("status")), cursor.getInt(cursor.getColumnIndex("source")));
        c9232m.f27224a = cursor.getLong(cursor.getColumnIndex("_id"));
        c9232m.f27228e = cursor.getLong(cursor.getColumnIndex("check_ts"));
        c9232m.f27229f = cursor.getInt(cursor.getColumnIndex("result"));
        c9232m.f27230g = cursor.getLong(cursor.getColumnIndex("install_ts"));
        c9232m.f27231h = cursor.getLong(cursor.getColumnIndex("valid_date_ts"));
        c9232m.f27233j = cursor.getLong(cursor.getColumnIndex(C6894a.f14606D0));
        c9232m.f27234k = cursor.getString(cursor.getColumnIndex("ad_id"));
        c9232m.f27235l = cursor.getString(cursor.getColumnIndex("dsp"));
        c9232m.f27232i = cursor.getLong(cursor.getColumnIndex("mtime"));
        return c9232m;
    }

    /* renamed from: a */
    public static void m31043a(List<C9232m> list) {
        C9029a.m30272b();
        SQLiteDatabase m30268a = C9029a.m30268a();
        if (m30268a == null) {
            return;
        }
        try {
            m30268a.beginTransaction();
            for (C9232m c9232m : list) {
                if (c9232m.m31047a()) {
                    c9232m.f27232i = System.currentTimeMillis();
                    m30268a.updateWithOnConflict("tb_report", m31046b(c9232m), m31038a(new String[]{"_id"}), new String[]{String.valueOf(c9232m.f27224a)}, 5);
                } else {
                    c9232m.f27224a = m30268a.insertWithOnConflict("tb_report", null, m31046b(c9232m), 5);
                }
                C9135t.m30806a();
            }
            m30268a.setTransactionSuccessful();
        } catch (Exception unused) {
        } finally {
            m30268a.endTransaction();
        }
    }

    /* renamed from: a */
    public static void m31044a(C9232m c9232m) {
        c9232m.f27224a = C9029a.m30265a("tb_report", m31046b(c9232m));
        C9135t.m30806a();
    }

    /* renamed from: b */
    public static int m31045b(List<C9232m> list) {
        int i2 = 0;
        if (list.isEmpty()) {
            return 0;
        }
        String[] strArr = new String[list.size()];
        StringBuilder sb = new StringBuilder("_id in (");
        while (i2 < list.size()) {
            sb.append(i2 == 0 ? "?" : ",?");
            strArr[i2] = String.valueOf(list.get(i2).f27224a);
            i2++;
        }
        sb.append(")");
        C9135t.m30806a();
        return C9029a.m30270b("tb_report", sb.toString(), strArr);
    }

    /* renamed from: b */
    private static ContentValues m31046b(C9232m c9232m) {
        ContentValues contentValues = new ContentValues();
        String str = c9232m.f27225b;
        if (f27223a) {
            str = Base64.encodeToString(str.getBytes(), 0);
        }
        contentValues.put("pkg_name", str);
        contentValues.put("status", Integer.valueOf(c9232m.f27226c));
        contentValues.put("source", Integer.valueOf(c9232m.f27227d));
        contentValues.put("check_ts", Long.valueOf(c9232m.f27228e));
        contentValues.put("result", Integer.valueOf(c9232m.f27229f));
        contentValues.put("install_ts", Long.valueOf(c9232m.f27230g));
        contentValues.put("valid_date_ts", Long.valueOf(c9232m.f27231h));
        contentValues.put(C6894a.f14606D0, Long.valueOf(c9232m.f27233j));
        contentValues.put("ad_id", c9232m.f27234k);
        contentValues.put("dsp", c9232m.f27235l);
        contentValues.put("mtime", Long.valueOf(c9232m.f27232i == 0 ? System.currentTimeMillis() : c9232m.f27232i));
        return contentValues;
    }
}
