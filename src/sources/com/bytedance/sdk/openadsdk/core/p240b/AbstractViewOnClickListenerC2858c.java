package com.bytedance.sdk.openadsdk.core.p240b;

import android.graphics.Point;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.settings.C3000k;

/* compiled from: InteractionListener.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.b.c */
/* loaded from: classes2.dex */
public abstract class AbstractViewOnClickListenerC2858c implements View.OnClickListener, View.OnTouchListener {

    /* renamed from: C */
    protected static int f10796C = 8;

    /* renamed from: a */
    private static float f10797a;

    /* renamed from: b */
    private static float f10798b;

    /* renamed from: c */
    private static float f10799c;

    /* renamed from: d */
    private static float f10800d;

    /* renamed from: e */
    private static long f10801e;

    /* renamed from: E */
    protected View f10805E;

    /* renamed from: t */
    protected float f10809t = -1.0f;

    /* renamed from: u */
    protected float f10810u = -1.0f;

    /* renamed from: v */
    protected float f10811v = -1.0f;

    /* renamed from: w */
    protected float f10812w = -1.0f;

    /* renamed from: x */
    protected long f10813x = -1;

    /* renamed from: y */
    protected long f10814y = -1;

    /* renamed from: z */
    protected int f10815z = -1;

    /* renamed from: A */
    protected int f10802A = -1024;

    /* renamed from: B */
    protected int f10803B = -1;

    /* renamed from: D */
    protected boolean f10804D = true;

    /* renamed from: F */
    public SparseArray<a> f10806F = new SparseArray<>();

    /* renamed from: f */
    private int f10807f = 0;

    /* renamed from: g */
    private int f10808g = 0;

    /* renamed from: a */
    protected abstract void mo13882a(View view, float f2, float f3, float f4, float f5, SparseArray<a> sparseArray, boolean z);

    static {
        if (C2985o.m16723a() != null) {
            f10796C = C2985o.m16725b();
        }
        f10797a = 0.0f;
        f10798b = 0.0f;
        f10799c = 0.0f;
        f10800d = 0.0f;
        f10801e = 0L;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (C3000k.m16932a()) {
            mo13882a(view, this.f10809t, this.f10810u, this.f10811v, this.f10812w, this.f10806F, this.f10804D);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
    
        if (com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c.f10800d <= r3) goto L18;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r14, android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: a */
    private boolean m15499a(View view, Point point) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (C2857b.m15475c(childAt)) {
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    return view.isShown() && point.x >= iArr[0] && point.x <= iArr[0] + childAt.getWidth() && point.y >= iArr[1] && point.y <= iArr[1] + childAt.getHeight();
                }
                if (m15499a(childAt, point)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* compiled from: InteractionListener.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.b.c$a */
    public static class a {

        /* renamed from: a */
        public int f10816a;

        /* renamed from: b */
        public double f10817b;

        /* renamed from: c */
        public double f10818c;

        /* renamed from: d */
        public long f10819d;

        public a(int i2, double d2, double d3, long j2) {
            this.f10816a = i2;
            this.f10817b = d2;
            this.f10818c = d3;
            this.f10819d = j2;
        }
    }

    /* renamed from: g */
    public boolean m15500g() {
        return this.f10804D;
    }
}
