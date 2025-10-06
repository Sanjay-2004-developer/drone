package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Yx */
/* loaded from: assets/audience_network.dex */
public class C5420Yx extends AbstractC35964h {
    public static String[] A02 = {"mAEXsU", "ynqBxBOImfiaim2rOjt4gNln3IJjMmAs", "wywpOwDcOClPwSqhh8hqnS4LzA6xmBGs", "SzqLf2", "g6", "3b", "2rYsw0AU9P5CKqqKD8yWz2y811Q4TNqs", "g7NtZwf9Cfcv4ky8xJWe0WMsxKKUH5F1"};
    public boolean A00 = false;
    public final /* synthetic */ AbstractC5419Yw A01;

    public C5420Yx(AbstractC5419Yw abstractC5419Yw) {
        this.A01 = abstractC5419Yw;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35964h
    public final void A0L(C4149ED c4149ed, int i2) {
        super.A0L(c4149ed, i2);
        if (i2 == 0 && this.A00) {
            this.A00 = false;
            this.A01.A0F();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35964h
    public final void A0M(C4149ED c4149ed, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return;
        }
        String[] strArr = A02;
        if (strArr[5].length() == strArr[3].length()) {
            throw new RuntimeException();
        }
        A02[1] = "WMOmT1QQvzwg3wEMb9eL1K1wBJkCMN2D";
        this.A00 = true;
    }
}
