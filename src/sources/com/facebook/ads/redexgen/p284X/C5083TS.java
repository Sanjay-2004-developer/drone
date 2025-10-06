package com.facebook.ads.redexgen.p284X;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.TS */
/* loaded from: assets/audience_network.dex */
public final class C5083TS implements InterfaceC4615Lu {
    public static byte[] A0D;
    public int A00;
    public C4843Pa A01;
    public C373676 A02;
    public String A03;
    public final C5371YA A04;
    public final InterfaceC4419If A05;
    public final InterfaceC4614Lt A06;
    public final InterfaceC4638MH A07;
    public final C4964RX A08;
    public final AbstractC4782Ob A09;
    public final AbstractC4732Nn A0A;
    public final AbstractC4651MU A0B;
    public final AbstractC4639MI A0C;

    static {
        A03();
    }

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0D, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 38);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A0D = new byte[]{-49, -29, -30, -35, -34, -38, -49, -25, -17, -8, -11, -15, -6, 0, -32, -5, -9, -15, -6, -68, -70, -84, -107, -88, -69, -80, -67, -84, -118, -69, -88, -119, -68, -69, -69, -74, -75, -73, -86, -91, -90, -80, -118, -81, -75, -90, -77, -76, -75, -86, -75, -94, -83, -122, -73, -90, -81, -75, -99, -112, -117, -116, -106, 115, -106, -114, -114, -116, -103, -2, -15, -20, -19, -9, -43, -40, -52, 24, 11, 6, 7, 17, -11, 7, 7, 13, -10, 11, 15, 7, -66, -79, -84, -83, -73, -99, -102, -108};
    }

    public C5083TS(C5371YA c5371ya, InterfaceC4638MH interfaceC4638MH, InterfaceC4419If interfaceC4419If, InterfaceC4614Lt interfaceC4614Lt) {
        C3922AD c3922ad = new C3922AD(this);
        this.A0C = c3922ad;
        C3915A6 c3915a6 = new C3915A6(this);
        this.A0B = c3915a6;
        AbstractC4782Ob abstractC4782Ob = new AbstractC4782Ob() { // from class: com.facebook.ads.redexgen.X.9r
            public static byte[] A01;
            public static String[] A02 = {"OtZHHid0c6Ryk9CDDBq47ngXcNldIUWH", "JwrlVwQ54E2WwwQvkywQUOYHwL6g1bho", "WFiM5IPZvaQ4xMZm5xgvQ3FNROoMY2Kr", "al6ZIECO6LO12zMiuvYELaWNpYKDhozx", "wYAPbQwhGVteNN6MGdL8gA6824n9AnKf", "jTihIhEYsz4XSFMEjn7OlZEBUOzI3KNS", "mXaQIkSzTCVxPQuz9HLogqhmhIjgMyMR", "pEgzTi4rZbqmTwficQat67UuNHBZNbaD"};

            public static String A00(int i2, int i3, int i4) {
                byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
                for (int i5 = 0; i5 < copyOfRange.length; i5++) {
                    copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 86);
                }
                return new String(copyOfRange);
            }

            public static void A01() {
                byte[] bArr = {17, 4, -1, 0, 10, -28, 9, 15, 0, 13, 14, 15, 4, 15, -4, 7, -32, 17, 0, 9, 15};
                String[] strArr = A02;
                if (strArr[6].charAt(4) != strArr[3].charAt(4)) {
                    throw new RuntimeException();
                }
                A02[2] = "e0kN46odqljBIthjpUkTXG9hdDsWHsKW";
                A01 = bArr;
            }

            static {
                A01();
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A02, reason: merged with bridge method [inline-methods] */
            public final void A03(C373575 c373575) {
                InterfaceC4614Lt interfaceC4614Lt2;
                interfaceC4614Lt2 = C5083TS.this.A06;
                interfaceC4614Lt2.A40(A00(0, 21, 69), c373575);
            }
        };
        this.A09 = abstractC4782Ob;
        AbstractC4732Nn abstractC4732Nn = new AbstractC4732Nn() { // from class: com.facebook.ads.redexgen.X.9l
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4765OK c4765ok) {
                InterfaceC4638MH interfaceC4638MH2;
                interfaceC4638MH2 = C5083TS.this.A07;
                interfaceC4638MH2.ABN();
            }
        };
        this.A0A = abstractC4732Nn;
        this.A04 = c5371ya;
        this.A05 = interfaceC4419If;
        this.A07 = interfaceC4638MH;
        C4964RX c4964rx = new C4964RX(c5371ya);
        this.A08 = c4964rx;
        c4964rx.A0c(new C37236r(c5371ya));
        c4964rx.getEventBus().A03(c3922ad, c3915a6, abstractC4782Ob, abstractC4732Nn);
        this.A06 = interfaceC4614Lt;
        c4964rx.setIsFullScreen(true);
        c4964rx.setVolume(1.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(15);
        interfaceC4614Lt.A3Q(c4964rx, layoutParams);
        C4618Lx closeButton = new C4618Lx(c5371ya);
        closeButton.setOnClickListener(new ViewOnClickListenerC4636MF(this));
        RelativeLayout.LayoutParams params = closeButton.getDefaultLayoutParams();
        interfaceC4614Lt.A3Q(closeButton, params);
    }

    public final void A04(int i2) {
        this.A08.setVideoProgressReportIntervalMs(i2);
    }

    public final void A05(View view) {
        this.A08.setControlsAnchorView(view);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void A9C(Intent intent, Bundle bundle, C36345J c36345j) {
        String ctaText = A02(8, 11, 102);
        if (bundle == null) {
            this.A03 = intent.getStringExtra(ctaText);
        } else {
            this.A03 = bundle.getString(ctaText);
        }
        String stringExtra = intent.getStringExtra(A02(19, 18, 33));
        if (stringExtra != null && !stringExtra.isEmpty()) {
            C4817PA c4817pa = new C4817PA(this.A04, stringExtra);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            int i2 = (int) (16.0f * C4553Ku.A02);
            layoutParams.setMargins(i2, i2, i2, i2);
            layoutParams.addRule(10);
            layoutParams.addRule(9);
            c4817pa.setOnClickListener(new ViewOnClickListenerC4637MG(this));
            this.A06.A3Q(c4817pa, layoutParams);
        }
        this.A00 = intent.getIntExtra(A02(77, 13, 124), 0);
        this.A02 = new C373676(this.A04, this.A05, this.A08, this.A03, intent.getBundleExtra(A02(58, 11, 1)));
        if (C4403IP.A1Y(this.A04)) {
            this.A01 = new C4843Pa(this.A04, this.A05, this.A08, this.A03, null);
        } else {
            this.A01 = null;
        }
        this.A08.setVideoMPD(intent.getStringExtra(A02(69, 8, 98)));
        this.A08.setVideoURI(intent.getStringExtra(A02(90, 8, 34)));
        int i3 = this.A00;
        if (i3 > 0) {
            this.A08.A0Y(i3);
        }
        if (intent.getBooleanExtra(A02(0, 8, 72), false)) {
            this.A08.A0b(EnumC4852Pj.A04, 17);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACJ(boolean z) {
        this.A06.A40(A02(37, 21, 27), new C4709NQ());
        this.A08.A0W();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACj(boolean z) {
        this.A06.A40(A02(37, 21, 27), new C4686N3());
        if (!this.A08.A0j()) {
            this.A08.A0b(EnumC4852Pj.A04, 18);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void AEt(Bundle bundle) {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final String getCurrentClientToken() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final boolean onActivityResult(int i2, int i3, Intent intent) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void onDestroy() {
        this.A06.A40(A02(37, 21, 27), new C4629M8(this.A00, this.A08.getCurrentPositionInMillis()));
        this.A02.A0d(this.A08.getCurrentPositionInMillis());
        C4843Pa c4843Pa = this.A01;
        if (c4843Pa != null) {
            c4843Pa.A09();
        }
        this.A08.A0Z(1);
        this.A08.A0V();
    }
}
