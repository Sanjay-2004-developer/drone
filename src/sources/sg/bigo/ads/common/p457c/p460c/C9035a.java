package sg.bigo.ads.common.p457c.p460c;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.common.p457c.p458a.C9029a;
import sg.bigo.ads.common.p457c.p459b.C9032a;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9135t;

/* renamed from: sg.bigo.ads.common.c.c.a */
/* loaded from: classes4.dex */
public final class C9035a {
    /* renamed from: a */
    public static long m30288a(List<String> list) {
        C9080a.m30531a(0, 3, "EventDbHelper", "delEventInfo:" + list.size());
        StringBuilder sb = new StringBuilder("_id in (");
        int i2 = 0;
        while (i2 < list.size()) {
            sb.append(i2 == 0 ? "?" : ",?");
            i2++;
        }
        sb.append(")");
        long m30270b = C9029a.m30270b("tb_event", sb.toString(), (String[]) list.toArray(new String[0]));
        C9080a.m30531a(0, 3, "EventDbHelper", "delEventInfo count = ".concat(String.valueOf(m30270b)));
        return m30270b;
    }

    /* renamed from: a */
    public static List<C9032a> m30289a(int i2) {
        Cursor m30267a = C9029a.m30267a("tb_event", null, null, "mtime DESC", i2);
        ArrayList arrayList = new ArrayList();
        if (m30267a == null) {
            return arrayList;
        }
        C9080a.m30531a(0, 3, "EventDbHelper", "getEventInfoList: count = " + m30267a.getCount());
        while (m30267a.moveToNext()) {
            arrayList.add(new C9032a(m30267a));
            C9135t.m30806a();
        }
        m30267a.close();
        return arrayList;
    }
}
