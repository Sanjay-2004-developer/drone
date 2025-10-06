package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.sdk.component.utils.C2535s;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class WriggleGuideView extends View {

    /* renamed from: a */
    private int f7883a;

    /* renamed from: b */
    private int f7884b;

    /* renamed from: c */
    private Bitmap f7885c;

    /* renamed from: d */
    private Bitmap f7886d;

    /* renamed from: e */
    private Paint f7887e;

    /* renamed from: f */
    private int f7888f;

    /* renamed from: g */
    private final List<Object> f7889g;

    /* renamed from: h */
    private boolean f7890h;

    /* renamed from: i */
    private boolean f7891i;

    /* renamed from: j */
    private InterfaceC2311a f7892j;

    /* renamed from: com.bytedance.sdk.component.adexpress.widget.WriggleGuideView$a */
    public interface InterfaceC2311a {
        /* renamed from: a */
        void m12274a();
    }

    public WriggleGuideView(Context context) {
        this(context, null);
    }

    public WriggleGuideView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WriggleGuideView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f7883a = 0;
        this.f7884b = 0;
        this.f7888f = 0;
        ArrayList arrayList = new ArrayList();
        this.f7889g = arrayList;
        this.f7890h = true;
        this.f7891i = false;
        setLayerType(1, null);
        this.f7887e = new Paint();
        this.f7887e = new Paint(1);
        arrayList.clear();
    }

    /* renamed from: a */
    private Bitmap m12271a(int i2, int i3) {
        Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Bitmap decodeResource = BitmapFactory.decodeResource(getContext().getResources(), C2535s.m13529d(getContext(), "tt_wriggle_union"));
        if (decodeResource != null) {
            canvas.drawBitmap(decodeResource, (Rect) null, new RectF(0.0f, 0.0f, i2, i3), this.f7887e);
        }
        return createBitmap;
    }

    /* renamed from: b */
    private Bitmap m12272b(int i2, int i3) {
        Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        Bitmap decodeResource = BitmapFactory.decodeResource(getContext().getResources(), C2535s.m13529d(getContext(), "tt_wriggle_union_white"));
        if (decodeResource != null) {
            canvas.drawBitmap(decodeResource, (Rect) null, new RectF(0.0f, 0.0f, i2, i3), paint);
        }
        return createBitmap;
    }

    /* renamed from: c */
    private Bitmap m12273c(int i2, int i3) {
        Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        paint.setColor(-1);
        canvas.drawCircle(i2 / 2, 10.0f, this.f7888f, paint);
        return createBitmap;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f7890h) {
            this.f7883a = getWidth();
            int height = getHeight();
            this.f7884b = height;
            this.f7885c = m12271a(this.f7883a, height);
            this.f7886d = m12272b(this.f7883a, this.f7884b);
            this.f7890h = false;
        }
        canvas.drawBitmap(this.f7885c, 0.0f, 0.0f, this.f7887e);
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        canvas.drawBitmap(this.f7886d, 0.0f, 0.0f, this.f7887e);
        this.f7887e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(m12273c(this.f7883a, this.f7884b), 0.0f, 0.0f, this.f7887e);
        this.f7887e.setXfermode(null);
        canvas.restoreToCount(saveLayer);
        if (this.f7891i) {
            this.f7888f += 5;
            invalidate();
            if (this.f7888f >= this.f7883a) {
                InterfaceC2311a interfaceC2311a = this.f7892j;
                if (interfaceC2311a != null) {
                    interfaceC2311a.m12274a();
                }
                this.f7891i = false;
            }
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f7892j != null) {
            this.f7892j = null;
        }
    }
}
