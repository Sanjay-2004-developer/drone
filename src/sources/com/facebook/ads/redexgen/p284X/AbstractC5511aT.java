package com.facebook.ads.redexgen.p284X;

import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.aT */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC5511aT extends AbstractC35794Q<C5099Tj> {
    public static final int A05 = (int) (C4553Ku.A02 * 4.0f);
    public InterfaceC337818 A00;
    public final List<C5135UJ> A01;
    public final int A02;
    public final C5371YA A03;
    public final AbstractC4905Qa A04 = new C5513aV(this);

    public AbstractC5511aT(C33670x c33670x, List<C5135UJ> list, C5371YA c5371ya) {
        this.A03 = c5371ya;
        this.A02 = c33670x.getChildSpacing();
        this.A01 = list;
    }

    private ViewGroup.MarginLayoutParams A02(int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        int i3 = this.A02;
        if (i2 == 0) {
            i3 *= 2;
        }
        marginLayoutParams.setMargins(i3, 0, i2 >= this.A01.size() + (-1) ? this.A02 * 2 : this.A02, 0);
        return marginLayoutParams;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    public final int A0D() {
        return this.A01.size();
    }

    public final void A0F(ImageView imageView, int i2) {
        C5135UJ c5135uj = this.A01.get(i2);
        C4444J4 adCoverImage = c5135uj.getAdCoverImage();
        if (adCoverImage != null) {
            AsyncTaskC5063T8 A04 = new AsyncTaskC5063T8(imageView, this.A03).A04();
            A04.A06(new C5512aU(this, i2, c5135uj));
            A04.A07(adCoverImage.getUrl());
        }
    }

    public final void A0G(InterfaceC337818 interfaceC337818) {
        this.A00 = interfaceC337818;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    /* renamed from: A0H, reason: merged with bridge method [inline-methods] */
    public void A0E(C5099Tj c5099Tj, int i2) {
        c5099Tj.A0l().setLayoutParams(A02(i2));
    }
}
