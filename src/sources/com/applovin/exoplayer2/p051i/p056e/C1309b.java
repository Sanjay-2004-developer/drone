package com.applovin.exoplayer2.p051i.p056e;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.p063l.C1383a;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* renamed from: com.applovin.exoplayer2.i.e.b */
/* loaded from: classes.dex */
final class C1309b {

    /* renamed from: RA */
    public final int f4572RA;

    /* renamed from: RB */
    public final int f4573RB;

    /* renamed from: Ry */
    public final int f4574Ry;

    /* renamed from: Rz */
    public final int f4575Rz;

    /* renamed from: fR */
    public final int f4576fR;

    private C1309b(int i2, int i3, int i4, int i5, int i6) {
        this.f4574Ry = i2;
        this.f4575Rz = i3;
        this.f4572RA = i4;
        this.f4573RB = i5;
        this.f4576fR = i6;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: ac */
    public static C1309b m5322ac(String str) {
        char c2;
        C1383a.checkArgument(str.startsWith("Format:"));
        String[] split = TextUtils.split(str.substring(7), ",");
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        for (int i6 = 0; i6 < split.length; i6++) {
            String lowerCase = Ascii.toLowerCase(split[i6].trim());
            lowerCase.hashCode();
            switch (lowerCase.hashCode()) {
                case 100571:
                    if (lowerCase.equals(TtmlNode.END)) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3556653:
                    if (lowerCase.equals("text")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 109757538:
                    if (lowerCase.equals("start")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 109780401:
                    if (lowerCase.equals(TtmlNode.TAG_STYLE)) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    i3 = i6;
                    break;
                case 1:
                    i5 = i6;
                    break;
                case 2:
                    i2 = i6;
                    break;
                case 3:
                    i4 = i6;
                    break;
            }
        }
        if (i2 == -1 || i3 == -1 || i5 == -1) {
            return null;
        }
        return new C1309b(i2, i3, i4, i5, split.length);
    }
}
