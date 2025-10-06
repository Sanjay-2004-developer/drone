package com.bytedance.sdk.openadsdk.core.p246g.p250c;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.List;

/* compiled from: VastUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.c.d */
/* loaded from: classes2.dex */
public class C2914d {

    /* renamed from: a */
    public static final List<String> f11087a = Arrays.asList(MimeTypes.VIDEO_MP4, MimeTypes.VIDEO_H263);

    /* renamed from: a */
    public static double m15792a(int i2, double d2, int i3, int i4, int i5, String str) {
        double m15791a = m15791a(i2, d2, i3, i4);
        return m15793a(str) * (1.0d / ((m15791a + 1.0d) + m15790a(i5)));
    }

    /* renamed from: a */
    private static double m15791a(int i2, double d2, int i3, int i4) {
        return (d2 > 0.0d ? Math.abs(d2 - (i4 > 0 ? i3 / i4 : 0.0d)) : 0.0d) + (i2 > 0 ? Math.abs((i2 - i3) / i2) : 0.0d);
    }

    /* renamed from: a */
    private static double m15790a(int i2) {
        int max = Math.max(i2, 0);
        if (700 > max || max > 1500) {
            return Math.min(Math.abs(700 - max) / 700.0f, Math.abs(1500 - max) / 1500.0f);
        }
        return 0.0d;
    }

    /* renamed from: a */
    private static double m15793a(String str) {
        char c2;
        if (str == null) {
            str = "";
        }
        int hashCode = str.hashCode();
        if (hashCode != -1664118616) {
            if (hashCode == 1331848029 && str.equals(MimeTypes.VIDEO_MP4)) {
                c2 = 0;
            }
            c2 = 65535;
        } else {
            if (str.equals(MimeTypes.VIDEO_H263)) {
                c2 = 1;
            }
            c2 = 65535;
        }
        return c2 != 0 ? 1.0d : 1.5d;
    }
}
