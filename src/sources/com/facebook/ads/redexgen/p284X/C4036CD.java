package com.facebook.ads.redexgen.p284X;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;

/* renamed from: com.facebook.ads.redexgen.X.CD */
/* loaded from: assets/audience_network.dex */
public final class C4036CD {
    public static String[] A0A = {"VV6EzFzDFGyxh7278LhkWh1nAnO", "a", "RIeoUtwh2k0Lp", "KiUc8yTTjWF6Y9v", "6tIA8m5WM2YSgVpCAFtgKZOFEkm", "A00z45", "ej2X1eDppCFfwh6aI5B812e88v7VHLnd", "obdd9bh"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C4031C7 A04;
    public C4042CM A05;
    public final InterfaceC4015Bm A06;
    public final C4044CO A07 = new C4044CO();
    public final C4361Hh A09 = new C4361Hh(1);
    public final C4361Hh A08 = new C4361Hh();

    public C4036CD(InterfaceC4015Bm interfaceC4015Bm) {
        this.A06 = interfaceC4015Bm;
    }

    private C4043CN A00() {
        int i2 = this.A07.A07.A02;
        if (this.A07.A08 != null) {
            C4044CO c4044co = this.A07;
            if (A0A[2].length() == 16) {
                throw new RuntimeException();
            }
            A0A[2] = "yH";
            return c4044co.A08;
        }
        return this.A05.A00(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A01() {
        if (!this.A07.A0A) {
            return;
        }
        C4361Hh c4361Hh = this.A07.A09;
        C4043CN encryptionBox = A00();
        if (encryptionBox.A00 != 0) {
            c4361Hh.A0Z(encryptionBox.A00);
        }
        if (this.A07.A0H[this.A01]) {
            c4361Hh.A0Z(c4361Hh.A0I() * 6);
        }
    }

    public final int A03() {
        C4361Hh c4361Hh;
        int vectorSize;
        if (!this.A07.A0A) {
            return 0;
        }
        C4043CN A00 = A00();
        if (A0A[5].length() != 6) {
            throw new RuntimeException();
        }
        A0A[1] = ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM;
        if (A00.A00 != 0) {
            c4361Hh = this.A07.A09;
            vectorSize = A00.A00;
        } else {
            byte[] bArr = A00.A04;
            this.A08.A0b(bArr, bArr.length);
            c4361Hh = this.A08;
            vectorSize = bArr.length;
        }
        boolean subsampleEncryption = this.A07.A0H[this.A01];
        this.A09.A00[0] = (byte) ((subsampleEncryption ? 128 : 0) | vectorSize);
        this.A09.A0Y(0);
        this.A06.AEr(this.A09, 1);
        this.A06.AEr(c4361Hh, vectorSize);
        if (!subsampleEncryption) {
            return vectorSize + 1;
        }
        C4361Hh c4361Hh2 = this.A07.A09;
        int A0I = c4361Hh2.A0I();
        c4361Hh2.A0Z(-2);
        int i2 = (A0I * 6) + 2;
        this.A06.AEr(c4361Hh2, i2);
        return vectorSize + 1 + i2;
    }

    public final void A04() {
        this.A07.A01();
        this.A01 = 0;
        this.A02 = 0;
        this.A00 = 0;
        this.A03 = 0;
    }

    public final void A05(long j2) {
        long A01 = C38629E.A01(j2);
        for (int i2 = this.A01; i2 < this.A07.A00 && this.A07.A00(i2) < A01; i2++) {
            if (this.A07.A0I[i2]) {
                this.A03 = i2;
            }
        }
    }

    public final void A06(DrmInitData drmInitData) {
        C4043CN encryptionBox = this.A05.A00(this.A07.A07.A02);
        this.A06.A5j(this.A05.A07.A0I(drmInitData.A02(encryptionBox != null ? encryptionBox.A02 : null)));
    }

    public final void A07(C4042CM c4042cm, C4031C7 c4031c7) {
        this.A05 = (C4042CM) C4336HI.A01(c4042cm);
        this.A04 = (C4031C7) C4336HI.A01(c4031c7);
        this.A06.A5j(c4042cm.A07);
        A04();
    }

    public final boolean A08() {
        this.A01++;
        int i2 = this.A00 + 1;
        this.A00 = i2;
        int[] iArr = this.A07.A0E;
        int i3 = this.A02;
        if (i2 != iArr[i3]) {
            return true;
        }
        this.A02 = i3 + 1;
        this.A00 = 0;
        return false;
    }
}
