package sg.bigo.ads.p447ad;

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import sg.bigo.ads.api.InterfaceC8983Ad;
import sg.bigo.ads.api.core.C9006b;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p480r.C9115a;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.ad.c */
/* loaded from: classes4.dex */
public abstract class AbstractC8950c<T extends InterfaceC8983Ad> extends AbstractC8940b<T> {

    /* renamed from: l */
    boolean f25410l;

    /* renamed from: m */
    protected AbstractC8950c<T>.a f25411m;

    /* renamed from: sg.bigo.ads.ad.c$a */
    protected final class a {

        /* renamed from: e */
        private long f25416e;

        /* renamed from: f */
        private long f25417f;

        /* renamed from: g */
        private int f25418g;

        /* renamed from: h */
        private long f25419h = 0;

        /* renamed from: i */
        private long f25420i = 0;

        /* renamed from: j */
        private boolean f25421j = false;

        /* renamed from: a */
        boolean f25412a = false;

        /* renamed from: b */
        boolean f25413b = false;

        /* renamed from: k */
        private boolean f25422k = false;

        /* renamed from: c */
        final Runnable f25414c = new Runnable() { // from class: sg.bigo.ads.ad.c.a.1
            @Override // java.lang.Runnable
            public final void run() {
                if (AbstractC8950c.this.f25315i || ((a.this.f25412a && a.this.f25413b) || AbstractC8950c.this.f25309c == null)) {
                    a.this.m29690a();
                    return;
                }
                View view = AbstractC8950c.this.f25309c;
                Rect rect = new Rect();
                if (C9115a.m30690a(view, rect) || (AbstractC8950c.this.mo29562i() && C9006b.m30066b(AbstractC8950c.this.m29563j()))) {
                    if (!a.this.f25412a) {
                        a.m29687a(a.this, rect);
                    }
                    if (!a.this.f25413b) {
                        a.m29689b(a.this, rect);
                    }
                }
                if (a.this.f25412a && a.this.f25413b) {
                    a.this.m29690a();
                } else {
                    C9060c.m30440a(2, a.this.f25414c, 500L);
                }
            }
        };

        protected a() {
        }

        /* renamed from: a */
        private float m29685a(Rect rect) {
            if (AbstractC8950c.this.f25309c == null || C9006b.m30066b(AbstractC8950c.this.f25308b.f26070a.mo30123u())) {
                return 0.0f;
            }
            float height = AbstractC8950c.this.f25309c.getHeight() * 1.0f * AbstractC8950c.this.f25309c.getWidth();
            float height2 = rect.height() * 1.0f * rect.width();
            if (height <= 0.0f) {
                return 0.0f;
            }
            return height2 / height;
        }

