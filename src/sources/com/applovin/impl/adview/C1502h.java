package com.applovin.impl.adview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinMediationProvider;
import org.objectweb.asm.Opcodes;

/* renamed from: com.applovin.impl.adview.h */
/* loaded from: classes.dex */
public class C1502h extends View {
    private static final int ahs = Color.rgb(66, Opcodes.I2B, 241);
    private static final int aht = Color.rgb(66, Opcodes.I2B, 241);
    private static final int ahu = Color.rgb(66, Opcodes.I2B, 241);

    /* renamed from: Ok */
    private float f5580Ok;

    /* renamed from: YX */
    private final float f5581YX;
    private Paint ahb;
    private Paint ahc;
    protected Paint ahd;
    protected Paint ahe;
    private RectF ahf;
    private int ahg;
    private int ahh;
    private int ahi;
    private int ahj;
    private int ahk;
    private float ahl;
    private int ahm;
    private String ahn;
    private String aho;
    private float ahp;
    private String ahq;
    private float ahr;
    private final float ahv;
    private final float ahw;
    private final int ahx;

    public C1502h(Context context) {
        this(context, null);
    }

    public C1502h(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C1502h(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.ahf = new RectF();
        this.ahi = 0;
        this.ahn = "";
        this.aho = "";
        this.ahq = "";
        this.f5581YX = a.m7017b(getResources(), 14.0f);
        this.ahx = (int) a.m7016a(getResources(), 100.0f);
        this.ahv = a.m7016a(getResources(), 4.0f);
        this.ahw = a.m7017b(getResources(), 18.0f);
        m7015ry();
        m7014rx();
    }

    /* renamed from: rx */
    protected void m7014rx() {
        TextPaint textPaint = new TextPaint();
        this.ahd = textPaint;
        textPaint.setColor(this.ahg);
        this.ahd.setTextSize(this.f5580Ok);
        this.ahd.setAntiAlias(true);
        TextPaint textPaint2 = new TextPaint();
        this.ahe = textPaint2;
        textPaint2.setColor(this.ahh);
        this.ahe.setTextSize(this.ahp);
        this.ahe.setAntiAlias(true);
        Paint paint = new Paint();
        this.ahb = paint;
        paint.setColor(this.ahk);
        this.ahb.setStyle(Paint.Style.STROKE);
        this.ahb.setAntiAlias(true);
        this.ahb.setStrokeWidth(this.ahl);
        Paint paint2 = new Paint();
        this.ahc = paint2;
        paint2.setColor(this.ahm);
        this.ahc.setAntiAlias(true);
    }

    /* renamed from: ry */
    protected void m7015ry() {
        this.ahk = ahs;
        this.ahg = aht;
        this.f5580Ok = this.f5581YX;
        setMax(100);
        setProgress(0);
        this.ahl = this.ahv;
        this.ahm = 0;
        this.ahp = this.ahw;
        this.ahh = ahu;
    }

    @Override // android.view.View
    public void invalidate() {
        m7014rx();
        super.invalidate();
    }

    public float getFinishedStrokeWidth() {
        return this.ahl;
    }

    public void setFinishedStrokeWidth(float f2) {
        this.ahl = f2;
        invalidate();
    }

    private float getProgressAngle() {
        return (getProgress() / this.ahj) * 360.0f;
    }

    public int getProgress() {
        return this.ahi;
    }

    public void setProgress(int i2) {
        this.ahi = i2;
        if (i2 > getMax()) {
            this.ahi %= getMax();
        }
        invalidate();
    }

    public int getMax() {
        return this.ahj;
    }

    public void setMax(int i2) {
        if (i2 > 0) {
            this.ahj = i2;
            invalidate();
        }
    }

    public float getTextSize() {
        return this.f5580Ok;
    }

    public void setTextSize(float f2) {
        this.f5580Ok = f2;
        invalidate();
    }

    public int getTextColor() {
        return this.ahg;
    }

    public void setTextColor(int i2) {
        this.ahg = i2;
        invalidate();
    }

    public int getFinishedStrokeColor() {
        return this.ahk;
    }

    public void setFinishedStrokeColor(int i2) {
        this.ahk = i2;
        invalidate();
    }

    public String getSuffixText() {
        return this.aho;
    }

    public void setSuffixText(String str) {
        this.aho = str;
        invalidate();
    }

    public String getPrefixText() {
        return this.ahn;
    }

    public void setPrefixText(String str) {
        this.ahn = str;
        invalidate();
    }

    public int getInnerBackgroundColor() {
        return this.ahm;
    }

    public void setInnerBackgroundColor(int i2) {
        this.ahm = i2;
        invalidate();
    }

    public String getInnerBottomText() {
        return this.ahq;
    }

    public void setInnerBottomText(String str) {
        this.ahq = str;
        invalidate();
    }

    public float getInnerBottomTextSize() {
        return this.ahp;
    }

    public void setInnerBottomTextSize(float f2) {
        this.ahp = f2;
        invalidate();
    }

    public int getInnerBottomTextColor() {
        return this.ahh;
    }

    public void setInnerBottomTextColor(int i2) {
        this.ahh = i2;
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        setMeasuredDimension(m7013fY(i2), m7013fY(i3));
        this.ahr = getHeight() - ((getHeight() * 3) / 4);
    }

    /* renamed from: fY */
    private int m7013fY(int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            return size;
        }
        int i3 = this.ahx;
        return mode == Integer.MIN_VALUE ? Math.min(i3, size) : i3;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f2 = this.ahl;
        this.ahf.set(f2, f2, getWidth() - f2, getHeight() - f2);
        float width = getWidth();
        float f3 = this.ahl;
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((width - f3) + f3) / 2.0f, this.ahc);
        canvas.drawArc(this.ahf, 270.0f, -getProgressAngle(), false, this.ahb);
        String str = this.ahn + this.ahi + this.aho;
        if (!TextUtils.isEmpty(str)) {
            canvas.drawText(str, (getWidth() - this.ahd.measureText(str)) / 2.0f, (getWidth() - (this.ahd.descent() + this.ahd.ascent())) / 2.0f, this.ahd);
        }
        if (TextUtils.isEmpty(getInnerBottomText())) {
            return;
        }
        this.ahe.setTextSize(this.ahp);
        canvas.drawText(getInnerBottomText(), (getWidth() - this.ahe.measureText(getInnerBottomText())) / 2.0f, (getHeight() - this.ahr) - ((this.ahd.descent() + this.ahd.ascent()) / 2.0f), this.ahe);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putInt("text_color", getTextColor());
        bundle.putFloat("text_size", getTextSize());
        bundle.putFloat("inner_bottom_text_size", getInnerBottomTextSize());
        bundle.putFloat("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putString("inner_bottom_text", getInnerBottomText());
        bundle.putInt("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putInt("finished_stroke_color", getFinishedStrokeColor());
        bundle.putInt(AppLovinMediationProvider.MAX, getMax());
        bundle.putInt(NotificationCompat.CATEGORY_PROGRESS, getProgress());
        bundle.putString("suffix", getSuffixText());
        bundle.putString("prefix", getPrefixText());
        bundle.putFloat("finished_stroke_width", getFinishedStrokeWidth());
        bundle.putInt("inner_background_color", getInnerBackgroundColor());
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.ahg = bundle.getInt("text_color");
            this.f5580Ok = bundle.getFloat("text_size");
            this.ahp = bundle.getFloat("inner_bottom_text_size");
            this.ahq = bundle.getString("inner_bottom_text");
            this.ahh = bundle.getInt("inner_bottom_text_color");
            this.ahk = bundle.getInt("finished_stroke_color");
            this.ahl = bundle.getFloat("finished_stroke_width");
            this.ahm = bundle.getInt("inner_background_color");
            m7014rx();
            setMax(bundle.getInt(AppLovinMediationProvider.MAX));
            setProgress(bundle.getInt(NotificationCompat.CATEGORY_PROGRESS));
            this.ahn = bundle.getString("prefix");
            this.aho = bundle.getString("suffix");
            super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* renamed from: com.applovin.impl.adview.h$a */
    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static float m7016a(Resources resources, float f2) {
            return (f2 * resources.getDisplayMetrics().density) + 0.5f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static float m7017b(Resources resources, float f2) {
            return f2 * resources.getDisplayMetrics().scaledDensity;
        }
    }
}
