package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdError;
import com.facebook.ads.InterfaceC3292Ad;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import com.facebook.ads.S2SRewardedVideoAdExtendedListener;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Zp */
/* loaded from: assets/audience_network.dex */
public class C5471Zp extends AbstractC33590p {
    public static byte[] A01;
    public static String[] A02 = {"7kSkrPID5YMo1WnvaMIgpKB6WIhQPZTc", "kYnVnFR0h3Yv", "", "4OZGrpocgzJPR2XOpe36kiptmUtlR1IY", "AELVZqmE3v", "ezzX0t3o6v3ClFiCUOYeN27kq8G", "mBbxV2ZqaJcWXY", "eL94qTtIFL"};
    public final /* synthetic */ C5469Zn A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 61);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-28, -13, -20, -53, -41, -42, -36, -38, -41, -44, -44, -51, -38, -120, -47, -37, -120, -42, -35, -44, -44};
    }

    static {
        A01();
    }

    public C5471Zp(C5469Zn c5469Zn) {
        this.A00 = c5469Zn;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A06() {
        S2SRewardedVideoAdExtendedListener s2SRewardedVideoAdExtendedListener;
        s2SRewardedVideoAdExtendedListener = this.A00.A0A;
        s2SRewardedVideoAdExtendedListener.onRewardServerFailed();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A07() {
        S2SRewardedVideoAdExtendedListener s2SRewardedVideoAdExtendedListener;
        s2SRewardedVideoAdExtendedListener = this.A00.A0A;
        s2SRewardedVideoAdExtendedListener.onRewardServerSuccess();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A08() {
        RewardedVideoAd rewardedVideoAd;
        S2SRewardedVideoAdExtendedListener s2SRewardedVideoAdExtendedListener;
        rewardedVideoAd = this.A00.A03;
        if (rewardedVideoAd == null) {
            s2SRewardedVideoAdExtendedListener = this.A00.A0A;
            s2SRewardedVideoAdExtendedListener.onRewardedVideoCompleted();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A09() {
        RewardedVideoAd rewardedVideoAd;
        S2SRewardedVideoAdExtendedListener s2SRewardedVideoAdExtendedListener;
        rewardedVideoAd = this.A00.A03;
        if (rewardedVideoAd == null) {
            s2SRewardedVideoAdExtendedListener = this.A00.A0A;
            s2SRewardedVideoAdExtendedListener.onRewardedVideoActivityDestroyed();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A0A() {
        RewardedVideoAd rewardedVideoAd;
        RewardedVideoAd rewardedVideoAd2;
        long j2;
        RewardedVideoAd rewardedVideoAd3;
        S2SRewardedVideoAdExtendedListener s2SRewardedVideoAdExtendedListener;
        C4582LN c4582ln;
        rewardedVideoAd = this.A00.A03;
        if (rewardedVideoAd != null) {
            rewardedVideoAd2 = this.A00.A03;
            C36645n c36645n = (C36645n) rewardedVideoAd2.buildShowAdConfig();
            long currentTimeMillis = System.currentTimeMillis();
            j2 = this.A00.A02;
            c36645n.A02(currentTimeMillis - j2);
            rewardedVideoAd3 = this.A00.A03;
            rewardedVideoAd3.show(c36645n.build());
            return;
        }
        s2SRewardedVideoAdExtendedListener = this.A00.A0A;
        s2SRewardedVideoAdExtendedListener.onRewardedVideoClosed();
        c4582ln = this.A00.A07;
        c4582ln.A05();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A0C() {
        S2SRewardedVideoAdExtendedListener s2SRewardedVideoAdExtendedListener;
        C343927 c343927;
        this.A00.A09.A0E().A2f();
        s2SRewardedVideoAdExtendedListener = this.A00.A0A;
        c343927 = this.A00.A0B;
        s2SRewardedVideoAdExtendedListener.onAdClicked(c343927.A00());
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A0D() {
        S2SRewardedVideoAdExtendedListener s2SRewardedVideoAdExtendedListener;
        C343927 c343927;
        s2SRewardedVideoAdExtendedListener = this.A00.A0A;
        c343927 = this.A00.A0B;
        s2SRewardedVideoAdExtendedListener.onLoggingImpression(c343927.A00());
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A0F(InterfaceC33580o interfaceC33580o) {
        C4167EV c4167ev;
        C343927 c343927;
        C343927 c3439272;
        C4167EV c4167ev2;
        AbstractC33821C abstractC33821C;
        RewardedVideoAd rewardedVideoAd;
        S2SRewardedVideoAdExtendedListener s2SRewardedVideoAdExtendedListener;
        C343927 c3439273;
        AbstractC33821C abstractC33821C2;
        RewardedVideoAd rewardedVideoAd2;
        AbstractC33821C abstractC33821C3;
        C343927 c3439274;
        RewardedVideoAd rewardedVideoAd3;
        AbstractC33821C abstractC33821C4;
        C343927 c3439275;
        C343927 c3439276;
        C343927 c3439277;
        AbstractC33821C abstractC33821C5;
        C343927 c3439278;
        c4167ev = this.A00.A05;
        if (c4167ev == null) {
            this.A00.A09.A07().A9M(A00(0, 3, 70), C37847x.A0N, new C37857y(A00(3, 18, 43)));
            return;
        }
        AbstractC5514aW abstractC5514aW = (AbstractC5514aW) interfaceC33580o;
        c343927 = this.A00.A0B;
        if (c343927.A03 != null) {
            c3439278 = this.A00.A0B;
            abstractC5514aW.A02(c3439278.A03);
        }
        c3439272 = this.A00.A0B;
        int A0G = abstractC5514aW.A0G();
        String[] strArr = A02;
        if (strArr[4].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[4] = "61YjDYRNNN";
        strArr2[7] = "vT3ubuaNP5";
        c3439272.A00 = A0G;
        this.A00.A08 = true;
        C5469Zn c5469Zn = this.A00;
        c4167ev2 = c5469Zn.A05;
        c5469Zn.A04 = c4167ev2.A0F();
        abstractC33821C = this.A00.A04;
        if (abstractC33821C != null) {
            int i2 = 0;
            abstractC33821C4 = this.A00.A04;
            if (!abstractC33821C4.A0h()) {
                abstractC33821C5 = this.A00.A04;
                i2 = ((AbstractC5510aS) abstractC33821C5).A0t();
            }
            if (i2 > 0) {
                C4536Kd chainer = new C4536Kd();
                C5371YA c5371ya = this.A00.A09;
                c3439275 = this.A00.A0B;
                if (chainer.A09(c5371ya, c3439275.A06, i2)) {
                    chainer.A08(this.A00.A09, true);
                    C5469Zn c5469Zn2 = this.A00;
                    C5371YA c5371ya2 = c5469Zn2.A09;
                    c3439276 = this.A00.A0B;
                    String str = c3439276.A0C;
                    c3439277 = this.A00.A0B;
                    c5469Zn2.A03 = chainer.A07(c5371ya2, str, c3439277.A06);
                } else {
                    C5469Zn c5469Zn3 = this.A00;
                    String[] strArr3 = A02;
                    if (strArr3[4].length() != strArr3[7].length()) {
                        String[] strArr4 = A02;
                        strArr4[4] = "df15N9yr5s";
                        strArr4[7] = "rrfEFjVt4q";
                        chainer.A08(c5469Zn3.A09, false);
                    } else {
                        String[] strArr5 = A02;
                        strArr5[1] = "7AaEv1vCH3bw";
                        strArr5[5] = "Y1uo0lYkjhkOAjcvNvodbhiOq3C";
                        chainer.A08(c5469Zn3.A09, false);
                    }
                }
            }
        }
        rewardedVideoAd = this.A00.A03;
        if (rewardedVideoAd == null) {
            s2SRewardedVideoAdExtendedListener = this.A00.A0A;
            c3439273 = this.A00.A0B;
            s2SRewardedVideoAdExtendedListener.onAdLoaded(c3439273.A00());
            return;
        }
        abstractC33821C2 = this.A00.A04;
        ((AbstractC5510aS) abstractC33821C2).A16(true);
        rewardedVideoAd2 = this.A00.A03;
        RewardedVideoAd.RewardedVideoAdLoadConfigBuilder withFailOnCacheFailureEnabled = rewardedVideoAd2.buildLoadAdConfig().withFailOnCacheFailureEnabled(true);
        abstractC33821C3 = this.A00.A04;
        RewardedVideoAd.RewardedVideoAdLoadConfigBuilder withRewardData = withFailOnCacheFailureEnabled.withRewardData(abstractC33821C3.A0J());
        c3439274 = this.A00.A0B;
        RewardedVideoAd.RewardedVideoLoadAdConfig loadAdConfig = withRewardData.withAdExperience(c3439274.A02).withAdListener(new RewardedVideoAdListener() { // from class: com.facebook.ads.redexgen.X.22
            @Override // com.facebook.ads.AdListener
            public final void onAdClicked(InterfaceC3292Ad interfaceC3292Ad) {
            }

            @Override // com.facebook.ads.AdListener
            public final void onAdLoaded(InterfaceC3292Ad interfaceC3292Ad) {
                S2SRewardedVideoAdExtendedListener s2SRewardedVideoAdExtendedListener2;
                C343927 c3439279;
                s2SRewardedVideoAdExtendedListener2 = C5471Zp.this.A00.A0A;
                c3439279 = C5471Zp.this.A00.A0B;
                s2SRewardedVideoAdExtendedListener2.onAdLoaded(c3439279.A00());
            }

            @Override // com.facebook.ads.AdListener
            public final void onError(InterfaceC3292Ad interfaceC3292Ad, AdError adError) {
                AbstractC33821C abstractC33821C6;
                S2SRewardedVideoAdExtendedListener s2SRewardedVideoAdExtendedListener2;
                C343927 c3439279;
                C5471Zp.this.A00.A03 = null;
                abstractC33821C6 = C5471Zp.this.A00.A04;
                ((AbstractC5510aS) abstractC33821C6).A16(false);
                s2SRewardedVideoAdExtendedListener2 = C5471Zp.this.A00.A0A;
                c3439279 = C5471Zp.this.A00.A0B;
                s2SRewardedVideoAdExtendedListener2.onAdLoaded(c3439279.A00());
            }

            @Override // com.facebook.ads.AdListener
            public final void onLoggingImpression(InterfaceC3292Ad interfaceC3292Ad) {
            }

            @Override // com.facebook.ads.RewardedVideoAdListener
            public final void onRewardedVideoClosed() {
                S2SRewardedVideoAdExtendedListener s2SRewardedVideoAdExtendedListener2;
                C4582LN c4582ln;
                s2SRewardedVideoAdExtendedListener2 = C5471Zp.this.A00.A0A;
                s2SRewardedVideoAdExtendedListener2.onRewardedVideoClosed();
                c4582ln = C5471Zp.this.A00.A07;
                c4582ln.A05();
            }

            @Override // com.facebook.ads.RewardedVideoAdListener
            public final void onRewardedVideoCompleted() {
                S2SRewardedVideoAdExtendedListener s2SRewardedVideoAdExtendedListener2;
                s2SRewardedVideoAdExtendedListener2 = C5471Zp.this.A00.A0A;
                s2SRewardedVideoAdExtendedListener2.onRewardedVideoCompleted();
            }
        }).build();
        rewardedVideoAd3 = this.A00.A03;
        rewardedVideoAd3.loadAd(loadAdConfig);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A0G(C4455JG c4455jg) {
        C343927 c343927;
        long j2;
        S2SRewardedVideoAdExtendedListener s2SRewardedVideoAdExtendedListener;
        C343927 c3439272;
        this.A00.A0E(true);
        c343927 = this.A00.A0B;
        InterfaceC33370S A0E = c343927.A0B.A0E();
        j2 = this.A00.A01;
        A0E.A2i(C4581LM.A01(j2), c4455jg.A03().getErrorCode(), c4455jg.A04());
        s2SRewardedVideoAdExtendedListener = this.A00.A0A;
        c3439272 = this.A00.A0B;
        s2SRewardedVideoAdExtendedListener.onError(c3439272.A00(), C4538Kf.A00(c4455jg));
    }
}
