package com.facebook.ads.redexgen.X;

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
import kotlin.io.encoding.Base64;
import okio.Utf8;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.95, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class AnonymousClass95 extends FrameLayout implements SV {
    public static byte[] A0A;
    public static String[] A0B = {"gR8VXB3ia", "OJTiurBFiCqcREvzh7o4PkhSqDGudpIq", "iaBHwIBC1utH6CwOSIC2yyAu4ZYXfJ61", "YdU4", "YcTfP9iPeB3iMp", "vsmHP1kkKyGC9kag", "2EZKw0n31g6TC4", "KAWIkc2sX"};
    public C1011Qb A00;
    public final int A01;
    public final AbstractC1292aS A02;
    public final YA A03;
    public final InterfaceC0812If A04;
    public final LN A05;
    public final OW A06;
    public final C0965Oh A07;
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

    public AnonymousClass95(YA ya, InterfaceC0812If interfaceC0812If, OW ow, AbstractC1292aS abstractC1292aS, String str, int i2, LN ln) {
        super(ya);
        this.A03 = ya;
        this.A04 = interfaceC0812If;
        this.A02 = abstractC1292aS;
        this.A08 = str;
        this.A06 = ow;
        this.A01 = i2;
        if (i2 == 3) {
            this.A07 = new C0965Oh(ya, abstractC1292aS, interfaceC0812If, i2);
            this.A09 = false;
        } else {
            C0965Oh preloadedDynamicWebViewController = C0966Oi.A02(abstractC1292aS.A0R());
            if (preloadedDynamicWebViewController != null) {
                this.A07 = preloadedDynamicWebViewController;
                this.A09 = true;
            } else {
                C0965Oh preloadedDynamicWebViewController2 = new C0965Oh(ya, abstractC1292aS, interfaceC0812If, i2);
                this.A07 = preloadedDynamicWebViewController2;
                C0966Oi.A03(abstractC1292aS, preloadedDynamicWebViewController2);
                this.A09 = false;
            }
        }
        if (ln != null) {
            this.A05 = ln;
            this.A07.A0Z(ln);
        } else {
            this.A05 = this.A07.A0L();
        }
        this.A07.A0c(new C1064Sc(this));
        this.A07.A0a(ow);
        EnumC0879Kz.A04(this, EnumC0879Kz.A0A);
        if (IP.A1X(ya)) {
            ya.A0A().AGC(this.A07.A0O(), abstractC1292aS.A11(), false, false, true);
        }
        A04();
    }

    public AnonymousClass95(YA ya, InterfaceC0812If interfaceC0812If, AbstractC1292aS abstractC1292aS, String str, int i2) {
        this(ya, interfaceC0812If, null, abstractC1292aS, str, i2, null);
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
                    OW ow = this.A06;
                    if (ow != null) {
                        ow.ABE(this);
                    }
                    if (IP.A1X(this.A03)) {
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
        C0965Oh.A0B().incrementAndGet();
        A03();
        this.A07.A0W();
    }

    private void A05(Intent intent, AbstractC1292aS abstractC1292aS) {
        intent.putExtra(A01(157, 8, 17), EnumC0847Jq.A06);
        intent.putExtra(A01(130, 18, 40), abstractC1292aS);
        intent.addFlags(268435456);
    }

    private final void A06(AbstractC1292aS abstractC1292aS) {
        AdActivityIntent A04 = KN.A04(this.A03);
        A05(A04, abstractC1292aS);
        try {
            KN.A09(this.A03, A04);
        } catch (Exception e2) {
            this.A03.A07().A9M(A01(107, 11, 38), C05677x.A0D, new C05687y(e2));
            Log.e(A01(90, 17, 41), A01(0, 90, 68), e2);
        }
    }

    private void A07(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        NW nw = new NW(this.A03, this.A08, this.A00, this.A05, this.A04, this.A02.A0x());
        HashMap hashMap = new HashMap();
        hashMap.put(A01(118, 12, 95), A01(Opcodes.LCMP, 9, 37));
        nw.A08(this.A02.A11(), str, hashMap);
    }

    public final void A08() {
        LV.A0J(this.A07.A0O());
        addView(this.A07.A0O(), new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.X.SV
    public final void A8I() {
        A07(this.A02.A0v().A0F().A05());
    }

    @Override // com.facebook.ads.redexgen.X.SV
    public final void A8J(String str) {
        A07(str);
    }

    @Override // com.facebook.ads.redexgen.X.SV
    public final void A8N() {
    }

    @Override // com.facebook.ads.redexgen.X.SV
    public final void A96() {
        new Handler(Looper.getMainLooper()).post(new C1063Sb(this));
    }

    @Override // com.facebook.ads.redexgen.X.SV
    public final void ABR() {
        A06(this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.SV
    public final void ABV() {
    }

    @Override // com.facebook.ads.redexgen.X.SV
    public final void AC9(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.X.SV
    public final void ACx() {
    }

    @Override // com.facebook.ads.redexgen.X.SV
    public final void ADS(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.X.SV
    public final void ADU(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.X.SV
    public final void ADh(String str) {
    }

    @Override // com.facebook.ads.redexgen.X.SV
    public final void AFn() {
        OW ow = this.A06;
        if (ow != null) {
            ow.ABE(this);
        }
    }

    @Override // com.facebook.ads.redexgen.X.SV
    public final void close() {
    }

    public InterfaceC0812If getAdEventManager() {
        return this.A04;
    }

    public C0965Oh getDynamicWebViewController() {
        return this.A07;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        requestDisallowInterceptTouchEvent(true);
        return super.onTouchEvent(motionEvent);
    }

    public void setAdViewabilityChecker(C1011Qb c1011Qb) {
        this.A00 = c1011Qb;
        this.A07.A0e(c1011Qb);
    }
}
