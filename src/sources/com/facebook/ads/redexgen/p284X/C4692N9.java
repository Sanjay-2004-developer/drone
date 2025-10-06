package com.facebook.ads.redexgen.p284X;

import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.N9 */
/* loaded from: assets/audience_network.dex */
public final class C4692N9 extends RelativeLayout {
    public static InterfaceC4614Lt A05;
    public static byte[] A06;
    public static String[] A07 = {"CT308ms2RTF49ixw7iITcI5DvAIGWMXZ", "UVauKq3DlAHpB1vMyeeSD4Us6AaVXCYd", "G3Ivv2DNtSsvdOlvNnw6jHI40eb4uyYL", "qur6nZLrhU9XJET37yOODnXWYcrj37IJ", "OCLfHPrXkMpm02uq88EYR3Uw1JpI2kE3", "KopKmjllEHptdGx3", "mL4xXMXopKoNgp", "1VwEGJcTQNgN7iTbFc9O"};
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public AbstractC5419Yw A00;
    public C5371YA A01;
    public C33490e A02;
    public C5072TH A03;
    public C4726Nh A04;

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
        int i2 = (int) (C4553Ku.A02 * 8.0f);
        A09 = i2;
        A08 = i2 * 10;
        A0A = (int) (C4553Ku.A02 * 15.0f);
        A05 = new C5071TG();
    }

    public C4692N9(C5371YA c5371ya) {
        super(c5371ya);
        this.A01 = c5371ya;
        C33490e c33490e = new C33490e(c5371ya);
        this.A02 = c33490e;
        C4590LV.A0K(c33490e);
        C4150EE c4150ee = new C4150EE();
        this.A00 = c4150ee;
        c4150ee.A0G(this.A02);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(this.A02, layoutParams);
    }

    private ArrayList<C4819PC> A01(AbstractC5510aS abstractC5510aS) {
        if (abstractC5510aS == null) {
            return new ArrayList<>();
        }
        List<C33831D> A13 = abstractC5510aS.A13();
        ArrayList<C4819PC> arrayList = new ArrayList<>(A13.size());
        for (int i2 = 0; i2 < A13.size(); i2++) {
            arrayList.add(new C4819PC(i2, A13.size(), A13.get(i2)));
        }
        return arrayList;
    }

    public final void A04() {
        this.A02.setAdapter(null);
    }

    public final void A05(C5135UJ c5135uj, int i2) {
        ArrayList<C4819PC> A01 = A01(c5135uj.A0z());
        this.A02.setCardsInfo(A01);
        C5072TH c5072th = new C5072TH(this.A01, A01, c5135uj.A0z(), this.A01.A01().A09(), c5135uj, A05, c5135uj.A0z().A11(), this.A02.getCarouselCardBehaviorHelper(), null);
        this.A03 = c5072th;
        this.A02.setAdapter(c5072th);
        this.A03.A0F(i2 - A08, 16, 0);
        this.A03.A06();
        setupDotsLayout(c5135uj, A01);
    }

    public final void A06(C4906Qb c4906Qb) {
        C5072TH c5072th = this.A03;
        if (c5072th != null) {
            c5072th.A0G(c4906Qb);
        } else {
            this.A01.A07().A9M(A00(51, 7, 29), C37847x.A1u, new C37857y(A00(0, 51, 45)));
        }
        this.A02.A23(c4906Qb);
    }

    public static InterfaceC4614Lt getDummyListener() {
        return A05;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        C5072TH c5072th;
        if (z && (c5072th = this.A03) != null) {
            c5072th.A0F((i4 - i2) - A08, 16, 0);
        }
        super.onLayout(z, i2, i3, i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpLayoutForCardAtIndex(int i2) {
        C4726Nh c4726Nh = this.A04;
        if (c4726Nh != null) {
            c4726Nh.A00(i2);
        }
    }

    private void setupDotsLayout(C5135UJ c5135uj, ArrayList<C4819PC> arrayList) {
        this.A02.getCarouselCardBehaviorHelper().A0Z(new C5070TF(this));
        C4726Nh c4726Nh = new C4726Nh(this.A01, c5135uj.A0z().A0u().A01(), arrayList.size());
        this.A04 = c4726Nh;
        C4590LV.A0K(c4726Nh);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, this.A02.getId());
        layoutParams.setMargins(0, A0A, 0, 0);
        addView(this.A04, layoutParams);
    }
}
