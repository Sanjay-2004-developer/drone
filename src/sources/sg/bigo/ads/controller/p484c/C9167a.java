package sg.bigo.ads.controller.p484c;

import android.database.Cursor;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9012h;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.common.p457c.p458a.C9029a;
import sg.bigo.ads.common.utils.C9135t;

/* renamed from: sg.bigo.ads.controller.c.a */
/* loaded from: classes4.dex */
public final class C9167a {
    /* renamed from: a */
    public static InterfaceC9007c m30894a(InterfaceC8999i interfaceC8999i, InterfaceC9012h interfaceC9012h) {
        String[] strArr = {"slot"};
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 <= 0; i2++) {
            sb.append(strArr[0]);
            sb.append("=? ");
        }
        Cursor m30267a = C9029a.m30267a("tb_addata", sb.toString(), new String[]{String.valueOf(interfaceC8999i.mo30015k())}, null, 1);
        if (m30267a != null) {
            if (m30267a.moveToNext()) {
                long j2 = m30267a.getLong(m30267a.getColumnIndex("log_id"));
                String string = m30267a.getString(m30267a.getColumnIndex("ad_data"));
                long j3 = m30267a.getLong(m30267a.getColumnIndex("end_time"));
                C9168b m30896a = C9168b.m30896a(j2, interfaceC9012h, interfaceC8999i, string);
                if (m30896a != null) {
                    m30896a.mo30091V();
                    m30896a.mo30097a(j3);
                    return m30896a;
                }
            }
            m30267a.close();
        }
        return null;
    }

    /* renamed from: a */
    public static boolean m30895a(String str) {
        int m30270b = C9029a.m30270b("tb_addata", "slot = '" + str + "'", null);
        C9135t.m30806a();
        return m30270b > 0;
    }
}
