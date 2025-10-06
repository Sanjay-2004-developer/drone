package com.facebook.ads.redexgen.p284X;

import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdExtendedListener;
import com.facebook.ads.internal.api.AdCompanionView;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.EnumSet;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.facebook.ads.redexgen.X.Zq */
/* loaded from: assets/audience_network.dex */
public final class C5472Zq implements InterfaceC343220 {
    public static byte[] A0B;
    public static String[] A0C = {"Q9RghtL5kPMxXUG2hlpmHrVaJwYYGwGq", "TIO3FaU0Mikock0w3rckrPhiuYRMfGhJ", "k6SAISDvmHdOF1rkjeEeymm6HvDlJVR0", "eDRhFd25R2oFsFg27vb0d5UADzs1KoZv", "MaVPWgska1IH7XOKtPwNB8GdxIWUIxDt", "dS1g8OO0fBonmOwqVSSlXi39LbvMIXQb", "JdFW5Fpsu4G", "QGzwgj8zvaLwI8"};
    public static final String A0D;
    public InterstitialAd A01;
    public AbstractC33821C A02;
    public C4194Ew A03;
    public C5418Yv A04;
    public boolean A06;
    public boolean A07;
    public final C5371YA A08;
    public final InterstitialAdExtendedListener A09;
    public final C343523 A0A;
    public long A00 = -1;
    public C4582LN A05 = new C4582LN();

    public static String A0A(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0B, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) + IMediaPlayer.MEDIA_ERROR_TIMED_OUT);
        }
        return new String(copyOfRange);
    }

    public static void A0B() {
        A0B = new byte[]{-59, -14, -92, -27, -24, -92, -16, -13, -27, -24, -92, -19, -9, -92, -27, -16, -10, -23, -27, -24, -3, -92, -19, -14, -92, -12, -10, -13, -21, -10, -23, -9, -9, -78, -92, -35, -13, -7, -92, -9, -20, -13, -7, -16, -24, -92, -5, -27, -19, -8, -92, -22, -13, -10, -92, -27, -24, -48, -13, -27, -24, -23, -24, -84, -83, -92, -8, -13, -92, -26, -23, -92, -25, -27, -16, -16, -23, -24, -4, 33, 39, 24, 37, 38, 39, 28, 39, 28, 20, 31, -45, 31, 34, 20, 23, -45, 22, 20, 31, 31, 24, 23, -45, 42, 27, 28, 31, 24, -45, 38, 27, 34, 42, 28, 33, 26, -45, 28, 33, 39, 24, 37, 38, 39, 28, 39, 28, 20, 31, -31, 13, 28, 21};
    }

    static {
        A0B();
        A0D = C5472Zq.class.getSimpleName();
    }

    public C5472Zq(C343523 c343523, InterfaceC34422A interfaceC34422A, String str) {
        this.A0A = c343523;
        this.A08 = c343523.A05();
        this.A09 = new C5463Zh(str, interfaceC34422A, this);
    }

    public final long A0E() {
        C4194Ew c4194Ew = this.A03;
        if (c4194Ew != null) {
            return c4194Ew.A0D();
        }
        return -1L;
    }

    public final void A0F() {
        C4194Ew c4194Ew = this.A03;
        if (c4194Ew != null) {
            c4194Ew.A0O(new C5473Zr(this));
            this.A03.A0T(true);
            this.A03 = null;
            this.A07 = false;
            this.A06 = false;
        }
    }

    public final void A0G() {
        C5418Yv c5418Yv = this.A04;
        if (c5418Yv != null) {
            c5418Yv.A02();
        }
    }

    public final void A0H(AdCompanionView adCompanionView) {
        AbstractC33821C abstractC33821C;
        C5418Yv c5418Yv = (C5418Yv) adCompanionView.getAdCompanionViewApi();
        this.A04 = c5418Yv;
        C5371YA c5371ya = this.A08;
        if (c5371ya != null && (abstractC33821C = this.A02) != null && (abstractC33821C instanceof AbstractC5510aS)) {
            c5418Yv.A03(c5371ya, (AbstractC5510aS) abstractC33821C);
        }
    }

    public final void A0I(EnumSet<CacheFlag> enumSet, String str) {
        String A02;
        this.A00 = System.currentTimeMillis();
        if (!this.A07 && this.A03 != null) {
            Log.w(A0D, A0A(0, 78, 22));
        }
        this.A07 = false;
        if (this.A06 && !C4403IP.A0h(this.A08)) {
            this.A08.A07().A9M(A0A(130, 3, 62), C37847x.A0L, new C37857y(A0A(78, 52, 69)));
            AdErrorType adErrorType = AdErrorType.LOAD_CALLED_WHILE_SHOWING_AD;
            this.A08.A0E().A2i(C4581LM.A01(this.A00), adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage());
            this.A09.onError(this.A0A.A01(), new AdError(adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage()));
            return;
        }
        C4194Ew c4194Ew = this.A03;
        if (c4194Ew != null) {
            c4194Ew.A0O(new C5477Zv(this));
            this.A03.A0J();
            this.A03 = null;
        }
        C34231r c34231r = new C34231r(this.A0A.A09(), C4461JN.A00(this.A08.getResources().getDisplayMetrics()), AdPlacementType.INTERSTITIAL, EnumC4457JJ.A07, 1, enumSet);
        if (C4403IP.A24(this.A08) && (A02 = C4536Kd.A02(this.A08, this.A0A.A07())) != null) {
            C343523 c343523 = this.A0A;
            if (A0C[6].length() != 11) {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[3] = "6YCA3PHZSlLj0jmN2b2hvaW99ZyRMwjh";
            strArr[5] = "7PoIPIeUN8KAt8vfreK3c69iBAU82q7R";
            c343523.A0H(A02);
        }
        c34231r.A06(this.A0A.A07());
        c34231r.A07(this.A0A.A08());
        c34231r.A04(this.A0A.A03());
        C4194Ew c4194Ew2 = new C4194Ew(this.A08, c34231r);
        this.A03 = c4194Ew2;
        c4194Ew2.A0O(new C5474Zs(this));
        this.A03.A0R(str);
    }

    public final boolean A0J() {
        C4194Ew c4194Ew = this.A03;
        return c4194Ew == null || c4194Ew.A0U();
    }

    public final boolean A0K() {
        return this.A07;
    }

    public final boolean A0L() {
        AdError adError = AdError.SHOW_CALLED_BEFORE_LOAD_ERROR;
        if (!this.A07) {
            this.A08.A0E().A2i(C4581LM.A01(this.A00), adError.getErrorCode(), adError.getErrorMessage());
            this.A09.onError(this.A0A.A01(), adError);
            return false;
        }
        C4194Ew c4194Ew = this.A03;
        if (c4194Ew == null) {
            this.A08.A07().A9M(A0A(130, 3, 62), C37847x.A0S, new C37857y(AdErrorType.INTERSTITIAL_CONTROLLER_IS_NULL.getDefaultErrorMessage()));
            this.A08.A0E().A2i(C4581LM.A01(this.A00), adError.getErrorCode(), adError.getErrorMessage());
            this.A09.onError(this.A0A.A01(), adError);
            return false;
        }
        c4194Ew.A0I();
        this.A06 = true;
        this.A07 = false;
        return true;
    }
}
