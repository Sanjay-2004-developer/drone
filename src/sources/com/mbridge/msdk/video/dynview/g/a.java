package com.mbridge.msdk.video.dynview.g;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;

/* compiled from: BackgroundDrawable.java */
/* loaded from: classes4.dex */
public final class a extends ShapeDrawable {

    /* renamed from: a, reason: collision with root package name */
    private int f16087a;

    /* renamed from: b, reason: collision with root package name */
    private float f16088b;

    /* renamed from: c, reason: collision with root package name */
    private float f16089c;

    /* renamed from: d, reason: collision with root package name */
    private int f16090d;

    /* renamed from: e, reason: collision with root package name */
    private int f16091e;

    /* renamed from: f, reason: collision with root package name */
    private Bitmap f16092f;

    /* renamed from: g, reason: collision with root package name */
    private Bitmap f16093g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f16094h;

    /* renamed from: i, reason: collision with root package name */
    private Paint f16095i;

    /* renamed from: j, reason: collision with root package name */
    private Matrix f16096j;

    /* compiled from: BackgroundDrawable.java */
    public interface b {
        b a(Bitmap bitmap);

        b a(boolean z);

        b b(float f2);

        b b(Bitmap bitmap);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    private a(C0299a c0299a) {
        super(c0299a.f16097a);
        this.f16094h = false;
        this.f16092f = c0299a.f16098b;
        this.f16093g = c0299a.f16099c;
        this.f16094h = c0299a.f16100d;
        this.f16087a = c0299a.f16101e;
        this.f16090d = c0299a.f16102f;
        this.f16091e = c0299a.f16103g;
        this.f16088b = c0299a.f16104h;
        this.f16089c = c0299a.f16105i;
        Paint paint = new Paint();
        this.f16095i = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f16095i.setAntiAlias(true);
        this.f16096j = new Matrix();
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f16087a == 1) {
            float f2 = this.f16089c / 2.0f;
            Path path = new Path();
            path.moveTo(0.0f, 0.0f);
            path.lineTo(0.0f, (this.f16090d + f2) - this.f16091e);
            path.lineTo(this.f16088b, (f2 - this.f16090d) - this.f16091e);
            path.lineTo(this.f16088b, 0.0f);
            if (this.f16094h) {
                try {
                    a(canvas, path);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } else {
                Bitmap bitmap = this.f16092f;
                if (bitmap != null && !bitmap.isRecycled()) {
                    try {
                        a(canvas, path, this.f16092f);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            }
            Path path2 = new Path();
            path2.moveTo(0.0f, this.f16090d + f2 + this.f16091e);
            path2.lineTo(0.0f, this.f16089c);
            path2.lineTo(this.f16088b, this.f16089c);
            path2.lineTo(this.f16088b, (f2 - this.f16090d) + this.f16091e);
            if (this.f16094h) {
                try {
                    a(canvas, path2);
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            }
            Bitmap bitmap2 = this.f16093g;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                return;
            }
            try {
                a(canvas, path2, this.f16093g);
                return;
            } catch (Exception e5) {
                e5.printStackTrace();
                return;
            }
        }
        float f3 = this.f16088b / 2.0f;
        Path path3 = new Path();
        path3.moveTo(0.0f, 0.0f);
        path3.lineTo(0.0f, this.f16089c);
        path3.lineTo((f3 - this.f16090d) - this.f16091e, this.f16089c);
        path3.lineTo((this.f16090d + f3) - this.f16091e, 0.0f);
        if (this.f16094h) {
            try {
                a(canvas, path3);
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        } else {
            Bitmap bitmap3 = this.f16092f;
            if (bitmap3 != null && !bitmap3.isRecycled()) {
                try {
                    a(canvas, path3, this.f16092f);
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            }
        }
        Path path4 = new Path();
        path4.moveTo(this.f16090d + f3 + this.f16091e, 0.0f);
        path4.lineTo(this.f16088b, 0.0f);
        path4.lineTo(this.f16088b, this.f16089c);
        path4.lineTo((f3 - this.f16090d) + this.f16091e, this.f16089c);
        if (this.f16094h) {
            try {
                a(canvas, path4);
                return;
            } catch (Exception e8) {
                e8.printStackTrace();
                return;
            }
        }
        Bitmap bitmap4 = this.f16093g;
        if (bitmap4 == null || bitmap4.isRecycled()) {
            return;
        }
        try {
            a(canvas, path4, this.f16093g);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    private void a(Canvas canvas, Path path, Bitmap bitmap) {
        if (canvas == null || path == null || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        if (bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
            float max = Math.max(this.f16088b / bitmap.getWidth(), this.f16089c / bitmap.getHeight());
            if (this.f16096j == null) {
                this.f16096j = new Matrix();
            }
            this.f16096j.reset();
            this.f16096j.preScale(max, max);
        }
        BitmapShader bitmapShader = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        bitmapShader.setLocalMatrix(this.f16096j);
        this.f16095i.setShader(bitmapShader);
        canvas.drawPath(path, this.f16095i);
    }

    private void a(Canvas canvas, Path path) {
        this.f16095i.setColor(Color.parseColor("#40EAEAEA"));
        canvas.drawPath(path, this.f16095i);
    }

    public static C0299a a() {
        return new C0299a();
    }

    /* compiled from: BackgroundDrawable.java */
    /* renamed from: com.mbridge.msdk.video.dynview.g.a$a, reason: collision with other inner class name */
    public static class C0299a implements b {

        /* renamed from: a, reason: collision with root package name */
        private RectShape f16097a;

        /* renamed from: b, reason: collision with root package name */
        private Bitmap f16098b;

        /* renamed from: c, reason: collision with root package name */
        private Bitmap f16099c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f16100d;

        /* renamed from: e, reason: collision with root package name */
        private int f16101e;

        /* renamed from: f, reason: collision with root package name */
        private int f16102f;

        /* renamed from: g, reason: collision with root package name */
        private int f16103g;

        /* renamed from: h, reason: collision with root package name */
        private float f16104h;

        /* renamed from: i, reason: collision with root package name */
        private float f16105i;

        private C0299a() {
            this.f16102f = 100;
            this.f16103g = 10;
            this.f16097a = new RectShape();
        }

        @Override // com.mbridge.msdk.video.dynview.g.a.b
        public final b a(Bitmap bitmap) {
            this.f16098b = bitmap;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.g.a.b
        public final b b(Bitmap bitmap) {
            this.f16099c = bitmap;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.g.a.b
        public final b a(boolean z) {
            this.f16100d = z;
            return this;
        }

        public final b a(int i2) {
            this.f16101e = i2;
            return this;
        }

        public final b a(float f2) {
            this.f16104h = f2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.g.a.b
        public final b b(float f2) {
            this.f16105i = f2;
            return this;
        }

        public final a a() {
            return new a(this);
        }
    }
}
