package sg.bigo.ads.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import java.util.Hashtable;

/* loaded from: classes4.dex */
public class AutoNextLineLinearLayout extends LinearLayout {

    /* renamed from: a */
    int f26520a;

    /* renamed from: b */
    int f26521b;

    /* renamed from: c */
    int f26522c;

    /* renamed from: d */
    int f26523d;

    /* renamed from: e */
    Hashtable f26524e;

    /* renamed from: sg.bigo.ads.common.view.AutoNextLineLinearLayout$a */
    static class C9137a {

        /* renamed from: a */
        int f26525a;

        /* renamed from: b */
        int f26526b;

        /* renamed from: c */
        int f26527c;

        /* renamed from: d */
        int f26528d;

        private C9137a() {
        }

        /* synthetic */ C9137a(byte b2) {
            this();
        }
    }

    public AutoNextLineLinearLayout(Context context) {
        super(context);
        this.f26524e = new Hashtable();
    }

    public AutoNextLineLinearLayout(Context context, int i2, int i3) {
        super(context);
        this.f26524e = new Hashtable();
    }

    public AutoNextLineLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26524e = new Hashtable();
    }

    /* renamed from: a */
    private int m30817a(int i2, int i3) {
        if (i2 <= 0) {
            return getPaddingLeft();
        }
        int i4 = i3 - 1;
        return m30817a(i2 - 1, i4) + getChildAt(i4).getMeasuredWidth() + 30;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new LinearLayout.LayoutParams(0, 0);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            C9137a c9137a = (C9137a) this.f26524e.get(childAt);
            if (c9137a != null) {
                childAt.layout(c9137a.f26525a, c9137a.f26526b, c9137a.f26527c, c9137a.f26528d);
            } else {
                Log.i("MyLayout", "error");
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        int size = View.MeasureSpec.getSize(i2);
        int childCount = getChildCount();
        byte b2 = 0;
        this.f26520a = 0;
        this.f26521b = 0;
        this.f26522c = 5;
        this.f26523d = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            childAt.measure(0, 0);
            int measuredWidth = childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int measuredHeight = childAt.getMeasuredHeight();
            i4 += measuredWidth;
            C9137a c9137a = new C9137a(b2);
            int m30817a = m30817a(i7 - i5, i7);
            this.f26520a = m30817a;
            this.f26521b = m30817a + childAt.getMeasuredWidth();
            if (i4 >= size) {
                this.f26520a = 0;
                this.f26521b = childAt.getMeasuredWidth() + 0;
                this.f26522c = i6 + measuredHeight + layoutParams.topMargin;
                i5 = i7;
                i4 = measuredWidth;
            }
            this.f26523d = this.f26522c + childAt.getMeasuredHeight() + layoutParams.bottomMargin;
            i6 = this.f26522c;
            c9137a.f26525a = this.f26520a;
            c9137a.f26526b = this.f26522c + 3;
            c9137a.f26527c = this.f26521b;
            c9137a.f26528d = this.f26523d;
            this.f26524e.put(childAt, c9137a);
        }
        setMeasuredDimension(size, this.f26523d);
    }
}
