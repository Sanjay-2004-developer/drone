package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import com.facebook.ads.AdSettings;
import com.facebook.ads.AdSize;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.a2 */
/* loaded from: assets/audience_network.dex */
public final class C5484a2 implements InterfaceC4482Ji {
    public static byte[] A0E;
    public static String[] A0F = {"Um", "5O6Pi5UhekEiJBNtL2", "ByBiFstlzS", "VNZICTTmM6bBZ", "I3ykA2cHAONkN", "xnUs6VMzToWHuFoC", "Qkjm3fg24P6DD7pmZ7L4neN1zLjqdukp", "LFB8Dcv49A6aPeUL"};
    public InterfaceC34271v A00;
    public C38028F A01;
    public String A02;
    public boolean A03;
    public final int A04;
    public final Handler A05;
    public final AdSize A06;
    public final C33630t A07;
    public final C5371YA A08;
    public final InterfaceC4419If A09;
    public final EnumC4459JL A0A;
    public final C4483Jj A0B;
    public final Runnable A0C;
    public final String A0D;

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0E, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = copyOfRange.length;
            if (A0F[2].length() != 10) {
                throw new RuntimeException();
            }
            A0F[1] = "uoxYJqIRleds8fPMMv";
            if (i5 >= length) {
                return new String(copyOfRange);
            }
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 87);
            i5++;
        }
    }

    public static void A05() {
        byte[] bArr = {64, 65, -14, 66, 62, 51, 53, 55, Utf8.REPLACEMENT_BYTE, 55, 64, 70, -14, 59, 64, -14, 68, 55, 69, 66, 65, 64, 69, 55};
        if (A0F[0].length() != 2) {
            throw new RuntimeException();
        }
        A0F[1] = "dKV76OJFyRmVPWeRzZ";
        A0E = bArr;
    }

    static {
        A05();
        C4592LX.A02();
    }

    public C5484a2(C5371YA c5371ya, String str, EnumC4459JL enumC4459JL, AdSize adSize, int i2) {
        this.A08 = c5371ya;
        this.A0D = str;
        this.A0A = enumC4459JL;
        this.A06 = adSize;
        this.A04 = i2;
        C4483Jj c4483Jj = new C4483Jj(c5371ya);
        this.A0B = c4483Jj;
        c4483Jj.A0P(this);
        this.A07 = new C33630t();
        this.A03 = true;
        this.A05 = new Handler();
        this.A0C = new C4178Eg(this);
        this.A09 = c5371ya.A09();
        DynamicLoaderFactory.makeLoader(c5371ya).getInitApi().onAdLoadInvoked(c5371ya);
    }

    private List<C5525ah> A04() {
        C38028F c38028f = this.A01;
        ArrayList arrayList = new ArrayList(c38028f.A02());
        for (C38008D A04 = c38028f.A04(); A04 != null; A04 = c38028f.A04()) {
            InterfaceC33580o A00 = this.A07.A00(this.A08, AdPlacementType.NATIVE);
            if (A00 != null && A00.A7W() == AdPlacementType.NATIVE) {
                C5525ah nativeAdapter = (C5525ah) A00;
                nativeAdapter.A0L(this.A08, new C4185En(this, arrayList, nativeAdapter), this.A09, new C34241s(A04.A04(), c38028f.A05(), this.A0D, c38028f.A05().A0C()), C5135UJ.A0K());
            }
        }
        return arrayList;
    }

    public final void A06() {
        this.A03 = false;
        this.A05.removeCallbacks(this.A0C);
    }

    public final void A07() {
        try {
            C4464JQ c4464jq = new C4464JQ(this.A08, null, null, null);
            C5371YA c5371ya = this.A08;
            String str = this.A0D;
            AdSize adSize = this.A06;
            this.A0B.A0O(new C4480Jg(c5371ya, str, adSize != null ? new C4566L7(adSize.getWidth(), this.A06.getHeight()) : null, this.A0A, null, this.A04, AdSettings.isTestMode(this.A08), AdSettings.isMixedAudience(), c4464jq, C4572LD.A01(C4403IP.A0J(this.A08)), this.A02, null));
        } catch (C4456JH e2) {
            ABH(C4455JG.A02(e2));
        }
    }

    public final void A08(InterfaceC34271v interfaceC34271v) {
        this.A00 = interfaceC34271v;
    }

    public final void A09(String str) {
        this.A02 = str;
    }

    public final boolean A0A() {
        C38028F c38028f = this.A01;
        return c38028f == null || c38028f.A0D();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4482Ji
    public final void ABH(C4455JG c4455jg) {
        if (this.A03) {
            this.A05.postDelayed(this.A0C, 1800000L);
        }
        InterfaceC34271v interfaceC34271v = this.A00;
        if (A0F[2].length() != 10) {
            throw new RuntimeException();
        }
        A0F[2] = "yGn7NPCZVX";
        if (interfaceC34271v != null) {
            interfaceC34271v.ABH(c4455jg);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4482Ji
    public final void AD5(C5122U6 c5122u6) {
        C38028F A00 = c5122u6.A00();
        if (A00 != null) {
            if (this.A03) {
                long A0A = A00.A05().A0A();
                if (A0A == 0) {
                    A0A = 1800000;
                }
                this.A05.postDelayed(this.A0C, A0A);
            }
            this.A01 = A00;
            List<C5525ah> A04 = A04();
            if (this.A00 != null) {
                if (A04.isEmpty()) {
                    this.A00.ABH(C4455JG.A01(AdErrorType.NO_FILL, A03(0, 0, 68)));
                    return;
                } else {
                    this.A00.ACD(A04);
                    return;
                }
            }
            return;
        }
        throw new IllegalStateException(A03(0, 24, 123));
    }
}
