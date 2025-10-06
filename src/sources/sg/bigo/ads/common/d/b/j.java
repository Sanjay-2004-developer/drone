package sg.bigo.ads.common.d.b;

import java.text.DecimalFormat;

/* loaded from: classes4.dex */
final class j {
    protected static String a(float f2) {
        String str;
        if (f2 >= 1048576.0f) {
            f2 = (f2 / 1024.0f) / 1024.0f;
            str = "mb/s";
        } else if (f2 >= 1024.0f) {
            f2 /= 1024.0f;
            str = "kb/s";
        } else {
            str = "b/s";
        }
        return new DecimalFormat("0.00").format(f2) + str;
    }
}
