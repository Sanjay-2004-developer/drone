package com.facebook.ads.redexgen.p284X;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.facebook.ads.redexgen.X.Sy */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC5053Sy extends AbstractC4740Nv {
    public static byte[] A06;
    public static String[] A07 = {"1qM0UqBuKeNFs4931PZdKXfB5ZchECK5", "3ZSmcCEAG5Dz0dWrJNlp2MNszP7YT25A", "Vrvau7r1HMpQKQXhvyVkTfJZAsfHOW4A", "oVRoE2FdK0le1s2SfNIozg00Kc9sH4MP", "npYoVlwUwM4clRwIxvjz9nauDkw8jySV", "7Yuh663Y", "kkRlGGIMUj7iwn7pYEfT9Vq54HRzcbQk", "UynwTjbvMY6JmtelA"};
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public static final int A0G;
    public static final int A0H;
    public C4501K2 A00;
    public C4471JX A01;
    public C4467JT A02;
    public final AbstractC5510aS A03;
    public final C33831D A04;
    public final AbstractC4710NR A05;

    public static String A0C(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A06, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 22);
        }
        return new String(copyOfRange);
    }

    public static void A0D() {
        A06 = new byte[]{9, 5, 7, 68, 12, 11, 9, 15, 8, 5, 5, 1, 68, 11, 14, 25, 68, 3, 4, 30, 15, 24, 25, 30, 3, 30, 3, 11, 6, 68, 9, 6, 3, 9, 1, 15, 14, 92, 75, 89, 79, 92, 74, 75, 74, 113, 88, 71, 74, 75, 65};
    }

    static {
        A0D();
        A0B = (int) (C4553Ku.A02 * 48.0f);
        A0F = (int) (C4553Ku.A02 * 16.0f);
        A08 = (int) (C4553Ku.A02 * 4.0f);
        A0E = (int) (C4553Ku.A02 * 44.0f);
        A0C = (int) (C4553Ku.A02 * 8.0f);
        A0D = (int) (C4553Ku.A02 * 12.0f);
        A0H = (int) (C4553Ku.A02 * 12.0f);
        A0G = (int) (C4553Ku.A02 * 26.0f);
        int A01 = C34712d.A01(-1, 77);
        A09 = A01;
        A0A = C34712d.A01(A01, 90);
    }

    public AbstractC5053Sy(C4744Nz c4744Nz, boolean z) {
        super(c4744Nz, z);
        AbstractC5510aS A04 = c4744Nz.A04();
        this.A03 = A04;
        this.A04 = A04.A0v();
        this.A05 = A0B(c4744Nz);
        AbstractC4613Ls A082 = c4744Nz.A08();
        if (A082 != null) {
            A082.setLayoutParams(new RelativeLayout.LayoutParams(-1, A082.getToolbarHeight()));
            A082.setPageDetailsVisible(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.facebook.ads.redexgen.p284X.C5054Sz A0B(com.facebook.ads.redexgen.p284X.C4744Nz r19) {
        /*
            r18 = this;
            r3 = r18
            r1 = -1
            r0 = -2
            android.widget.RelativeLayout$LayoutParams r2 = new android.widget.RelativeLayout$LayoutParams
            r2.<init>(r1, r0)
            r0 = 12
            r2.addRule(r0)
            com.facebook.ads.redexgen.X.aS r0 = r19.A04()
            java.lang.String r5 = r0.A0O()
            r4 = 37
            r1 = 14
            r0 = 56
            java.lang.String r0 = A0C(r4, r1, r0)
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto Lcc
            com.facebook.ads.redexgen.X.Pm r5 = com.facebook.ads.redexgen.p284X.EnumC4855Pm.A04
            java.lang.String[] r1 = com.facebook.ads.redexgen.p284X.AbstractC5053Sy.A07
            r0 = 7
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 22
            if (r1 == r0) goto Lea
            java.lang.String[] r4 = com.facebook.ads.redexgen.p284X.AbstractC5053Sy.A07
            java.lang.String r1 = "Ca3psE1IPVUhCMreDaAATfbsplsRsoNT"
            r0 = 6
            r4[r0] = r1
            java.lang.String r1 = "q1VyT2b1NhDnFBLs9y9UP0y4iho0jP8D"
            r0 = 1
            r4[r0] = r1
            java.lang.String r12 = r5.A02()
        L45:
            com.facebook.ads.redexgen.X.Sz r6 = new com.facebook.ads.redexgen.X.Sz
            com.facebook.ads.redexgen.X.YA r7 = r19.A05()
            int r8 = com.facebook.ads.redexgen.p284X.AbstractC5053Sy.A0B
            com.facebook.ads.redexgen.X.1D r0 = r3.A04
            com.facebook.ads.redexgen.X.1K r0 = r0.A0E()
            com.facebook.ads.redexgen.X.1I r4 = r0.A00()
            com.facebook.ads.redexgen.X.1I r0 = com.facebook.ads.redexgen.p284X.EnumC33881I.A05
            r1 = 0
            if (r4 != r0) goto Lca
            r9 = 1
        L5d:
            com.facebook.ads.redexgen.X.1M r10 = r18.getColors()
            com.facebook.ads.redexgen.X.1D r0 = r3.A04
            com.facebook.ads.redexgen.X.1N r0 = r0.A0F()
            boolean r11 = r0.A06()
            com.facebook.ads.redexgen.X.If r13 = r19.A06()
            com.facebook.ads.redexgen.X.Lt r14 = r19.A09()
            com.facebook.ads.redexgen.X.Qb r15 = r19.A0B()
            com.facebook.ads.redexgen.X.LN r16 = r19.A07()
            com.facebook.ads.redexgen.X.aS r0 = r19.A04()
            com.facebook.ads.redexgen.X.1R r17 = r0.A0x()
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r5 = 400(0x190, float:5.6E-43)
            r4 = 100
            com.facebook.ads.redexgen.X.JT r0 = new com.facebook.ads.redexgen.X.JT
            r0.<init>(r6, r5, r4, r1)
            r3.A02 = r0
            com.facebook.ads.redexgen.p284X.C4590LV.A0K(r6)
            int r0 = r19.A00()
            r6.A0C(r0)
            com.facebook.ads.redexgen.X.YA r0 = r19.A05()
            boolean r0 = com.facebook.ads.redexgen.p284X.C4403IP.A0z(r0)
            if (r0 == 0) goto Lb9
            r6.A0B()
            com.facebook.ads.redexgen.X.Ls r0 = r19.A08()
            if (r0 == 0) goto Lb9
            com.facebook.ads.redexgen.X.Ls r1 = r19.A08()
            com.facebook.ads.redexgen.X.T3 r0 = r18.getCtaButton()
            r1.setCTAClickListener(r0)
        Lb9:
            r3.addView(r6, r2)
            com.facebook.ads.redexgen.X.T3 r2 = r6.getCTAButton()
            com.facebook.ads.redexgen.X.aS r1 = r3.A03
            com.facebook.ads.redexgen.X.Ls r0 = r19.A08()
            r2.A0A(r1, r0)
            return r6
        Lca:
            r9 = 0
            goto L5d
        Lcc:
            r7 = 0
            r6 = 37
            r5 = 124(0x7c, float:1.74E-43)
            java.lang.String[] r1 = com.facebook.ads.redexgen.p284X.AbstractC5053Sy.A07
            r0 = 5
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 7
            if (r1 == r0) goto Lea
            java.lang.String[] r4 = com.facebook.ads.redexgen.p284X.AbstractC5053Sy.A07
            java.lang.String r1 = "aLegEIjbGKC4WYI41vdDU1g9u"
            r0 = 7
            r4[r0] = r1
            java.lang.String r12 = A0C(r7, r6, r5)
            goto L45
        Lea:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.AbstractC5053Sy.A0B(com.facebook.ads.redexgen.X.Nz):com.facebook.ads.redexgen.X.Sz");
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public void A0z(C33831D c33831d, String str, double d2, Bundle bundle) {
        super.A0z(c33831d, str, d2, bundle);
        this.A05.setInfo(c33831d.A0E(), c33831d.A0F(), str, this.A03.A0z().A01(), null);
    }

    public final int A12(AbstractC4613Ls abstractC4613Ls) {
        return abstractC4613Ls == null ? AbstractC4613Ls.A00 : abstractC4613Ls.getToolbarHeight();
    }

    public void A13() {
        View expandableLayout = getAdDetailsView().getExpandableLayout();
        if (expandableLayout != null) {
            C4501K2 c4501k2 = new C4501K2(true);
            this.A00 = c4501k2;
            C4471JX c4471jx = this.A01;
            if (c4471jx != null) {
                c4501k2.A0I(c4471jx);
            }
            C33921M A01 = this.A03.A0u().A01();
            this.A00.A0I(new C4469JV(getAdDetailsView().getCTAButton(), IjkMediaCodecInfo.RANK_SECURE, -1, A01.A09(true)));
            int i2 = A09;
            int i3 = A0A;
            int i4 = A08;
            Drawable A082 = C4590LV.A08(i2, i3, i4);
            Drawable startDrawable = C4590LV.A05(A01.A08(true), i4);
            this.A00.A0I(new C4472JY(getAdDetailsView().getCTAButton(), IjkMediaCodecInfo.RANK_SECURE, A082, startDrawable));
            this.A00.A0I(new C4470JW(expandableLayout, 150, false));
            this.A00.A0H(IronSourceConstants.IS_AUCTION_FAILED);
        }
    }

    public AbstractC5510aS getAdDataBundle() {
        return this.A03;
    }

    public C4467JT getAdDetailsAnimation() {
        return this.A02;
    }

    public AbstractC4710NR getAdDetailsView() {
        return this.A05;
    }

    public C33831D getAdInfo() {
        return this.A04;
    }

    public C4501K2 getAnimationPlugin() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getAdDetailsView().A0C(configuration.orientation);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        View expandableLayout = getAdDetailsView().getExpandableLayout();
        if (expandableLayout == null || !z) {
            return;
        }
        C4471JX c4471jx = this.A01;
        if (A07[2].charAt(30) != '4') {
            throw new RuntimeException();
        }
        A07[0] = "AO2Vor543jhYYkt1oYijcT7buZTkR3eI";
        if (c4471jx == null) {
            C4471JX c4471jx2 = new C4471JX(expandableLayout, IjkMediaCodecInfo.RANK_SECURE, expandableLayout.getHeight(), 0);
            this.A01 = c4471jx2;
            this.A00.A0I(c4471jx2);
            this.A00.A0G();
        }
    }
}
