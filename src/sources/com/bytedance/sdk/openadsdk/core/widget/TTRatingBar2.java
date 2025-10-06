package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public class TTRatingBar2 extends PAGFrameLayout {

    /* renamed from: f */
    private static int f12294f = -1;

    /* renamed from: g */
    private static int f12295g;

    /* renamed from: h */
    private static int f12296h;

    /* renamed from: i */
    private static int f12297i;

    /* renamed from: a */
    private float f12298a;

    /* renamed from: b */
    private float f12299b;

    /* renamed from: c */
    private Drawable f12300c;

    /* renamed from: d */
    private Drawable f12301d;

    /* renamed from: e */
    private double f12302e;

    /* renamed from: j */
    private LinearLayout f12303j;

    /* renamed from: k */
    private LinearLayout f12304k;

    public TTRatingBar2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m17432a();
    }

    public TTRatingBar2(Context context) {
        super(context);
        m17432a();
    }

    /* renamed from: a */
    private void m17432a() {
        Context context = getContext();
        this.f12303j = new LinearLayout(context);
        this.f12304k = new LinearLayout(context);
        this.f12303j.setOrientation(0);
        this.f12303j.setGravity(GravityCompat.START);
        this.f12304k.setOrientation(0);
        this.f12304k.setGravity(GravityCompat.START);
        if (f12294f < 0) {
            int m18348a = (int) C3165ad.m18348a(context, 1.0f, false);
            f12294f = m18348a;
            f12296h = m18348a;
            f12297i = (int) C3165ad.m18348a(context, 3.0f, false);
        }
        this.f12300c = C2535s.m13528c(context, "tt_star_thick");
        this.f12301d = C2535s.m13528c(context, "tt_star");
    }

    public Drawable getStarEmptyDrawable() {
        return this.f12300c;
    }

    public Drawable getStarFillDrawable() {
        return this.f12301d;
    }

    /* renamed from: a */
    public void m17433a(double d2, int i2, int i3) {
        float f2 = i3;
        this.f12298a = (int) C3165ad.m18348a(getContext(), f2, false);
        this.f12299b = (int) C3165ad.m18348a(getContext(), f2, false);
        this.f12302e = d2;
        this.f12303j.removeAllViews();
        this.f12304k.removeAllViews();
        removeAllViews();
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setColorFilter(i2);
            starImageView.setImageDrawable(getStarFillDrawable());
            this.f12304k.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageDrawable(getStarEmptyDrawable());
            this.f12303j.addView(starImageView2);
        }
        addView(this.f12303j);
        addView(this.f12304k);
        requestLayout();
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int) this.f12298a, (int) this.f12299b));
        imageView.setPadding(f12294f, f12295g, f12296h, f12297i);
        return imageView;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.f12303j.measure(i2, i3);
        double d2 = this.f12302e;
        float f2 = this.f12298a;
        int i4 = f12294f;
        this.f12304k.measure(View.MeasureSpec.makeMeasureSpec((int) ((((int) d2) * f2) + i4 + ((f2 - (i4 + f12296h)) * (d2 - ((int) d2)))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f12303j.getMeasuredHeight(), 1073741824));
    }
}
