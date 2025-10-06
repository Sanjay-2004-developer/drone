package sg.bigo.ads.common.p464e;

import android.content.Context;
import java.util.concurrent.TimeUnit;
import sg.bigo.ads.common.C9022a;

/* renamed from: sg.bigo.ads.common.e.b */
/* loaded from: classes4.dex */
public final class C9055b {
    /* renamed from: a */
    public static C9022a m30432a(Context context) {
        C9022a c9022a;
        try {
            c9022a = C9056c.m30433a(context, TimeUnit.SECONDS.toMillis(15L));
        } catch (Exception unused) {
            c9022a = null;
        }
        if (c9022a == null) {
            c9022a = C9054a.m30431a(context);
        }
        return c9022a == null ? new C9022a("", true) : c9022a;
    }
}
