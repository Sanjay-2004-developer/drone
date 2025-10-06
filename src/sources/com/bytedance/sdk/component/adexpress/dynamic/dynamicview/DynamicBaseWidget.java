package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.C2178a;
import com.bytedance.sdk.component.adexpress.dynamic.animation.p168a.C2182b;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.C2196a;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.InterfaceC2197b;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2203e;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2204f;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.dynamic.p171d.InterfaceC2220a;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public abstract class DynamicBaseWidget extends FrameLayout implements InterfaceC2197b, InterfaceC2247d, InterfaceC2248e {

    /* renamed from: u */
    private static final View.OnTouchListener f7392u = new View.OnTouchListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget.1
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    };

    /* renamed from: v */
    private static final View.OnClickListener f7393v = new View.OnClickListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    };

    /* renamed from: a */
    private float f7394a;

    /* renamed from: b */
    private float f7395b;

    /* renamed from: c */
    protected float f7396c;

    /* renamed from: d */
    protected float f7397d;

    /* renamed from: e */
    protected float f7398e;

    /* renamed from: f */
    protected float f7399f;

    /* renamed from: g */
    protected int f7400g;

    /* renamed from: h */
    protected int f7401h;

    /* renamed from: i */
    protected int f7402i;

    /* renamed from: j */
    protected int f7403j;

    /* renamed from: k */
    protected Context f7404k;

    /* renamed from: l */
    protected C2205g f7405l;

    /* renamed from: m */
    protected C2206h f7406m;

    /* renamed from: n */
    protected DynamicRootView f7407n;

    /* renamed from: o */
    protected View f7408o;

    /* renamed from: p */
    protected boolean f7409p;

    /* renamed from: q */
    protected C2182b f7410q;

    /* renamed from: r */
    C2196a f7411r;

    /* renamed from: s */
    private float f7412s;

    /* renamed from: t */
    private float f7413t;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.InterfaceC2197b
    public float getShineValue() {
        return this.f7395b;
    }

    public void setShineValue(float f2) {
        this.f7395b = f2;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.InterfaceC2197b
    public float getRippleValue() {
        return this.f7394a;
    }

    public void setRippleValue(float f2) {
        this.f7394a = f2;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.InterfaceC2197b
    public float getMarqueeValue() {
        return this.f7412s;
    }

    public void setMarqueeValue(float f2) {
        this.f7412s = f2;
        postInvalidate();
    }

    public float getStretchValue() {
        return this.f7413t;
    }

    public void setStretchValue(float f2) {
        this.f7413t = f2;
        this.f7411r.m11646a(this, f2);
    }

    public DynamicBaseWidget(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context);
        this.f7404k = context;
        this.f7407n = dynamicRootView;
        this.f7406m = c2206h;
        this.f7396c = c2206h.m11957f();
        this.f7397d = c2206h.m11959g();
        this.f7398e = c2206h.m11961h();
        this.f7399f = c2206h.m11962i();
        this.f7402i = (int) C2170e.m11558a(this.f7404k, this.f7396c);
        this.f7403j = (int) C2170e.m11558a(this.f7404k, this.f7397d);
        this.f7400g = (int) C2170e.m11558a(this.f7404k, this.f7398e);
        this.f7401h = (int) C2170e.m11558a(this.f7404k, this.f7399f);
        C2205g c2205g = new C2205g(c2206h.m11963j());
        this.f7405l = c2205g;
        if (c2205g.m11929r() > 0) {
            this.f7400g += this.f7405l.m11929r() * 2;
            this.f7401h += this.f7405l.m11929r() * 2;
            this.f7402i -= this.f7405l.m11929r();
            this.f7403j -= this.f7405l.m11929r();
            List<C2206h> m11964k = c2206h.m11964k();
            if (m11964k != null) {
                for (C2206h c2206h2 : m11964k) {
                    c2206h2.m11951c(c2206h2.m11957f() + C2170e.m11562b(this.f7404k, this.f7405l.m11929r()));
                    c2206h2.m11954d(c2206h2.m11959g() + C2170e.m11562b(this.f7404k, this.f7405l.m11929r()));
                    c2206h2.m11940a(C2170e.m11562b(this.f7404k, this.f7405l.m11929r()));
                    c2206h2.m11947b(C2170e.m11562b(this.f7404k, this.f7405l.m11929r()));
                }
            }
        }
        this.f7409p = this.f7405l.m11925n() > 0.0d;
        this.f7411r = new C2196a();
    }

    public void setShouldInvisible(boolean z) {
        this.f7409p = z;
    }

    public boolean getBeginInvisibleAndShow() {
        return this.f7409p;
    }

    /* renamed from: c */
    public boolean m12064c() {
        mo12074i();
        mo12067f();
        mo12065d();
        return true;
    }

    /* renamed from: a */
    public void m12061a(int i2) {
        C2205g c2205g = this.f7405l;
        if (c2205g != null && c2205g.m11911a(i2)) {
            mo12074i();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != null && (getChildAt(i3) instanceof DynamicBaseWidget)) {
                    ((DynamicBaseWidget) childAt).m12061a(i2);
                }
            }
        }
    }

    /* renamed from: d */
    protected boolean mo12065d() {
        View.OnTouchListener onTouchListener;
        View.OnClickListener onClickListener;
        View view = this.f7408o;
        if (view == null) {
            view = this;
        }
        if (mo12066e()) {
            onTouchListener = (View.OnTouchListener) getDynamicClickListener();
            onClickListener = (View.OnClickListener) getDynamicClickListener();
        } else {
            onTouchListener = f7392u;
            onClickListener = f7393v;
        }
        if (onTouchListener != null && onClickListener != null) {
            view.setOnTouchListener(onTouchListener);
            view.setOnClickListener(onClickListener);
        }
        m12062a(view);
        m12063b(view);
        return true;
    }

    /* renamed from: a */
    protected void m12062a(View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.f7406m.m11961h());
            jSONObject.put("height", this.f7406m.m11962i());
            if (C2172d.m11569b()) {
                view.setTag(C2178a.f7120t, this.f7405l.m11889G());
                view.setTag(C2178a.f7121u, this.f7406m.m11963j().m11694b());
                view.setTag(C2178a.f7122v, this.f7406m.m11950c());
                view.setTag(C2178a.f7123w, jSONObject.toString());
            } else {
                view.setTag(C2535s.m13530e(getContext(), "tt_id_click_tag"), this.f7405l.m11889G());
                view.setTag(C2535s.m13530e(getContext(), "tt_id_click_area_type"), this.f7406m.m11963j().m11694b());
                view.setTag(C2535s.m13530e(getContext(), "tt_id_click_area_id"), this.f7406m.m11950c());
                view.setTag(C2535s.m13530e(getContext(), "tt_id_area_rect_info"), jSONObject.toString());
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    protected void m12063b(View view) {
        C2204f m11700e;
        C2206h c2206h = this.f7406m;
        if (c2206h == null || (m11700e = c2206h.m11963j().m11700e()) == null) {
            return;
        }
        view.setTag(C2535s.m13530e(getContext(), "tt_id_open_landing_page"), Boolean.valueOf(m11700e.m11748aF()));
    }

    /* renamed from: e */
    public boolean mo12066e() {
        C2205g c2205g = this.f7405l;
        return (c2205g == null || c2205g.m11935x() == 0) ? false : true;
    }

    /* renamed from: f */
    public void mo12067f() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f7400g, this.f7401h);
        layoutParams.topMargin = this.f7403j;
        layoutParams.leftMargin = this.f7402i;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public int getClickArea() {
        return this.f7405l.m11935x();
    }

    public String getImageObjectFit() {
        return this.f7405l.m11901S();
    }

    public InterfaceC2220a getDynamicClickListener() {
        return this.f7407n.getDynamicClickListener();
    }

    protected Drawable getBackgroundDrawable() {
        return m12057a(false, "");
    }

    /* renamed from: a */
    protected Drawable m12057a(boolean z, String str) {
        String[] split;
        int[] iArr;
        int m11936y;
        if (!TextUtils.isEmpty(this.f7405l.m11888F())) {
            try {
                String m11888F = this.f7405l.m11888F();
                String substring = m11888F.substring(m11888F.indexOf("(") + 1, m11888F.length() - 1);
                if (substring.contains("rgba") && substring.contains("%")) {
                    split = new String[]{substring.substring(0, substring.indexOf(",")).trim(), substring.substring(substring.indexOf(",") + 1, substring.indexOf("%") + 1).trim(), substring.substring(substring.indexOf("%") + 2).trim()};
                    iArr = new int[]{C2205g.m11879a(split[1]), C2205g.m11879a(split[2])};
                } else {
                    split = substring.split(", ");
                    iArr = new int[]{C2205g.m11879a(split[1].substring(0, 7)), C2205g.m11879a(split[2].substring(0, 7))};
                }
                try {
                    double parseDouble = Double.parseDouble(substring.substring(substring.indexOf("linear-gradient(") + 1, substring.indexOf("deg")));
                    if (parseDouble > 225.0d && parseDouble < 315.0d) {
                        int i2 = iArr[iArr.length - 1];
                        iArr[iArr.length - 1] = iArr[0];
                        iArr[0] = i2;
                    }
                } catch (Exception unused) {
                }
                GradientDrawable mo12059a = mo12059a(m12058a(split[0]), iArr);
                mo12059a.setShape(0);
                mo12059a.setCornerRadius(C2170e.m11558a(this.f7404k, this.f7405l.m11926o()));
                return mo12059a;
            } catch (Exception unused2) {
                Drawable mutilBackgroundDrawable = getMutilBackgroundDrawable();
                if (mutilBackgroundDrawable != null) {
                    return mutilBackgroundDrawable;
                }
            }
        }
        GradientDrawable drawable = getDrawable();
        drawable.setShape(0);
        float m11558a = C2170e.m11558a(this.f7404k, this.f7405l.m11926o());
        drawable.setCornerRadius(m11558a);
        if (m11558a < 1.0f) {
            float m11558a2 = C2170e.m11558a(this.f7404k, this.f7405l.m11883A());
            float m11558a3 = C2170e.m11558a(this.f7404k, this.f7405l.m11884B());
            float m11558a4 = C2170e.m11558a(this.f7404k, this.f7405l.m11885C());
            float m11558a5 = C2170e.m11558a(this.f7404k, this.f7405l.m11886D());
            float[] fArr = new float[8];
            if (m11558a2 > 0.0f) {
                fArr[0] = m11558a2;
                fArr[1] = m11558a2;
            }
            if (m11558a3 > 0.0f) {
                fArr[2] = m11558a3;
                fArr[3] = m11558a3;
            }
            if (m11558a4 > 0.0f) {
                fArr[4] = m11558a4;
                fArr[5] = m11558a4;
            }
            if (m11558a5 > 0.0f) {
                fArr[6] = m11558a5;
                fArr[7] = m11558a5;
            }
            drawable.setCornerRadii(fArr);
        }
        if (z) {
            m11936y = Color.parseColor(str);
        } else {
            m11936y = this.f7405l.m11936y();
        }
        drawable.setColor(m11936y);
        if (this.f7405l.m11928q() > 0.0f) {
            drawable.setStroke((int) C2170e.m11558a(this.f7404k, this.f7405l.m11928q()), this.f7405l.m11927p());
            return drawable;
        }
        if (this.f7405l.m11929r() <= 0) {
            return drawable;
        }
        drawable.setStroke(this.f7405l.m11929r(), this.f7405l.m11927p());
        drawable.setAlpha(50);
        if (!TextUtils.equals(this.f7406m.m11963j().m11694b(), "video-vd")) {
            return drawable;
        }
        setLayerType(1, null);
        return new C2246c((int) m11558a, this.f7405l.m11929r());
    }

    /* renamed from: a */
    protected C2245b mo12060a(Bitmap bitmap) {
        return new C2244a(bitmap, null);
    }

    protected Drawable getMutilBackgroundDrawable() {
        try {
            return new LayerDrawable(m12055a(m12056b(this.f7405l.m11888F().replaceAll("/\\*.*\\*/", ""))));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private Drawable[] m12055a(List<String> list) {
        Drawable[] drawableArr = new Drawable[list.size()];
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = list.get(i2);
            if (str.contains("linear-gradient")) {
                String[] split = str.substring(str.indexOf("(") + 1, str.length() - 1).split(", ");
                int length = split.length - 1;
                int[] iArr = new int[length];
                int i3 = 0;
                while (i3 < length) {
                    int i4 = i3 + 1;
                    iArr[i3] = C2205g.m11879a(split[i4].substring(0, 7));
                    i3 = i4;
                }
                GradientDrawable mo12059a = mo12059a(m12058a(split[0]), iArr);
                mo12059a.setShape(0);
                mo12059a.setCornerRadius(C2170e.m11558a(this.f7404k, this.f7405l.m11926o()));
                drawableArr[(list.size() - 1) - i2] = mo12059a;
            }
        }
        return drawableArr;
    }

    /* renamed from: b */
    private List<String> m12056b(String str) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        for (int i4 = 0; i4 < str.length(); i4++) {
            if (str.charAt(i4) == '(') {
                i2++;
                z = true;
            } else if (str.charAt(i4) == ')' && i2 - 1 == 0 && z) {
                int i5 = i4 + 1;
                arrayList.add(str.substring(i3, i5));
                i3 = i5;
                z = false;
            }
        }
        return arrayList;
    }

    protected GradientDrawable getDrawable() {
        return new GradientDrawable();
    }

    /* renamed from: a */
    protected GradientDrawable mo12059a(GradientDrawable.Orientation orientation, int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return new GradientDrawable();
        }
        if (iArr.length == 1) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iArr[0]);
            return gradientDrawable;
        }
        return new GradientDrawable(orientation, iArr);
    }

    /* renamed from: a */
    protected GradientDrawable.Orientation m12058a(String str) {
        try {
            int parseFloat = (int) Float.parseFloat(str.substring(0, str.length() - 3));
            if (parseFloat <= 90) {
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            if (parseFloat <= 180) {
                return GradientDrawable.Orientation.TOP_BOTTOM;
            }
            if (parseFloat <= 270) {
                return GradientDrawable.Orientation.RIGHT_LEFT;
            }
            return GradientDrawable.Orientation.BOTTOM_TOP;
        } catch (Exception unused) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f7411r.m11645a(canvas, this, this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        C2196a c2196a = this.f7411r;
        View view = this.f7408o;
        if (view == null) {
            view = this;
        }
        c2196a.m11647a(view, i2, i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m12068g();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        mo11635b();
        super.onDetachedFromWindow();
    }

    /* renamed from: g */
    public void m12068g() {
        if (m12069h()) {
            return;
        }
        View view = this.f7408o;
        if (view == null) {
            view = this;
        }
        C2182b c2182b = new C2182b(view, this.f7406m.m11963j().m11700e().m11771au());
        this.f7410q = c2182b;
        c2182b.m11634a();
    }

    /* renamed from: b */
    public void mo11635b() {
        C2182b c2182b = this.f7410q;
        if (c2182b != null) {
            c2182b.mo11635b();
        }
    }

    /* renamed from: h */
    protected boolean m12069h() {
        C2206h c2206h = this.f7406m;
        return c2206h == null || c2206h.m11963j() == null || this.f7406m.m11963j().m11700e() == null || this.f7406m.m11963j().m11700e().m11771au() == null;
    }

    public int getDynamicWidth() {
        return this.f7400g;
    }

    public int getDynamicHeight() {
        return this.f7401h;
    }

    public C2204f getDynamicLayoutBrickValue() {
        C2203e m11963j;
        C2206h c2206h = this.f7406m;
        if (c2206h == null || (m11963j = c2206h.m11963j()) == null) {
            return null;
        }
        return m11963j.m11700e();
    }
}
