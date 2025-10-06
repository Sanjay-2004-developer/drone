package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: assets/audience_network.dex */
public class S0 extends AbstractC04854h {
    public static byte[] A0H;
    public static String[] A0I = {"vVts3290hN8iYOphvTtUHsw8p", "g", "QXZRYfiopoOIgyOb", "uRY3EBcOhcPzIFCW", "1yhQGC5wOot73mjsntHrCCOy6H7", "ngPHprqJPXgJBcmGEhNrmzVf2B4dA5Oh", "DCeBbFrEMIUsiq6", "addqTveDrmk"};
    public OM A02;
    public C1011Qb A04;
    public List<PC> A05;
    public boolean A09;
    public final int A0A;
    public final Context A0B;
    public final ZC A0C;
    public final AbstractC04924p A0D;
    public final Set<Integer> A0G = new HashSet();
    public boolean A08 = true;
    public boolean A06 = true;
    public boolean A07 = true;
    public int A01 = -1;
    public float A00 = 0.0f;
    public final OQ A0F = new S3(this);
    public OO A03 = new S2(this);
    public final OP A0E = new S1(this);

    public static String A05(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0H, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 126);
        }
        return new String(copyOfRange);
    }

    public static void A08() {
        A0H = new byte[]{-26, -6, -7, -12, 4, -11, -15, -26, -2, 4, -22, -13, -26, -25, -15, -22, -23, 4, -11, -26, -9, -26, -14, 7, 17, 29, 4, 7, 16, 17, 18, 29, 20, 7, 2, 3, 13, 29, 14, -1, 16, -1, 11, -5, -12, -15, -6, -14, -22, 4, -15, -22, -5, -22, -15, 4, -11, -26, -9, -26, -14};
    }

    static {
        A08();
    }

    public S0(C2O c2o, int i2, List<PC> list, C1011Qb c1011Qb, Bundle bundle) {
        this.A0C = c2o.getLayoutManager();
        this.A0A = i2;
        this.A05 = list;
        this.A04 = c1011Qb;
        this.A0D = new ZB(c2o.getContext());
        this.A0B = c2o.getContext();
        c2o.A1k(this);
        A0D(bundle);
    }

    private AbstractC1072Sk A03(int i2, int i3) {
        return A04(i2, i3, true);
    }

    private AbstractC1072Sk A04(int i2, int i3, boolean z) {
        AbstractC1072Sk abstractC1072Sk = null;
        while (i2 <= i3) {
            AbstractC1072Sk abstractC1072Sk2 = (AbstractC1072Sk) this.A0C.A1q(i2);
            if (abstractC1072Sk2 == null || abstractC1072Sk2.A16()) {
                return null;
            }
            boolean A0b = A0b(abstractC1072Sk2);
            int i4 = A0I[2].length();
            if (i4 != 16) {
                throw new RuntimeException();
            }
            A0I[0] = "";
            if (abstractC1072Sk == null && abstractC1072Sk2.A17() && A0b && !this.A0G.contains(Integer.valueOf(i2)) && (!z || A0I(abstractC1072Sk2, this.A0A))) {
                abstractC1072Sk = abstractC1072Sk2;
            }
            if (abstractC1072Sk2.A17() && !A0b) {
                A0C(i2, false);
            }
            i2++;
        }
        return abstractC1072Sk;
    }

    private void A06() {
        if (!this.A07) {
            return;
        }
        int lastVisibleItem = this.A0C.A28();
        int firstVisibleItem = this.A0C.A29();
        AbstractC1072Sk A03 = A03(lastVisibleItem, firstVisibleItem);
        if (A03 != null) {
            A03.A14();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        int A27 = this.A0C.A27();
        if (A27 != -1) {
            int curPos = this.A05.size();
            if (A27 < curPos - 1) {
                int curPos2 = A27 + 1;
                A0V(curPos2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09(int i2) {
        AbstractC1072Sk A04 = A04(i2 + 1, this.A0C.A29(), false);
        if (A04 != null) {
            A04.A14();
            A0V(((Integer) A04.getTag(-1593835536)).intValue());
        }
    }

    private void A0A(int i2, int i3) {
        while (i2 <= i3) {
            A0T(i2);
            i2++;
        }
    }

    private final void A0B(int i2, int i3) {
        A0S(i2);
        A0S(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C(int i2, boolean z) {
        if (z) {
            this.A0G.add(Integer.valueOf(i2));
        } else {
            this.A0G.remove(Integer.valueOf(i2));
        }
    }

    private void A0D(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.A00 = bundle.getFloat(A05(43, 18, 39), 0.0f);
        this.A07 = bundle.getBoolean(A05(0, 23, 39), true);
        this.A08 = bundle.getBoolean(A05(23, 20, 64), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0H() {
        return IP.A2H(this.A0B) || this.A0A == 1;
    }

    public static boolean A0I(AbstractC0953Nv abstractC0953Nv, int i2) {
        int allowedAreaMaxX;
        int furthestX;
        if (i2 != 2) {
            allowedAreaMaxX = (int) (((abstractC0953Nv.getWidth() + C0874Ku.A03.widthPixels) * 1.3f) / 2.0f);
        } else {
            int i3 = C0874Ku.A03.widthPixels;
            if (A0I[5].charAt(29) != '5') {
                throw new RuntimeException();
            }
            A0I[0] = "Sny8hSa0LYjBAej7q";
            allowedAreaMaxX = i3 - 1;
        }
        if (i2 == 2) {
            furthestX = 1;
        } else {
            int i4 = C0874Ku.A03.widthPixels;
            int allowedAreaMinX = abstractC0953Nv.getWidth();
            furthestX = (int) (((i4 - allowedAreaMinX) * 0.7f) / 2.0f);
        }
        float x = abstractC0953Nv.getX();
        int allowedAreaMinX2 = abstractC0953Nv.getWidth();
        return ((int) (x + ((float) allowedAreaMinX2))) <= allowedAreaMaxX && abstractC0953Nv.getX() >= ((float) furthestX);
    }

    private boolean A0J(AbstractC1072Sk abstractC1072Sk) {
        if (!this.A08 || !abstractC1072Sk.A17()) {
            return false;
        }
        this.A08 = false;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04854h
    public void A0L(ED ed, int i2) {
        super.A0L(ed, i2);
        if (i2 == 0) {
            this.A09 = true;
            A06();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04854h
    public void A0M(ED ed, int i2, int i3) {
        super.A0M(ed, i2, i3);
        this.A09 = false;
        if (this.A06) {
            this.A09 = true;
            A06();
            this.A06 = false;
        }
        int lastVisibleItem = this.A0C.A28();
        int firstVisibleItem = this.A0C.A29();
        A0B(lastVisibleItem, firstVisibleItem);
        A0A(lastVisibleItem, firstVisibleItem);
        A0W(lastVisibleItem, firstVisibleItem, i2);
    }

    public final OO A0N() {
        return this.A03;
    }

    public final OP A0O() {
        return this.A0E;
    }

    public final OQ A0P() {
        return this.A0F;
    }

    public final void A0Q() {
        this.A01 = -1;
        int i2 = this.A0C.A29();
        for (int A28 = this.A0C.A28(); A28 <= i2 && A28 >= 0; A28++) {
            AbstractC1072Sk abstractC1072Sk = (AbstractC1072Sk) this.A0C.A1q(A28);
            if (abstractC1072Sk != null && abstractC1072Sk.A16()) {
                this.A01 = A28;
                abstractC1072Sk.A13();
                return;
            }
        }
    }

    public final void A0R() {
        AbstractC1072Sk abstractC1072Sk = (AbstractC1072Sk) this.A0C.A1q(this.A01);
        if (abstractC1072Sk != null && this.A01 >= 0) {
            abstractC1072Sk.A14();
        }
    }

    public final void A0S(int i2) {
        AbstractC1072Sk abstractC1072Sk = (AbstractC1072Sk) this.A0C.A1q(i2);
        if (abstractC1072Sk == null || A0b(abstractC1072Sk)) {
            return;
        }
        String[] strArr = A0I;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        A0I[0] = "Vxamqv9qm4zlsVVB8";
        A0a(abstractC1072Sk, false);
    }

    public final void A0T(int i2) {
        List<PC> list;
        AbstractC1072Sk abstractC1072Sk = (AbstractC1072Sk) this.A0C.A1q(i2);
        if (abstractC1072Sk == null) {
            return;
        }
        if (A0b(abstractC1072Sk)) {
            A0a(abstractC1072Sk, true);
        }
        if (A0J(abstractC1072Sk) && (list = this.A05) != null) {
            this.A0F.setVolume(list.get(((Integer) abstractC1072Sk.getTag(-1593835536)).intValue()).A03().A0D().A09() ? 0.0f : 1.0f);
        }
    }

    public final void A0U(int i2) {
        A0A(i2, i2);
    }

    public final void A0V(int i2) {
        this.A0D.A0A(i2);
        this.A0C.A1L(this.A0D);
    }

    public final void A0W(int i2, int i3, int i4) {
        if (!A0H() || this.A02 == null) {
            return;
        }
        int recomputeFrom = this.A0C.A27();
        if (recomputeFrom == -1) {
            recomputeFrom = i4 < 0 ? i2 : i3;
        }
        this.A02.AG4(recomputeFrom);
    }

    public final void A0X(Bundle bundle) {
        bundle.putFloat(A05(43, 18, 39), this.A00);
        bundle.putBoolean(A05(0, 23, 39), this.A07);
        bundle.putBoolean(A05(23, 20, 64), this.A08);
    }

    public void A0Y(View view, boolean z) {
        view.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void A0Z(OM om) {
        this.A02 = om;
    }

    public void A0a(AbstractC1072Sk abstractC1072Sk, boolean z) {
        if (A0H()) {
            A0Y(abstractC1072Sk, z);
        }
        if (z) {
            return;
        }
        boolean A16 = abstractC1072Sk.A16();
        String[] strArr = A0I;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        A0I[2] = "slnyAJQBNPORwedJ";
        if (A16) {
            abstractC1072Sk.A13();
        }
    }

    public boolean A0b(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return ((float) rect.width()) / ((float) view.getWidth()) >= 0.15f;
    }
}
