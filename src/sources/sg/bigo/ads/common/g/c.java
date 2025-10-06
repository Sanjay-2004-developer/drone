package sg.bigo.ads.common.g;

import android.content.Context;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f18510a = true;

    public static sg.bigo.ads.common.a a(Context context) {
        sg.bigo.ads.common.a aVar;
        boolean z;
        if (!f18510a) {
            return new sg.bigo.ads.common.a("", true);
        }
        long millis = TimeUnit.SECONDS.toMillis(15L);
        try {
            aVar = d.a(context, millis);
            z = true;
        } catch (b unused) {
            aVar = null;
            z = false;
        }
        if (aVar != null) {
            return aVar;
        }
        try {
            aVar = a.a(context, millis);
        } catch (b unused2) {
            if (!z) {
                f18510a = false;
            }
        }
        return aVar != null ? aVar : new sg.bigo.ads.common.a("", true);
    }
}
