package sg.bigo.ads.ad;

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.api.core.n;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public abstract class c<T extends Ad> extends b<T> {

    /* renamed from: l, reason: collision with root package name */
    boolean f17693l;

    /* renamed from: m, reason: collision with root package name */
    protected c<T>.a f17694m;

    protected final class a {

        /* renamed from: e, reason: collision with root package name */
        private long f17699e;

        /* renamed from: f, reason: collision with root package name */
        private long f17700f;

        /* renamed from: g, reason: collision with root package name */
        private int f17701g;

        /* renamed from: h, reason: collision with root package name */
        private long f17702h = 0;

        /* renamed from: i, reason: collision with root package name */
        private long f17703i = 0;

        /* renamed from: j, reason: collision with root package name */
        private boolean f17704j = false;

        /* renamed from: a, reason: collision with root package name */
        boolean f17695a = false;

        /* renamed from: b, reason: collision with root package name */
        boolean f17696b = false;

        /* renamed from: k, reason: collision with root package name */
        private boolean f17705k = false;

        /* renamed from: c, reason: collision with root package name */
        final Runnable f17697c = new Runnable() { // from class: sg.bigo.ads.ad.c.a.1
            @Override // java.lang.Runnable
            public final void run() {
                if (c.this.f17609i || ((a.this.f17695a && a.this.f17696b) || c.this.f17603c == null)) {
                    a.this.a();
                    return;
                }
                View view = c.this.f17603c;
                Rect rect = new Rect();
                if (sg.bigo.ads.common.r.a.a(view, rect) || (c.this.i() && sg.bigo.ads.api.core.b.b(c.this.j()))) {
                    if (!a.this.f17695a) {
                        a.a(a.this, rect);
                    }
                    if (!a.this.f17696b) {
                        a.b(a.this, rect);
                    }
                }
                if (a.this.f17695a && a.this.f17696b) {
                    a.this.a();
                } else {
                    sg.bigo.ads.common.f.c.a(2, a.this.f17697c, 500L);
                }
            }
        };

        protected a() {
        }

        private float a(Rect rect) {
            if (c.this.f17603c == null || sg.bigo.ads.api.core.b.b(c.this.f17602b.f18298a.u())) {
                return 0.0f;
            }
            float height = c.this.f17603c.getHeight() * 1.0f * c.this.f17603c.getWidth();
            float height2 = rect.height() * 1.0f * rect.width();
            if (height <= 0.0f) {
                return 0.0f;
            }
            return height2 / height;
        }

        static /* synthetic */ void a(a aVar, Rect rect) {
            float f2;
            if (aVar.f17702h == 0) {
                aVar.f17702h = SystemClock.elapsedRealtime();
            }
            if (aVar.f17704j) {
                f2 = 0.0f;
            } else {
                f2 = aVar.a(rect);
                View view = c.this.f17603c;
                int i2 = aVar.f17701g;
                if ((view != null && view.getMeasuredHeight() > 0 && view.getMeasuredWidth() > 0 && (i2 == 0 || ((float) i2) <= 100.0f * f2)) || (sg.bigo.ads.api.core.b.b(c.this.j()) && !c.this.f17608h)) {
                    aVar.f17704j = true;
                }
            }
            if (!aVar.f17704j || SystemClock.elapsedRealtime() - aVar.f17702h < aVar.f17699e) {
                return;
            }
            if (f2 == 0.0f) {
                f2 = aVar.a(rect);
            }
            c.this.a("show_proportion", q.a("%.4f", Float.valueOf(f2)));
            c.this.c();
            aVar.f17695a = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
        
            if (r2 != 2) goto L26;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void b() {
            /*
                r6 = this;
                boolean r0 = r6.f17705k
                if (r0 == 0) goto L5
                return
            L5:
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.ad.c.this
                int r0 = r0.k()
                r1 = 2
                if (r0 != r1) goto L15
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.ad.c.this
                long r2 = sg.bigo.ads.ad.c.a(r0)
                goto L1b
            L15:
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.ad.c.this
                long r2 = sg.bigo.ads.ad.c.b(r0)
            L1b:
                r6.f17699e = r2
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.ad.c.this
                int r0 = r0.k()
                if (r0 != r1) goto L2c
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.ad.c.this
                int r0 = sg.bigo.ads.ad.c.c(r0)
                goto L32
            L2c:
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.ad.c.this
                int r0 = sg.bigo.ads.ad.c.d(r0)
            L32:
                r6.f17701g = r0
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.ad.c.this
                int r0 = r0.j()
                sg.bigo.ads.ad.c r2 = sg.bigo.ads.ad.c.this
                int r2 = r2.k()
                r3 = 1000(0x3e8, float:1.401E-42)
                r4 = 1
                if (r0 == r4) goto L53
                if (r0 == r1) goto L58
                r5 = 3
                if (r0 == r5) goto L58
                r5 = 4
                if (r0 == r5) goto L56
                r5 = 12
                if (r0 == r5) goto L53
                r3 = 0
                goto L58
            L53:
                if (r2 == r1) goto L56
                goto L58
            L56:
                r3 = 2000(0x7d0, float:2.803E-42)
            L58:
                long r2 = (long) r3
                r6.f17700f = r2
                java.lang.Runnable r0 = r6.f17697c
                sg.bigo.ads.common.f.c.a(r1, r0)
                r6.f17705k = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.c.a.b():void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
        
            if (r1 != 12) goto L39;
         */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        static /* synthetic */ void b(sg.bigo.ads.ad.c.a r10, android.graphics.Rect r11) {
            /*
                long r0 = r10.f17703i
                r2 = 0
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 != 0) goto Le
                long r0 = android.os.SystemClock.elapsedRealtime()
                r10.f17703i = r0
            Le:
                float r11 = r10.a(r11)
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.ad.c.this
                android.view.View r0 = r0.f17603c
                sg.bigo.ads.ad.c r1 = sg.bigo.ads.ad.c.this
                int r1 = r1.j()
                sg.bigo.ads.ad.c r2 = sg.bigo.ads.ad.c.this
                int r2 = r2.k()
                r3 = 0
                r4 = 1
                if (r0 == 0) goto L74
                int r5 = r0.getMeasuredWidth()
                if (r5 <= 0) goto L74
                int r5 = r0.getMeasuredHeight()
                if (r5 <= 0) goto L74
                int r5 = r0.getHeight()
                int r0 = r0.getWidth()
                int r5 = r5 * r0
                r0 = 1050253722(0x3e99999a, float:0.3)
                r6 = 242000(0x3b150, float:3.39114E-40)
                r7 = 2
                r8 = 1056964608(0x3f000000, float:0.5)
                if (r1 == r4) goto L61
                if (r1 == r7) goto L54
                r9 = 3
                if (r1 == r9) goto L5a
                r9 = 4
                if (r1 == r9) goto L5a
                r9 = 12
                if (r1 == r9) goto L61
                goto L74
            L54:
                if (r5 <= r6) goto L5c
                int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r0 <= 0) goto L74
            L5a:
                r0 = 1
                goto L75
            L5c:
                int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
                if (r0 <= 0) goto L74
                goto L5a
            L61:
                if (r2 != r7) goto L68
                int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
                if (r0 <= 0) goto L74
                goto L5a
            L68:
                if (r5 <= r6) goto L6f
                int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r0 <= 0) goto L74
                goto L5a
            L6f:
                int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
                if (r0 <= 0) goto L74
                goto L5a
            L74:
                r0 = 0
            L75:
                if (r0 != 0) goto L89
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.ad.c.this
                int r0 = r0.j()
                boolean r0 = sg.bigo.ads.api.core.b.b(r0)
                if (r0 == 0) goto Lc9
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.ad.c.this
                boolean r0 = r0.f17608h
                if (r0 != 0) goto Lc9
            L89:
                long r0 = android.os.SystemClock.elapsedRealtime()
                long r5 = r10.f17703i
                long r0 = r0 - r5
                long r5 = r10.f17700f
                int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r2 < 0) goto Lc9
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.ad.c.this
                java.lang.Object[] r1 = new java.lang.Object[r4]
                java.lang.Float r11 = java.lang.Float.valueOf(r11)
                r1[r3] = r11
                java.lang.String r11 = "%.4f"
                java.lang.String r11 = sg.bigo.ads.common.utils.q.a(r11, r1)
                boolean r1 = r0.f17693l
                if (r1 != 0) goto Lc7
                r0.f17693l = r4
                sg.bigo.ads.api.core.g r1 = r0.f17602b
                sg.bigo.ads.api.core.c r1 = r1.f18298a
                java.lang.String r2 = r0.e()
                java.lang.String r5 = "render_style"
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Object r0 = r0.b(r5, r3)
                java.lang.Integer r0 = (java.lang.Integer) r0
                int r0 = r0.intValue()
                sg.bigo.ads.core.d.a.a(r1, r11, r2, r0)
            Lc7:
                r10.f17696b = r4
            Lc9:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.c.a.b(sg.bigo.ads.ad.c$a, android.graphics.Rect):void");
        }

        public final void a() {
            sg.bigo.ads.common.f.c.a(this.f17697c);
            this.f17705k = false;
        }

        public final void a(final View view, boolean z) {
            c.this.f17603c = view;
            if (view == null) {
                return;
            }
            if (z) {
                sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.ad.c.a.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.this.b();
                    }
                });
            } else {
                view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: sg.bigo.ads.ad.c.a.3
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view2) {
                        a.this.b();
                        view.removeOnAttachStateChangeListener(this);
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view2) {
                        a.this.a();
                    }
                });
            }
        }
    }

    public c(g gVar) {
        super(gVar);
        this.f17693l = false;
        this.f17694m = new a();
    }

    static /* synthetic */ long a(c cVar) {
        n.b af;
        if (!(cVar.f17602b.f18298a instanceof n) || (af = ((n) cVar.f17602b.f18298a).af()) == null) {
            return 0L;
        }
        return af.b();
    }

    static /* synthetic */ long b(c cVar) {
        n.b af;
        if (!(cVar.f17602b.f18298a instanceof n) || (af = ((n) cVar.f17602b.f18298a).af()) == null) {
            return 0L;
        }
        return af.d();
    }

    static /* synthetic */ int c(c cVar) {
        n.b af;
        if (!(cVar.f17602b.f18298a instanceof n) || (af = ((n) cVar.f17602b.f18298a).af()) == null) {
            return 0;
        }
        return af.a();
    }

    static /* synthetic */ int d(c cVar) {
        n.b af;
        if (!(cVar.f17602b.f18298a instanceof n) || (af = ((n) cVar.f17602b.f18298a).af()) == null) {
            return 0;
        }
        return af.c();
    }

    public final void a(View view, boolean z) {
        this.f17694m.a(view, z);
    }

    @Override // sg.bigo.ads.ad.b
    public final void b() {
        super.b();
        this.f17694m = new a();
    }

    @Override // sg.bigo.ads.ad.b, sg.bigo.ads.api.Ad
    public void destroy() {
        super.destroy();
        this.f17694m.a();
    }

    @Override // sg.bigo.ads.ad.b
    protected final void f() {
        super.f();
        this.f17694m.a();
    }

    public final void q() {
        this.f17694m.b();
    }
}
