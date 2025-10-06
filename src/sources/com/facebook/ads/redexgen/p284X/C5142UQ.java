package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.UQ */
/* loaded from: assets/audience_network.dex */
public class C5142UQ implements InterfaceC36946I {
    public static byte[] A03;
    public static String[] A04 = {"WE91vPqiHLcyJwrbQHRJcIvZwn5D9l", "3LK2x46Pp3Ld9onr8DyN9Ggm", "60IU9PqapOW3gkaytJRkZEg3", "UqNMzTGRyBNLAx", "QjYmXRpW4", "DeQ01HErfJf7NLfnuVX6corDAbYDzPur", "bhlqPTI7mETXQlgoFXHPJBBhjQPpzoup", "oYTMQ3SHL"};
    public final /* synthetic */ C5525ah A00;
    public final /* synthetic */ C5135UJ A01;
    public final /* synthetic */ boolean A02;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 60);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{-16, 11, 19, 22, 15, 14, -54, 30, 25, -54, 14, 25, 33, 24, 22, 25, 11, 14, -54, 11, -54, 23, 15, 14, 19, 11, -40};
    }

    static {
        A01();
    }

    public C5142UQ(C5135UJ c5135uj, C5525ah c5525ah, boolean z) {
        this.A01 = c5135uj;
        this.A00 = c5525ah;
        this.A02 = z;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36946I
    public final void AAn() {
        C5371YA c5371ya;
        long j2;
        InterfaceC5134UI interfaceC5134UI;
        InterfaceC5134UI interfaceC5134UI2;
        if (this.A01.A0a != null) {
            this.A01.A0a.A0J();
            this.A01.A0a = null;
        }
        AdErrorType adErrorType = AdErrorType.CACHE_FAILURE_ERROR;
        String A00 = A00(0, 27, 110);
        c5371ya = this.A01.A0c;
        InterfaceC33370S A0E = c5371ya.A0E();
        j2 = this.A01.A00;
        A0E.A2i(C4581LM.A01(j2), adErrorType.getErrorCode(), A00);
        interfaceC5134UI = this.A01.A0G;
        if (interfaceC5134UI != null) {
            C5135UJ c5135uj = this.A01;
            String[] strArr = A04;
            String errorMessage = strArr[4];
            if (errorMessage.length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            A04[6] = "7cQ3648pyLFx7h83cxUuTBVDS0jRS450";
            interfaceC5134UI2 = c5135uj.A0G;
            interfaceC5134UI2.ABH(C4455JG.A01(adErrorType, A00));
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36946I
    public final void AAw() {
        InterfaceC5134UI interfaceC5134UI;
        EnumC4438Iy enumC4438Iy;
        C5371YA c5371ya;
        InterfaceC5134UI interfaceC5134UI2;
        C5371YA c5371ya2;
        boolean A0q;
        InterfaceC5134UI interfaceC5134UI3;
        C4186Eo c4186Eo;
        C4186Eo c4186Eo2;
        this.A01.A0a = this.A00;
        if (this.A02) {
            c4186Eo = this.A01.A0A;
            if (c4186Eo != null) {
                c4186Eo2 = this.A01.A0A;
                String[] strArr = A04;
                if (strArr[4].length() != strArr[7].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A04;
                strArr2[4] = "vb7V14ygc";
                strArr2[7] = "eJXYUqUMt";
                c4186Eo2.A0H();
            }
        }
        interfaceC5134UI = this.A01.A0G;
        if (interfaceC5134UI != null) {
            enumC4438Iy = this.A01.A0E;
            if (enumC4438Iy.equals(EnumC4438Iy.A04)) {
                A0q = this.A01.A0q();
                if (!A0q) {
                    interfaceC5134UI3 = this.A01.A0G;
                    interfaceC5134UI3.AC3();
                }
            }
            if (this.A02) {
                c5371ya = this.A01.A0c;
                if (!C4403IP.A1R(c5371ya) || this.A01.A0z() == null || !this.A01.A0z().A0k()) {
                    interfaceC5134UI2 = this.A01.A0G;
                    interfaceC5134UI2.AAR();
                } else {
                    C5135UJ c5135uj = this.A01;
                    c5371ya2 = c5135uj.A0c;
                    c5135uj.A0M = C4789Oi.A01(c5371ya2, this.A01.A0z(), 4, new C5143UR(this));
                }
            }
        }
    }
}
