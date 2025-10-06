package com.facebook.ads.redexgen.p284X;

import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.S2SRewardedVideoAdExtendedListener;
import com.facebook.ads.internal.api.AdCompanionView;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Zn */
/* loaded from: assets/audience_network.dex */
public final class C5469Zn implements InterfaceC343220 {
    public static byte[] A0C;
    public static String[] A0D = {"gd6Snq8TqC5qGLc", "5Vo8FrFWo5Fl4YG5W1yHT6ZfMsOXSACT", "HYpFHiAeuVvng5d4eXQK0awgijL0SEef", "zgL9OdntC9Jt", "c4pha1QVXZPHNWU", "oPtBq8V8zceab2K03f0YSkruz1vfGvQp", "tGZii7gSURWSZ1CI0FSKqsks", "YmWpveYB3lCv"};
    public static final String A0E;
    public long A02;
    public RewardedVideoAd A03;
    public AbstractC33821C A04;
    public C4167EV A05;
    public C5418Yv A06;
    public final C5371YA A09;
    public final S2SRewardedVideoAdExtendedListener A0A;
    public final C343927 A0B;
    public int A00 = 0;
    public boolean A08 = false;
    public long A01 = -1;
    public C4582LN A07 = new C4582LN();

    public static String A0A(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0C, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 93);
        }
        return new String(copyOfRange);
    }

    public static void A0B() {
        A0C = new byte[]{120, 87, 25, 88, 93, 25, 85, 86, 88, 93, 25, 80, 74, 25, 88, 85, 75, 92, 88, 93, 64, 25, 80, 87, 25, 73, 75, 86, 94, 75, 92, 74, 74, 23, 25, 96, 86, 76, 25, 74, 81, 86, 76, 85, 93, 25, 78, 88, 80, 77, 25, 95, 86, 75, 25, 88, 93, 117, 86, 88, 93, 92, 93, 17, 16, 25, 77, 86, 25, 91, 92, 25, 90, 88, 85, 85, 92, 93, 47, 24, 24, 5, 24, 74, 6, 5, 11, 14, 3, 4, 13, 74, 24, 15, 29, 11, 24, 14, 15, 14, 74, 28, 3, 14, 15, 5, 74, 11, 14, 92, 77, 84};
        if (A0D[6].length() != 24) {
            throw new RuntimeException();
        }
        String[] strArr = A0D;
        strArr[4] = "OGOVhUIoezz1oHK";
        strArr[0] = "xl2MkcRK0CWEWUY";
    }

    static {
        A0B();
        A0E = C5469Zn.class.getSimpleName();
    }

    public C5469Zn(C343927 c343927, InterfaceC34422A interfaceC34422A, String str) {
        this.A0B = c343927;
        this.A09 = c343927.A0B;
        this.A0A = new C5462Zg(str, interfaceC34422A, this, c343927);
    }

    private void A0D(String str, AdExperienceType adExperienceType, boolean z) {
        String A02;
        if (!this.A08 && this.A05 != null) {
            Log.w(A0E, A0A(0, 78, 100));
        }
        A0E(false);
        this.A08 = false;
        C34231r c34231r = new C34231r(this.A0B.A0C, EnumC4459JL.A06, AdPlacementType.REWARDED_VIDEO, EnumC4457JJ.A07, 1);
        c34231r.A08(z);
        if (C4403IP.A24(this.A09) && (A02 = C4536Kd.A02(this.A09, this.A0B.A06)) != null) {
            C343927 c343927 = this.A0B;
            String[] strArr = A0D;
            String extraHints = strArr[2];
            if (extraHints.charAt(28) != strArr[1].charAt(28)) {
                throw new RuntimeException();
            }
            A0D[6] = "NRWBzlFLQPOGySbiiYXSLDN6";
            c343927.A06 = A02;
        }
        c34231r.A06(this.A0B.A06);
        c34231r.A07(this.A0B.A07);
        C4167EV c4167ev = new C4167EV(this.A0B.A0B, c34231r);
        this.A05 = c4167ev;
        c4167ev.A0O(new C5471Zp(this));
        this.A05.A0S(str, adExperienceType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0E(boolean z) {
        C4167EV c4167ev = this.A05;
        if (c4167ev != null) {
            c4167ev.A0O(new C5470Zo(this));
            this.A05.A0T(z);
            this.A05 = null;
        }
    }

    public final long A0G() {
        C4167EV c4167ev = this.A05;
        if (c4167ev != null) {
            return c4167ev.A0D();
        }
        return -1L;
    }

    public final void A0H() {
        A0E(true);
    }

    public final void A0I() {
        C5418Yv c5418Yv = this.A06;
        if (c5418Yv != null) {
            c5418Yv.A02();
        }
    }

    public final void A0J(RewardData rewardData) {
        C4167EV c4167ev;
        this.A0B.A03 = rewardData;
        if (this.A08 && (c4167ev = this.A05) != null) {
            c4167ev.A0V(rewardData);
        }
    }

    public final void A0K(AdCompanionView adCompanionView) {
        AbstractC33821C abstractC33821C;
        C5418Yv c5418Yv = (C5418Yv) adCompanionView.getAdCompanionViewApi();
        this.A06 = c5418Yv;
        C5371YA c5371ya = this.A09;
        if (c5371ya != null && (abstractC33821C = this.A04) != null) {
            c5418Yv.A03(c5371ya, (AbstractC5510aS) abstractC33821C);
        }
    }

    public final void A0L(String str, AdExperienceType adExperienceType, boolean z) {
        this.A01 = System.currentTimeMillis();
        try {
            A0D(str, adExperienceType, z);
        } catch (Exception e2) {
            Log.e(A0E, A0A(78, 31, 55), e2);
            this.A0B.A0B.A07().A9M(A0A(109, 3, 96), C37847x.A0b, new C37857y(e2));
            AdError internalError = AdError.internalError(2004);
            this.A0B.A0B.A0E().A2i(C4581LM.A01(this.A01), internalError.getErrorCode(), internalError.getErrorMessage());
            this.A0A.onError(this.A0B.A00(), internalError);
        }
    }

    public final boolean A0M() {
        C4167EV c4167ev = this.A05;
        return c4167ev == null || c4167ev.A0U();
    }

    public final boolean A0N() {
        return this.A08;
    }

    public final boolean A0O(int i2, long j2) {
        if (!this.A08) {
            this.A0A.onError(this.A0B.A00(), AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
            return false;
        }
        if (this.A05 != null) {
            this.A02 = System.currentTimeMillis();
            this.A05.A07.A02(i2);
            this.A05.A07.A03(j2);
            this.A05.A0I();
            this.A08 = false;
            return true;
        }
        this.A08 = false;
        return false;
    }
}
