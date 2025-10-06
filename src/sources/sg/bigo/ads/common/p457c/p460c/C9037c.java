package sg.bigo.ads.common.p457c.p460c;

import android.content.ContentValues;
import android.database.Cursor;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.common.p457c.p458a.C9029a;
import sg.bigo.ads.common.p457c.p459b.AbstractC9034c;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.common.c.c.c */
/* loaded from: classes4.dex */
public final class C9037c {
    /* renamed from: a */
    public static long m30292a(String str) {
        C9080a.m30531a(0, 3, "TrackerDbHelper", "delete:".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return m30293a(arrayList);
    }

    /* renamed from: a */
    private static long m30293a(List<String> list) {
        C9080a.m30531a(0, 3, "TrackerDbHelper", "delete:" + list.size());
        StringBuilder sb = new StringBuilder("_id in (");
        int i2 = 0;
        while (i2 < list.size()) {
            sb.append(i2 == 0 ? "?" : ",?");
            i2++;
        }
        sb.append(")");
        long m30270b = C9029a.m30270b("tb_tracker", sb.toString(), (String[]) list.toArray(new String[0]));
        C9080a.m30531a(0, 3, "TrackerDbHelper", "delTrackerInfo count = ".concat(String.valueOf(m30270b)));
        return m30270b;
    }

    /* renamed from: a */
    public static long m30294a(AbstractC9034c abstractC9034c) {
        C9080a.m30531a(0, 3, "TrackerDbHelper", "insert:" + abstractC9034c.toString());
        return C9029a.m30265a("tb_tracker", m30300d(abstractC9034c));
    }

    /* renamed from: a */
    public static Cursor m30295a(long j2) {
        Cursor m30267a = C9029a.m30267a("tb_tracker", "last_retry_ts < " + (System.currentTimeMillis() - j2), null, "last_retry_ts", 10);
        if (m30267a != null) {
            C9080a.m30531a(0, 3, "TrackerDbHelper", "getList: count = " + m30267a.getCount());
        }
        return m30267a;
    }

    /* renamed from: a */
    private static String m30296a(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 <= 0; i2++) {
            sb.append(strArr[0]);
            sb.append("=? ");
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static long m30297b(long j2) {
        C9080a.m30531a(0, 3, "TrackerDbHelper", "clearTrackerInfo");
        long m30270b = C9029a.m30270b("tb_tracker", "ctime < ".concat(String.valueOf(j2)), null);
        C9080a.m30531a(0, 3, "TrackerDbHelper", "clearTrackerInfo count = ".concat(String.valueOf(m30270b)));
        return m30270b;
    }

    /* renamed from: b */
    public static long m30298b(AbstractC9034c abstractC9034c) {
        C9080a.m30531a(0, 3, "TrackerDbHelper", "update: " + abstractC9034c.toString());
        abstractC9034c.f26167g = System.currentTimeMillis();
        return C9029a.m30264a("tb_tracker", m30300d(abstractC9034c), m30296a(new String[]{"_id"}), new String[]{String.valueOf(abstractC9034c.f26161a)});
    }

    /* renamed from: c */
    public static boolean m30299c(AbstractC9034c abstractC9034c) {
        C9080a.m30531a(0, 3, "TrackerDbHelper", "exist:" + abstractC9034c.toString());
        Cursor m30266a = C9029a.m30266a("tb_tracker", m30296a(new String[]{"_id"}), new String[]{String.valueOf(abstractC9034c.f26161a)});
        if (m30266a == null) {
            return false;
        }
        boolean moveToNext = m30266a.moveToNext();
        m30266a.close();
        return moveToNext;
    }

    /* renamed from: d */
    private static ContentValues m30300d(AbstractC9034c abstractC9034c) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("ad_data", abstractC9034c.m30278a());
        contentValues.put("tracker_imp", abstractC9034c.mo30280b());
        contentValues.put("tracker_cli", abstractC9034c.mo30282c());
        contentValues.put("tracker_nurl", abstractC9034c.mo30284d());
        contentValues.put("tracker_lurl", abstractC9034c.mo30286e());
        contentValues.put("last_retry_ts", Long.valueOf(abstractC9034c.mo30287f()));
        contentValues.put(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, abstractC9034c.f26165e);
        contentValues.put("ctime", Long.valueOf(abstractC9034c.f26166f == 0 ? System.currentTimeMillis() : abstractC9034c.f26166f));
        contentValues.put("mtime", Long.valueOf(abstractC9034c.f26167g == 0 ? System.currentTimeMillis() : abstractC9034c.f26167g));
        return contentValues;
    }
}
