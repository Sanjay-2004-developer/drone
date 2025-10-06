package com.facebook.ads.redexgen.p284X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* renamed from: com.facebook.ads.redexgen.X.NI */
/* loaded from: assets/audience_network.dex */
public final class C4701NI extends FrameLayout {
    public int A00;
    public int A01;
    public final ImageView A02;
    public final ImageView A03;

    public C4701NI(C5371YA c5371ya) {
        super(c5371ya);
        this.A03 = new ImageView(c5371ya);
        this.A02 = new ImageView(c5371ya);
        A00();
    }

    public C4701NI(C5371YA c5371ya, AttributeSet attributeSet) {
        super(c5371ya, attributeSet);
        this.A03 = new ImageView(c5371ya, attributeSet);
        this.A02 = new ImageView(c5371ya, attributeSet);
        A00();
    }

    public C4701NI(C5371YA c5371ya, AttributeSet attributeSet, int i2) {
        super(c5371ya, attributeSet, i2);
        this.A03 = new ImageView(c5371ya, attributeSet, i2);
        this.A02 = new ImageView(c5371ya, attributeSet, i2);
        A00();
    }

    public C4701NI(C5371YA c5371ya, AttributeSet attributeSet, int i2, int i3) {
        super(c5371ya, attributeSet, i2, i3);
        this.A03 = new ImageView(c5371ya, attributeSet, i2, i3);
        this.A02 = new ImageView(c5371ya, attributeSet, i2, i3);
        A00();
    }

    private void A00() {
        addView(this.A02, new FrameLayout.LayoutParams(-1, -1));
        addView(this.A03, new FrameLayout.LayoutParams(-2, -2));
        EnumC4558Kz.A04(this.A03, EnumC4558Kz.A0A);
        setId(C4590LV.A00());
    }

    public ImageView getBodyImageView() {
        return this.A03;
    }

    public int getImageHeight() {
        return this.A00;
    }

    public int getImageWidth() {
        return this.A01;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        int i7 = this.A01;
        if (i7 <= 0 || (i6 = this.A00) <= 0) {
            super.onLayout(z, i2, i3, i4, i5);
            return;
        }
        int i8 = i4 - i2;
        int i9 = i5 - i3;
        float min = Math.min(i8 / i7, i9 / i6);
        int i10 = (int) (this.A01 * min);
        int blurBorderViewWidth = (int) (this.A00 * min);
        this.A02.layout(i2, i3, i4, i5);
        int expectedImageWidth = (i8 / 2) + i2;
        int i11 = (i9 / 2) + i3;
        this.A03.layout(expectedImageWidth - (i10 / 2), i11 - (blurBorderViewWidth / 2), (i10 / 2) + expectedImageWidth, i11 + (blurBorderViewWidth / 2));
        this.A02.setVisibility(0);
    }

    public void setImage(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap2 != null) {
            C4590LV.A0S(this.A02, new BitmapDrawable(getContext().getResources(), bitmap2));
        } else {
            C4590LV.A0M(this.A02, 0);
        }
        if (bitmap != null) {
            this.A01 = bitmap.getWidth();
            this.A00 = bitmap.getHeight();
            this.A03.setImageBitmap(Bitmap.createBitmap(bitmap));
            return;
        }
        this.A03.setImageDrawable(null);
    }
}
