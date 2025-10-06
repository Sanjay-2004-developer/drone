package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.view.View;
import com.bytedance.sdk.component.utils.C2535s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class FlowLightView extends View {

    /* renamed from: a */
    Rect f7741a;

    /* renamed from: b */
    Rect f7742b;

    /* renamed from: c */
    private int f7743c;

    /* renamed from: d */
    private int f7744d;

    /* renamed from: e */
    private int f7745e;

    /* renamed from: f */
    private int f7746f;

    /* renamed from: g */
    private int f7747g;

    /* renamed from: h */
    private int f7748h;

    /* renamed from: i */
    private int[] f7749i;

    /* renamed from: j */
    private Bitmap f7750j;

    /* renamed from: k */
    private Paint f7751k;

    /* renamed from: l */
    private Xfermode f7752l;

    /* renamed from: m */
    private PorterDuff.Mode f7753m;

    /* renamed from: n */
    private LinearGradient f7754n;

    /* renamed from: o */
    private final List<C2286a> f7755o;

    public FlowLightView(Context context) {
        super(context);
        this.f7753m = PorterDuff.Mode.DST_IN;
        this.f7755o = new ArrayList();
        m12206a();
    }

    /* renamed from: a */
    private void m12206a() {
        this.f7743c = C2535s.m13529d(getContext(), "tt_splash_unlock_image_arrow");
        this.f7744d = Color.parseColor("#00ffffff");
        this.f7745e = Color.parseColor("#ffffffff");
        int parseColor = Color.parseColor("#00ffffff");
        this.f7746f = parseColor;
        this.f7747g = 10;
        this.f7748h = 40;
        this.f7749i = new int[]{this.f7744d, this.f7745e, parseColor};
        setLayerType(1, null);
        this.f7751k = new Paint(1);
        this.f7750j = BitmapFactory.decodeResource(getResources(), this.f7743c);
        this.f7752l = new PorterDuffXfermode(this.f7753m);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.f7750j, this.f7741a, this.f7742b, this.f7751k);
        canvas.save();
        Iterator<C2286a> it = this.f7755o.iterator();
        while (it.hasNext()) {
            C2286a next = it.next();
            this.f7754n = new LinearGradient(next.f7757b, 0.0f, next.f7757b + this.f7748h, this.f7747g, this.f7749i, (float[]) null, Shader.TileMode.CLAMP);
            this.f7751k.setColor(-1);
            this.f7751k.setShader(this.f7754n);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f7751k);
            this.f7751k.setShader(null);
            next.m12209a();
            if (next.f7757b > getWidth()) {
                it.remove();
            }
        }
        this.f7751k.setXfermode(this.f7752l);
        canvas.drawBitmap(this.f7750j, this.f7741a, this.f7742b, this.f7751k);
        this.f7751k.setXfermode(null);
        canvas.restore();
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (this.f7750j == null) {
            return;
        }
        this.f7741a = new Rect(0, 0, this.f7750j.getWidth(), this.f7750j.getHeight());
        this.f7742b = new Rect(0, 0, getWidth(), getHeight());
    }

    /* renamed from: a */
    public void m12207a(int i2) {
        this.f7755o.add(new C2286a(i2));
        postInvalidate();
    }

    /* renamed from: com.bytedance.sdk.component.adexpress.widget.FlowLightView$a */
    public static class C2286a {

        /* renamed from: a */
        private final int f7756a;

        /* renamed from: b */
        private int f7757b = 0;

        public C2286a(int i2) {
            this.f7756a = i2;
        }

        /* renamed from: a */
        public void m12209a() {
            this.f7757b += this.f7756a;
        }
    }
}
