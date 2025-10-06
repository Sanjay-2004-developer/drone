package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import android.os.Handler;
import com.mbridge.msdk.p312c.C7354f;
import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Vk */
/* loaded from: assets/audience_network.dex */
public final class C5224Vk implements InterfaceC4308Gq {
    public static String[] A0C = {"G7jWD6ulf4YNSZyKFTHtDKYEexnehBFD", "eAcypqsPfTTSG9tYkNPVa4Ur1OSgM6nM", "x", "tNQG44GENbPBCr6MlCIr3t4n4NF0MmxZ", "OwErIGDXAeY1H11Nt9UmuNZTMubue4sT", C7354f.f19060a, "eBkibdjxFKT4WmP6H51EPZ9055c0bCkp", "0Ce9TygyYiJS1KV85oyrWWiGz76nCu"};
    public long A00;
    public long A02;
    public C4298Gg A03;
    public final Uri A05;
    public final C4164ES A07;
    public final InterfaceC4294Gc A08;
    public final C4342HO A09;
    public volatile boolean A0A;
    public final /* synthetic */ C3998BT A0B;
    public final C4010Bh A06 = new C4010Bh();
    public boolean A04 = true;
    public long A01 = -1;

    public C5224Vk(C3998BT c3998bt, Uri uri, InterfaceC4294Gc interfaceC4294Gc, C4164ES c4164es, C4342HO c4342ho) {
        this.A0B = c3998bt;
        this.A05 = (Uri) C4336HI.A01(uri);
        this.A08 = (InterfaceC4294Gc) C4336HI.A01(interfaceC4294Gc);
        this.A07 = (C4164ES) C4336HI.A01(c4164es);
        this.A09 = c4342ho;
    }

    public final void A04(long j2, long j3) {
        this.A06.A00 = j2;
        this.A02 = j3;
        this.A04 = true;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4308Gq
    public final void A47() {
        this.A0A = true;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4308Gq
    public final void A9B() throws IOException, InterruptedException {
        char charAt;
        char charAt2;
        String str;
        C5303X4 c5303x4;
        long j2;
        Handler handler;
        Runnable runnable;
        int result = 0;
        while (result == 0 && !this.A0A) {
            try {
                long j3 = this.A06.A00;
                Uri uri = this.A05;
                str = this.A0B.A0b;
                C4298Gg c4298Gg = new C4298Gg(uri, j3, -1L, str);
                this.A03 = c4298Gg;
                long ADb = this.A08.ADb(c4298Gg);
                this.A01 = ADb;
                if (ADb != -1) {
                    this.A01 = ADb + j3;
                }
                c5303x4 = new C5303X4(this.A08, j3, this.A01);
                InterfaceC4003Ba extractor = this.A07.A02(c5303x4, this.A08.A85());
                if (this.A04) {
                    extractor.AEw(j3, this.A02);
                    this.A04 = false;
                }
                while (result == 0 && !this.A0A) {
                    this.A09.A00();
                    result = extractor.AE9(c5303x4, this.A06);
                    long A7a = c5303x4.A7a();
                    j2 = this.A0B.A0P;
                    if (A7a > j2 + j3) {
                        j3 = c5303x4.A7a();
                        this.A09.A01();
                        handler = this.A0B.A0R;
                        runnable = this.A0B.A0a;
                        handler.post(runnable);
                    }
                }
            } finally {
                if (charAt != charAt2) {
                }
                throw new RuntimeException();
            }
            if (result == 1) {
                result = 0;
            } else {
                C4010Bh c4010Bh = this.A06;
                if (A0C[7].length() == 32) {
                    throw new RuntimeException();
                }
                A0C[7] = "RP5F3MQdpmYGlMxTR22UmyqYUd";
                c4010Bh.A00 = c5303x4.A7a();
                this.A00 = this.A06.A00 - this.A03.A01;
            }
            C4377Hx.A0W(this.A08);
        }
    }
}
