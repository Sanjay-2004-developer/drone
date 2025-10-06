package com.facebook.ads.redexgen.p284X;

import android.content.Intent;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import java.util.Arrays;
import kotlin.p433io.encoding.Base64;

/* renamed from: com.facebook.ads.redexgen.X.5G */
/* loaded from: assets/audience_network.dex */
public class C36315G {
    public static byte[] A04;
    public final Intent A00;
    public final C36345J A01;
    public final C5371YA A02;
    public final InterfaceC4419If A03;

    static {
        A0T();
    }

    public static String A0S(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 79);
        }
        return new String(copyOfRange);
    }

    public static void A0T() {
        A04 = new byte[]{51, 54, 13, 54, 51, 38, 51, 13, 48, 39, 60, 54, 62, 55, 31, 20, 29, 21, 18, 25, 24, Base64.padSymbol, 24, 56, 29, 8, 29, 62, 9, 18, 24, 16, 25, 85, 90, 79, 82, 77, 94, 122, 95, Byte.MAX_VALUE, 90, 79, 90, 121, 78, 85, 95, 87, 94, 65, 86, 68, 82, 65, 87, 86, 87, 101, 90, 87, 86, 92, 114, 87, 119, 82, 71, 82, 113, 70, 93, 87, 95, 86, 16, 15, 2, 3, 9, 57, 18, 15, 11, 3, 57, 22, 9, 10, 10, 15, 8, 1, 57, 15, 8, 18, 3, 20, 16, 7, 10};
    }

    public C36315G(C36345J c36345j, Intent intent, InterfaceC4419If interfaceC4419If, C5371YA c5371ya) {
        this.A01 = c36345j;
        this.A00 = intent;
        this.A03 = interfaceC4419If;
        this.A02 = c5371ya;
    }

    public /* synthetic */ C36315G(C36345J c36345j, Intent intent, InterfaceC4419If interfaceC4419If, C5371YA c5371ya, C36305F c36305f) {
        this(c36345j, intent, interfaceC4419If, c5371ya);
    }

    private C4198F0 A00() {
        return (C4198F0) this.A00.getSerializableExtra(A0S(0, 14, 29));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC4615Lu A02() {
        C36305F c36305f = null;
        if (C4403IP.A2H(this.A02)) {
            return new C37457I(this.A02, this.A03, new C37026Q(this.A02), new C5416Yt(this.A01, c36305f), A00());
        }
        return new C37447H(this.A02, this.A03, new C37026Q(this.A02), new C5416Yt(this.A01, c36305f), A00());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C5101Tl A0G() {
        C36345J c36345j = this.A01;
        return new C5101Tl(c36345j, this.A02, this.A03, new C5416Yt(c36345j, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C5085TU A0H() {
        return new C5085TU(this.A02, this.A03, new C5416Yt(this.A01, null), A00(), null, new C5082TR());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C5085TU A0I() {
        C4196Ey c4196Ey = (C4196Ey) this.A00.getSerializableExtra(A0S(51, 25, 124));
        return new C5085TU(this.A02, this.A03, new C4147EB(this.A01, null), c4196Ey, c4196Ey.A0S(), new C5081TQ());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C5083TS A0J(RelativeLayout relativeLayout) {
        C5083TS c5083ts = new C5083TS(this.A02, new C5415Ys(this), this.A03, new C5416Yt(this.A01, null));
        c5083ts.A05(relativeLayout);
        c5083ts.A04(this.A00.getIntExtra(A0S(76, 27, 41), 200));
        C4590LV.A0M(relativeLayout, ViewCompat.MEASURED_STATE_MASK);
        return c5083ts;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C385496 A0K() {
        return new C385496(this.A02, this.A03, new C5416Yt(this.A01, null), A00(), new C5082TR(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C385496 A0L() {
        return new C385496(this.A02, this.A03, new C5416Yt(this.A01, null), (C4196Ey) this.A00.getSerializableExtra(A0S(51, 25, 124)), new C5081TQ(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C5029Sa A0M() {
        C4788Oh A02;
        AbstractC5510aS abstractC5510aS = (AbstractC5510aS) this.A00.getSerializableExtra(A0S(33, 18, 116));
        C36305F c36305f = null;
        if (abstractC5510aS == null || (A02 = C4789Oi.A02(abstractC5510aS.A0R())) == null) {
            return null;
        }
        return new C5029Sa(this.A02, new C5416Yt(this.A01, c36305f), A02, abstractC5510aS.A11());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C5006SD A0N(EnumC4490Jq enumC4490Jq) {
        InterfaceC4643MM c5081tq;
        InterfaceC4614Lt c4147eb;
        C5508aQ c5508aQ = (C5508aQ) this.A00.getSerializableExtra(A0S(14, 19, 51));
        C36305F c36305f = null;
        if (enumC4490Jq == EnumC4490Jq.A03) {
            c5081tq = new C5082TR();
            c4147eb = new C5416Yt(this.A01, c36305f);
        } else {
            c5081tq = new C5081TQ();
            c4147eb = new C4147EB(this.A01, c36305f);
        }
        return new C5006SD(this.A02, c5081tq, this.A03, c5508aQ, new C37026Q(this.A02), c4147eb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C37988B A0O() {
        return new C37988B(this.A02, new C5082TR(), this.A03, A00(), new C37026Q(this.A02), new C5416Yt(this.A01, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C37467K A0P() {
        return new C37467K(this.A02, new C5082TR(), this.A03, A00(), new C37026Q(this.A02), new C5416Yt(this.A01, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C37467K A0Q() {
        return new C37467K(this.A02, new C5081TQ(), this.A03, (C4196Ey) this.A00.getSerializableExtra(A0S(51, 25, 124)), new C37026Q(this.A02), new C4147EB(this.A01, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C37447H A0R() {
        return new C37447H(this.A02, this.A03, new C37026Q(this.A02), new C5416Yt(this.A01, null), (C4196Ey) this.A00.getSerializableExtra(A0S(51, 25, 124)));
    }
}
