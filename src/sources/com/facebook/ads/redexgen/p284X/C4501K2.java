package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.K2 */
/* loaded from: assets/audience_network.dex */
public final class C4501K2 implements InterfaceC4853Pk {
    public static String[] A0C = {"ua4Z1F3Vn1tdURaP0tTj5Z", "VlqKJtfjGqtNso0qX2A6lmnvOZsZ2xTE", "1pb0xsuTqC4ySw1JjiCpjHk6a0KK", "HW9a8amQa56v9usqS4J3KzzxMBRp7oUY", "lzg290ZQq0ECc78zj7A2Pt", "9JBQniCNh78hbF6UnJo6", "DIRAqcjzgSQz4x9q8OrEXdtc6Zce0V5V", "FPN1H6gS7aT4O5CCkRk249I"};
    public C4964RX A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final AbstractC4651MU A07 = new AbstractC4651MU() { // from class: com.facebook.ads.redexgen.X.70
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public final void A03(C373372 c373372) {
            Handler handler;
            boolean A0D;
            handler = C4501K2.this.A05;
            handler.removeCallbacksAndMessages(null);
            A0D = C4501K2.this.A0D(EnumC4874Q5.A05);
            if (A0D) {
                C4501K2.this.A03();
                C4501K2.this.A06(true, false);
            }
            C4501K2.this.A03 = true;
        }
    };
    public final AbstractC4782Ob A06 = new AbstractC4782Ob() { // from class: com.facebook.ads.redexgen.X.6z
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public final void A03(C373575 c373575) {
            C4501K2.this.A03();
            C4501K2.this.A06(false, false);
            C4501K2.this.A03 = true;
        }
    };
    public final AbstractC4639MI A08 = new C37296y(this);
    public final AbstractC4630M9 A09 = new AbstractC4630M9() { // from class: com.facebook.ads.redexgen.X.6x
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public final void A03(C373271 c373271) {
            boolean z;
            boolean A0D;
            z = C4501K2.this.A02;
            if (z) {
                return;
            }
            A0D = C4501K2.this.A0D(EnumC4874Q5.A05);
            if (!A0D) {
                return;
            }
            C4501K2.this.A03();
            C4501K2.this.A06(true, false);
        }
    };
    public final AbstractC4560L1 A0A = new C37276w(this);
    public final Handler A05 = new Handler();
    public final List<InterfaceC4875Q6> A0B = new ArrayList();
    public int A00 = 2000;

    public C4501K2(boolean z) {
        this.A02 = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A03() {
        this.A05.removeCallbacksAndMessages(null);
        Iterator<InterfaceC4875Q6> it = this.A0B.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            if (A0C[2].length() != 28) {
                throw new RuntimeException();
            }
            A0C[1] = "SzC94btdcN1119JNHgRanzsWdfoutew0";
            if (hasNext) {
                it.next().cancel();
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A06(boolean z, boolean z2) {
        for (InterfaceC4875Q6 interfaceC4875Q6 : this.A0B) {
            if (A0C[2].length() != 28) {
                throw new RuntimeException();
            }
            A0C[1] = "qWrr7wKcnD6M25Nm7U3j0NNRElcnIA4d";
            interfaceC4875Q6.A3U(z, z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0D(EnumC4874Q5 enumC4874Q5) {
        Iterator<InterfaceC4875Q6> it = this.A0B.iterator();
        while (it.hasNext()) {
            if (it.next().A7u() != enumC4874Q5) {
                return false;
            }
        }
        return true;
    }

    public final void A0E() {
        this.A0B.clear();
    }

    public final void A0F() {
        if (this.A02) {
            this.A05.removeCallbacksAndMessages(null);
            this.A02 = false;
        }
    }

    public final void A0G() {
        this.A04 = true;
        this.A03 = true;
        A06(false, false);
    }

    public final void A0H(int i2) {
        this.A00 = i2;
    }

    public final void A0I(InterfaceC4875Q6 interfaceC4875Q6) {
        this.A0B.add(interfaceC4875Q6);
    }

    public final boolean A0J() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4853Pk
    public final void A9D(C4964RX c4964rx) {
        this.A01 = c4964rx;
        c4964rx.getEventBus().A03(this.A07, this.A0A, this.A08, this.A09, this.A06);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4853Pk
    public final void AG0(C4964RX c4964rx) {
        A03();
        c4964rx.getEventBus().A04(this.A06, this.A0A, this.A08, this.A09, this.A07);
        this.A01 = null;
    }
}
