package com.applovin.exoplayer2.i.i;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.l.y;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class h {
    private static final Pattern TL = Pattern.compile("^NOTE([ \t].*)?$");

    public static void ap(y yVar) throws ai {
        int il = yVar.il();
        if (aq(yVar)) {
            return;
        }
        yVar.fx(il);
        throw ai.c("Expected WEBVTT. Got " + yVar.pJ(), null);
    }

    public static boolean aq(y yVar) {
        String pJ = yVar.pJ();
        return pJ != null && pJ.startsWith("WEBVTT");
    }

    public static long aG(String str) throws NumberFormatException {
        String[] m2 = com.applovin.exoplayer2.l.ai.m(str, "\\.");
        long j2 = 0;
        for (String str2 : com.applovin.exoplayer2.l.ai.l(m2[0], ":")) {
            j2 = (j2 * 60) + Long.parseLong(str2);
        }
        long j3 = j2 * 1000;
        if (m2.length == 2) {
            j3 += Long.parseLong(m2[1]);
        }
        return j3 * 1000;
    }

    public static float aH(String str) throws NumberFormatException {
        if (!str.endsWith("%")) {
            throw new NumberFormatException("Percentages must end with %");
        }
        return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
    }
}
