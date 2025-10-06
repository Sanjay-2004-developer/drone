package com.applovin.exoplayer2.m;

import com.applovin.exoplayer2.l.y;

/* loaded from: classes.dex */
public final class c {
    public final int adm;
    public final int adn;
    public final String dw;

    public static c au(y yVar) {
        String str;
        yVar.fz(2);
        int po = yVar.po();
        int i2 = po >> 1;
        int po2 = ((yVar.po() >> 3) & 31) | ((po & 1) << 5);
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
        sb.append(po2 >= 10 ? "." : ".0");
        sb.append(po2);
        return new c(i2, po2, sb.toString());
    }

    private c(int i2, int i3, String str) {
        this.adm = i2;
        this.adn = i3;
        this.dw = str;
    }
}
