package sg.bigo.ads.common.p466g;

import android.content.Context;
import java.util.concurrent.TimeUnit;
import sg.bigo.ads.common.C9022a;

/* renamed from: sg.bigo.ads.common.g.c */
/* loaded from: classes4.dex */
public final class C9064c {

    /* renamed from: a */
    private static boolean f26282a = true;

    /* renamed from: a */
    public static C9022a m30464a(Context context) {
        C9022a c9022a;
        boolean z;
        if (!f26282a) {
            return new C9022a("", true);
        }
        long millis = TimeUnit.SECONDS.toMillis(15L);
        try {
            c9022a = C9065d.m30466a(context, millis);
            z = true;
        } catch (C9063b unused) {
            c9022a = null;
            z = false;
        }
        if (c9022a != null) {
            return c9022a;
        }
        try {
            c9022a = C9062a.m30463a(context, millis);
        } catch (C9063b unused2) {
            if (!z) {
                f26282a = false;
            }
        }
        return c9022a != null ? c9022a : new C9022a("", true);
    }
}
