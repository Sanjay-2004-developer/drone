package com.facebook.ads.redexgen.p284X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;

/* renamed from: com.facebook.ads.redexgen.X.PA */
/* loaded from: assets/audience_network.dex */
public final class C4817PA extends RelativeLayout {
    public final Paint A00;
    public final RectF A01;

    public C4817PA(C5371YA c5371ya, String str) {
        super(c5371ya);
        float f2 = c5371ya.getResources().getDisplayMetrics().density;
        TextView textView = new TextView(c5371ya);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        textView.setTextSize(16.0f);
        textView.setText(str);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        setGravity(17);
        float density = 6.0f * f2;
        int i2 = (int) density;
        textView.setPadding(i2, i2, i2, i2);
        addView(textView);
        Paint paint = new Paint();
        this.A00 = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        this.A01 = new RectF();
        C4590LV.A0M(this, 0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f2 = getContext().getResources().getDisplayMetrics().density;
        this.A01.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(this.A01, f2 * 10.0f, 10.0f * f2, this.A00);
        super.onDraw(canvas);
    }
}
