package com.facebook.ads.redexgen.X;

import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class N9 extends RelativeLayout {
    public static InterfaceC0899Lt A05;
    public static byte[] A06;
    public static String[] A07 = {"CT308ms2RTF49ixw7iITcI5DvAIGWMXZ", "UVauKq3DlAHpB1vMyeeSD4Us6AaVXCYd", "G3Ivv2DNtSsvdOlvNnw6jHI40eb4uyYL", "qur6nZLrhU9XJET37yOODnXWYcrj37IJ", "OCLfHPrXkMpm02uq88EYR3Uw1JpI2kE3", "KopKmjllEHptdGx3", "mL4xXMXopKoNgp", "1VwEGJcTQNgN7iTbFc9O"};
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public AbstractC1236Yw A00;
    public YA A01;
    public C03810e A02;
    public TH A03;
    public C0939Nh A04;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A06, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = copyOfRange.length;
            if (A07[6].length() == 9) {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[2] = "hwjeWCnyrgrPOyFOaJyYR4Ki88uO9bQs";
            strArr[0] = "4m7NTkn57B9pIqsgccGzW0RoTzQfESBy";
            if (i5 >= length) {
                return new String(copyOfRange);
            }
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 119);
            i5++;
        }
    }

    public static void A02() {
        A06 = new byte[]{-25, 5, 22, 19, 25, 23, 9, 16, -60, -14, 5, 24, 13, 26, 9, -60, 26, 13, 9, 27, -60, 5, 8, 9, 20, 24, 9, 22, -60, 13, 23, 18, -53, 24, -60, 7, 22, 9, 5, 24, 9, 8, -60, 20, 22, 19, 20, 9, 22, 16, 29, -5, -7, 2, -7, 6, -3, -9};
    }

    static {
        A02();
        int i2 = (int) (C0874Ku.A02 * 8.0f);
        A09 = i2;
        A08 = i2 * 10;
        A0A = (int) (C0874Ku.A02 * 15.0f);
        A05 = new TG();
    }

    public N9(YA ya) {
        super(ya);
        this.A01 = ya;
        C03810e c03810e = new C03810e(ya);
        this.A02 = c03810e;
        LV.A0K(c03810e);
        EE ee = new EE();
        this.A00 = ee;
        ee.A0G(this.A02);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(this.A02, layoutParams);
    }

    private ArrayList<PC> A01(AbstractC1292aS abstractC1292aS) {
        if (abstractC1292aS == null) {
            return new ArrayList<>();
        }
        List<C1D> A13 = abstractC1292aS.A13();
        ArrayList<PC> arrayList = new ArrayList<>(A13.size());
        for (int i2 = 0; i2 < A13.size(); i2++) {
            arrayList.add(new PC(i2, A13.size(), A13.get(i2)));
        }
        return arrayList;
    }

    public final void A04() {
        this.A02.setAdapter(null);
    }

    public final void A05(UJ uj, int i2) {
        ArrayList<PC> A01 = A01(uj.A0z());
        this.A02.setCardsInfo(A01);
        TH th = new TH(this.A01, A01, uj.A0z(), this.A01.A01().A09(), uj, A05, uj.A0z().A11(), this.A02.getCarouselCardBehaviorHelper(), null);
        this.A03 = th;
        this.A02.setAdapter(th);
        this.A03.A0F(i2 - A08, 16, 0);
        this.A03.A06();
        setupDotsLayout(uj, A01);
    }

    public final void A06(C1011Qb c1011Qb) {
        TH th = this.A03;
        if (th != null) {
            th.A0G(c1011Qb);
        } else {
            this.A01.A07().A9M(A00(51, 7, 29), C05677x.A1u, new C05687y(A00(0, 51, 45)));
        }
        this.A02.A23(c1011Qb);
    }

    public static InterfaceC0899Lt getDummyListener() {
        return A05;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        TH th;
        if (z && (th = this.A03) != null) {
            th.A0F((i4 - i2) - A08, 16, 0);
        }
        super.onLayout(z, i2, i3, i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpLayoutForCardAtIndex(int i2) {
        C0939Nh c0939Nh = this.A04;
        if (c0939Nh != null) {
            c0939Nh.A00(i2);
        }
    }

    private void setupDotsLayout(UJ uj, ArrayList<PC> arrayList) {
        this.A02.getCarouselCardBehaviorHelper().A0Z(new TF(this));
        C0939Nh c0939Nh = new C0939Nh(this.A01, uj.A0z().A0u().A01(), arrayList.size());
        this.A04 = c0939Nh;
        LV.A0K(c0939Nh);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, this.A02.getId());
        layoutParams.setMargins(0, A0A, 0, 0);
        addView(this.A04, layoutParams);
    }
}
