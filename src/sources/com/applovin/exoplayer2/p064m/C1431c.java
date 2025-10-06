package com.applovin.exoplayer2.p064m;

import com.applovin.exoplayer2.p063l.C1417y;

/* renamed from: com.applovin.exoplayer2.m.c */
/* loaded from: classes.dex */
public final class C1431c {
    public final int adm;
    public final int adn;

    /* renamed from: dw */
    public final String f5133dw;

    /* renamed from: au */
    public static C1431c m6166au(C1417y c1417y) {
        String str;
        c1417y.m6078fz(2);
        int m6098po = c1417y.m6098po();
        int i2 = m6098po >> 1;
        int m6098po2 = ((c1417y.m6098po() >> 3) & 31) | ((m6098po & 1) << 5);
        if (i2 == 4 || i2 == 5 || i2 == 7) {
            str = "dvhe";
        } else if (i2 == 8) {
            str = "hev1";
        } else {
            if (i2 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i2);
        sb.append(m6098po2 >= 10 ? "." : ".0");
        sb.append(m6098po2);
        return new C1431c(i2, m6098po2, sb.toString());
    }

    private C1431c(int i2, int i3, String str) {
        this.adm = i2;
        this.adn = i3;
        this.f5133dw = str;
    }
}
