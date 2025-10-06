package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.C2218j;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class TTRatingBar2 extends FrameLayout {

    /* renamed from: i */
    private static final int f7856i = (C2218j.m12045b("", 0.0f, true)[1] / 2) + 1;

    /* renamed from: j */
    private static final int f7857j = (C2218j.m12045b("", 0.0f, true)[1] / 2) + 3;

    /* renamed from: a */
    LinearLayout f7858a;

    /* renamed from: b */
    LinearLayout f7859b;

    /* renamed from: c */
    private float f7860c;

    /* renamed from: d */
    private float f7861d;

    /* renamed from: e */
    private Drawable f7862e;

    /* renamed from: f */
    private Drawable f7863f;

    /* renamed from: g */
    private double f7864g;

    /* renamed from: h */
    private float f7865h;

    public TTRatingBar2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7858a = new LinearLayout(getContext());
        this.f7859b = new LinearLayout(getContext());
        this.f7858a.setOrientation(0);
        this.f7858a.setGravity(GravityCompat.START);
        this.f7859b.setOrientation(0);
        this.f7859b.setGravity(GravityCompat.START);
        this.f7862e = C2535s.m13528c(context, "tt_star_thick");
        this.f7863f = C2535s.m13528c(context, "tt_star");
    }

    public Drawable getStarEmptyDrawable() {
        return this.f7862e;
    }

    public Drawable getStarFillDrawable() {
        return this.f7863f;
    }

    /* renamed from: a */
    public void m12266a(double d2, int i2, int i3, int i4) {
        float f2 = i3;
        this.f7860c = (int) C2170e.m11563c(getContext(), f2);
        this.f7861d = (int) C2170e.m11563c(getContext(), f2);
        this.f7864g = d2;
        this.f7865h = i4;
        removeAllViews();
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setColorFilter(i2, PorterDuff.Mode.SRC_IN);
            starImageView.setImageDrawable(getStarFillDrawable());
            this.f7859b.addView(starImageView);
        }
        for (int i6 = 0; i6 < 5; i6++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageDrawable(getStarEmptyDrawable());
            this.f7858a.addView(starImageView2);
        }
        addView(this.f7858a);
        addView(this.f7859b);
        requestLayout();
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int) this.f7860c, (int) this.f7861d));
        imageView.setPadding(1, f7856i, 1, f7857j);
        return imageView;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.f7858a.measure(i2, i3);
        double d2 = this.f7864g;
        float f2 = this.f7860c;
        this.f7859b.measure(View.MeasureSpec.makeMeasureSpec((int) ((((int) d2) * f2) + 1.0f + ((f2 - 2.0f) * (d2 - ((int) d2)))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f7858a.getMeasuredHeight(), 1073741824));
        if (this.f7865h > 0.0f) {
            this.f7858a.setPadding(0, ((int) (r7.getMeasuredHeight() - this.f7865h)) / 2, 0, 0);
            this.f7859b.setPadding(0, ((int) (this.f7858a.getMeasuredHeight() - this.f7865h)) / 2, 0, 0);
        }
    }
}
