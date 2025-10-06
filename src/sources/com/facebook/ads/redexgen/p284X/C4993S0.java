package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.facebook.ads.redexgen.X.S0 */
/* loaded from: assets/audience_network.dex */
public class C4993S0 extends AbstractC35964h {
    public static byte[] A0H;
    public static String[] A0I = {"vVts3290hN8iYOphvTtUHsw8p", "g", "QXZRYfiopoOIgyOb", "uRY3EBcOhcPzIFCW", "1yhQGC5wOot73mjsntHrCCOy6H7", "ngPHprqJPXgJBcmGEhNrmzVf2B4dA5Oh", "DCeBbFrEMIUsiq6", "addqTveDrmk"};
    public InterfaceC4767OM A02;
    public C4906Qb A04;
    public List<C4819PC> A05;
    public boolean A09;
    public final int A0A;
    public final Context A0B;
    public final C5434ZC A0C;
    public final AbstractC36044p A0D;
    public final Set<Integer> A0G = new HashSet();
    public boolean A08 = true;
    public boolean A06 = true;
    public boolean A07 = true;
    public int A01 = -1;
    public float A00 = 0.0f;
    public final InterfaceC4771OQ A0F = new C4996S3(this);
    public InterfaceC4769OO A03 = new C4995S2(this);
    public final InterfaceC4770OP A0E = new C4994S1(this);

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

    public C4993S0(C34562O c34562o, int i2, List<C4819PC> list, C4906Qb c4906Qb, Bundle bundle) {
        this.A0C = c34562o.getLayoutManager();
        this.A0A = i2;
        this.A05 = list;
        this.A04 = c4906Qb;
        this.A0D = new C5433ZB(c34562o.getContext());
        this.A0B = c34562o.getContext();
        c34562o.A1k(this);
        A0D(bundle);
    }

    private AbstractC5039Sk A03(int i2, int i3) {
        return A04(i2, i3, true);
    }

    private AbstractC5039Sk A04(int i2, int i3, boolean z) {
        AbstractC5039Sk abstractC5039Sk = null;
        while (i2 <= i3) {
            AbstractC5039Sk abstractC5039Sk2 = (AbstractC5039Sk) this.A0C.A1q(i2);
            if (abstractC5039Sk2 == null || abstractC5039Sk2.A16()) {
                return null;
            }
            boolean A0b = A0b(abstractC5039Sk2);
            int i4 = A0I[2].length();
            if (i4 != 16) {
                throw new RuntimeException();
            }
            A0I[0] = "";
            if (abstractC5039Sk == null && abstractC5039Sk2.A17() && A0b && !this.A0G.contains(Integer.valueOf(i2)) && (!z || A0I(abstractC5039Sk2, this.A0A))) {
                abstractC5039Sk = abstractC5039Sk2;
            }
            if (abstractC5039Sk2.A17() && !A0b) {
                A0C(i2, false);
            }
            i2++;
        }
        return abstractC5039Sk;
    }

    private void A06() {
        if (!this.A07) {
            return;
        }
        int lastVisibleItem = this.A0C.A28();
        int firstVisibleItem = this.A0C.A29();
        AbstractC5039Sk A03 = A03(lastVisibleItem, firstVisibleItem);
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
        AbstractC5039Sk A04 = A04(i2 + 1, this.A0C.A29(), false);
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
        return C4403IP.A2H(this.A0B) || this.A0A == 1;
    }

