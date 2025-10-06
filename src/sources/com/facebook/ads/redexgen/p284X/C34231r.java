package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdExperienceType;
import com.facebook.ads.AdSettings;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.EnumSet;

/* renamed from: com.facebook.ads.redexgen.X.1r */
/* loaded from: assets/audience_network.dex */
public final class C34231r {
    public static String[] A0D = {"erlsxJKV5RGKo0fyhsjft4C8myFkBTFD", "xxCOSS58nTJL4g358MAx2boWparhVsnt", "50HA7KO7TX73z1", "kwTSvTyvqMkAeNvnsZNufhK8xoNKpC5A", "CvvJJ5wn5WoPjh", "PJeUG8MSArG13FCqdbuWaTyquTMQa3YW", "KbVXHt7uQSAfPtAdYM2eE220TAgmiqZ3", "QWgxf2msfb1fWKXeTjGnwNJbVHOPLzwf"};
    public int A00;
    public long A01;
    public RewardData A02;
    public EnumC4438Iy A03;
    public String A04;
    public String A05;
    public boolean A06;
    public final EnumC4457JJ A07;
    public final EnumC4459JL A08;
    public final String A09;
    public final EnumSet<CacheFlag> A0A;
    public final int A0B;
    public final AdPlacementType A0C;

    public C34231r(String str, EnumC4459JL enumC4459JL, AdPlacementType adPlacementType, EnumC4457JJ enumC4457JJ, int i2) {
        this(str, enumC4459JL, adPlacementType, enumC4457JJ, i2, EnumSet.of(CacheFlag.NONE));
    }

    public C34231r(String str, EnumC4459JL enumC4459JL, AdPlacementType adPlacementType, EnumC4457JJ enumC4457JJ, int i2, EnumSet<CacheFlag> cacheFlags) {
        this.A09 = str;
        this.A0C = adPlacementType;
        this.A07 = enumC4457JJ;
        this.A0B = i2;
        this.A0A = cacheFlags;
        this.A08 = enumC4459JL;
        this.A00 = -1;
    }

    public final AdPlacementType A00() {
        AdPlacementType adPlacementType = this.A0C;
        if (adPlacementType != null) {
            return adPlacementType;
        }
        EnumC4457JJ enumC4457JJ = this.A07;
        if (enumC4457JJ == null) {
            return AdPlacementType.NATIVE;
        }
        if (enumC4457JJ == EnumC4457JJ.A07) {
            return AdPlacementType.INTERSTITIAL;
        }
        return AdPlacementType.BANNER;
    }

    public final C4480Jg A01(C5371YA c5371ya, C4464JQ c4464jq, AdExperienceType adExperienceType) {
        C4566L7 c4566l7;
        String str;
        String str2 = this.A09;
        EnumC4457JJ enumC4457JJ = this.A07;
        if (enumC4457JJ != null) {
            c4566l7 = new C4566L7(enumC4457JJ.A03(), this.A07.A02());
        } else {
            c4566l7 = null;
        }
        EnumC4459JL enumC4459JL = this.A08;
        if (AdSettings.getTestAdType() != AdSettings.TestAdType.DEFAULT) {
            str = AdSettings.getTestAdType().getAdTypeString();
        } else {
            str = null;
        }
        C4480Jg c4480Jg = new C4480Jg(c5371ya, str2, c4566l7, enumC4459JL, str, this.A0B, AdSettings.isTestMode(c5371ya), AdSettings.isMixedAudience(), c4464jq, C4572LD.A01(C4403IP.A0J(c5371ya)), this.A04, adExperienceType != null ? adExperienceType.getAdExperienceType() : null);
        String[] strArr = A0D;
        if (strArr[2].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0D;
        strArr2[0] = "1YKhexqCB6oyofjWexJTrFb8PReFz0lW";
        strArr2[3] = "PDYLpd11u8hpbIrKg4rw9QV8MRNrtAlX";
        return c4480Jg;
    }

    public final void A02(int i2) {
        this.A00 = i2;
    }

    public final void A03(long j2) {
        this.A01 = j2;
    }

    public final void A04(RewardData rewardData) {
        this.A02 = rewardData;
    }

    public final void A05(EnumC4438Iy enumC4438Iy) {
        this.A03 = enumC4438Iy;
    }

    public final void A06(String str) {
        this.A04 = str;
    }

    public final void A07(String str) {
        this.A05 = str;
    }

    public final void A08(boolean z) {
        this.A06 = z;
    }
}
