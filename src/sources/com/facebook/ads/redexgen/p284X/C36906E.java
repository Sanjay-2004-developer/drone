package com.facebook.ads.redexgen.p284X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;

/* renamed from: com.facebook.ads.redexgen.X.6E */
/* loaded from: assets/audience_network.dex */
public final class C36906E extends AbstractC4840PX {
    public final Paint A00;
    public final C5371YA A01;
    public final C4427In A02;
    public final AbstractC4782Ob A03;
    public final AbstractC4651MU A04;
    public final AbstractC4639MI A05;
    public final C4873Q4 A06;

    public C36906E(C5371YA c5371ya, boolean z, C4427In c4427In) {
        super(c5371ya);
        this.A04 = new AbstractC4651MU() { // from class: com.facebook.ads.redexgen.X.6Y
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373372 c373372) {
                C4873Q4 c4873q4;
                c4873q4 = C36906E.this.A06;
                c4873q4.setChecked(true);
            }
        };
        this.A05 = new AbstractC4639MI() { // from class: com.facebook.ads.redexgen.X.6X
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4640MJ c4640mj) {
                C4873Q4 c4873q4;
                c4873q4 = C36906E.this.A06;
                c4873q4.setChecked(false);
            }
        };
        this.A03 = new AbstractC4782Ob() { // from class: com.facebook.ads.redexgen.X.6K
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373575 c373575) {
                C4873Q4 c4873q4;
                c4873q4 = C36906E.this.A06;
                c4873q4.setChecked(true);
            }
        };
        this.A02 = c4427In;
        this.A01 = c5371ya;
        C4873Q4 c4873q4 = new C4873Q4(c5371ya, z);
        this.A06 = c4873q4;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (displayMetrics.density * 23.76d), (int) (displayMetrics.density * 23.76d));
        layoutParams.addRule(13);
        c4873q4.setLayoutParams(layoutParams);
        c4873q4.setChecked(true);
        c4873q4.setClickable(false);
        Paint paint = new Paint();
        this.A00 = paint;
        paint.setStyle(Paint.Style.FILL);
        if (z) {
            paint.setColor(-1728053248);
        } else {
            paint.setColor(-1);
            paint.setAlpha(204);
        }
        C4590LV.A0M(this, 0);
        addView(c4873q4);
        setGravity(17);
        RelativeLayout.LayoutParams layout = new RelativeLayout.LayoutParams((int) (displayMetrics.density * 72.0d), (int) (displayMetrics.density * 72.0d));
        layout.addRule(13);
        setLayoutParams(layout);
        C4590LV.A0G(1004, this);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4840PX
    public final void A07() {
        super.A07();
        if (getVideoView() != null) {
            getVideoView().getEventBus().A03(this.A04, this.A05, this.A03);
        }
        View.OnClickListener clickListener = new ViewOnClickListenerC4870Q1(this);
        setOnClickListener(clickListener);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4840PX
    public final void A08() {
        setOnClickListener(null);
        if (getVideoView() != null) {
            getVideoView().getEventBus().A04(this.A03, this.A05, this.A04);
        }
        super.A08();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = getHeight();
        int width2 = getPaddingTop();
        int i2 = height - width2;
        int width3 = getPaddingBottom();
        int height2 = i2 - width3;
        int width4 = Math.min(width, height2);
        int centerY = width4 / 2;
        int height3 = width4 / 2;
        int width5 = getPaddingLeft();
        float f2 = width5 + centerY;
        int width6 = getPaddingTop();
        canvas.drawCircle(f2, width6 + height3, centerY, this.A00);
        super.onDraw(canvas);
    }
}
