package sg.bigo.ads.controller.c;

import android.database.Cursor;
import sg.bigo.ads.common.utils.t;

/* loaded from: classes4.dex */
public final class a {
    public static sg.bigo.ads.api.core.c a(sg.bigo.ads.api.a.i iVar, sg.bigo.ads.api.core.h hVar) {
        String[] strArr = {"slot"};
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 <= 0; i2++) {
            sb.append(strArr[0]);
            sb.append("=? ");
        }
        Cursor a2 = sg.bigo.ads.common.c.a.a.a("tb_addata", sb.toString(), new String[]{String.valueOf(iVar.k())}, null, 1);
        if (a2 != null) {
            if (a2.moveToNext()) {
                long j2 = a2.getLong(a2.getColumnIndex("log_id"));
                String string = a2.getString(a2.getColumnIndex("ad_data"));
                long j3 = a2.getLong(a2.getColumnIndex("end_time"));
                b a3 = b.a(j2, hVar, iVar, string);
                if (a3 != null) {
                    a3.V();
                    a3.a(j3);
                    return a3;
                }
            }
            a2.close();
        }
        return null;
    }

    public static boolean a(String str) {
        int b2 = sg.bigo.ads.common.c.a.a.b("tb_addata", "slot = '" + str + "'", null);
        t.a();
        return b2 > 0;
    }
}
