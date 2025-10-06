package com.facebook.ads.redexgen.p284X;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.95 */
/* loaded from: assets/audience_network.dex */
public final class C385395 extends FrameLayout implements InterfaceC5024SV {
    public static byte[] A0A;
    public static String[] A0B = {"gR8VXB3ia", "OJTiurBFiCqcREvzh7o4PkhSqDGudpIq", "iaBHwIBC1utH6CwOSIC2yyAu4ZYXfJ61", "YdU4", "YcTfP9iPeB3iMp", "vsmHP1kkKyGC9kag", "2EZKw0n31g6TC4", "KAWIkc2sX"};
    public C4906Qb A00;
    public final int A01;
    public final AbstractC5510aS A02;
    public final C5371YA A03;
    public final InterfaceC4419If A04;
    public final C4582LN A05;
    public final InterfaceC4777OW A06;
    public final C4788Oh A07;
    public final String A08;
    public final boolean A09;

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0A, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 113);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A0A = new byte[]{118, 84, 91, 18, 65, 21, 70, 65, 84, 71, 65, 21, 116, 64, 81, 92, 80, 91, 86, 80, 123, 80, 65, 66, 90, 71, 94, 116, 86, 65, 92, 67, 92, 65, 76, 27, 21, 120, 84, 94, 80, 21, 70, 64, 71, 80, 21, 65, 93, 84, 65, 21, 92, 65, 18, 70, 21, 92, 91, 21, 76, 90, 64, 71, 21, 116, 91, 81, 71, 90, 92, 81, 120, 84, 91, 92, 83, 80, 70, 65, 27, 77, 88, 89, 21, 83, 92, 89, 80, 27, 30, 26, 25, 45, 60, 49, Base64.padSymbol, 54, 59, Base64.padSymbol, 22, Base64.padSymbol, 44, 47, 55, 42, 51, 54, 57, 8, 54, 52, 35, 62, 33, 62, 35, 46, 77, 66, 71, 77, 69, 113, 93, 65, 91, 92, 77, 75, 55, 56, 45, 48, 47, 60, 24, Base64.padSymbol, 29, 56, 45, 56, 27, 44, 55, Base64.padSymbol, 53, 60, 33, 39, 49, 38, 55, 56, Base64.padSymbol, 55, Utf8.REPLACEMENT_BYTE, 22, 9, 5, 23, 52, 25, 16, 5};
    }

    static {
        A02();
    }

    public C385395(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, InterfaceC4777OW interfaceC4777OW, AbstractC5510aS abstractC5510aS, String str, int i2, C4582LN c4582ln) {
        super(c5371ya);
        this.A03 = c5371ya;
        this.A04 = interfaceC4419If;
        this.A02 = abstractC5510aS;
        this.A08 = str;
        this.A06 = interfaceC4777OW;
        this.A01 = i2;
        if (i2 == 3) {
            this.A07 = new C4788Oh(c5371ya, abstractC5510aS, interfaceC4419If, i2);
            this.A09 = false;
        } else {
            C4788Oh preloadedDynamicWebViewController = C4789Oi.A02(abstractC5510aS.A0R());
            if (preloadedDynamicWebViewController != null) {
                this.A07 = preloadedDynamicWebViewController;
                this.A09 = true;
            } else {
                C4788Oh preloadedDynamicWebViewController2 = new C4788Oh(c5371ya, abstractC5510aS, interfaceC4419If, i2);
                this.A07 = preloadedDynamicWebViewController2;
                C4789Oi.A03(abstractC5510aS, preloadedDynamicWebViewController2);
                this.A09 = false;
            }
        }
        if (c4582ln != null) {
            this.A05 = c4582ln;
            this.A07.A0Z(c4582ln);
        } else {
            this.A05 = this.A07.A0L();
        }
        this.A07.A0c(new C5031Sc(this));
        this.A07.A0a(interfaceC4777OW);
        EnumC4558Kz.A04(this, EnumC4558Kz.A0A);
        if (C4403IP.A1X(c5371ya)) {
            c5371ya.A0A().AGC(this.A07.A0O(), abstractC5510aS.A11(), false, false, true);
        }
        A04();
    }

    public C385395(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, AbstractC5510aS abstractC5510aS, String str, int i2) {
        this(c5371ya, interfaceC4419If, null, abstractC5510aS, str, i2, null);
    }

    private final void A03() {
        this.A07.A0d(this);
        if (!this.A09) {
            this.A03.A0E().A5C();
            this.A07.A0X();
        } else {
            this.A03.A0E().A5D();
            String[] strArr = A0B;
            if (strArr[6].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0B;
            strArr2[6] = "EW3rEVX7vA8fzU";
            strArr2[4] = "ztAtYR2DvpL08d";
            if (this.A07.A0k()) {
                if (this.A01 == 4) {
                    InterfaceC4777OW interfaceC4777OW = this.A06;
                    if (interfaceC4777OW != null) {
                        interfaceC4777OW.ABE(this);
                    }
                    if (C4403IP.A1X(this.A03)) {
                        this.A03.A0A().AB1();
                    }
                } else {
                    AFn();
                }
            }
        }
        A08();
    }

    private final void A04() {
        C4788Oh.A0B().incrementAndGet();
        A03();
        this.A07.A0W();
    }

    private void A05(Intent intent, AbstractC5510aS abstractC5510aS) {
        intent.putExtra(A01(157, 8, 17), EnumC4490Jq.A06);
        intent.putExtra(A01(130, 18, 40), abstractC5510aS);
        intent.addFlags(268435456);
    }

    private final void A06(AbstractC5510aS abstractC5510aS) {
        AdActivityIntent A04 = C4522KN.A04(this.A03);
        A05(A04, abstractC5510aS);
        try {
            C4522KN.A09(this.A03, A04);
        } catch (Exception e2) {
            this.A03.A07().A9M(A01(107, 11, 38), C37847x.A0D, new C37857y(e2));
            Log.e(A01(90, 17, 41), A01(0, 90, 68), e2);
        }
    }

    private void A07(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C4715NW c4715nw = new C4715NW(this.A03, this.A08, this.A00, this.A05, this.A04, this.A02.A0x());
        HashMap hashMap = new HashMap();
        hashMap.put(A01(118, 12, 95), A01(Opcodes.LCMP, 9, 37));
        c4715nw.A08(this.A02.A11(), str, hashMap);
    }

    public final void A08() {
        C4590LV.A0J(this.A07.A0O());
        addView(this.A07.A0O(), new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void A8I() {
        A07(this.A02.A0v().A0F().A05());
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void A8J(String str) {
        A07(str);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void A8N() {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void A96() {
        new Handler(Looper.getMainLooper()).post(new C5030Sb(this));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void ABR() {
        A06(this.A02);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void ABV() {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void AC9(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void ACx() {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void ADS(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void ADU(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void ADh(String str) {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void AFn() {
        InterfaceC4777OW interfaceC4777OW = this.A06;
        if (interfaceC4777OW != null) {
            interfaceC4777OW.ABE(this);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5024SV
    public final void close() {
    }

    public InterfaceC4419If getAdEventManager() {
        return this.A04;
    }

    public C4788Oh getDynamicWebViewController() {
        return this.A07;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        requestDisallowInterceptTouchEvent(true);
        return super.onTouchEvent(motionEvent);
    }

    public void setAdViewabilityChecker(C4906Qb c4906Qb) {
        this.A00 = c4906Qb;
        this.A07.A0e(c4906Qb);
    }
}
