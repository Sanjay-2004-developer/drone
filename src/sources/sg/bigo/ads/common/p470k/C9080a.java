package sg.bigo.ads.common.p470k;

import android.util.Log;
import com.ironsource.sdk.constants.C7198a;
import sg.bigo.ads.common.utils.C9135t;

/* renamed from: sg.bigo.ads.common.k.a */
/* loaded from: classes4.dex */
public final class C9080a {
    /* renamed from: a */
    public static void m30531a(int i2, int i3, String str, String str2) {
        if (m30534a(i2)) {
            if (i2 == 0) {
                str2 = C7198a.i.f17667d + str + "] " + str2;
            }
            Log.println(i3, "BigoAds", str2);
        }
    }

    /* renamed from: a */
    public static void m30532a(int i2, String str, String str2) {
        m30531a(i2, 6, str, str2);
    }

    /* renamed from: a */
    public static void m30533a(String str, String str2) {
        m30531a(0, 4, str, str2);
    }

    /* renamed from: a */
    private static boolean m30534a(int i2) {
        C9135t.m30806a();
        return C9135t.m30807b() ? i2 == 2 || i2 == 1 : i2 == 2;
    }

    /* renamed from: b */
    public static void m30535b(String str, String str2) {
        m30531a(0, 5, str, str2);
    }
}
