package sg.bigo.ads.common.c.c;

import android.content.ContentValues;
import android.database.Cursor;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class c {
    public static long a(String str) {
        sg.bigo.ads.common.k.a.a(0, 3, "TrackerDbHelper", "delete:".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return a(arrayList);
    }

    private static long a(List<String> list) {
        sg.bigo.ads.common.k.a.a(0, 3, "TrackerDbHelper", "delete:" + list.size());
        StringBuilder sb = new StringBuilder("_id in (");
        int i2 = 0;
        while (i2 < list.size()) {
            sb.append(i2 == 0 ? "?" : ",?");
            i2++;
        }
        sb.append(")");
        long b2 = sg.bigo.ads.common.c.a.a.b("tb_tracker", sb.toString(), (String[]) list.toArray(new String[0]));
        sg.bigo.ads.common.k.a.a(0, 3, "TrackerDbHelper", "delTrackerInfo count = ".concat(String.valueOf(b2)));
        return b2;
    }

    public static long a(sg.bigo.ads.common.c.b.c cVar) {
        sg.bigo.ads.common.k.a.a(0, 3, "TrackerDbHelper", "insert:" + cVar.toString());
        return sg.bigo.ads.common.c.a.a.a("tb_tracker", d(cVar));
    }

    public static Cursor a(long j2) {
        Cursor a2 = sg.bigo.ads.common.c.a.a.a("tb_tracker", "last_retry_ts < " + (System.currentTimeMillis() - j2), null, "last_retry_ts", 10);
        if (a2 != null) {
            sg.bigo.ads.common.k.a.a(0, 3, "TrackerDbHelper", "getList: count = " + a2.getCount());
        }
        return a2;
    }

    private static String a(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 <= 0; i2++) {
            sb.append(strArr[0]);
            sb.append("=? ");
        }
        return sb.toString();
    }

    public static long b(long j2) {
        sg.bigo.ads.common.k.a.a(0, 3, "TrackerDbHelper", "clearTrackerInfo");
        long b2 = sg.bigo.ads.common.c.a.a.b("tb_tracker", "ctime < ".concat(String.valueOf(j2)), null);
        sg.bigo.ads.common.k.a.a(0, 3, "TrackerDbHelper", "clearTrackerInfo count = ".concat(String.valueOf(b2)));
        return b2;
    }

    public static long b(sg.bigo.ads.common.c.b.c cVar) {
        sg.bigo.ads.common.k.a.a(0, 3, "TrackerDbHelper", "update: " + cVar.toString());
        cVar.f18395g = System.currentTimeMillis();
        return sg.bigo.ads.common.c.a.a.a("tb_tracker", d(cVar), a(new String[]{"_id"}), new String[]{String.valueOf(cVar.f18389a)});
    }

    public static boolean c(sg.bigo.ads.common.c.b.c cVar) {
        sg.bigo.ads.common.k.a.a(0, 3, "TrackerDbHelper", "exist:" + cVar.toString());
        Cursor a2 = sg.bigo.ads.common.c.a.a.a("tb_tracker", a(new String[]{"_id"}), new String[]{String.valueOf(cVar.f18389a)});
        if (a2 == null) {
            return false;
        }
        boolean moveToNext = a2.moveToNext();
        a2.close();
        return moveToNext;
    }

    private static ContentValues d(sg.bigo.ads.common.c.b.c cVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("ad_data", cVar.a());
        contentValues.put("tracker_imp", cVar.b());
        contentValues.put("tracker_cli", cVar.c());
        contentValues.put("tracker_nurl", cVar.d());
        contentValues.put("tracker_lurl", cVar.e());
        contentValues.put("last_retry_ts", Long.valueOf(cVar.f()));
        contentValues.put(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, cVar.f18393e);
        contentValues.put("ctime", Long.valueOf(cVar.f18394f == 0 ? System.currentTimeMillis() : cVar.f18394f));
        contentValues.put("mtime", Long.valueOf(cVar.f18395g == 0 ? System.currentTimeMillis() : cVar.f18395g));
        return contentValues;
    }
}
