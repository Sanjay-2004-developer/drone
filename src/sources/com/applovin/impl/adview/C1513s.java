package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.applovin.impl.adview.AbstractC1504j;

/* renamed from: com.applovin.impl.adview.s */
/* loaded from: classes.dex */
public final class C1513s extends AbstractC1504j {
    private static final Paint ahY = new Paint(1);
    private static final Paint ahZ = new Paint(1);

    public C1513s(Context context) {
        super(context);
        ahY.setARGB(80, 0, 0, 0);
        Paint paint = ahZ;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
    }

    protected float getCrossOffset() {
        return this.ahA * 8.0f;
    }

    protected float getStrokeWidth() {
        return this.ahA * 2.0f;
    }

    protected float getCenter() {
        return getSize() / 2.0f;
    }

    @Override // com.applovin.impl.adview.AbstractC1504j
    /* renamed from: fZ */
    public void mo7022fZ(int i2) {
        setViewScale(i2 / 30.0f);
    }

    @Override // com.applovin.impl.adview.AbstractC1504j
    public AbstractC1504j.a getStyle() {
        return AbstractC1504j.a.WHITE_ON_TRANSPARENT;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float center = getCenter();
        canvas.drawCircle(center, center, center, ahY);
        float crossOffset = getCrossOffset();
        float size = getSize() - crossOffset;
        Paint paint = ahZ;
        paint.setStrokeWidth(getStrokeWidth());
        canvas.drawLine(crossOffset, crossOffset, size, size, paint);
        canvas.drawLine(crossOffset, size, size, crossOffset, paint);
    }
}
