package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.internal.api.AdViewApi;
import com.facebook.ads.internal.api.AdViewParentApi;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.facebook.ads.redexgen.X.5D */
/* loaded from: assets/audience_network.dex */
public final class C36285D implements AdViewApi {
    public static byte[] A0D;
    public static String[] A0E = {"of0bzA7MwNGTia9F31tAkieNA09H6OOQ", "TyTQj7xFBxvma6AaZ1TUwVS6lItsexiQ", "kN9yyhhGlFuDqh5wulKzoOOSsFZblOVu", "DXKKP4SSVuW5x9unPZpKCS00jdGSX4q", "ceBkREnsnDPWKQGMERGG6oDocc2kf8dJ", "ULZujO58Hn4sCnlurEwExiI5FfKtYml", "oBzM86F4GMvLYp6iWCqbmyfPVfF4ncm8", "8s2Qgj6JQYkd4IbFNTxV1lfTN5yJUxqm"};
    public long A00;
    public View A01;
    public AdListener A02;
    public C4195Ex A03;
    public C4702NJ A04;
    public String A05;
    public String A06;
    public final DisplayMetrics A07;
    public final AdView A08;
    public final AdViewParentApi A09;
    public final C4135Dz A0A;
    public final EnumC4457JJ A0B;
    public final String A0C;

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0D, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 64);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        byte[] bArr = {-78, -78, -79, -76, -70, -29, -30, -78, 118, 121, 118, 117, 117, 117, 126, -90, -12, -15, -12, -13, 33, -9, -11, -15, -17, 14, 27, 27, 18, 31, -51, 14, 17, -51, 17, 18, 32, 33, 31, 28, 38, 18, 17, -14, 17, 30, 30, 21, 34, -48, 17, 20, -48, 28, 31, 17, 20, -48, 34, 21, 33, 37, 21, 35, 36, 21, 20, -118, -88, -75, -75, -74, -69, 103, -83, -80, -75, -85, 103, -88, 103, -69, -84, -76, -73, -77, -88, -69, -84, 103, -69, -81, -88, -69, 103, -77, -74, -88, -85, 103, -87, -80, -85, 103, 110, 108, -70, 110, -77, -74, -91, -69, -52, -73, -20, -19, -5, -4, -6, -9, 1, -40, -37, -51, -48, -83, -48};
        if (A0E[2].charAt(11) != 'D') {
            throw new RuntimeException();
        }
        String[] strArr = A0E;
        strArr[7] = "i0zr3oWhaZ1ZQYjulO9yltnfKtDweGPM";
        strArr[6] = "f16HnFk6V4WfoRTY4RGQrwGHYb77b2mz";
        A0D = bArr;
    }

    static {
        A02();
    }

    public C36285D(Context context, String str, AdSize adSize, AdViewParentApi adViewParentApi, AdView adView) {
        this.A00 = -1L;
        if (adSize != null && adSize != AdSize.INTERSTITIAL) {
            this.A07 = adView.getContext().getResources().getDisplayMetrics();
            EnumC4457JJ A04 = C4540Kh.A04(adSize);
            this.A0B = A04;
            this.A0C = str;
            this.A09 = adViewParentApi;
            this.A08 = adView;
            C4135Dz A06 = C36415Q.A06(context);
            this.A0A = A06;
            A06.A0E().A2o(AdPlacementType.BANNER.toString(), str);
            C34231r c34231r = new C34231r(str, C4540Kh.A05(A04), AdPlacementType.BANNER, C4540Kh.A04(adSize), 1);
            c34231r.A06(this.A05);
            c34231r.A07(this.A06);
            C4195Ex c4195Ex = new C4195Ex(A06, c34231r);
            this.A03 = c4195Ex;
            c4195Ex.A0O(new C5410Yn(this));
            return;
        }
        throw new IllegalArgumentException(A01(108, 6, 18));
    }

    public C36285D(Context context, String str, String str2, AdViewParentApi adViewParentApi, AdView adView) throws C4456JH {
        this(context, str, A00(str2), adViewParentApi, adView);
        this.A0A.A0E().A3j();
    }

    public static AdSize A00(String str) throws C4456JH {
        EnumC4459JL template = C4464JQ.A00(str);
        if (template != null) {
            C4464JQ.A03(template);
            return C4540Kh.A01(template);
        }
        throw new C4456JH(AdErrorType.BID_PAYLOAD_ERROR, String.format(Locale.US, A01(67, 41, 7), str));
    }

    private void A03(String str) {
        this.A00 = System.currentTimeMillis();
        if (str == null) {
            this.A0A.A0E().A2l();
        } else {
            this.A0A.A0E().A2k();
        }
        C4195Ex c4195Ex = this.A03;
        String[] strArr = A0E;
        if (strArr[3].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0E;
        strArr2[3] = "8EJDtH9EjlwutgZO3WtzB3nx702AY4O";
        strArr2[5] = "dTiKD7UwUCw1SvcKYJrEphBgoR9CLtC";
        if (c4195Ex != null) {
            c4195Ex.A0R(str);
        }
        this.A0A.A0E().A2j();
    }

    public final long A04() {
        return this.A00;
    }

    public final DisplayMetrics A05() {
        return this.A07;
    }

    public final AdListener A06() {
        return this.A02;
    }

    public final AdView A07() {
        return this.A08;
    }

    public final C4195Ex A08() {
        return this.A03;
    }

    public final C4135Dz A09() {
        return this.A0A;
    }

    public final EnumC4457JJ A0A() {
        return this.A0B;
    }

    public final void A0B(RelativeLayout relativeLayout, View view) {
        C4827PK A01;
        this.A0A.A0E().A3w(this.A06 != null);
        String str = this.A06;
        if (str != null && (A01 = C4826PJ.A01(this.A0A, str)) != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            relativeLayout.addView(A01, new RelativeLayout.LayoutParams(layoutParams.width, layoutParams.height));
        }
    }

    public final void A0C(AdListener adListener) {
        this.A0A.A0E().A2h(adListener != null);
        this.A02 = adListener;
    }

    public final void A0D(C4702NJ c4702nj) {
        this.A04 = c4702nj;
    }

    @Override // com.facebook.ads.internal.api.AdViewApi
    public final AdView.AdViewLoadConfigBuilder buildLoadAdConfig() {
        return new C4433It(this);
    }

    @Override // com.facebook.ads.InterfaceC3292Ad
    public final void destroy() {
        C4468JU.A05(A01(114, 7, 72), A01(24, 19, 109), A01(0, 8, 65));
        this.A0A.A0E().A2p();
        C4195Ex c4195Ex = this.A03;
        if (c4195Ex != null) {
            c4195Ex.A0T(true);
            this.A03 = null;
        }
        if (Build.VERSION.SDK_INT >= 18 && this.A04 != null && C4403IP.A12(this.A08.getContext())) {
            C4702NJ c4702nj = this.A04;
            String[] strArr = A0E;
            if (strArr[3].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0E;
            strArr2[7] = "fmi4ltQko56R0Ot1hIU3uMuoiOam3SD1";
            strArr2[6] = "7H1g3sSDF1cZj7eOXlokIXc1uirRZwhG";
            c4702nj.A07();
            View view = this.A01;
            if (view != null) {
                view.getOverlay().remove(this.A04);
            }
        }
        this.A08.removeAllViews();
        this.A01 = null;
        this.A02 = null;
    }

    @Override // com.facebook.ads.InterfaceC3292Ad
    public final String getPlacementId() {
        return this.A0C;
    }

    @Override // com.facebook.ads.InterfaceC3292Ad
    public final boolean isAdInvalidated() {
        C4195Ex c4195Ex = this.A03;
        boolean z = c4195Ex == null || c4195Ex.A0U();
        this.A0A.A0E().A4o(z);
        return z;
    }

    @Override // com.facebook.ads.InterfaceC3292Ad
    public final void loadAd() {
        C4468JU.A05(A01(121, 6, 44), A01(43, 24, 112), A01(8, 8, 5));
        A03(null);
    }

    @Override // com.facebook.ads.internal.api.AdViewApi
    public final void loadAd(AdView.AdViewLoadConfig adViewLoadConfig) {
        C4468JU.A05(A01(121, 6, 44), A01(43, 24, 112), A01(16, 8, 127));
        A03(((C4433It) adViewLoadConfig).A00());
    }

    @Override // com.facebook.ads.internal.api.AdViewApi, com.facebook.ads.internal.api.AdViewParentApi
    public final void onConfigurationChanged(Configuration configuration) {
        this.A09.onConfigurationChanged(configuration);
        View view = this.A01;
        if (view != null) {
            C4461JN.A01(this.A07, view, this.A0B);
        }
    }

    @Override // com.facebook.ads.internal.api.AdViewApi, com.facebook.ads.InterfaceC3292Ad
    @Deprecated
    public final void setExtraHints(ExtraHints extraHints) {
        C4195Ex c4195Ex;
        this.A05 = extraHints.getHints();
        this.A06 = extraHints.getMediationData();
        if (C4403IP.A0j(this.A0A) && (c4195Ex = this.A03) != null) {
            c4195Ex.A07.A06(this.A05);
            this.A03.A07.A07(this.A06);
        }
    }
}
