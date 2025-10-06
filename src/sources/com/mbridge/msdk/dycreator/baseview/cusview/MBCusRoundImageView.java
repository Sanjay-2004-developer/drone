package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils;
import com.mbridge.msdk.dycreator.p318a.C7380b;
import com.mbridge.msdk.dycreator.p318a.EnumC7381c;
import com.mbridge.msdk.dycreator.p323e.C7443b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p312c.C7354f;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class MBCusRoundImageView extends ImageView {

    /* renamed from: a */
    private int f19513a;

    /* renamed from: b */
    private int f19514b;

    /* renamed from: c */
    private int f19515c;

    /* renamed from: d */
    private int f19516d;

    /* renamed from: e */
    private Xfermode f19517e;

    /* renamed from: f */
    private int f19518f;

    /* renamed from: g */
    private int f19519g;

    /* renamed from: h */
    private int f19520h;

    /* renamed from: i */
    private int f19521i;

    /* renamed from: j */
    private int f19522j;

    /* renamed from: k */
    private int f19523k;

    /* renamed from: l */
    private int f19524l;

    /* renamed from: m */
    private int f19525m;

    /* renamed from: n */
    private int f19526n;

    /* renamed from: o */
    private float[] f19527o;

    /* renamed from: p */
    private float[] f19528p;

    /* renamed from: q */
    private RectF f19529q;

    /* renamed from: r */
    private RectF f19530r;

    /* renamed from: s */
    private boolean f19531s;

    /* renamed from: t */
    private boolean f19532t;

    /* renamed from: u */
    private Path f19533u;

    /* renamed from: v */
    private Paint f19534v;

    public MBCusRoundImageView(Context context) {
        this(context, null);
    }

    public MBCusRoundImageView(Context context, AttributeSet attributeSet) {
        this(context, null, 0);
        try {
            setAttributeSet(attributeSet);
            setLayoutParams(generateLayoutParams(context, attributeSet));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public MBCusRoundImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19533u = new Path();
        this.f19534v = new Paint();
        this.f19527o = new float[8];
        this.f19528p = new float[8];
        this.f19530r = new RectF();
        this.f19529q = new RectF();
        this.f19517e = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009f A[Catch: Exception -> 0x00c3, TryCatch #2 {Exception -> 0x00c3, blocks: (B:3:0x0003, B:19:0x009b, B:21:0x009f, B:22:0x00b4, B:24:0x00b8, B:6:0x0078, B:8:0x007c, B:18:0x0098, B:53:0x0074, B:11:0x0080, B:13:0x0085, B:30:0x000e, B:32:0x0012, B:36:0x0019, B:40:0x0030, B:44:0x0047, B:48:0x005f), top: B:2:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b8 A[Catch: Exception -> 0x00c3, TRY_LEAVE, TryCatch #2 {Exception -> 0x00c3, blocks: (B:3:0x0003, B:19:0x009b, B:21:0x009f, B:22:0x00b4, B:24:0x00b8, B:6:0x0078, B:8:0x007c, B:18:0x0098, B:53:0x0074, B:11:0x0080, B:13:0x0085, B:30:0x000e, B:32:0x0012, B:36:0x0019, B:40:0x0030, B:44:0x0047, B:48:0x005f), top: B:2:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onSizeChanged(int r4, int r5, int r6, int r7) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView.onSizeChanged(int, int, int, int):void");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        try {
            canvas.saveLayer(this.f19529q, null, 31);
            int i2 = this.f19518f;
            int i3 = this.f19525m;
            int i4 = this.f19519g;
            canvas.scale(((i2 - (i3 * 2)) * 1.0f) / i2, ((i4 - (i3 * 2)) * 1.0f) / i4, i2 / 2.0f, i4 / 2.0f);
            super.onDraw(canvas);
            Paint paint = this.f19534v;
            if (paint != null) {
                paint.reset();
                this.f19534v.setAntiAlias(true);
                this.f19534v.setStyle(Paint.Style.FILL);
                this.f19534v.setXfermode(this.f19517e);
            }
            Path path = this.f19533u;
            if (path != null) {
                path.reset();
                this.f19533u.addRoundRect(this.f19529q, this.f19528p, Path.Direction.CCW);
            }
            canvas.drawPath(this.f19533u, this.f19534v);
            Paint paint2 = this.f19534v;
            if (paint2 != null) {
                paint2.setXfermode(null);
            }
            canvas.restore();
            if (this.f19531s) {
                int i5 = this.f19525m;
                int i6 = this.f19526n;
                RectF rectF = this.f19530r;
                float[] fArr = this.f19527o;
                try {
                    Path path2 = this.f19533u;
                    if (path2 != null) {
                        path2.reset();
                    }
                    Paint paint3 = this.f19534v;
                    if (paint3 != null) {
                        paint3.setStrokeWidth(i5);
                        this.f19534v.setColor(i6);
                        this.f19534v.setStyle(Paint.Style.STROKE);
                    }
                    Path path3 = this.f19533u;
                    if (path3 != null) {
                        path3.addRoundRect(rectF, fArr, Path.Direction.CCW);
                    }
                    if (canvas != null) {
                        canvas.drawPath(this.f19533u, this.f19534v);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } catch (Exception e3) {
            C7712aa.m26192a("MBridgeImageView", e3.getMessage());
        }
    }

    public void setCornerRadius(int i2) {
        this.f19520h = i2;
    }

    public void setBorder(int i2, int i3, int i4) {
        this.f19531s = true;
        this.f19525m = i3;
        this.f19526n = i4;
        this.f19520h = i2;
    }

    public void setCustomBorder(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f19531s = true;
        this.f19532t = true;
        this.f19525m = i6;
        this.f19526n = i7;
        this.f19521i = i2;
        this.f19523k = i4;
        this.f19522j = i3;
        this.f19524l = i5;
    }

    public void setAttributeSet(AttributeSet attributeSet) {
        String[] strArr;
        HashMap<String, EnumC7381c> m24659c = C7380b.m24649a().m24659c();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            EnumC7381c enumC7381c = m24659c.get(attributeSet.getAttributeName(i2));
            if (enumC7381c != null) {
                switch (C74001.f19535a[enumC7381c.ordinal()]) {
                    case 1:
                        String attributeValue = attributeSet.getAttributeValue(i2);
                        if (attributeValue.startsWith("@+id/")) {
                            setId(attributeValue.substring(5).hashCode());
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        C7380b.m24649a().m24655a(attributeSet.getAttributeValue(i2), this);
                        break;
                    case 3:
                        String attributeValue2 = attributeSet.getAttributeValue(i2);
                        if (attributeValue2.startsWith("#")) {
                            try {
                                strArr = attributeValue2.split("-");
                            } catch (Exception unused) {
                                strArr = null;
                            }
                            if (strArr != null && strArr.length <= 2) {
                                setBackgroundColor(C7380b.m24649a().m24651a(attributeSet.getAttributeValue(i2)));
                                break;
                            } else {
                                if (strArr != null && strArr.length == 3) {
                                    try {
                                        GradientDrawable gradientDrawable = new GradientDrawable(GradientOrientationUtils.getOrientation(strArr[2]), new int[]{Color.parseColor(strArr[0]), Color.parseColor(strArr[1])});
                                        gradientDrawable.setGradientType(0);
                                        setBackground(gradientDrawable);
                                        break;
                                    } catch (Exception unused2) {
                                    }
                                }
                                setBackgroundColor(C7380b.m24649a().m24651a(attributeSet.getAttributeValue(i2)));
                                break;
                            }
                        } else {
                            if (attributeValue2.startsWith("@drawable/")) {
                                attributeValue2 = attributeValue2.substring(10);
                            }
                            setBackgroundResource(getResources().getIdentifier(attributeValue2, "drawable", getContext().getPackageName()));
                            break;
                        }
                        break;
                    case 4:
                        String attributeValue3 = attributeSet.getAttributeValue(i2);
                        if (TextUtils.isEmpty(attributeValue3)) {
                            break;
                        } else {
                            CharSequence charSequence = (String) C7443b.f19779a.get(attributeValue3.substring(8));
                            if (TextUtils.isEmpty(charSequence)) {
                                break;
                            } else {
                                setContentDescription(charSequence);
                                break;
                            }
                        }
                    case 5:
                        String attributeValue4 = attributeSet.getAttributeValue(i2);
                        if (TextUtils.isEmpty(attributeValue4)) {
                            break;
                        } else {
                            String str = C7443b.f19779a.get(attributeValue4.substring(8));
                            if (TextUtils.isEmpty(str)) {
                                break;
                            } else {
                                setTag(str);
                                break;
                            }
                        }
                    case 6:
                        String attributeValue5 = attributeSet.getAttributeValue(i2);
                        if (TextUtils.isEmpty(attributeValue5)) {
                            break;
                        } else if (attributeValue5.equals("invisible")) {
                            setVisibility(4);
                            break;
                        } else if (attributeValue5.equalsIgnoreCase("gone")) {
                            setVisibility(8);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        String attributeValue6 = attributeSet.getAttributeValue(i2);
                        if (TextUtils.isEmpty(attributeValue6)) {
                            break;
                        } else if (attributeValue6.equals("fitXY")) {
                            setScaleType(ImageView.ScaleType.FIT_XY);
                            break;
                        } else if (attributeValue6.equals("centerInside")) {
                            setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                            break;
                        } else if (attributeValue6.equals("centerCrop")) {
                            setScaleType(ImageView.ScaleType.CENTER_CROP);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        int m24656b = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        this.f19516d = m24656b;
                        this.f19515c = m24656b;
                        this.f19514b = m24656b;
                        this.f19513a = m24656b;
                        setPadding(m24656b, m24656b, m24656b, m24656b);
                        break;
                    case 9:
                        int m24656b2 = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        this.f19514b = m24656b2;
                        setPadding(this.f19513a, m24656b2, this.f19515c, this.f19516d);
                        break;
                    case 10:
                        int m24656b3 = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        this.f19516d = m24656b3;
                        setPadding(this.f19513a, this.f19514b, this.f19515c, m24656b3);
                        break;
                    case 11:
                        int m24656b4 = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        this.f19513a = m24656b4;
                        setPadding(m24656b4, this.f19514b, this.f19515c, this.f19516d);
                        break;
                    case 12:
                        int m24656b5 = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        this.f19515c = m24656b5;
                        setPadding(this.f19513a, this.f19514b, m24656b5, this.f19516d);
                        break;
                }
            }
        }
    }

    /* renamed from: com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView$1 */
    static /* synthetic */ class C74001 {

        /* renamed from: a */
        static final /* synthetic */ int[] f19535a;

        static {
            int[] iArr = new int[EnumC7381c.values().length];
            f19535a = iArr;
            try {
                iArr[EnumC7381c.id.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19535a[EnumC7381c.src.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19535a[EnumC7381c.background.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19535a[EnumC7381c.contentDescription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19535a[EnumC7381c.tag.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19535a[EnumC7381c.visibility.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19535a[EnumC7381c.scaleType.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19535a[EnumC7381c.padding.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f19535a[EnumC7381c.paddingTop.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f19535a[EnumC7381c.paddingBottom.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f19535a[EnumC7381c.paddingLeft.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f19535a[EnumC7381c.paddingRight.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f19535a[EnumC7381c.layout_width.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f19535a[EnumC7381c.layout_height.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f19535a[EnumC7381c.gravity.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f19535a[EnumC7381c.layout_gravity.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    public ViewGroup.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        HashMap<String, EnumC7381c> m24659c = C7380b.m24649a().m24659c();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            EnumC7381c enumC7381c = m24659c.get(attributeSet.getAttributeName(i2));
            if (enumC7381c != null) {
                int i3 = C74001.f19535a[enumC7381c.ordinal()];
                if (i3 == 6) {
                    String attributeValue = attributeSet.getAttributeValue(i2);
                    if (!TextUtils.isEmpty(attributeValue)) {
                        if (attributeValue.equals("invisible")) {
                            setVisibility(4);
                        } else if (attributeValue.equalsIgnoreCase("gone")) {
                            setVisibility(8);
                        }
                    }
                } else if (i3 == 13) {
                    String attributeValue2 = attributeSet.getAttributeValue(i2);
                    if (attributeValue2.startsWith(C7354f.f19060a) || attributeValue2.startsWith(ApsMetricsDataMap.APSMETRICS_FIELD_METRICS)) {
                        layoutParams.width = -1;
                    } else if (attributeValue2.startsWith("wrap")) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.width = C7380b.m24649a().m24656b(attributeValue2);
                    }
                } else if (i3 == 14) {
                    String attributeValue3 = attributeSet.getAttributeValue(i2);
                    if (attributeValue3.startsWith(C7354f.f19060a) || attributeValue3.startsWith(ApsMetricsDataMap.APSMETRICS_FIELD_METRICS)) {
                        layoutParams.height = -1;
                    } else if (attributeValue3.startsWith("wrap")) {
                        layoutParams.height = -2;
                    } else {
                        layoutParams.height = C7380b.m24649a().m24656b(attributeValue3);
                    }
                }
            }
        }
        return layoutParams;
    }
}
