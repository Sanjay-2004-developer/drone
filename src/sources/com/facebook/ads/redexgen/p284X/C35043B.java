package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Collections;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.3B */
/* loaded from: assets/audience_network.dex */
public final class C35043B extends AbstractC4121Dl implements Handler.Callback {
    public static String[] A0D = {"gjDhtLri4FaGEAWjRmzGOIMLbPPteIUr", "gp3Mr1PqMY6rayIsxO9yJntmkSBHR7UD", "5ZPDaEp5A16UYvNfALSoSfbuhC4Pwik1", "wt", "uAQVQjgSUgDp2O8dWeXQS6qYbl", "Gm3ZCOzsQkh90YHushfajnERb16f", "RaSLUB1F0sju8CZYqMhotlzh76Y2FLCY", "Ujo7akDRrtwDl4IVTi3qcCtKoi2"};
    public int A00;
    public int A01;
    public Format A02;
    public InterfaceC5216Vc A03;
    public C3993BO A04;
    public AbstractC3992BN A05;
    public AbstractC3992BN A06;
    public boolean A07;
    public boolean A08;
    public final Handler A09;
    public final C38809X A0A;
    public final InterfaceC4230FY A0B;
    public final InterfaceC4231FZ A0C;

    public C35043B(InterfaceC4231FZ interfaceC4231FZ, Looper looper) {
        this(interfaceC4231FZ, looper, InterfaceC4230FY.A00);
    }

    public C35043B(InterfaceC4231FZ interfaceC4231FZ, Looper looper, InterfaceC4230FY interfaceC4230FY) {
        super(3);
        this.A0C = (InterfaceC4231FZ) C4336HI.A01(interfaceC4231FZ);
        this.A09 = looper == null ? null : new Handler(looper, this);
        this.A0B = interfaceC4230FY;
        this.A0A = new C38809X();
    }

    private long A00() {
        int i2 = this.A01;
        if (i2 == -1 || i2 >= this.A06.A6u()) {
            return Long.MAX_VALUE;
        }
        return this.A06.A6t(this.A01);
    }

    private void A01() {
        A06(Collections.emptyList());
    }

    private void A02() {
        this.A04 = null;
        this.A01 = -1;
        AbstractC3992BN abstractC3992BN = this.A06;
        if (abstractC3992BN != null) {
            abstractC3992BN.A08();
            this.A06 = null;
        }
        AbstractC3992BN abstractC3992BN2 = this.A05;
        if (abstractC3992BN2 != null) {
            abstractC3992BN2.A08();
            this.A05 = null;
        }
    }

    private void A03() {
        A02();
        this.A03.AEO();
        this.A03 = null;
        this.A00 = 0;
    }

    private void A04() {
        A03();
        this.A03 = this.A0B.A4W(this.A02);
    }

    private void A05(List<C4227FV> list) {
        this.A0C.AB0(list);
    }

    private void A06(List<C4227FV> list) {
        Handler handler = this.A09;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            A05(list);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4121Dl
    public final void A12() {
        this.A02 = null;
        A01();
        A03();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4121Dl
    public final void A15(long j2, boolean z) {
        A01();
        this.A07 = false;
        this.A08 = false;
        if (this.A00 != 0) {
            A04();
        } else {
            A02();
            this.A03.flush();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4121Dl
    public final void A17(Format[] formatArr, long j2) throws C38689K {
        Format format = formatArr[0];
        this.A02 = format;
        if (this.A03 != null) {
            this.A00 = 1;
        } else {
            this.A03 = this.A0B.A4W(format);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final boolean A8q() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final boolean A90() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
    
        if (r7 == Long.MAX_VALUE) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0094, code lost:
    
        if (r10.A00 != 2) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0096, code lost:
    
        A04();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a9, code lost:
    
        A02();
        r10.A08 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bb, code lost:
    
        if (r7 == Long.MAX_VALUE) goto L32;
     */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AEb(long r11, long r13) throws com.facebook.ads.redexgen.p284X.C38689K {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C35043B.AEb(long, long):void");
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC39019s
    public final int AFt(Format format) {
        if (this.A0B.AFu(format)) {
            return AbstractC4121Dl.A0x(null, format.A0H) ? 4 : 2;
        }
        if (C4354Ha.A0A(format.A0O)) {
            return 1;
        }
        return 0;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (message.what) {
            case 0:
                A05((List) message.obj);
                return true;
            default:
                throw new IllegalStateException();
        }
    }
}
