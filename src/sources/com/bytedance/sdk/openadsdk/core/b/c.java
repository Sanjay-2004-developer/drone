package com.bytedance.sdk.openadsdk.core.b;

import android.graphics.Point;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.settings.k;

/* compiled from: InteractionListener.java */
/* loaded from: classes2.dex */
public abstract class c implements View.OnClickListener, View.OnTouchListener {
    protected static int C = 8;

    /* renamed from: a, reason: collision with root package name */
    private static float f5856a;

    /* renamed from: b, reason: collision with root package name */
    private static float f5857b;

    /* renamed from: c, reason: collision with root package name */
    private static float f5858c;

    /* renamed from: d, reason: collision with root package name */
    private static float f5859d;

    /* renamed from: e, reason: collision with root package name */
    private static long f5860e;
    protected View E;
    protected float t = -1.0f;
    protected float u = -1.0f;
    protected float v = -1.0f;
    protected float w = -1.0f;
    protected long x = -1;
    protected long y = -1;
    protected int z = -1;
    protected int A = -1024;
    protected int B = -1;
    protected boolean D = true;
    public SparseArray<a> F = new SparseArray<>();

    /* renamed from: f, reason: collision with root package name */
    private int f5861f = 0;

    /* renamed from: g, reason: collision with root package name */
    private int f5862g = 0;

    protected abstract void a(View view, float f2, float f3, float f4, float f5, SparseArray<a> sparseArray, boolean z);

    static {
        if (o.a() != null) {
            C = o.b();
        }
        f5856a = 0.0f;
        f5857b = 0.0f;
        f5858c = 0.0f;
        f5859d = 0.0f;
        f5860e = 0L;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (k.a()) {
            a(view, this.t, this.u, this.v, this.w, this.F, this.D);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
    
        if (com.bytedance.sdk.openadsdk.core.b.c.f5859d <= r3) goto L18;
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.b.c.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    private boolean a(View view, Point point) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (b.c(childAt)) {
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    return view.isShown() && point.x >= iArr[0] && point.x <= iArr[0] + childAt.getWidth() && point.y >= iArr[1] && point.y <= iArr[1] + childAt.getHeight();
                }
                if (a(childAt, point)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* compiled from: InteractionListener.java */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f5863a;

        /* renamed from: b, reason: collision with root package name */
        public double f5864b;

        /* renamed from: c, reason: collision with root package name */
        public double f5865c;

        /* renamed from: d, reason: collision with root package name */
        public long f5866d;

        public a(int i2, double d2, double d3, long j2) {
            this.f5863a = i2;
            this.f5864b = d2;
            this.f5865c = d3;
            this.f5866d = j2;
        }
    }

    public boolean g() {
        return this.D;
    }
}
