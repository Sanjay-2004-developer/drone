package com.facebook.ads.redexgen.p284X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.SW */
/* loaded from: assets/audience_network.dex */
public class C5025SW extends AbstractC4694NB {
    public static byte[] A01;
    public final /* synthetic */ C4788Oh A00;

    static {
        A04();
    }

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 114);
        }
        return new String(copyOfRange);
    }

    public static void A04() {
        A01 = new byte[]{5, 24, 15, 0, 12, 8, 2, 62, 18, 5, 10, 62, 13, 0, 24, 4, 19, 62, 2, 14, 15, 21, 4, 15, 21, 62, 9, 4, 8, 6, 9, 21, 12, 17, 6, 9, 5, 1, 11, 55, 27, 12, 3, 55, 4, 9, 17, 13, 26, 55, 11, 7, 6, 28, 13, 6, 28, 55, 31, 1, 12, 28, 0};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int dynamicWebViewWidth = getDynamicWebViewWidth();
        int dynamicWebViewHeight = getDynamicWebViewHeight();
        if (dynamicWebViewWidth <= 0 || dynamicWebViewHeight <= 0) {
            super.onMeasure(i2, i3);
            return;
        }
        float f2 = dynamicWebViewWidth / dynamicWebViewHeight;
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        boolean z = mode != 1073741824;
        boolean z2 = mode2 != 1073741824;
        int i4 = getResources().getDisplayMetrics().widthPixels;
        int i5 = getResources().getDisplayMetrics().heightPixels;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            i5 = Integer.MAX_VALUE;
            i4 = viewGroup.getWidth() != 0 ? viewGroup.getWidth() : Integer.MAX_VALUE;
            if (viewGroup.getHeight() != 0) {
                i5 = viewGroup.getHeight();
            }
        }
        int A012 = A01(dynamicWebViewWidth, i4, i2);
        int A013 = A01(dynamicWebViewHeight, i5, i3);
        if ((z2 || z) && Math.abs((A012 / A013) - f2) > 1.0E-7d) {
            boolean z3 = false;
            if (z2) {
                A013 = (int) (A012 / f2);
                z3 = true;
            }
            if (!z3 && z) {
                A012 = (int) (A013 * f2);
            }
        }
        setMeasuredDimension(A012, A013);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5025SW(C4788Oh c4788Oh, C5371YA c5371ya) {
        super(c5371ya);
        this.A00 = c4788Oh;
        getSettings().setAllowFileAccess(true);
        setBackgroundColor(0);
    }

    private int A01(int i2, int i3, int i4) {
        int specMode = View.MeasureSpec.getMode(i4);
        int result = View.MeasureSpec.getSize(i4);
        switch (specMode) {
            case Integer.MIN_VALUE:
                return Math.min(Math.min(i2, result), i3);
            case 0:
                return Math.min(i2, i3);
            case 1073741824:
                return result;
            default:
                return i2;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4694NB
    public final WebChromeClient A0D() {
        return new C4783Oc(this.A00);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4694NB
    public final WebViewClient A0E() {
        return new C4784Od(this.A00);
    }

    private int getDynamicWebViewHeight() {
        AbstractC5510aS abstractC5510aS;
        abstractC5510aS = this.A00.A09;
        return abstractC5510aS.A0U().optInt(A03(0, 32, 19));
    }

    private int getDynamicWebViewWidth() {
        AbstractC5510aS abstractC5510aS;
        abstractC5510aS = this.A00.A09;
        return abstractC5510aS.A0U().optInt(A03(32, 31, 26));
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC4777OW interfaceC4777OW;
        InterfaceC4777OW interfaceC4777OW2;
        interfaceC4777OW = this.A00.A02;
        if (interfaceC4777OW != null) {
            interfaceC4777OW2 = this.A00.A02;
            interfaceC4777OW2.ADB(this, motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }
}
