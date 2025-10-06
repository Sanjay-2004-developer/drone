package com.facebook.ads.redexgen.p284X;

import android.content.pm.PackageManager;
import android.util.Base64;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.UB */
/* loaded from: assets/audience_network.dex */
public class C5127UB extends AbstractRunnableC4507K8 {
    public static byte[] A02;
    public static String[] A03 = {"jAsZfZwQ15YE1xm95Uum6vWOaDH1Az8A", "fi77qJmjg5Rwb", "EORDPJJatEjTyV", "9q4WoxWSHvvys", "ZnqFv4LDFQ916SUcrxzb43hFVVFJOLFp", "nu1Fhr1q5Uq1RKDrD4GP42DLl0Uj", "wJhiR1cxoop1phUk5wYOXEGX7ooerIC3", "cvoiCCK"};
    public final /* synthetic */ C4480Jg A00;
    public final /* synthetic */ C4483Jj A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 119);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{10, 75, 89, 68, 71, 72, 72, 67, 84, 89, 77, 67, 95, 101, 68, 11, 69, 78, 95, 92, 68, 89, 64, 11, 72, 68, 69, 69, 78, 72, 95, 66, 68, 69};
    }

    static {
        A02();
    }

    public C5127UB(C4483Jj c4483Jj, C4480Jg c4480Jg) {
        this.A01 = c4483Jj;
        this.A00 = c4480Jg;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C5371YA c5371ya;
        C5371YA c5371ya2;
        C5371YA c5371ya3;
        C5371YA c5371ya4;
        C5371YA c5371ya5;
        long j2;
        C5371YA c5371ya6;
        String str;
        Map<String, String> adRequestParameters;
        InterfaceC4913Qi A022;
        C5371YA c5371ya7;
        C5371YA c5371ya8;
        C5371YA c5371ya9;
        C5371YA c5371ya10;
        long j3;
        c5371ya = this.A01.A04;
        if (C4579LK.A00(c5371ya) != EnumC4578LJ.A07) {
            c5371ya2 = this.A01.A04;
            C379386.A08(c5371ya2);
            c5371ya3 = this.A01.A04;
            C367962.A07(c5371ya3);
            C4480Jg c4480Jg = this.A00;
            C38148S A00 = C38148S.A00();
            c5371ya4 = this.A01.A04;
            boolean z = true;
            Map<String, String> A08 = c4480Jg.A08(A00.A01(c5371ya4, true).A0C());
            this.A01.A02 = A08;
            try {
                c5371ya7 = this.A01.A04;
                PackageManager packageManager = c5371ya7.getPackageManager();
                if (packageManager != null) {
                    String A002 = A00(1, 12, 113);
                    StringBuilder sb = new StringBuilder();
                    c5371ya8 = this.A01.A04;
                    StringBuilder append = sb.append(c5371ya8.getPackageName()).append(A00(0, 1, 93));
                    c5371ya9 = this.A01.A04;
                    A08.put(A002, new String(Base64.encode(append.append(packageManager.getInstallerPackageName(c5371ya9.getPackageName())).toString().getBytes(), 2)));
                }
            } catch (Exception unused) {
            }
            try {
                if (this.A00.A05() != EnumC4459JL.A03 && this.A00.A05() != EnumC4459JL.A05 && this.A00.A05() != EnumC4459JL.A04 && this.A00.A05() != null) {
                    z = false;
                }
                c5371ya6 = this.A01.A04;
                InterfaceC4912Qh A023 = C4930Qz.A02(z, c5371ya6);
                str = this.A01.A06;
                C4926Qv c4926Qv = new C4926Qv();
                adRequestParameters = this.A01.A02;
                byte[] A082 = c4926Qv.A05(adRequestParameters).A08();
                A022 = this.A01.A02(C4581LM.A00(), this.A00);
                A023.ADq(str, A082, A022);
                return;
            } catch (Exception e2) {
                AdErrorType adRequestFailed = AdErrorType.AD_REQUEST_FAILED;
                String message = e2.getMessage();
                c5371ya5 = this.A01.A04;
                InterfaceC33370S A0E = c5371ya5.A0E();
                if (A03[5].length() == 14) {
                    throw new RuntimeException();
                }
                String[] strArr = A03;
                strArr[3] = "KP51TgwZ8p9oo";
                strArr[2] = "i0Q8y5VFLDaPT7";
                j2 = this.A01.A00;
                A0E.A2r(C4581LM.A01(j2), adRequestFailed.getErrorCode(), message, adRequestFailed.isPublicError());
                this.A01.A0D(C4455JG.A01(adRequestFailed, message));
                return;
            }
        }
        this.A01.A09();
        AdErrorType adErrorType = AdErrorType.NETWORK_ERROR;
        String errorMessage = A00(13, 21, 92);
        c5371ya10 = this.A01.A04;
        InterfaceC33370S A0E2 = c5371ya10.A0E();
        j3 = this.A01.A00;
        A0E2.A2r(C4581LM.A01(j3), adErrorType.getErrorCode(), errorMessage, adErrorType.isPublicError());
        this.A01.A0D(new C4455JG(adErrorType, errorMessage));
    }
}
