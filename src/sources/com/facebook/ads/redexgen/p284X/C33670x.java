package com.facebook.ads.redexgen.p284X;

import android.util.AttributeSet;
import android.view.View;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.0x */
/* loaded from: assets/audience_network.dex */
public final class C33670x extends ViewOnTouchListenerC34141i implements InterfaceC4816P9 {
    public static byte[] A07;
    public static String[] A08 = {"T7MK6mm4Fzbg8PTMnM4kcHpb21LLpIaw", "PTQtUxKdjysMmbj8hCZsGKEwd1IRWqqZ", "Zw8mt4VncD", "79VYCrnrWW", "2MnAMBnkkiKtyd2cP7mHhabJycDYuMiE", "jaMauIT7sdi", "OgIH7ZaBRtH9hoDgrnw", "xZmsCngT77DU5lblEiekqTVKPqNdsast"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public InterfaceC4620Lz A04;
    public boolean A05;
    public final C3946Ab A06;

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A07, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 28);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A07 = new byte[]{-6, -7, -37, -20, -14, -16, -50, -13, -20, -7, -14, -16, -17};
    }

    static {
        A03();
    }

    public C33670x(C5371YA c5371ya) {
        super(c5371ya);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new C3946Ab(c5371ya, new C4813P6(), new C4812P5());
        A02();
    }

    public C33670x(C5371YA c5371ya, AttributeSet attributeSet) {
        super(c5371ya, attributeSet);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new C3946Ab(c5371ya, new C4813P6(), new C4812P5());
        A02();
    }

    public C33670x(C5371YA c5371ya, AttributeSet attributeSet, int i2) {
        super(c5371ya, attributeSet, i2);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new C3946Ab(c5371ya, new C4813P6(), new C4812P5());
        A02();
    }

    private int A00(int i2) {
        int i3 = this.A00 * 2;
        int measuredWidth = getMeasuredWidth();
        int spacing = getPaddingLeft();
        int i4 = (measuredWidth - spacing) - i3;
        int itemSize = getAdapter().A0D();
        int numFullItems = 0;
        int spacing2 = Integer.MAX_VALUE;
        while (spacing2 > i2) {
            numFullItems++;
            if (numFullItems >= itemSize) {
                return i2;
            }
            int spacing3 = numFullItems * i3;
            spacing2 = (int) ((i4 - spacing3) / (numFullItems + 0.333f));
        }
        return spacing2;
    }

    private void A02() {
        this.A06.A2E(0);
        setLayoutManager(this.A06);
        setSaveEnabled(false);
        setSnapDelegate(this);
        C4590LV.A0K(this);
    }

    private void A04(int i2, int i3) {
        if (i2 == this.A03 && i3 == this.A02) {
            return;
        }
        this.A03 = i2;
        if (A08[1].charAt(11) == 'q') {
            throw new RuntimeException();
        }
        A08[6] = "hNBaptvkpj";
        this.A02 = i3;
        if (this.A04 != null) {
            throw new NullPointerException(A01(0, 13, 111));
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.ViewOnTouchListenerC34141i
    public final void A23(int i2, boolean z) {
        super.A23(i2, z);
        A04(i2, 0);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4816P9
    public final int A7b(int i2) {
        int abs = Math.abs(i2);
        int scrollXAbs = ((ViewOnTouchListenerC34141i) this).A06;
        if (abs <= scrollXAbs) {
            return 0;
        }
        int i3 = this.A01;
        if (i3 == 0) {
            return 1;
        }
        int scrollXAbs2 = 1 + (abs / i3);
        return scrollXAbs2;
    }

    public int getChildSpacing() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.C4149ED, android.view.View
    public final void onMeasure(int i2, int i3) {
        int height;
        int itemSize;
        super.onMeasure(i2, i3);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.A05) {
            int i4 = (int) C4553Ku.A02;
            int verticalPadding = C4403IP.A0E(getContext());
            height = (i4 * verticalPadding) + paddingTop;
        } else {
            int verticalPadding2 = getMeasuredWidth();
            height = Math.round(verticalPadding2 / 1.91f);
        }
        int verticalPadding3 = View.MeasureSpec.getMode(i3);
        switch (verticalPadding3) {
            case Integer.MIN_VALUE:
                int verticalPadding4 = View.MeasureSpec.getSize(i3);
                height = Math.min(verticalPadding4, height);
                break;
            case 1073741824:
                height = View.MeasureSpec.getSize(i3);
                break;
        }
        int height2 = height - paddingTop;
        if (this.A05) {
            int verticalPadding5 = C4616Lv.A09;
            itemSize = Math.min(verticalPadding5, height2);
        } else {
            itemSize = A00(height2);
        }
        int height3 = getMeasuredWidth();
        int verticalPadding6 = itemSize + paddingTop;
        setMeasuredDimension(height3, verticalPadding6);
        if (!this.A05) {
            int verticalPadding7 = this.A00;
            setChildWidth((verticalPadding7 * 2) + itemSize);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.C4149ED
    public void setAdapter(AbstractC35794Q abstractC35794Q) {
        this.A06.A2L(abstractC35794Q == null ? -1 : abstractC35794Q.hashCode());
        super.setAdapter(abstractC35794Q);
    }

    public void setChildSpacing(int i2) {
        this.A00 = i2;
    }

    public void setChildWidth(int i2) {
        this.A01 = i2;
        int measuredWidth = getMeasuredWidth();
        int pageWidth = getPaddingLeft();
        int i3 = measuredWidth - pageWidth;
        int pageWidth2 = getPaddingRight();
        int i4 = i3 - pageWidth2;
        C3946Ab c3946Ab = this.A06;
        int pageWidth3 = this.A01;
        c3946Ab.A2M((i4 - pageWidth3) / 2);
        C3946Ab c3946Ab2 = this.A06;
        int pageWidth4 = this.A01;
        c3946Ab2.A2K(pageWidth4 / measuredWidth);
    }

    public void setCurrentPosition(int i2) {
        A23(i2, false);
    }

    public void setOnPageChangedListener(InterfaceC4620Lz interfaceC4620Lz) {
        this.A04 = interfaceC4620Lz;
    }

    public void setShowTextInCarousel(boolean z) {
        this.A05 = z;
    }
}
