package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.l.ai;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class r {
    private static final Pattern uN = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int dO = -1;
    public int dP = -1;

    public boolean bP(int i2) {
        int i3 = i2 >> 12;
        int i4 = i2 & 4095;
        if (i3 <= 0 && i4 <= 0) {
            return false;
        }
        this.dO = i3;
        this.dP = i4;
        return true;
    }

    public boolean e(com.applovin.exoplayer2.g.a aVar) {
        for (int i2 = 0; i2 < aVar.kD(); i2++) {
            a.InterfaceC0040a de = aVar.de(i2);
            if (de instanceof com.applovin.exoplayer2.g.e.e) {
                com.applovin.exoplayer2.g.e.e eVar = (com.applovin.exoplayer2.g.e.e) de;
                if ("iTunSMPB".equals(eVar.oc) && D(eVar.JN)) {
                    return true;
                }
            } else if (de instanceof com.applovin.exoplayer2.g.e.i) {
                com.applovin.exoplayer2.g.e.i iVar = (com.applovin.exoplayer2.g.e.i) de;
                if ("com.apple.iTunes".equals(iVar.JU) && "iTunSMPB".equals(iVar.oc) && D(iVar.JN)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private boolean D(String str) {
        Matcher matcher = uN.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int parseInt = Integer.parseInt((String) ai.R(matcher.group(1)), 16);
            int parseInt2 = Integer.parseInt((String) ai.R(matcher.group(2)), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.dO = parseInt;
            this.dP = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean ij() {
        return (this.dO == -1 || this.dP == -1) ? false : true;
    }
}
