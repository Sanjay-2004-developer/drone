package com.facebook.ads.redexgen.p284X;

import android.view.View;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.Pg */
/* loaded from: assets/audience_network.dex */
public final class C4849Pg extends RelativeLayout {
    public static String[] A03 = {"Z7YDROQZDOzGgLZ6JRzm0VB6SZj4zDor", "PEDxZ1hmcJv2HtokqPZuboN03zqPqfuu", "ZN3aiXgGzfL", "UoQOzdqMFdmvRVk6jZTbQbhJ01APWmUd", "BWydKlRDXGFiivyHlYlBLR13h8bygoZy", "calSGpe10AH6YV6oPZJsWkhcYoOFDSm8", "CqyCvSup05V", "6oqVw1T1HmkJfSZKyFG8rr7XXeYSScI0"};
    public C37176j A00;
    public WeakReference<InterfaceC4848Pf> A01;
    public final InterfaceC4901QW A02;

    /* JADX WARN: Multi-variable type inference failed */
    public C4849Pg(C5371YA c5371ya, InterfaceC4901QW interfaceC4901QW) {
        super(c5371ya);
        this.A02 = interfaceC4901QW;
        C4590LV.A0J((View) interfaceC4901QW);
        addView(interfaceC4901QW.getView(), new RelativeLayout.LayoutParams(-1, -1));
    }

    public final void A00(AbstractC4840PX abstractC4840PX) {
        addView(abstractC4840PX, new RelativeLayout.LayoutParams(-1, -1));
        this.A00 = (C37176j) abstractC4840PX;
    }

    public final void A01(AbstractC4840PX abstractC4840PX) {
        C4590LV.A0J(abstractC4840PX);
        this.A00 = null;
    }

    public final boolean A02() {
        return this.A02.A8S();
    }

    public int getCurrentPosition() {
        return this.A02.getCurrentPosition();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        ((View) this.A02).layout(0, 0, getWidth(), getHeight());
        C37176j c37176j = this.A00;
        if (c37176j != null) {
            c37176j.layout(0, 0, getWidth(), getHeight());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00a4, code lost:
    
        if (r6 > r5) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a6, code lost:
    
        r4 = (r0 * r8) / r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00aa, code lost:
    
        if (r6 > r5) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e0, code lost:
    
        if (r5 == Integer.MIN_VALUE) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e2, code lost:
    
        if (r0 <= r6) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e4, code lost:
    
        r0 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e7, code lost:
    
        if (r5 == Integer.MIN_VALUE) goto L43;
     */
    @Override // android.widget.RelativeLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r12, int r13) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C4849Pg.onMeasure(int, int):void");
    }

    public void setViewImplInflationListener(InterfaceC4848Pf interfaceC4848Pf) {
        this.A01 = new WeakReference<>(interfaceC4848Pf);
    }
}
