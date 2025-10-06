package sg.bigo.ads.common.p461d.p463b;

import java.text.DecimalFormat;

/* renamed from: sg.bigo.ads.common.d.b.j */
/* loaded from: classes4.dex */
final class C9051j {
    /* renamed from: a */
    protected static String m30357a(float f2) {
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
