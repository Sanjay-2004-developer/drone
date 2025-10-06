package com.applovin.exoplayer2.p066ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.C0884ab;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C0893ak;
import com.applovin.exoplayer2.C0895am;
import com.applovin.exoplayer2.C1445o;
import com.applovin.exoplayer2.InterfaceC0896an;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p048h.C1259ad;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p061j.C1349h;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p064m.C1443o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SubtitleView extends FrameLayout implements InterfaceC0896an.d {

    /* renamed from: OV */
    private List<C1289a> f5301OV;

    /* renamed from: VU */
    private C1458c f5302VU;

    /* renamed from: VV */
    private float f5303VV;

    /* renamed from: YW */
    private int f5304YW;

    /* renamed from: YX */
    private float f5305YX;

    /* renamed from: YY */
    private boolean f5306YY;

    /* renamed from: YZ */
    private boolean f5307YZ;

    /* renamed from: Za */
    private int f5308Za;

    /* renamed from: Zb */
    private InterfaceC1455a f5309Zb;

    /* renamed from: Zc */
    private View f5310Zc;

    /* renamed from: com.applovin.exoplayer2.ui.SubtitleView$a */
    interface InterfaceC1455a {
        /* renamed from: a */
        void mo6487a(List<C1289a> list, C1458c c1458c, float f2, int i2, float f3);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.p023b.InterfaceC0916g
    /* renamed from: A */
    public /* synthetic */ void mo2293A(boolean z) {
        InterfaceC0896an.d.CC.$default$A(this, z);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: Z */
    public /* synthetic */ void mo2294Z(int i2) {
        InterfaceC0896an.d.CC.$default$Z(this, i2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: a */
    public /* synthetic */ void mo2305a(C0884ab c0884ab, int i2) {
        InterfaceC0896an.d.CC.$default$a(this, c0884ab, i2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: a */
    public /* synthetic */ void mo2306a(C0885ac c0885ac) {
        InterfaceC0896an.d.CC.$default$a(this, c0885ac);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: a */
    public /* synthetic */ void mo2307a(C0893ak c0893ak) {
        InterfaceC0896an.d.CC.$default$a(this, c0893ak);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: a */
    public /* synthetic */ void mo2308a(InterfaceC0896an.e eVar, InterfaceC0896an.e eVar2, int i2) {
        InterfaceC0896an.d.CC.$default$a(this, eVar, eVar2, i2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: a */
    public /* synthetic */ void mo2310a(InterfaceC0896an interfaceC0896an, InterfaceC0896an.c cVar) {
        InterfaceC0896an.d.CC.$default$a(this, interfaceC0896an, cVar);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d
    /* renamed from: a */
    public /* synthetic */ void mo2312a(C1212a c1212a) {
        InterfaceC0896an.d.CC.$default$a(this, c1212a);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: a */
    public /* synthetic */ void mo2313a(C1259ad c1259ad, C1349h c1349h) {
        InterfaceC0896an.d.CC.$default$a(this, c1259ad, c1349h);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.p064m.InterfaceC1442n
    /* renamed from: a */
    public /* synthetic */ void mo2314a(C1443o c1443o) {
        InterfaceC0896an.d.CC.$default$a(this, c1443o);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d
    /* renamed from: a */
    public /* synthetic */ void mo2315a(C1445o c1445o) {
        InterfaceC0896an.d.CC.$default$a(this, c1445o);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: aa */
    public /* synthetic */ void mo2321aa(int i2) {
        InterfaceC0896an.d.CC.$default$aa(this, i2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: ab */
    public /* synthetic */ void mo2322ab(int i2) {
        InterfaceC0896an.d.CC.$default$ab(this, i2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: ac */
    public /* synthetic */ void mo2323ac(int i2) {
        InterfaceC0896an.b.CC.$default$ac(this, i2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: b */
    public /* synthetic */ void mo2328b(C0893ak c0893ak) {
        InterfaceC0896an.d.CC.$default$b(this, c0893ak);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: b */
    public /* synthetic */ void mo2329b(C0895am c0895am) {
        InterfaceC0896an.d.CC.$default$b(this, c0895am);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: b */
    public /* synthetic */ void mo2330b(AbstractC0935ba abstractC0935ba, int i2) {
        InterfaceC0896an.d.CC.$default$b(this, abstractC0935ba, i2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: cD */
    public /* synthetic */ void mo2340cD() {
        InterfaceC0896an.b.CC.$default$cD(this);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d
    /* renamed from: cE */
    public /* synthetic */ void mo2341cE() {
        InterfaceC0896an.d.CC.$default$cE(this);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: d */
    public /* synthetic */ void mo2343d(InterfaceC0896an.a aVar) {
        InterfaceC0896an.d.CC.$default$d(this, aVar);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: d */
    public /* synthetic */ void mo2345d(boolean z, int i2) {
        InterfaceC0896an.b.CC.$default$d(this, z, i2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d
    /* renamed from: e */
    public /* synthetic */ void mo2348e(int i2, boolean z) {
        InterfaceC0896an.d.CC.$default$e(this, i2, z);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: e */
    public /* synthetic */ void mo2350e(boolean z, int i2) {
        InterfaceC0896an.d.CC.$default$e(this, z, i2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d
    /* renamed from: f */
    public /* synthetic */ void mo2351f(int i2, int i3) {
        InterfaceC0896an.d.CC.$default$f(this, i2, i3);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d
    /* renamed from: g */
    public /* synthetic */ void mo2352g(float f2) {
        InterfaceC0896an.d.CC.$default$g(this, f2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: w */
    public /* synthetic */ void mo2356w(boolean z) {
        InterfaceC0896an.d.CC.$default$w(this, z);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: x */
    public /* synthetic */ void mo2357x(boolean z) {
        InterfaceC0896an.b.CC.$default$x(this, z);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: y */
    public /* synthetic */ void mo2359y(boolean z) {
        InterfaceC0896an.d.CC.$default$y(this, z);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: z */
    public /* synthetic */ void mo2361z(boolean z) {
        InterfaceC0896an.d.CC.$default$z(this, z);
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5301OV = Collections.emptyList();
        this.f5302VU = C1458c.f5320VW;
        this.f5304YW = 0;
        this.f5305YX = 0.0533f;
        this.f5303VV = 0.08f;
        this.f5306YY = true;
        this.f5307YZ = true;
        C1457b c1457b = new C1457b(context);
        this.f5309Zb = c1457b;
        this.f5310Zc = c1457b;
        addView(c1457b);
        this.f5308Za = 1;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d
    /* renamed from: e */
    public void mo2349e(List<C1289a> list) {
        setCues(list);
    }

    public void setCues(List<C1289a> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.f5301OV = list;
        m6483nY();
    }

    public void setViewType(int i2) {
        if (this.f5308Za == i2) {
            return;
        }
        if (i2 == 1) {
            setView(new C1457b(getContext()));
        } else if (i2 == 2) {
            setView(new C1467l(getContext()));
        } else {
            throw new IllegalArgumentException();
        }
        this.f5308Za = i2;
    }

    private <T extends View & InterfaceC1455a> void setView(T t) {
        removeView(this.f5310Zc);
        View view = this.f5310Zc;
        if (view instanceof C1467l) {
            ((C1467l) view).destroy();
        }
        this.f5310Zc = t;
        this.f5309Zb = t;
        addView(t);
    }

    /* renamed from: nW */
    public void m6485nW() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public void setFractionalTextSize(float f2) {
        m6484a(f2, false);
    }

    /* renamed from: a */
    public void m6484a(float f2, boolean z) {
        m6482c(z ? 1 : 0, f2);
    }

    /* renamed from: c */
    private void m6482c(int i2, float f2) {
        this.f5304YW = i2;
        this.f5305YX = f2;
        m6483nY();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.f5306YY = z;
        m6483nY();
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.f5307YZ = z;
        m6483nY();
    }

    /* renamed from: nX */
    public void m6486nX() {
        setStyle(getUserCaptionStyle());
    }

    public void setStyle(C1458c c1458c) {
        this.f5302VU = c1458c;
        m6483nY();
    }

    public void setBottomPaddingFraction(float f2) {
        this.f5303VV = f2;
        m6483nY();
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (C1392ai.acV < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private C1458c getUserCaptionStyle() {
        if (C1392ai.acV < 19 || isInEditMode()) {
            return C1458c.f5320VW;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        if (captioningManager != null && captioningManager.isEnabled()) {
            return C1458c.m6489a(captioningManager.getUserStyle());
        }
        return C1458c.f5320VW;
    }

    /* renamed from: nY */
    private void m6483nY() {
        this.f5309Zb.mo6487a(getCuesWithStylingPreferencesApplied(), this.f5302VU, this.f5305YX, this.f5304YW, this.f5303VV);
    }

    private List<C1289a> getCuesWithStylingPreferencesApplied() {
        if (this.f5306YY && this.f5307YZ) {
            return this.f5301OV;
        }
        ArrayList arrayList = new ArrayList(this.f5301OV.size());
        for (int i2 = 0; i2 < this.f5301OV.size(); i2++) {
            arrayList.add(m6481b(this.f5301OV.get(i2)));
        }
        return arrayList;
    }

    /* renamed from: b */
    private C1289a m6481b(C1289a c1289a) {
        C1289a.a m5155lP = c1289a.m5155lP();
        if (!this.f5306YY) {
            C1465j.m6634a(m5155lP);
        } else if (!this.f5307YZ) {
            C1465j.m6635b(m5155lP);
        }
        return m5155lP.m5204lU();
    }
}
