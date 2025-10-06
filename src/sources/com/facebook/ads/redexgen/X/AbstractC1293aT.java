package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.aT, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC1293aT extends C4Q<C1096Tj> {
    public static final int A05 = (int) (C0874Ku.A02 * 4.0f);
    public AnonymousClass18 A00;
    public final List<UJ> A01;
    public final int A02;
    public final YA A03;
    public final AbstractC1010Qa A04 = new C1295aV(this);

    public AbstractC1293aT(C03990x c03990x, List<UJ> list, YA ya) {
        this.A03 = ya;
        this.A02 = c03990x.getChildSpacing();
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

    @Override // com.facebook.ads.redexgen.X.C4Q
    public final int A0D() {
        return this.A01.size();
    }

    public final void A0F(ImageView imageView, int i2) {
        UJ uj = this.A01.get(i2);
        J4 adCoverImage = uj.getAdCoverImage();
        if (adCoverImage != null) {
            T8 A04 = new T8(imageView, this.A03).A04();
            A04.A06(new C1294aU(this, i2, uj));
            A04.A07(adCoverImage.getUrl());
        }
    }

    public final void A0G(AnonymousClass18 anonymousClass18) {
        this.A00 = anonymousClass18;
    }

    @Override // com.facebook.ads.redexgen.X.C4Q
    /* renamed from: A0H, reason: merged with bridge method [inline-methods] */
    public void A0E(C1096Tj c1096Tj, int i2) {
        c1096Tj.A0l().setLayoutParams(A02(i2));
    }
}
