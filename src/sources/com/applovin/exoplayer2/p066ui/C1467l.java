package com.applovin.exoplayer2.p066ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p066ui.SubtitleView;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.ui.l */
/* loaded from: classes.dex */
final class C1467l extends FrameLayout implements SubtitleView.InterfaceC1455a {

    /* renamed from: VU */
    private C1458c f5499VU;

    /* renamed from: VV */
    private float f5500VV;

    /* renamed from: YW */
    private int f5501YW;

    /* renamed from: YX */
    private float f5502YX;

    /* renamed from: Zd */
    private final C1457b f5503Zd;

    /* renamed from: Ze */
    private List<C1289a> f5504Ze;
    private final WebView webView;

    /* renamed from: fc */
    private static String m6640fc(int i2) {
        return i2 != 1 ? i2 != 2 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
    }

    /* renamed from: fd */
    private static int m6641fd(int i2) {
        if (i2 != 1) {
            return i2 != 2 ? 0 : -100;
        }
        return -50;
    }

    public C1467l(Context context) {
        this(context, null);
    }

    public C1467l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5504Ze = Collections.emptyList();
        this.f5499VU = C1458c.f5320VW;
        this.f5502YX = 0.0533f;
        this.f5501YW = 0;
        this.f5500VV = 0.08f;
        C1457b c1457b = new C1457b(context, attributeSet);
        this.f5503Zd = c1457b;
        WebView webView = new WebView(context, attributeSet) { // from class: com.applovin.exoplayer2.ui.l.1
            @Override // android.webkit.WebView, android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                super.onTouchEvent(motionEvent);
                return false;
            }

            @Override // android.view.View
            public boolean performClick() {
                super.performClick();
                return false;
            }
        };
        this.webView = webView;
        webView.setBackgroundColor(0);
        addView(c1457b);
        addView(webView);
    }

    @Override // com.applovin.exoplayer2.p066ui.SubtitleView.InterfaceC1455a
    /* renamed from: a */
    public void mo6487a(List<C1289a> list, C1458c c1458c, float f2, int i2, float f3) {
        this.f5499VU = c1458c;
        this.f5502YX = f2;
        this.f5501YW = i2;
        this.f5500VV = f3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            C1289a c1289a = list.get(i3);
            if (c1289a.f4356NZ != null) {
                arrayList.add(c1289a);
            } else {
                arrayList2.add(c1289a);
            }
        }
        if (!this.f5504Ze.isEmpty() || !arrayList2.isEmpty()) {
            this.f5504Ze = arrayList2;
            m6642nZ();
        }
        this.f5503Zd.mo6487a(arrayList, c1458c, f2, i2, f3);
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (!z || this.f5504Ze.isEmpty()) {
            return;
        }
        m6642nZ();
    }

    public void destroy() {
        this.webView.destroy();
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0152, code lost:
    
        if (r13 != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0157, code lost:
    
        r21 = com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0159, code lost:
    
        r22 = "top";
        r23 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0155, code lost:
    
        if (r13 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0116  */
    /* renamed from: nZ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m6642nZ() {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p066ui.C1467l.m6642nZ():void");
    }

    /* renamed from: c */
    private static String m6637c(C1289a c1289a) {
        if (c1289a.f4369Om != 0.0f) {
            return C1392ai.m5859a("%s(%.2fdeg)", (c1289a.f4368Ol == 2 || c1289a.f4368Ol == 1) ? "skewY" : "skewX", Float.valueOf(c1289a.f4369Om));
        }
        return "";
    }

    /* renamed from: d */
    private String m6638d(int i2, float f2) {
        float m6632a = C1465j.m6632a(i2, f2, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return m6632a == -3.4028235E38f ? "unset" : C1392ai.m5859a("%.2fpx", Float.valueOf(m6632a / getContext().getResources().getDisplayMetrics().density));
    }

    /* renamed from: a */
    private static String m6636a(C1458c c1458c) {
        int i2 = c1458c.f5324VX;
        if (i2 == 1) {
            return C1392ai.m5859a("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", C1460e.m6513eX(c1458c.f5325VY));
        }
        if (i2 == 2) {
            return C1392ai.m5859a("0.1em 0.12em 0.15em %s", C1460e.m6513eX(c1458c.f5325VY));
        }
        if (i2 != 3) {
            return i2 != 4 ? "unset" : C1392ai.m5859a("-0.05em -0.05em 0.15em %s", C1460e.m6513eX(c1458c.f5325VY));
        }
        return C1392ai.m5859a("0.06em 0.08em 0.15em %s", C1460e.m6513eX(c1458c.f5325VY));
    }

    /* renamed from: com.applovin.exoplayer2.ui.l$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* renamed from: Zg */
        static final /* synthetic */ int[] f5506Zg;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f5506Zg = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5506Zg[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5506Zg[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: e */
    private static String m6639e(Layout.Alignment alignment) {
        if (alignment == null) {
            return TtmlNode.CENTER;
        }
        int i2 = AnonymousClass2.f5506Zg[alignment.ordinal()];
        return i2 != 1 ? i2 != 2 ? TtmlNode.CENTER : TtmlNode.END : "start";
    }
}
