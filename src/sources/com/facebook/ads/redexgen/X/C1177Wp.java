package com.facebook.ads.redexgen.X;

import java.io.IOException;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.Wp, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1177Wp implements InterfaceC0661Bu {
    public static String[] A01 = {"cA81LRwoTzcve7g2gal3SHsO5RpkStuT", "HY7LDrqVa1CzvC", "zY79826fIu21GjmhijN8oURrhAN", "4NGXPp5NfQjrc3", "ovBDT1slbTWNCc5DYQuZuX28cbmG3x7K", "z33Wt0yG1C", "O7hCLPdtydyuzpHeSDPli", "jT4PoZwvtmuWxxhbTxLAMWdZ0blfztoL"};
    public final /* synthetic */ C1176Wo A00;

    public C1177Wp(C1176Wo c1176Wo) {
        this.A00 = c1176Wo;
    }

    public /* synthetic */ C1177Wp(C1176Wo c1176Wo, C1178Wq c1178Wq) {
        this(c1176Wo);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0661Bu
    public final void A3y(int i2, int i3, InterfaceC0647Bb interfaceC0647Bb) throws IOException, InterruptedException {
        this.A00.A0K(i2, i3, interfaceC0647Bb);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0661Bu
    public final void A5S(int i2) throws C05989d {
        this.A00.A0I(i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0661Bu
    public final void A5f(int i2, double d2) throws C05989d {
        this.A00.A0J(i2, d2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0661Bu
    public final int A6l(int i2) {
        switch (i2) {
            case 131:
            case 136:
            case 155:
            case Opcodes.IF_ICMPEQ /* 159 */:
            case Opcodes.ARETURN /* 176 */:
            case Opcodes.PUTSTATIC /* 179 */:
            case Opcodes.INVOKEDYNAMIC /* 186 */:
            case 215:
            case 231:
            case 241:
            case 251:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 22186:
            case 22203:
            case 25188:
            case 2352003:
            case 2807729:
                String[] strArr = A01;
                if (strArr[3].length() != strArr[1].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A01;
                strArr2[3] = "A0F96KoNVxfWhV";
                strArr2[1] = "rSsOYvpjEgBieI";
                return 2;
            case 134:
            case 17026:
            case 2274716:
                return 3;
            case Opcodes.IF_ICMPNE /* 160 */:
            case Opcodes.FRETURN /* 174 */:
            case Opcodes.INVOKESPECIAL /* 183 */:
            case Opcodes.NEW /* 187 */:
            case 224:
            case 225:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                String[] strArr3 = A01;
                if (strArr3[7].charAt(6) != strArr3[0].charAt(6)) {
                    return 1;
                }
                A01[5] = "4ZA2yiGdfT";
                return 1;
            case Opcodes.IF_ICMPLT /* 161 */:
            case Opcodes.IF_ICMPGT /* 163 */:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case Opcodes.PUTFIELD /* 181 */:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
                return 5;
            default:
                return 0;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0661Bu
    public final void A8j(int i2, long j2) throws C05989d {
        this.A00.A0L(i2, j2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0661Bu
    public final boolean A8v(int i2) {
        if (i2 != 357149030) {
            String[] strArr = A01;
            if (strArr[7].charAt(6) != strArr[0].charAt(6)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[6] = "Ilmt4jALIzqx0lfXFDaP1";
            strArr2[2] = "tghZobaFhWpPPaOkqTUwEke2jaY";
            if (i2 != 524531317 && i2 != 475249515 && i2 != 374648427) {
                return false;
            }
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0661Bu
    public final void AFj(int i2, long j2, long j3) throws C05989d {
        this.A00.A0M(i2, j2, j3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0661Bu
    public final void AFr(int i2, String str) throws C05989d {
        this.A00.A0N(i2, str);
    }
}
