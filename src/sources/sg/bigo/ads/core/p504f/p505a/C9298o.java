package sg.bigo.ads.core.p504f.p505a;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* renamed from: sg.bigo.ads.core.f.a.o */
/* loaded from: classes4.dex */
public final class C9298o {

    /* renamed from: a */
    private static Pattern f27539a = Pattern.compile("((\\d{1,2})|(100))%");

    /* renamed from: b */
    private static Pattern f27540b = Pattern.compile("\\d{2}:\\d{2}:\\d{2}(.\\d{3})?");

    /* renamed from: a */
    public static boolean m31327a(String str) {
        return !TextUtils.isEmpty(str) && f27539a.matcher(str).matches();
    }

    /* renamed from: b */
    public static boolean m31328b(String str) {
        return !TextUtils.isEmpty(str) && f27540b.matcher(str).matches();
    }

    /* renamed from: c */
    public static int m31329c(String str) {
        if (str == null) {
            return -1;
        }
        String[] split = str.split(":");
        if (split.length != 3) {
            return -1;
        }
        try {
            return (Integer.parseInt(split[0]) * 60 * 60 * 1000) + (Integer.parseInt(split[1]) * 60 * 1000) + ((int) (Float.parseFloat(split[2]) * 1000.0f));
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: d */
    public static int m31330d(String str) {
        if (str == null) {
            return -1;
        }
        try {
            return Integer.parseInt(str.replace("%", ""));
        } catch (NumberFormatException unused) {
            return -1;
        }
    }
}
