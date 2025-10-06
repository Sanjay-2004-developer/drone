package sg.bigo.ads.common.c.c;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.common.utils.t;

/* loaded from: classes4.dex */
public final class a {
    public static long a(List<String> list) {
        sg.bigo.ads.common.k.a.a(0, 3, "EventDbHelper", "delEventInfo:" + list.size());
        StringBuilder sb = new StringBuilder("_id in (");
        int i2 = 0;
        while (i2 < list.size()) {
            sb.append(i2 == 0 ? "?" : ",?");
            i2++;
        }
        sb.append(")");
        long b2 = sg.bigo.ads.common.c.a.a.b("tb_event", sb.toString(), (String[]) list.toArray(new String[0]));
        sg.bigo.ads.common.k.a.a(0, 3, "EventDbHelper", "delEventInfo count = ".concat(String.valueOf(b2)));
        return b2;
    }

    public static List<sg.bigo.ads.common.c.b.a> a(int i2) {
        Cursor a2 = sg.bigo.ads.common.c.a.a.a("tb_event", null, null, "mtime DESC", i2);
        ArrayList arrayList = new ArrayList();
        if (a2 == null) {
            return arrayList;
        }
        sg.bigo.ads.common.k.a.a(0, 3, "EventDbHelper", "getEventInfoList: count = " + a2.getCount());
        while (a2.moveToNext()) {
            arrayList.add(new sg.bigo.ads.common.c.b.a(a2));
            t.a();
        }
        a2.close();
        return arrayList;
    }
}
