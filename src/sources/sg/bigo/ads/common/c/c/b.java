package sg.bigo.ads.common.c.c;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.common.utils.t;

/* loaded from: classes4.dex */
public final class b {
    public static long a(List<String> list) {
        sg.bigo.ads.common.k.a.a(0, 3, "StatsDbHelper", "delStatInfo:" + list.size());
        StringBuilder sb = new StringBuilder("_id in (");
        int i2 = 0;
        while (i2 < list.size()) {
            sb.append(i2 == 0 ? "?" : ",?");
            i2++;
        }
        sb.append(")");
        long b2 = sg.bigo.ads.common.c.a.a.b("tb_stat", sb.toString(), (String[]) list.toArray(new String[0]));
        sg.bigo.ads.common.k.a.a(0, 3, "StatsDbHelper", "delStatInfo count = ".concat(String.valueOf(b2)));
        return b2;
    }

    public static List<sg.bigo.ads.common.c.b.b> a(int i2) {
        Cursor a2 = sg.bigo.ads.common.c.a.a.a("tb_stat", null, null, "mtime DESC", i2);
        ArrayList arrayList = new ArrayList();
        if (a2 == null) {
            return arrayList;
        }
        sg.bigo.ads.common.k.a.a(0, 3, "StatsDbHelper", "getStatInfoList: count = " + a2.getCount());
        while (a2.moveToNext()) {
            arrayList.add(new sg.bigo.ads.common.c.b.b(a2));
            t.a();
        }
        a2.close();
        return arrayList;
    }
}
