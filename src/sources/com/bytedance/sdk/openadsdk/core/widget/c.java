package com.bytedance.sdk.openadsdk.core.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.o;

/* compiled from: TTCustomShadowBackground.java */
/* loaded from: classes2.dex */
public class c extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    private final int f7110a;

    /* renamed from: b, reason: collision with root package name */
    private final int f7111b;

    /* renamed from: c, reason: collision with root package name */
    private final int[] f7112c;

    /* renamed from: d, reason: collision with root package name */
    private final float[] f7113d;

    /* renamed from: e, reason: collision with root package name */
    private final LinearGradient f7114e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7115f;

    /* renamed from: g, reason: collision with root package name */
    private final int f7116g;

    /* renamed from: h, reason: collision with root package name */
    private final int f7117h;

    /* renamed from: i, reason: collision with root package name */
    private final int f7118i;

    /* renamed from: j, reason: collision with root package name */
    private RectF f7119j;

    /* renamed from: k, reason: collision with root package name */
    private Paint f7120k;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public c(int i2, int[] iArr, float[] fArr, int i3, LinearGradient linearGradient, int i4, int i5, int i6, int i7) {
        this.f7110a = i2;
        this.f7112c = iArr;
        this.f7113d = fArr;
        this.f7111b = i3;
        this.f7114e = linearGradient;
        this.f7115f = i4;
        this.f7116g = i5;
        this.f7117h = i6;
        this.f7118i = i7;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f7119j == null) {
            Rect bounds = getBounds();
            this.f7119j = new RectF((bounds.left + this.f7116g) - this.f7117h, (bounds.top + this.f7116g) - this.f7118i, (bounds.right - this.f7116g) - this.f7117h, (bounds.bottom - this.f7116g) - this.f7118i);
        }
        if (this.f7120k == null) {
            a();
        }
        RectF rectF = this.f7119j;
        int i2 = this.f7115f;
        canvas.drawRoundRect(rectF, i2, i2, this.f7120k);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        Paint paint = this.f7120k;
        if (paint != null) {
            paint.setAlpha(i2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.f7120k;
        if (paint != null) {
            paint.setColorFilter(colorFilter);
        }
    }

    private void a() {
        int[] iArr;
        Paint paint = new Paint();
        this.f7120k = paint;
        paint.setAntiAlias(true);
        this.f7120k.setShadowLayer(this.f7116g, this.f7117h, this.f7118i, this.f7111b);
        if (this.f7119j != null && (iArr = this.f7112c) != null && iArr.length > 1) {
            float[] fArr = this.f7113d;
            boolean z = fArr != null && fArr.length > 0 && fArr.length == iArr.length;
            Paint paint2 = this.f7120k;
            LinearGradient linearGradient = this.f7114e;
            if (linearGradient == null) {
                linearGradient = new LinearGradient(this.f7119j.left, 0.0f, this.f7119j.right, 0.0f, this.f7112c, z ? this.f7113d : null, Shader.TileMode.CLAMP);
            }
            paint2.setShader(linearGradient);
            return;
        }
        this.f7120k.setColor(this.f7110a);
    }

    public static void a(View view, a aVar) {
        if (view == null || aVar == null) {
            return;
        }
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, aVar.a());
    }

    /* compiled from: TTCustomShadowBackground.java */
    public static class a {

        /* renamed from: c, reason: collision with root package name */
        private int[] f7123c;

        /* renamed from: d, reason: collision with root package name */
        private float[] f7124d;

        /* renamed from: e, reason: collision with root package name */
        private LinearGradient f7125e;

        /* renamed from: h, reason: collision with root package name */
        private int f7128h;

        /* renamed from: i, reason: collision with root package name */
        private int f7129i;

        /* renamed from: a, reason: collision with root package name */
        private int f7121a = s.i(o.a(), "tt_ssxinmian8");

        /* renamed from: b, reason: collision with root package name */
        private int f7122b = s.i(o.a(), "tt_ssxinxian3");

        /* renamed from: f, reason: collision with root package name */
        private int f7126f = 10;

        /* renamed from: g, reason: collision with root package name */
        private int f7127g = 16;

        public a() {
            this.f7128h = 0;
            this.f7129i = 0;
            this.f7128h = 0;
            this.f7129i = 0;
        }

        public a a(int i2) {
            this.f7121a = i2;
            return this;
        }

        public a b(int i2) {
            this.f7122b = i2;
            return this;
        }

        public a a(int[] iArr) {
            this.f7123c = iArr;
            return this;
        }

        public a c(int i2) {
            this.f7126f = i2;
            return this;
        }

        public a d(int i2) {
            this.f7128h = i2;
            return this;
        }

        public a e(int i2) {
            this.f7129i = i2;
            return this;
        }

        public c a() {
            return new c(this.f7121a, this.f7123c, this.f7124d, this.f7122b, this.f7125e, this.f7126f, this.f7127g, this.f7128h, this.f7129i);
        }
    }
}
