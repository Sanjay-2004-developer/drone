package sg.bigo.ads.core.a;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.common.utils.t;

/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f19359a;

    static {
        t.a();
        f19359a = true;
    }

    public static int a(long j2) {
        int b2 = sg.bigo.ads.common.c.a.a.b("tb_report", "mtime < " + j2 + " AND valid_date_ts = 0", null);
        t.a();
        return b2;
    }

    private static String a(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (String str : strArr) {
            sb.append(str);
            i2++;
            sb.append(i2 < strArr.length ? "=? AND " : "=? ");
        }
        return sb.toString();
    }

    public static List<m> a() {
        return a(a(new String[]{"status"}), new String[]{"1"});
    }

    public static List<m> a(int i2) {
        return a(a(new String[]{"status", "source"}), new String[]{"0", String.valueOf(i2)});
    }

    private static List<m> a(String str, String[] strArr) {
        Cursor a2 = sg.bigo.ads.common.c.a.a.a("tb_report", str, strArr, "mtime DESC", 30);
        ArrayList arrayList = new ArrayList();
        if (a2 == null) {
            return arrayList;
        }
        while (a2.moveToNext()) {
            arrayList.add(a(a2));
        }
        a2.close();
        t.a();
        return arrayList;
    }

    private static m a(Cursor cursor) {
        String string = cursor.getString(cursor.getColumnIndex("pkg_name"));
        if (f19359a) {
            string = new String(Base64.decode(string, 0));
        }
        m mVar = new m(string, cursor.getInt(cursor.getColumnIndex("status")), cursor.getInt(cursor.getColumnIndex("source")));
        mVar.f19360a = cursor.getLong(cursor.getColumnIndex("_id"));
        mVar.f19364e = cursor.getLong(cursor.getColumnIndex("check_ts"));
        mVar.f19365f = cursor.getInt(cursor.getColumnIndex("result"));
        mVar.f19366g = cursor.getLong(cursor.getColumnIndex("install_ts"));
        mVar.f19367h = cursor.getLong(cursor.getColumnIndex("valid_date_ts"));
        mVar.f19369j = cursor.getLong(cursor.getColumnIndex(com.ironsource.environment.globaldata.a.D0));
        mVar.f19370k = cursor.getString(cursor.getColumnIndex("ad_id"));
        mVar.f19371l = cursor.getString(cursor.getColumnIndex("dsp"));
        mVar.f19368i = cursor.getLong(cursor.getColumnIndex("mtime"));
        return mVar;
    }

    public static void a(List<m> list) {
        sg.bigo.ads.common.c.a.a.b();
        SQLiteDatabase a2 = sg.bigo.ads.common.c.a.a.a();
        if (a2 == null) {
            return;
        }
        try {
            a2.beginTransaction();
            for (m mVar : list) {
                if (mVar.a()) {
                    mVar.f19368i = System.currentTimeMillis();
                    a2.updateWithOnConflict("tb_report", b(mVar), a(new String[]{"_id"}), new String[]{String.valueOf(mVar.f19360a)}, 5);
                } else {
                    mVar.f19360a = a2.insertWithOnConflict("tb_report", null, b(mVar), 5);
                }
                t.a();
            }
            a2.setTransactionSuccessful();
        } catch (Exception unused) {
        } finally {
            a2.endTransaction();
        }
    }

    public static void a(m mVar) {
        mVar.f19360a = sg.bigo.ads.common.c.a.a.a("tb_report", b(mVar));
        t.a();
    }

    public static int b(List<m> list) {
        int i2 = 0;
        if (list.isEmpty()) {
            return 0;
        }
        String[] strArr = new String[list.size()];
        StringBuilder sb = new StringBuilder("_id in (");
        while (i2 < list.size()) {
            sb.append(i2 == 0 ? "?" : ",?");
            strArr[i2] = String.valueOf(list.get(i2).f19360a);
            i2++;
        }
        sb.append(")");
        t.a();
        return sg.bigo.ads.common.c.a.a.b("tb_report", sb.toString(), strArr);
    }

    private static ContentValues b(m mVar) {
        ContentValues contentValues = new ContentValues();
        String str = mVar.f19361b;
        if (f19359a) {
            str = Base64.encodeToString(str.getBytes(), 0);
        }
        contentValues.put("pkg_name", str);
        contentValues.put("status", Integer.valueOf(mVar.f19362c));
        contentValues.put("source", Integer.valueOf(mVar.f19363d));
        contentValues.put("check_ts", Long.valueOf(mVar.f19364e));
        contentValues.put("result", Integer.valueOf(mVar.f19365f));
        contentValues.put("install_ts", Long.valueOf(mVar.f19366g));
        contentValues.put("valid_date_ts", Long.valueOf(mVar.f19367h));
        contentValues.put(com.ironsource.environment.globaldata.a.D0, Long.valueOf(mVar.f19369j));
        contentValues.put("ad_id", mVar.f19370k);
        contentValues.put("dsp", mVar.f19371l);
        contentValues.put("mtime", Long.valueOf(mVar.f19368i == 0 ? System.currentTimeMillis() : mVar.f19368i));
        return contentValues;
    }
}
