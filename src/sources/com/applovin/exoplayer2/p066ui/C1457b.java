package com.applovin.exoplayer2.p066ui;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p066ui.SubtitleView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.ui.b */
/* loaded from: classes.dex */
final class C1457b extends View implements SubtitleView.InterfaceC1455a {

    /* renamed from: OV */
    private List<C1289a> f5314OV;

    /* renamed from: Oj */
    private int f5315Oj;

    /* renamed from: Ok */
    private float f5316Ok;

    /* renamed from: VS */
    private final List<C1464i> f5317VS;

    /* renamed from: VU */
    private C1458c f5318VU;

    /* renamed from: VV */
    private float f5319VV;

    public C1457b(Context context) {
        this(context, null);
    }

    public C1457b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5317VS = new ArrayList();
        this.f5314OV = Collections.emptyList();
        this.f5315Oj = 0;
        this.f5316Ok = 0.0533f;
        this.f5318VU = C1458c.f5320VW;
        this.f5319VV = 0.08f;
    }

    @Override // com.applovin.exoplayer2.p066ui.SubtitleView.InterfaceC1455a
    /* renamed from: a */
    public void mo6487a(List<C1289a> list, C1458c c1458c, float f2, int i2, float f3) {
        this.f5314OV = list;
        this.f5318VU = c1458c;
        this.f5316Ok = f2;
        this.f5315Oj = i2;
        this.f5319VV = f3;
        while (this.f5317VS.size() < list.size()) {
            this.f5317VS.add(new C1464i(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<C1289a> list = this.f5314OV;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i2 = paddingBottom - paddingTop;
        float m6632a = C1465j.m6632a(this.f5315Oj, this.f5316Ok, height, i2);
        if (m6632a <= 0.0f) {
            return;
        }
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            C1289a c1289a = list.get(i3);
            if (c1289a.f4368Ol != Integer.MIN_VALUE) {
                c1289a = m6488a(c1289a);
            }
            C1289a c1289a2 = c1289a;
            int i4 = paddingBottom;
            this.f5317VS.get(i3).m6629a(c1289a2, this.f5318VU, m6632a, C1465j.m6632a(c1289a2.f4366Oj, c1289a2.f4367Ok, height, i2), this.f5319VV, canvas, paddingLeft, paddingTop, width, i4);
            i3++;
            size = size;
            i2 = i2;
            paddingBottom = i4;
            width = width;
        }
    }

    /* renamed from: a */
    private static C1289a m6488a(C1289a c1289a) {
        C1289a.a m5192a = c1289a.m5155lP().m5206o(-3.4028235E38f).m5197eg(Integer.MIN_VALUE).m5192a((Layout.Alignment) null);
        if (c1289a.f4358Ob == 0) {
            m5192a.m5193b(1.0f - c1289a.f4357Oa, 0);
        } else {
            m5192a.m5193b((-c1289a.f4357Oa) - 1.0f, 1);
        }
        int i2 = c1289a.f4359Oc;
        if (i2 == 0) {
            m5192a.m5196ef(2);
        } else if (i2 == 2) {
            m5192a.m5196ef(0);
        }
        return m5192a.m5204lU();
    }
}
