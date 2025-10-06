package com.mbridge.msdk.video.dynview.p407g;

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
/* renamed from: com.mbridge.msdk.video.dynview.g.a */
/* loaded from: classes4.dex */
public final class C8284a extends ShapeDrawable {

    /* renamed from: a */
    private int f23409a;

    /* renamed from: b */
    private float f23410b;

    /* renamed from: c */
    private float f23411c;

    /* renamed from: d */
    private int f23412d;

    /* renamed from: e */
    private int f23413e;

    /* renamed from: f */
    private Bitmap f23414f;

    /* renamed from: g */
    private Bitmap f23415g;

    /* renamed from: h */
    private boolean f23416h;

    /* renamed from: i */
    private Paint f23417i;

    /* renamed from: j */
    private Matrix f23418j;

    /* compiled from: BackgroundDrawable.java */
    /* renamed from: com.mbridge.msdk.video.dynview.g.a$b */
    public interface b {
        /* renamed from: a */
        b mo28209a(Bitmap bitmap);

        /* renamed from: a */
        b mo28210a(boolean z);

        /* renamed from: b */
        b mo28212b(float f2);

        /* renamed from: b */
        b mo28213b(Bitmap bitmap);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    private C8284a(a aVar) {
        super(aVar.f23419a);
        this.f23416h = false;
        this.f23414f = aVar.f23420b;
        this.f23415g = aVar.f23421c;
        this.f23416h = aVar.f23422d;
        this.f23409a = aVar.f23423e;
        this.f23412d = aVar.f23424f;
        this.f23413e = aVar.f23425g;
        this.f23410b = aVar.f23426h;
        this.f23411c = aVar.f23427i;
        Paint paint = new Paint();
        this.f23417i = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f23417i.setAntiAlias(true);
        this.f23418j = new Matrix();
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f23409a == 1) {
            float f2 = this.f23411c / 2.0f;
            Path path = new Path();
            path.moveTo(0.0f, 0.0f);
            path.lineTo(0.0f, (this.f23412d + f2) - this.f23413e);
            path.lineTo(this.f23410b, (f2 - this.f23412d) - this.f23413e);
            path.lineTo(this.f23410b, 0.0f);
            if (this.f23416h) {
                try {
                    m28196a(canvas, path);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } else {
                Bitmap bitmap = this.f23414f;
                if (bitmap != null && !bitmap.isRecycled()) {
                    try {
                        m28197a(canvas, path, this.f23414f);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            }
            Path path2 = new Path();
            path2.moveTo(0.0f, this.f23412d + f2 + this.f23413e);
            path2.lineTo(0.0f, this.f23411c);
            path2.lineTo(this.f23410b, this.f23411c);
            path2.lineTo(this.f23410b, (f2 - this.f23412d) + this.f23413e);
            if (this.f23416h) {
                try {
                    m28196a(canvas, path2);
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            }
            Bitmap bitmap2 = this.f23415g;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                return;
            }
            try {
                m28197a(canvas, path2, this.f23415g);
                return;
            } catch (Exception e5) {
                e5.printStackTrace();
                return;
            }
        }
        float f3 = this.f23410b / 2.0f;
        Path path3 = new Path();
        path3.moveTo(0.0f, 0.0f);
        path3.lineTo(0.0f, this.f23411c);
        path3.lineTo((f3 - this.f23412d) - this.f23413e, this.f23411c);
        path3.lineTo((this.f23412d + f3) - this.f23413e, 0.0f);
        if (this.f23416h) {
            try {
                m28196a(canvas, path3);
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        } else {
            Bitmap bitmap3 = this.f23414f;
            if (bitmap3 != null && !bitmap3.isRecycled()) {
                try {
                    m28197a(canvas, path3, this.f23414f);
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            }
        }
        Path path4 = new Path();
        path4.moveTo(this.f23412d + f3 + this.f23413e, 0.0f);
        path4.lineTo(this.f23410b, 0.0f);
        path4.lineTo(this.f23410b, this.f23411c);
        path4.lineTo((f3 - this.f23412d) + this.f23413e, this.f23411c);
        if (this.f23416h) {
            try {
                m28196a(canvas, path4);
                return;
            } catch (Exception e8) {
                e8.printStackTrace();
                return;
            }
        }
        Bitmap bitmap4 = this.f23415g;
        if (bitmap4 == null || bitmap4.isRecycled()) {
            return;
        }
        try {
            m28197a(canvas, path4, this.f23415g);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m28197a(Canvas canvas, Path path, Bitmap bitmap) {
        if (canvas == null || path == null || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        if (bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
            float max = Math.max(this.f23410b / bitmap.getWidth(), this.f23411c / bitmap.getHeight());
            if (this.f23418j == null) {
                this.f23418j = new Matrix();
            }
            this.f23418j.reset();
            this.f23418j.preScale(max, max);
        }
        BitmapShader bitmapShader = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        bitmapShader.setLocalMatrix(this.f23418j);
        this.f23417i.setShader(bitmapShader);
        canvas.drawPath(path, this.f23417i);
    }

    /* renamed from: a */
    private void m28196a(Canvas canvas, Path path) {
        this.f23417i.setColor(Color.parseColor("#40EAEAEA"));
        canvas.drawPath(path, this.f23417i);
    }

    /* renamed from: a */
    public static a m28195a() {
        return new a();
    }

    /* compiled from: BackgroundDrawable.java */
    /* renamed from: com.mbridge.msdk.video.dynview.g.a$a */
    public static class a implements b {

        /* renamed from: a */
        private RectShape f23419a;

        /* renamed from: b */
        private Bitmap f23420b;

        /* renamed from: c */
        private Bitmap f23421c;

        /* renamed from: d */
        private boolean f23422d;

        /* renamed from: e */
        private int f23423e;

        /* renamed from: f */
        private int f23424f;

        /* renamed from: g */
        private int f23425g;

        /* renamed from: h */
        private float f23426h;

        /* renamed from: i */
        private float f23427i;

        private a() {
            this.f23424f = 100;
            this.f23425g = 10;
            this.f23419a = new RectShape();
        }

        @Override // com.mbridge.msdk.video.dynview.p407g.C8284a.b
        /* renamed from: a */
        public final b mo28209a(Bitmap bitmap) {
            this.f23420b = bitmap;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.p407g.C8284a.b
        /* renamed from: b */
        public final b mo28213b(Bitmap bitmap) {
            this.f23421c = bitmap;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.p407g.C8284a.b
        /* renamed from: a */
        public final b mo28210a(boolean z) {
            this.f23422d = z;
            return this;
        }

        /* renamed from: a */
        public final b m28208a(int i2) {
            this.f23423e = i2;
            return this;
        }

        /* renamed from: a */
        public final b m28207a(float f2) {
            this.f23426h = f2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.p407g.C8284a.b
        /* renamed from: b */
        public final b mo28212b(float f2) {
            this.f23427i = f2;
            return this;
        }

        /* renamed from: a */
        public final C8284a m28211a() {
            return new C8284a(this);
        }
    }
}
