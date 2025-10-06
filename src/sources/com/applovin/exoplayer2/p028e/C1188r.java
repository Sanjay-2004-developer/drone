package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.p045e.C1231e;
import com.applovin.exoplayer2.p040g.p045e.C1235i;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.applovin.exoplayer2.e.r */
/* loaded from: classes.dex */
public final class C1188r {

    /* renamed from: uN */
    private static final Pattern f3724uN = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: dO */
    public int f3725dO = -1;

    /* renamed from: dP */
    public int f3726dP = -1;

    /* renamed from: bP */
    public boolean m4507bP(int i2) {
        int i3 = i2 >> 12;
        int i4 = i2 & 4095;
        if (i3 <= 0 && i4 <= 0) {
            return false;
        }
        this.f3725dO = i3;
        this.f3726dP = i4;
        return true;
    }

    /* renamed from: e */
    public boolean m4508e(C1212a c1212a) {
        for (int i2 = 0; i2 < c1212a.m4755kD(); i2++) {
            C1212a.a m4753de = c1212a.m4753de(i2);
            if (m4753de instanceof C1231e) {
                C1231e c1231e = (C1231e) m4753de;
                if ("iTunSMPB".equals(c1231e.f3987oc) && m4506D(c1231e.f3985JN)) {
                    return true;
                }
            } else if (m4753de instanceof C1235i) {
                C1235i c1235i = (C1235i) m4753de;
                if ("com.apple.iTunes".equals(c1235i.f3999JU) && "iTunSMPB".equals(c1235i.f4000oc) && m4506D(c1235i.f3998JN)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: D */
    private boolean m4506D(String str) {
        Matcher matcher = f3724uN.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int parseInt = Integer.parseInt((String) C1392ai.m5848R(matcher.group(1)), 16);
            int parseInt2 = Integer.parseInt((String) C1392ai.m5848R(matcher.group(2)), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.f3725dO = parseInt;
            this.f3726dP = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: ij */
    public boolean m4509ij() {
        return (this.f3725dO == -1 || this.f3726dP == -1) ? false : true;
    }
}
