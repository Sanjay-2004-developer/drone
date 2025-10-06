package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* renamed from: com.facebook.ads.redexgen.X.4d */
/* loaded from: assets/audience_network.dex */
public class C35924d extends ViewGroup.MarginLayoutParams {
    public AbstractC36094u A00;
    public boolean A01;
    public boolean A02;
    public final Rect A03;

    public C35924d(int i2, int i3) {
        super(i2, i3);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C35924d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C35924d(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C35924d(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C35924d(C35924d c35924d) {
        super((ViewGroup.LayoutParams) c35924d);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public final int A00() {
        return this.A00.A0I();
    }

    public final boolean A01() {
        return this.A00.A0f();
    }

    public final boolean A02() {
        return this.A00.A0c();
    }

    public final boolean A03() {
        return this.A00.A0b();
    }
}
