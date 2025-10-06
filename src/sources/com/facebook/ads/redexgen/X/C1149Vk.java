package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Handler;
import com.mbridge.msdk.c.f;
import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Vk, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1149Vk implements InterfaceC0771Gq {
    public static String[] A0C = {"G7jWD6ulf4YNSZyKFTHtDKYEexnehBFD", "eAcypqsPfTTSG9tYkNPVa4Ur1OSgM6nM", "x", "tNQG44GENbPBCr6MlCIr3t4n4NF0MmxZ", "OwErIGDXAeY1H11Nt9UmuNZTMubue4sT", f.f12324a, "eBkibdjxFKT4WmP6H51EPZ9055c0bCkp", "0Ce9TygyYiJS1KV85oyrWWiGz76nCu"};
    public long A00;
    public long A02;
    public C0763Gg A03;
    public final Uri A05;
    public final ES A07;
    public final InterfaceC0759Gc A08;
    public final HO A09;
    public volatile boolean A0A;
    public final /* synthetic */ BT A0B;
    public final C0651Bh A06 = new C0651Bh();
    public boolean A04 = true;
    public long A01 = -1;

    public C1149Vk(BT bt, Uri uri, InterfaceC0759Gc interfaceC0759Gc, ES es, HO ho) {
        this.A0B = bt;
        this.A05 = (Uri) HI.A01(uri);
        this.A08 = (InterfaceC0759Gc) HI.A01(interfaceC0759Gc);
        this.A07 = (ES) HI.A01(es);
        this.A09 = ho;
    }

    public final void A04(long j2, long j3) {
        this.A06.A00 = j2;
        this.A02 = j3;
        this.A04 = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0771Gq
    public final void A47() {
        this.A0A = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0771Gq
    public final void A9B() throws IOException, InterruptedException {
        char charAt;
        char charAt2;
        String str;
        X4 x4;
        long j2;
        Handler handler;
        Runnable runnable;
        int result = 0;
        while (result == 0 && !this.A0A) {
            try {
                long j3 = this.A06.A00;
                Uri uri = this.A05;
                str = this.A0B.A0b;
                C0763Gg c0763Gg = new C0763Gg(uri, j3, -1L, str);
                this.A03 = c0763Gg;
                long ADb = this.A08.ADb(c0763Gg);
                this.A01 = ADb;
                if (ADb != -1) {
                    this.A01 = ADb + j3;
                }
                x4 = new X4(this.A08, j3, this.A01);
                InterfaceC0646Ba extractor = this.A07.A02(x4, this.A08.A85());
                if (this.A04) {
                    extractor.AEw(j3, this.A02);
                    this.A04 = false;
                }
                while (result == 0 && !this.A0A) {
                    this.A09.A00();
                    result = extractor.AE9(x4, this.A06);
                    long A7a = x4.A7a();
                    j2 = this.A0B.A0P;
                    if (A7a > j2 + j3) {
                        j3 = x4.A7a();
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
                C0651Bh c0651Bh = this.A06;
                if (A0C[7].length() == 32) {
                    throw new RuntimeException();
                }
                A0C[7] = "RP5F3MQdpmYGlMxTR22UmyqYUd";
                c0651Bh.A00 = x4.A7a();
                this.A00 = this.A06.A00 - this.A03.A01;
            }
            C0804Hx.A0W(this.A08);
        }
    }
}
