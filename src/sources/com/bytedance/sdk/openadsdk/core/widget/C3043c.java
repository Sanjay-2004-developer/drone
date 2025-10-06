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
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.C2985o;

/* compiled from: TTCustomShadowBackground.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.widget.c */
/* loaded from: classes2.dex */
public class C3043c extends Drawable {

    /* renamed from: a */
    private final int f12365a;

    /* renamed from: b */
    private final int f12366b;

    /* renamed from: c */
    private final int[] f12367c;

    /* renamed from: d */
    private final float[] f12368d;

    /* renamed from: e */
    private final LinearGradient f12369e;

    /* renamed from: f */
    private final int f12370f;

    /* renamed from: g */
    private final int f12371g;

    /* renamed from: h */
    private final int f12372h;

    /* renamed from: i */
    private final int f12373i;

    /* renamed from: j */
    private RectF f12374j;

    /* renamed from: k */
    private Paint f12375k;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public C3043c(int i2, int[] iArr, float[] fArr, int i3, LinearGradient linearGradient, int i4, int i5, int i6, int i7) {
        this.f12365a = i2;
        this.f12367c = iArr;
        this.f12368d = fArr;
        this.f12366b = i3;
        this.f12369e = linearGradient;
        this.f12370f = i4;
        this.f12371g = i5;
        this.f12372h = i6;
        this.f12373i = i7;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f12374j == null) {
            Rect bounds = getBounds();
            this.f12374j = new RectF((bounds.left + this.f12371g) - this.f12372h, (bounds.top + this.f12371g) - this.f12373i, (bounds.right - this.f12371g) - this.f12372h, (bounds.bottom - this.f12371g) - this.f12373i);
        }
        if (this.f12375k == null) {
            m17466a();
        }
        RectF rectF = this.f12374j;
        int i2 = this.f12370f;
        canvas.drawRoundRect(rectF, i2, i2, this.f12375k);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        Paint paint = this.f12375k;
        if (paint != null) {
            paint.setAlpha(i2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.f12375k;
        if (paint != null) {
            paint.setColorFilter(colorFilter);
        }
    }

    /* renamed from: a */
    private void m17466a() {
        int[] iArr;
        Paint paint = new Paint();
        this.f12375k = paint;
        paint.setAntiAlias(true);
        this.f12375k.setShadowLayer(this.f12371g, this.f12372h, this.f12373i, this.f12366b);
        if (this.f12374j != null && (iArr = this.f12367c) != null && iArr.length > 1) {
            float[] fArr = this.f12368d;
            boolean z = fArr != null && fArr.length > 0 && fArr.length == iArr.length;
            Paint paint2 = this.f12375k;
            LinearGradient linearGradient = this.f12369e;
            if (linearGradient == null) {
                linearGradient = new LinearGradient(this.f12374j.left, 0.0f, this.f12374j.right, 0.0f, this.f12367c, z ? this.f12368d : null, Shader.TileMode.CLAMP);
            }
            paint2.setShader(linearGradient);
            return;
        }
        this.f12375k.setColor(this.f12365a);
    }

    /* renamed from: a */
    public static void m17467a(View view, a aVar) {
        if (view == null || aVar == null) {
            return;
        }
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, aVar.m17470a());
    }

    /* compiled from: TTCustomShadowBackground.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.c$a */
    public static class a {

        /* renamed from: c */
        private int[] f12378c;

        /* renamed from: d */
        private float[] f12379d;

        /* renamed from: e */
        private LinearGradient f12380e;

        /* renamed from: h */
        private int f12383h;

        /* renamed from: i */
        private int f12384i;

        /* renamed from: a */
        private int f12376a = C2535s.m13534i(C2985o.m16723a(), "tt_ssxinmian8");

        /* renamed from: b */
        private int f12377b = C2535s.m13534i(C2985o.m16723a(), "tt_ssxinxian3");

        /* renamed from: f */
        private int f12381f = 10;

        /* renamed from: g */
        private int f12382g = 16;

        public a() {
            this.f12383h = 0;
            this.f12384i = 0;
            this.f12383h = 0;
            this.f12384i = 0;
        }

        /* renamed from: a */
        public a m17468a(int i2) {
            this.f12376a = i2;
            return this;
        }

        /* renamed from: b */
        public a m17471b(int i2) {
            this.f12377b = i2;
            return this;
        }

        /* renamed from: a */
        public a m17469a(int[] iArr) {
            this.f12378c = iArr;
            return this;
        }

        /* renamed from: c */
        public a m17472c(int i2) {
            this.f12381f = i2;
            return this;
        }

        /* renamed from: d */
        public a m17473d(int i2) {
            this.f12383h = i2;
            return this;
        }

        /* renamed from: e */
        public a m17474e(int i2) {
            this.f12384i = i2;
            return this;
        }

        /* renamed from: a */
        public C3043c m17470a() {
            return new C3043c(this.f12376a, this.f12378c, this.f12379d, this.f12377b, this.f12380e, this.f12381f, this.f12382g, this.f12383h, this.f12384i);
        }
    }
}