        /* renamed from: a */
        static /* synthetic */ void m29687a(a aVar, Rect rect) {
            float f2;
            if (aVar.f25419h == 0) {
                aVar.f25419h = SystemClock.elapsedRealtime();
            }
            if (aVar.f25421j) {
                f2 = 0.0f;
            } else {
                f2 = aVar.m29685a(rect);
                View view = AbstractC8950c.this.f25309c;
                int i2 = aVar.f25418g;
                if ((view != null && view.getMeasuredHeight() > 0 && view.getMeasuredWidth() > 0 && (i2 == 0 || ((float) i2) <= 100.0f * f2)) || (C9006b.m30066b(AbstractC8950c.this.m29563j()) && !AbstractC8950c.this.f25314h)) {
                    aVar.f25421j = true;
                }
            }
            if (!aVar.f25421j || SystemClock.elapsedRealtime() - aVar.f25419h < aVar.f25416e) {
                return;
            }
            if (f2 == 0.0f) {
                f2 = aVar.m29685a(rect);
            }
            AbstractC8950c.this.m29554a("show_proportion", C9132q.m30787a("%.4f", Float.valueOf(f2)));
            AbstractC8950c.this.m29557c();
            aVar.f25412a = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
        
            if (r2 != 2) goto L26;
         */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m29688b() {
            /*
                r6 = this;
                boolean r0 = r6.f25422k
                if (r0 == 0) goto L5
                return
            L5:
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.p447ad.AbstractC8950c.this
                int r0 = r0.m29564k()
                r1 = 2
                if (r0 != r1) goto L15
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.p447ad.AbstractC8950c.this
                long r2 = sg.bigo.ads.p447ad.AbstractC8950c.m29679a(r0)
                goto L1b
            L15:
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.p447ad.AbstractC8950c.this
                long r2 = sg.bigo.ads.p447ad.AbstractC8950c.m29680b(r0)
            L1b:
                r6.f25416e = r2
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.p447ad.AbstractC8950c.this
                int r0 = r0.m29564k()
                if (r0 != r1) goto L2c
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.p447ad.AbstractC8950c.this
                int r0 = sg.bigo.ads.p447ad.AbstractC8950c.m29681c(r0)
                goto L32
            L2c:
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.p447ad.AbstractC8950c.this
                int r0 = sg.bigo.ads.p447ad.AbstractC8950c.m29682d(r0)
            L32:
                r6.f25418g = r0
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.p447ad.AbstractC8950c.this
                int r0 = r0.m29563j()
                sg.bigo.ads.ad.c r2 = sg.bigo.ads.p447ad.AbstractC8950c.this
                int r2 = r2.m29564k()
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
                r6.f25417f = r2
                java.lang.Runnable r0 = r6.f25414c
                sg.bigo.ads.common.p465f.C9060c.m30439a(r1, r0)
                r6.f25422k = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.p447ad.AbstractC8950c.a.m29688b():void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
        
            if (r1 != 12) goto L39;
         */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        static /* synthetic */ void m29689b(sg.bigo.ads.p447ad.AbstractC8950c.a r10, android.graphics.Rect r11) {
            /*
                long r0 = r10.f25420i
                r2 = 0
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 != 0) goto Le
                long r0 = android.os.SystemClock.elapsedRealtime()
                r10.f25420i = r0
            Le:
                float r11 = r10.m29685a(r11)
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.p447ad.AbstractC8950c.this
                android.view.View r0 = r0.f25309c
                sg.bigo.ads.ad.c r1 = sg.bigo.ads.p447ad.AbstractC8950c.this
                int r1 = r1.m29563j()
                sg.bigo.ads.ad.c r2 = sg.bigo.ads.p447ad.AbstractC8950c.this
                int r2 = r2.m29564k()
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
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.p447ad.AbstractC8950c.this
                int r0 = r0.m29563j()
                boolean r0 = sg.bigo.ads.api.core.C9006b.m30066b(r0)
                if (r0 == 0) goto Lc9
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.p447ad.AbstractC8950c.this
                boolean r0 = r0.f25314h
                if (r0 != 0) goto Lc9
            L89:
                long r0 = android.os.SystemClock.elapsedRealtime()
                long r5 = r10.f25420i
                long r0 = r0 - r5
                long r5 = r10.f25417f
                int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r2 < 0) goto Lc9
                sg.bigo.ads.ad.c r0 = sg.bigo.ads.p447ad.AbstractC8950c.this
                java.lang.Object[] r1 = new java.lang.Object[r4]
                java.lang.Float r11 = java.lang.Float.valueOf(r11)
                r1[r3] = r11
                java.lang.String r11 = "%.4f"
                java.lang.String r11 = sg.bigo.ads.common.utils.C9132q.m30787a(r11, r1)
                boolean r1 = r0.f25410l
                if (r1 != 0) goto Lc7
                r0.f25410l = r4
                sg.bigo.ads.api.core.g r1 = r0.f25308b
                sg.bigo.ads.api.core.c r1 = r1.f26070a
                java.lang.String r2 = r0.m29558e()
                java.lang.String r5 = "render_style"
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Object r0 = r0.mo29555b(r5, r3)
                java.lang.Integer r0 = (java.lang.Integer) r0
                int r0 = r0.intValue()
                sg.bigo.ads.core.p498d.C9252a.m31151a(r1, r11, r2, r0)
            Lc7:
                r10.f25413b = r4
            Lc9:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.p447ad.AbstractC8950c.a.m29689b(sg.bigo.ads.ad.c$a, android.graphics.Rect):void");
        }

        /* renamed from: a */
        public final void m29690a() {
            C9060c.m30441a(this.f25414c);
            this.f25422k = false;
        }

        /* renamed from: a */
        public final void m29691a(final View view, boolean z) {
            AbstractC8950c.this.f25309c = view;
            if (view == null) {
                return;
            }
            if (z) {
                C9060c.m30439a(2, new Runnable() { // from class: sg.bigo.ads.ad.c.a.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.this.m29688b();
                    }
                });
            } else {
                view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: sg.bigo.ads.ad.c.a.3
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view2) {
                        a.this.m29688b();
                        view.removeOnAttachStateChangeListener(this);
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view2) {
                        a.this.m29690a();
                    }
                });
            }
        }
    }

    public AbstractC8950c(C9011g c9011g) {
        super(c9011g);
        this.f25410l = false;
        this.f25411m = new a();
    }

    /* renamed from: a */
    static /* synthetic */ long m29679a(AbstractC8950c abstractC8950c) {
        InterfaceC9018n.b mo30195af;
        if (!(abstractC8950c.f25308b.f26070a instanceof InterfaceC9018n) || (mo30195af = ((InterfaceC9018n) abstractC8950c.f25308b.f26070a).mo30195af()) == null) {
            return 0L;
        }
        return mo30195af.mo30228b();
    }

    /* renamed from: b */
    static /* synthetic */ long m29680b(AbstractC8950c abstractC8950c) {
        InterfaceC9018n.b mo30195af;
        if (!(abstractC8950c.f25308b.f26070a instanceof InterfaceC9018n) || (mo30195af = ((InterfaceC9018n) abstractC8950c.f25308b.f26070a).mo30195af()) == null) {
            return 0L;
        }
        return mo30195af.mo30230d();
    }

    /* renamed from: c */
    static /* synthetic */ int m29681c(AbstractC8950c abstractC8950c) {
        InterfaceC9018n.b mo30195af;
        if (!(abstractC8950c.f25308b.f26070a instanceof InterfaceC9018n) || (mo30195af = ((InterfaceC9018n) abstractC8950c.f25308b.f26070a).mo30195af()) == null) {
            return 0;
        }
        return mo30195af.mo30227a();
    }

    /* renamed from: d */
    static /* synthetic */ int m29682d(AbstractC8950c abstractC8950c) {
        InterfaceC9018n.b mo30195af;
        if (!(abstractC8950c.f25308b.f26070a instanceof InterfaceC9018n) || (mo30195af = ((InterfaceC9018n) abstractC8950c.f25308b.f26070a).mo30195af()) == null) {
            return 0;
        }
        return mo30195af.mo30229c();
    }

    /* renamed from: a */
    public final void m29683a(View view, boolean z) {
        this.f25411m.m29691a(view, z);
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: b */
    public final void mo29556b() {
        super.mo29556b();
        this.f25411m = new a();
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b, sg.bigo.ads.api.InterfaceC8983Ad
    public void destroy() {
        super.destroy();
        this.f25411m.m29690a();
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: f */
    protected final void mo29559f() {
        super.mo29559f();
        this.f25411m.m29690a();
    }

    /* renamed from: q */
    public final void m29684q() {
        this.f25411m.m29688b();
    }
}
