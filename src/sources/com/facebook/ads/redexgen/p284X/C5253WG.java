package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.WG */
/* loaded from: assets/audience_network.dex */
public final class C5253WG implements InterfaceC4060Cg {
    public static byte[] A06;
    public static String[] A07 = {"3GVDuA8wFVUyMgpUpbIewfrR9H99KrEk", "JlICi14zqaUcthBIG11pWTw91wh2yVCw", "SCc1nWfYKQsHAUfYf8T5wZndFViKre8j", "glAeXwJzdtWksZ9B0aFClAzpFAfPstjY", "", "MoUOfVVsEVomZ5Pq9PB", "UtG2kZW99inEJ5Gw9pPEuhVI3SuCWANI", "WpnQHVSEOc3lam6iocwMhSGypVEKzNDF"};
    public int A00;
    public int A01;
    public long A02;
    public InterfaceC4015Bm A03;
    public boolean A04;
    public final C4361Hh A05 = new C4361Hh(10);

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A06, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = copyOfRange.length;
            if (A07[3].charAt(3) == 'p') {
                throw new RuntimeException();
            }
            A07[3] = "8BWuaIrledIbOr1Vvmzlm7GxjPqtlOKX";
            if (i5 >= length) {
                return new String(copyOfRange);
            }
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 54);
            i5++;
        }
    }

    public static void A01() {
        A06 = new byte[]{121, 84, 78, 94, 92, 79, 89, 84, 83, 90, 29, 84, 83, 75, 92, 81, 84, 89, 29, 116, 121, 14, 29, 73, 92, 90, 22, 59, 108, 13, 58, 62, 59, 58, 45, 43, 58, 58, 38, 35, 41, 43, 62, 35, 37, 36, 101, 35, 46, 121};
    }

    static {
        A01();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0078, code lost:
    
        if (51 != r7) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b8, code lost:
    
        r8.A05.A0Z(3);
        r8.A01 = r8.A05.A0D() + 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00af, code lost:
    
        if (51 != r7) goto L19;
     */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A4O(com.facebook.ads.redexgen.p284X.C4361Hh r9) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5253WG.A4O(com.facebook.ads.redexgen.X.Hh):void");
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void A4l(InterfaceC4005Bc interfaceC4005Bc, C4073Cu c4073Cu) {
        c4073Cu.A05();
        InterfaceC4015Bm AFx = interfaceC4005Bc.AFx(c4073Cu.A03(), 4);
        this.A03 = AFx;
        AFx.A5j(Format.A0B(c4073Cu.A04(), A00(35, 15, 124), null, -1, null));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void ADi() {
        int i2;
        if (!this.A04 || (i2 = this.A01) == 0 || this.A00 != i2) {
            return;
        }
        this.A03.AEs(this.A02, 1, i2, 0, null);
        this.A04 = false;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void ADj(long j2, boolean z) {
        if (!z) {
            return;
        }
        this.A04 = true;
        this.A02 = j2;
        this.A01 = 0;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void AEv() {
        this.A04 = false;
    }
}
