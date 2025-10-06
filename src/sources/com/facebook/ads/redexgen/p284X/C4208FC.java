package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdError;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.FC */
/* loaded from: assets/audience_network.dex */
public class C4208FC extends AbstractC5495aD {
    public static String[] A04 = {"9yCAU6vHH5iW2uzgCW6HgdGPEZSQZZfL", "J47", "6rlZoFx9Uu0Bsrona1cKRXumzm4YYBbS", "bhq", "umQrlUDl61wUXIIBom7yT3QugrS", "j4Wkewb2uBFqLUCHLR63rcK9C", "eNU4QeIs11d2vjS0Im22LGZCKxJhHCKO", "6j5HGQ5u8FmBkqYMwiejF76PKOqfr1XC"};
    public final /* synthetic */ C4206FA A00;
    public final /* synthetic */ AbstractC5514aW A01;
    public final /* synthetic */ C4196Ey A02;
    public final /* synthetic */ boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4208FC(C4206FA c4206fa, boolean z, boolean z2, C4196Ey c4196Ey, AbstractC5514aW abstractC5514aW) {
        super(z);
        this.A00 = c4206fa;
        this.A03 = z2;
        this.A02 = c4196Ey;
        this.A01 = abstractC5514aW;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5495aD
    public final void A00() {
        InterfaceC337515 interfaceC337515;
        interfaceC337515 = this.A00.A01;
        interfaceC337515.ACq(this.A01, AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5495aD
    public final void A01(boolean z) {
        C5371YA c5371ya;
        AtomicBoolean atomicBoolean;
        InterfaceC337515 interfaceC337515;
        C5371YA c5371ya2;
        c5371ya = this.A00.A04;
        if (!C4403IP.A1S(c5371ya) || !this.A03) {
            atomicBoolean = this.A00.A0C;
            if (A04[4].length() == 16) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[1] = "NG7";
            strArr[3] = "cbl";
            atomicBoolean.set(true);
            interfaceC337515 = this.A00.A01;
            interfaceC337515.ACn(this.A01);
            return;
        }
        C4206FA c4206fa = this.A00;
        c5371ya2 = c4206fa.A04;
        c4206fa.A06 = C4789Oi.A01(c5371ya2, this.A02, 0, new C5521ad(this));
    }
}
