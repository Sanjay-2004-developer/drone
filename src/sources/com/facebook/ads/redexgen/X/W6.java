package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.extractor.ts.TsPayloadReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public class W6 implements InterfaceC0673Co {
    public static String[] A05 = {"ZoOhGYHP8SNfCMTpI8hB8esJvCxQNk4a", "iCY0vtQk2BMTn8YKksXnllwhxYcEMWPa", "FRJmrfeKqiG8dvU06WzW6", "wyGcQq4l", "", "l2", "ODNaIWitniiqKmZchEPotBtPtmPon6SS", "r1S7VBlY5d2QYAsiLWImTDUS2fBhu4wR"};
    public final int A00;
    public final /* synthetic */ W5 A04;
    public final C0787Hg A03 = new C0787Hg(new byte[5]);
    public final SparseArray<InterfaceC0679Cv> A01 = new SparseArray<>();
    public final SparseIntArray A02 = new SparseIntArray();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015c A[SYNTHETIC] */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0673Co
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A4O(com.facebook.ads.redexgen.X.C0788Hh r14) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.W6.A4O(com.facebook.ads.redexgen.X.Hh):void");
    }

    public W6(W5 w5, int i2) {
        this.A04 = w5;
        this.A00 = i2;
    }

    private C0676Cs A00(C0788Hh c0788Hh, int i2) {
        long j2;
        long j3;
        long j4;
        int A06 = c0788Hh.A06();
        int i3 = A06 + i2;
        int descriptorLength = -1;
        String str = null;
        List<TsPayloadReader.DvbSubtitleInfo> dvbSubtitleInfos = null;
        while (c0788Hh.A06() < i3) {
            int descriptorsStartPosition = c0788Hh.A0E();
            int A062 = c0788Hh.A06() + c0788Hh.A0E();
            if (descriptorsStartPosition == 5) {
                long A0M = c0788Hh.A0M();
                j2 = W5.A0F;
                if (A0M != j2) {
                    j3 = W5.A0G;
                    if (A05[0].charAt(13) == 108) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A05;
                    strArr[5] = "OX";
                    strArr[4] = "";
                    if (A0M != j3) {
                        j4 = W5.A0H;
                        if (A0M == j4) {
                            descriptorLength = 36;
                        }
                    } else {
                        descriptorLength = 135;
                    }
                } else {
                    descriptorLength = 129;
                }
            } else if (descriptorsStartPosition == 106) {
                descriptorLength = 129;
            } else if (descriptorsStartPosition == 122) {
                descriptorLength = 135;
            } else if (descriptorsStartPosition == 123) {
                descriptorLength = 138;
            } else if (descriptorsStartPosition == 10) {
                str = c0788Hh.A0S(3).trim();
            } else if (descriptorsStartPosition == 89) {
                descriptorLength = 89;
                dvbSubtitleInfos = new ArrayList<>();
                while (c0788Hh.A06() < A062) {
                    String language = c0788Hh.A0S(3).trim();
                    int streamType = c0788Hh.A0E();
                    byte[] bArr = new byte[4];
                    c0788Hh.A0c(bArr, 0, 4);
                    dvbSubtitleInfos.add(new C0675Cr(language, streamType, bArr));
                }
            }
            c0788Hh.A0Z(A062 - c0788Hh.A06());
        }
        c0788Hh.A0Y(i3);
        return new C0676Cs(descriptorLength, str, dvbSubtitleInfos, Arrays.copyOfRange(c0788Hh.A00, A06, i3));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0673Co
    public final void A8g(C0800Ht c0800Ht, InterfaceC0648Bc interfaceC0648Bc, C0678Cu c0678Cu) {
    }
}
