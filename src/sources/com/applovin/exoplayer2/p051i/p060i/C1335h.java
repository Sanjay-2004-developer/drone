package com.applovin.exoplayer2.p051i.p060i;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;
import java.util.regex.Pattern;

/* renamed from: com.applovin.exoplayer2.i.i.h */
/* loaded from: classes.dex */
public final class C1335h {

    /* renamed from: TL */
    private static final Pattern f4736TL = Pattern.compile("^NOTE([ \t].*)?$");

    /* renamed from: ap */
    public static void m5507ap(C1417y c1417y) throws C0891ai {
        int m6080il = c1417y.m6080il();
        if (m5508aq(c1417y)) {
            return;
        }
        c1417y.m6077fx(m6080il);
        throw C0891ai.m2645c("Expected WEBVTT. Got " + c1417y.m6091pJ(), null);
    }

    /* renamed from: aq */
    public static boolean m5508aq(C1417y c1417y) {
        String m6091pJ = c1417y.m6091pJ();
        return m6091pJ != null && m6091pJ.startsWith("WEBVTT");
    }

    /* renamed from: aG */
    public static long m5505aG(String str) throws NumberFormatException {
        String[] m5915m = C1392ai.m5915m(str, "\\.");
        long j2 = 0;
        for (String str2 : C1392ai.m5914l(m5915m[0], ":")) {
            j2 = (j2 * 60) + Long.parseLong(str2);
        }
        long j3 = j2 * 1000;
        if (m5915m.length == 2) {
            j3 += Long.parseLong(m5915m[1]);
        }
        return j3 * 1000;
    }

    /* renamed from: aH */
    public static float m5506aH(String str) throws NumberFormatException {
        if (!str.endsWith("%")) {
            throw new NumberFormatException("Percentages must end with %");
        }
        return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
    }
}
