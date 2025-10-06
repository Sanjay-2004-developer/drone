package com.bykv.p106vk.openvk.preload.p127a.p129b;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* compiled from: PreJava9DateFormatProvider.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.j */
/* loaded from: classes.dex */
public final class C1974j {
    /* renamed from: a */
    public static DateFormat m10842a(int i2, int i3) {
        return new SimpleDateFormat(m10841a(i2) + " " + m10843b(i3), Locale.US);
    }

    /* renamed from: a */
    private static String m10841a(int i2) {
        if (i2 == 0) {
            return "EEEE, MMMM d, yyyy";
        }
        if (i2 == 1) {
            return "MMMM d, yyyy";
        }
        if (i2 == 2) {
            return "MMM d, yyyy";
        }
        if (i2 == 3) {
            return "M/d/yy";
        }
        throw new IllegalArgumentException("Unknown DateFormat style: ".concat(String.valueOf(i2)));
    }

    /* renamed from: b */
    private static String m10843b(int i2) {
        if (i2 == 0 || i2 == 1) {
            return "h:mm:ss a z";
        }
        if (i2 == 2) {
            return "h:mm:ss a";
        }
        if (i2 == 3) {
            return "h:mm a";
        }
        throw new IllegalArgumentException("Unknown DateFormat style: ".concat(String.valueOf(i2)));
    }
}