    public static boolean A0I(AbstractC4740Nv abstractC4740Nv, int i2) {
        int allowedAreaMaxX;
        int furthestX;
        if (i2 != 2) {
            allowedAreaMaxX = (int) (((abstractC4740Nv.getWidth() + C4553Ku.A03.widthPixels) * 1.3f) / 2.0f);
        } else {
            int i3 = C4553Ku.A03.widthPixels;
            if (A0I[5].charAt(29) != '5') {
                throw new RuntimeException();
            }
            A0I[0] = "Sny8hSa0LYjBAej7q";
            allowedAreaMaxX = i3 - 1;
        }
        if (i2 == 2) {
            furthestX = 1;
        } else {
            int i4 = C4553Ku.A03.widthPixels;
            int allowedAreaMinX = abstractC4740Nv.getWidth();
            furthestX = (int) (((i4 - allowedAreaMinX) * 0.7f) / 2.0f);
        }
        float x = abstractC4740Nv.getX();
        int allowedAreaMinX2 = abstractC4740Nv.getWidth();
        return ((int) (x + ((float) allowedAreaMinX2))) <= allowedAreaMaxX && abstractC4740Nv.getX() >= ((float) furthestX);
    }

    private boolean A0J(AbstractC5039Sk abstractC5039Sk) {
        if (!this.A08 || !abstractC5039Sk.A17()) {
            return false;
        }
        this.A08 = false;
        return true;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35964h
    public void A0L(C4149ED c4149ed, int i2) {
        super.A0L(c4149ed, i2);
        if (i2 == 0) {
            this.A09 = true;
            A06();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35964h
    public void A0M(C4149ED c4149ed, int i2, int i3) {
        super.A0M(c4149ed, i2, i3);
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

    public final InterfaceC4769OO A0N() {
        return this.A03;
    }

    public final InterfaceC4770OP A0O() {
        return this.A0E;
    }

    public final InterfaceC4771OQ A0P() {
        return this.A0F;
    }

    public final void A0Q() {
        this.A01 = -1;
        int i2 = this.A0C.A29();
        for (int A28 = this.A0C.A28(); A28 <= i2 && A28 >= 0; A28++) {
            AbstractC5039Sk abstractC5039Sk = (AbstractC5039Sk) this.A0C.A1q(A28);
            if (abstractC5039Sk != null && abstractC5039Sk.A16()) {
                this.A01 = A28;
                abstractC5039Sk.A13();
                return;
            }
        }
    }

    public final void A0R() {
        AbstractC5039Sk abstractC5039Sk = (AbstractC5039Sk) this.A0C.A1q(this.A01);
        if (abstractC5039Sk != null && this.A01 >= 0) {
            abstractC5039Sk.A14();
        }
    }

    public final void A0S(int i2) {
        AbstractC5039Sk abstractC5039Sk = (AbstractC5039Sk) this.A0C.A1q(i2);
        if (abstractC5039Sk == null || A0b(abstractC5039Sk)) {
            return;
        }
        String[] strArr = A0I;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        A0I[0] = "Vxamqv9qm4zlsVVB8";
        A0a(abstractC5039Sk, false);
    }

    public final void A0T(int i2) {
        List<C4819PC> list;
        AbstractC5039Sk abstractC5039Sk = (AbstractC5039Sk) this.A0C.A1q(i2);
        if (abstractC5039Sk == null) {
            return;
        }
        if (A0b(abstractC5039Sk)) {
            A0a(abstractC5039Sk, true);
        }
        if (A0J(abstractC5039Sk) && (list = this.A05) != null) {
            this.A0F.setVolume(list.get(((Integer) abstractC5039Sk.getTag(-1593835536)).intValue()).A03().A0D().A09() ? 0.0f : 1.0f);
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

    public final void A0Z(InterfaceC4767OM interfaceC4767OM) {
        this.A02 = interfaceC4767OM;
    }

    public void A0a(AbstractC5039Sk abstractC5039Sk, boolean z) {
        if (A0H()) {
            A0Y(abstractC5039Sk, z);
        }
        if (z) {
            return;
        }
        boolean A16 = abstractC5039Sk.A16();
        String[] strArr = A0I;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        A0I[2] = "slnyAJQBNPORwedJ";
        if (A16) {
            abstractC5039Sk.A13();
        }
    }

    public boolean A0b(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return ((float) rect.width()) / ((float) view.getWidth()) >= 0.15f;
    }
}
