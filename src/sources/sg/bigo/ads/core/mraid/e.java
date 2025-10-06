package sg.bigo.ads.core.mraid;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.JsResult;
import android.webkit.WebView;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.core.mraid.a;
import sg.bigo.ads.core.mraid.a.a;
import sg.bigo.ads.core.mraid.c;

/* loaded from: classes4.dex */
public final class e {
    private final Handler A;
    private final c.b B;
    private final c.b C;

    /* renamed from: a, reason: collision with root package name */
    final Context f19782a;

    /* renamed from: b, reason: collision with root package name */
    final n f19783b;

    /* renamed from: c, reason: collision with root package name */
    final FrameLayout f19784c;

    /* renamed from: d, reason: collision with root package name */
    final sg.bigo.ads.core.mraid.a.a f19785d;

    /* renamed from: e, reason: collision with root package name */
    final j f19786e;

    /* renamed from: f, reason: collision with root package name */
    p f19787f;

    /* renamed from: g, reason: collision with root package name */
    public b f19788g;

    /* renamed from: h, reason: collision with root package name */
    public c.C0370c f19789h;

    /* renamed from: i, reason: collision with root package name */
    public c.C0370c f19790i;

    /* renamed from: j, reason: collision with root package name */
    public final sg.bigo.ads.core.mraid.c f19791j;

    /* renamed from: k, reason: collision with root package name */
    final sg.bigo.ads.core.mraid.c f19792k;

    /* renamed from: l, reason: collision with root package name */
    final c f19793l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f19794m;

    /* renamed from: n, reason: collision with root package name */
    private WeakReference<Activity> f19795n;

    /* renamed from: o, reason: collision with root package name */
    private ViewGroup f19796o;

    /* renamed from: p, reason: collision with root package name */
    private final f f19797p;

    /* renamed from: q, reason: collision with root package name */
    private l f19798q;

    /* renamed from: r, reason: collision with root package name */
    private C0371e f19799r;

    /* renamed from: s, reason: collision with root package name */
    private Integer f19800s;
    private final int t;
    private int u;
    private boolean v;
    private i w;
    private final h x;
    private boolean y;
    private sg.bigo.ads.core.mraid.a z;

    public interface a extends b {
        void a(String str, String str2);
    }

    public interface b {
        void a();

        void a(String str, Point point);

        boolean a(Activity activity, int i2);

        void b();

        boolean b(Activity activity, int i2);

        void c();

        void d();

        void e();

        void f();

        void g();
    }

    class c {

        /* renamed from: a, reason: collision with root package name */
        int f19810a;

        /* renamed from: b, reason: collision with root package name */
        int f19811b;

        private c() {
            this.f19810a = -1;
            this.f19811b = -1;
        }

        /* synthetic */ c(e eVar, byte b2) {
            this();
        }

        final void a() {
            int measuredWidth = e.this.f19789h.getMeasuredWidth();
            int measuredHeight = e.this.f19789h.getMeasuredHeight();
            this.f19810a = measuredWidth;
            this.f19811b = measuredHeight;
        }
    }

    public interface d {
        void a();
    }

    /* renamed from: sg.bigo.ads.core.mraid.e$e, reason: collision with other inner class name */
    class C0371e extends BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        Context f19813a;

        /* renamed from: c, reason: collision with root package name */
        private int f19815c = -1;

        C0371e() {
        }

        public final void a() {
            Context context = this.f19813a;
            if (context != null) {
                context.unregisterReceiver(this);
                this.f19813a = null;
            }
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            int rotation;
            if (this.f19813a == null || !"android.intent.action.CONFIGURATION_CHANGED".equals(intent.getAction()) || (rotation = ((WindowManager) e.this.f19782a.getSystemService("window")).getDefaultDisplay().getRotation()) == this.f19815c) {
                return;
            }
            this.f19815c = rotation;
            e.this.a((Runnable) null);
        }
    }

    static class f {

        /* renamed from: a, reason: collision with root package name */
        final Handler f19816a = new Handler(Looper.getMainLooper());

        /* renamed from: b, reason: collision with root package name */
        a f19817b;

        static class a {

            /* renamed from: a, reason: collision with root package name */
            final View[] f19818a;

            /* renamed from: b, reason: collision with root package name */
            final Handler f19819b;

            /* renamed from: c, reason: collision with root package name */
            Runnable f19820c;

            /* renamed from: d, reason: collision with root package name */
            int f19821d;

            /* renamed from: e, reason: collision with root package name */
            final Runnable f19822e;

            private a(Handler handler, View[] viewArr) {
                this.f19822e = new Runnable() { // from class: sg.bigo.ads.core.mraid.e.f.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        for (final View view : a.this.f19818a) {
                            if (view.getHeight() > 0 || view.getWidth() > 0) {
                                a.a(a.this);
                            } else {
                                view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: sg.bigo.ads.core.mraid.e.f.a.1.1
                                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                                    public final boolean onPreDraw() {
                                        view.getViewTreeObserver().removeOnPreDrawListener(this);
                                        a.a(a.this);
                                        return true;
                                    }
                                });
                            }
                        }
                    }
                };
                this.f19819b = handler;
                this.f19818a = viewArr;
            }

            /* synthetic */ a(Handler handler, View[] viewArr, byte b2) {
                this(handler, viewArr);
            }

            static /* synthetic */ void a(a aVar) {
                Runnable runnable;
                int i2 = aVar.f19821d - 1;
                aVar.f19821d = i2;
                if (i2 != 0 || (runnable = aVar.f19820c) == null) {
                    return;
                }
                runnable.run();
                aVar.f19820c = null;
            }

            final void a() {
                this.f19819b.removeCallbacks(this.f19822e);
                this.f19820c = null;
            }
        }

        f() {
        }

        final void a() {
            a aVar = this.f19817b;
            if (aVar != null) {
                aVar.a();
                this.f19817b = null;
            }
        }
    }

    public e(Context context, n nVar) {
        this(context, nVar, new sg.bigo.ads.core.mraid.c(nVar), new sg.bigo.ads.core.mraid.c(n.INTERSTITIAL), new f());
    }

    private e(Context context, n nVar, sg.bigo.ads.core.mraid.c cVar, sg.bigo.ads.core.mraid.c cVar2, f fVar) {
        this.f19787f = p.LOADING;
        this.f19799r = new C0371e();
        this.v = true;
        this.w = i.NONE;
        this.f19794m = true;
        byte b2 = 0;
        this.y = false;
        c.a aVar = new c.a() { // from class: sg.bigo.ads.core.mraid.e.3
            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a() {
                e eVar = e.this;
                eVar.f19791j.a(h.b(eVar.f19782a), h.a(eVar.f19782a), h.d(eVar.f19782a), h.c(eVar.f19782a), eVar.c());
                eVar.f19791j.a(eVar.f19783b);
                eVar.f19791j.a(eVar.f19791j.b());
                eVar.f19791j.a(eVar.f19786e);
                eVar.j();
                eVar.a(p.DEFAULT);
                eVar.f19791j.c("mraidbridge.notifyReadyEvent();");
                if (e.this.f19788g != null) {
                    e.this.f19788g.a();
                }
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(int i2, int i3, int i4, int i5, a.EnumC0369a enumC0369a, boolean z) {
                e eVar = e.this;
                if (eVar.f19789h == null) {
                    throw new sg.bigo.ads.core.mraid.d("Unable to resize after the WebView is destroyed");
                }
                if (eVar.f19787f == p.LOADING || eVar.f19787f == p.HIDDEN) {
                    return;
                }
                if (eVar.f19787f == p.EXPANDED) {
                    throw new sg.bigo.ads.core.mraid.d("Not allowed to resize from an already expanded ad");
                }
                if (eVar.f19783b == n.INTERSTITIAL) {
                    throw new sg.bigo.ads.core.mraid.d("Not allowed to resize from an interstitial ad");
                }
                eVar.f19793l.a();
                Context context2 = eVar.f19782a;
                int a2 = sg.bigo.ads.common.utils.e.a(context2, i2);
                int a3 = sg.bigo.ads.common.utils.e.a(context2, i3);
                int a4 = sg.bigo.ads.common.utils.e.a(context2, i4);
                int a5 = sg.bigo.ads.common.utils.e.a(context2, i5);
                int i6 = eVar.f19786e.f19868g.left + a4;
                int i7 = eVar.f19786e.f19868g.top + a5;
                Rect rect = new Rect(i6, i7, a2 + i6, i7 + a3);
                if (!z) {
                    Rect rect2 = eVar.f19786e.f19864c;
                    if (rect.width() > rect2.width() || rect.height() > rect2.height()) {
                        throw new sg.bigo.ads.core.mraid.d("resizeProperties specified a size (" + i2 + ", " + i3 + ") and offset (" + i4 + ", " + i5 + ") that doesn't allow the ad to appear within the max allowed size (" + eVar.f19786e.f19865d.width() + ", " + eVar.f19786e.f19865d.height() + ")");
                    }
                    rect.offsetTo(e.a(rect2.left, rect.left, rect2.right - rect.width()), e.a(rect2.top, rect.top, rect2.bottom - rect.height()));
                }
                Rect rect3 = new Rect();
                eVar.f19785d.a(enumC0369a, rect, rect3);
                if (!eVar.f19786e.f19864c.contains(rect3)) {
                    throw new sg.bigo.ads.core.mraid.d("resizeProperties specified a size (" + i2 + ", " + i3 + ") and offset (" + i4 + ", " + i5 + ") that doesn't allow the close region to appear within the max allowed size (" + eVar.f19786e.f19865d.width() + ", " + eVar.f19786e.f19865d.height() + ")");
                }
                if (!rect.contains(rect3)) {
                    throw new sg.bigo.ads.core.mraid.d("resizeProperties specified a size (" + i2 + ", " + a3 + ") and offset (" + i4 + ", " + i5 + ") that don't allow the close region to appear within the resized ad.");
                }
                eVar.f19785d.setCloseVisible(false);
                eVar.f19785d.setClosePosition(enumC0369a);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rect.width(), rect.height());
                layoutParams.leftMargin = rect.left - eVar.f19786e.f19864c.left;
                layoutParams.topMargin = rect.top - eVar.f19786e.f19864c.top;
                if (eVar.f19787f == p.DEFAULT) {
                    eVar.f19784c.removeView(eVar.f19789h);
                    eVar.f19784c.setVisibility(4);
                    eVar.f19785d.addView(eVar.f19789h, new FrameLayout.LayoutParams(-1, -1));
                    eVar.i().addView(eVar.f19785d, layoutParams);
                } else if (eVar.f19787f == p.RESIZED) {
                    eVar.f19785d.setLayoutParams(layoutParams);
                }
                eVar.f19785d.setClosePosition(enumC0369a);
                eVar.a(p.RESIZED);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(String str) {
                e.this.a(str);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(String str, Point point) {
                e.this.a(str, point);
            }

            @Override // sg.bigo.ads.core.mraid.c.a
            public final void a(String str, String str2) {
                if (e.this.f19788g == null || !(e.this.f19788g instanceof a)) {
                    return;
                }
                ((a) e.this.f19788g).a(str, str2);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(String str, boolean z) {
                e.this.a(str, z);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(sg.bigo.ads.core.mraid.b bVar) {
                if (e.this.f19792k.c()) {
                    return;
                }
                e.this.f19791j.a(bVar);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(boolean z) {
                if (e.this.f19792k.c()) {
                    return;
                }
                e.this.f19791j.a(z);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(boolean z, i iVar) {
                e.this.a(z, iVar);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final boolean a(JsResult jsResult) {
                return e.this.a(jsResult);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void b() {
                if (e.this.f19788g != null) {
                    e.this.f19788g.b();
                }
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void b(boolean z) {
                e.this.b(z);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void c() {
                e.this.g();
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final boolean d() {
                return e.this.a();
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void e() {
                e.this.e();
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void f() {
                e.this.f();
            }
        };
        this.B = aVar;
        c.b bVar = new c.b() { // from class: sg.bigo.ads.core.mraid.e.4
            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a() {
                final e eVar = e.this;
                eVar.a(new Runnable() { // from class: sg.bigo.ads.core.mraid.e.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        e.this.f19792k.a(h.b(e.this.f19782a), h.a(e.this.f19782a), h.d(e.this.f19782a), h.c(e.this.f19782a), e.this.c());
                        e.this.f19792k.a(e.this.f19787f);
                        e.this.f19792k.a(e.this.f19783b);
                        e.this.f19792k.a(e.this.f19792k.b());
                        e.this.f19792k.c("mraidbridge.notifyReadyEvent();");
                    }
                });
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(int i2, int i3, int i4, int i5, a.EnumC0369a enumC0369a, boolean z) {
                throw new sg.bigo.ads.core.mraid.d("Not allowed to resize from an expanded state");
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(String str) {
                e.this.a(str);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(String str, Point point) {
                e.this.a(str, point);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(String str, boolean z) {
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(sg.bigo.ads.core.mraid.b bVar2) {
                e.this.f19791j.a(bVar2);
                e.this.f19792k.a(bVar2);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(boolean z) {
                e.this.f19791j.a(z);
                e.this.f19792k.a(z);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void a(boolean z, i iVar) {
                e.this.a(z, iVar);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final boolean a(JsResult jsResult) {
                return e.this.a(jsResult);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void b() {
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void b(boolean z) {
                e.this.b(z);
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void c() {
                e.this.g();
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final boolean d() {
                return e.this.a();
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void e() {
                e.this.e();
            }

            @Override // sg.bigo.ads.core.mraid.c.b
            public final void f() {
                e.this.f();
            }
        };
        this.C = bVar;
        this.A = new Handler(Looper.getMainLooper());
        this.f19782a = context;
        this.f19795n = context instanceof Activity ? new WeakReference<>((Activity) context) : new WeakReference<>(null);
        this.f19783b = nVar;
        this.f19791j = cVar;
        this.f19792k = cVar2;
        this.f19797p = fVar;
        this.f19793l = new c(this, b2);
        this.f19787f = p.LOADING;
        this.f19786e = new j(context, context.getResources().getDisplayMetrics().density);
        this.f19784c = new FrameLayout(context);
        sg.bigo.ads.core.mraid.a.a aVar2 = new sg.bigo.ads.core.mraid.a.a(context);
        this.f19785d = aVar2;
        aVar2.setOnCloseListener(new a.b() { // from class: sg.bigo.ads.core.mraid.e.1
            @Override // sg.bigo.ads.core.mraid.a.a.b
            public final void a() {
                e.this.f();
            }
        });
        View view = new View(context);
        view.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.core.mraid.e.2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
        aVar2.addView(view, new FrameLayout.LayoutParams(-1, -1));
        C0371e c0371e = this.f19799r;
        c0371e.f19813a = context.getApplicationContext();
        if (c0371e.f19813a != null) {
            c0371e.f19813a.registerReceiver(c0371e, new IntentFilter("android.intent.action.CONFIGURATION_CHANGED"));
        }
        cVar.f19762a = aVar;
        cVar2.f19762a = bVar;
        this.x = new h();
        this.t = 4871;
    }

    static int a(int i2, int i3, int i4) {
        return Math.max(i2, Math.min(i3, i4));
    }

    private void a(int i2) {
        Activity activity = this.f19795n.get();
        if (activity == null || !a(this.w)) {
            throw new sg.bigo.ads.core.mraid.d("Attempted to lock orientation to unsupported value: " + this.w.name());
        }
        if (this.f19800s == null) {
            this.f19800s = Integer.valueOf(activity.getRequestedOrientation());
        }
        b bVar = this.f19788g;
        if (bVar == null || !bVar.a(activity, i2)) {
            activity.setRequestedOrientation(i2);
        }
    }

    private static void a(WebView webView, boolean z) {
        if (z) {
            webView.stopLoading();
            webView.loadUrl("");
        }
        webView.onPause();
    }

    private static boolean a(int i2, int i3) {
        return (i2 & i3) != 0;
    }

    private boolean a(i iVar) {
        ActivityInfo activityInfo;
        if (iVar == i.NONE) {
            return true;
        }
        Activity activity = this.f19795n.get();
        if (activity == null) {
            return false;
        }
        try {
            activityInfo = activity.getPackageManager().getActivityInfo(new ComponentName(activity, activity.getClass()), 0);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return a(activityInfo.configChanges, 128) && a(activityInfo.configChanges, 1024);
    }

    private void k() {
        this.f19791j.a();
        this.f19789h = null;
    }

    private void l() {
        this.f19792k.a();
        this.f19790i = null;
    }

    private void m() {
        int i2;
        if (this.w != i.NONE) {
            i2 = this.w.f19861d;
        } else {
            if (this.v) {
                n();
                return;
            }
            Activity activity = this.f19795n.get();
            if (activity == null) {
                throw new sg.bigo.ads.core.mraid.d("Unable to set MRAID expand orientation to 'none'; expected passed in Activity Context.");
            }
            i2 = sg.bigo.ads.common.q.b.a(activity);
        }
        a(i2);
    }

    private void n() {
        Integer num;
        i().setSystemUiVisibility(this.u);
        Activity activity = this.f19795n.get();
        if (activity != null && (num = this.f19800s) != null) {
            b bVar = this.f19788g;
            if (bVar != null && bVar.b(activity, num.intValue())) {
                return;
            } else {
                activity.setRequestedOrientation(this.f19800s.intValue());
            }
        }
        this.f19800s = null;
    }

    private boolean o() {
        return !this.f19785d.f19735a.isVisible();
    }

    private void p() {
        if (this.z != null) {
            this.f19782a.getContentResolver().unregisterContentObserver(this.z);
            this.z = null;
        }
    }

    final void a(final Runnable runnable) {
        this.f19797p.a();
        final c.C0370c b2 = b();
        if (b2 == null) {
            return;
        }
        f fVar = this.f19797p;
        fVar.f19817b = new f.a(fVar.f19816a, new View[]{this.f19784c, b2}, (byte) 0);
        f.a aVar = fVar.f19817b;
        aVar.f19820c = new Runnable() { // from class: sg.bigo.ads.core.mraid.e.6
            @Override // java.lang.Runnable
            public final void run() {
                DisplayMetrics displayMetrics = e.this.f19782a.getResources().getDisplayMetrics();
                j jVar = e.this.f19786e;
                jVar.f19862a.set(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
                jVar.a(jVar.f19862a, jVar.f19863b);
                int[] iArr = new int[2];
                ViewGroup h2 = e.this.h();
                h2.getLocationOnScreen(iArr);
                j jVar2 = e.this.f19786e;
                int i2 = iArr[0];
                int i3 = iArr[1];
                jVar2.f19864c.set(i2, i3, h2.getWidth() + i2, h2.getHeight() + i3);
                jVar2.a(jVar2.f19864c, jVar2.f19865d);
                e.this.f19784c.getLocationOnScreen(iArr);
                j jVar3 = e.this.f19786e;
                int i4 = iArr[0];
                int i5 = iArr[1];
                jVar3.f19868g.set(i4, i5, e.this.f19784c.getWidth() + i4, e.this.f19784c.getHeight() + i5);
                jVar3.a(jVar3.f19868g, jVar3.f19869h);
                b2.getLocationOnScreen(iArr);
                j jVar4 = e.this.f19786e;
                int i6 = iArr[0];
                int i7 = iArr[1];
                jVar4.f19866e.set(i6, i7, b2.getWidth() + i6, b2.getHeight() + i7);
                jVar4.a(jVar4.f19866e, jVar4.f19867f);
                e.this.f19791j.a(e.this.f19786e);
                if (e.this.f19792k.c()) {
                    e.this.f19792k.a(e.this.f19786e);
                }
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        };
        aVar.f19821d = aVar.f19818a.length;
        aVar.f19819b.post(aVar.f19822e);
    }

    final void a(String str) {
        MraidVideoActivity.a(this.f19782a, str);
    }

    final void a(String str, Point point) {
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if ("tel".equalsIgnoreCase(scheme) || "voicemail".equalsIgnoreCase(scheme) || "sms".equalsIgnoreCase(scheme) || "mailto".equalsIgnoreCase(scheme) || "geo".equalsIgnoreCase(scheme) || "google.streetview".equalsIgnoreCase(scheme)) {
            sg.bigo.ads.common.k.a.a(2, "MraidController", String.format("Uri scheme %s is not allowed.", parse.getScheme()));
            return;
        }
        b bVar = this.f19788g;
        if (bVar != null) {
            bVar.a(str, point);
        }
    }

    public final void a(String str, d dVar) {
        a(dVar);
        this.f19791j.a(str);
    }

    final void a(String str, boolean z) {
        sg.bigo.ads.core.mraid.a.a aVar;
        c.C0370c c0370c;
        if (this.f19789h == null) {
            throw new sg.bigo.ads.core.mraid.d("Unable to expand after the WebView is destroyed");
        }
        if (this.f19783b == n.INTERSTITIAL) {
            return;
        }
        if (this.f19787f == p.DEFAULT || this.f19787f == p.RESIZED) {
            m();
            boolean z2 = str != null;
            if (z2) {
                c.C0370c a2 = sg.bigo.ads.core.mraid.c.a(this.f19782a);
                this.f19790i = a2;
                if (a2 == null) {
                    return;
                }
                this.f19792k.a(a2);
                this.f19792k.b(str);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (this.f19787f == p.DEFAULT) {
                this.u = i().getSystemUiVisibility();
                i().setSystemUiVisibility(this.t);
                if (z2) {
                    aVar = this.f19785d;
                    c0370c = this.f19790i;
                } else {
                    this.f19793l.a();
                    this.f19784c.removeView(this.f19789h);
                    this.f19784c.setVisibility(4);
                    aVar = this.f19785d;
                    c0370c = this.f19789h;
                }
                aVar.addView(c0370c, layoutParams);
                i().addView(this.f19785d, new FrameLayout.LayoutParams(-1, -1));
            } else if (this.f19787f == p.RESIZED && z2) {
                this.f19785d.removeView(this.f19789h);
                this.f19784c.addView(this.f19789h, layoutParams);
                this.f19784c.setVisibility(4);
                this.f19785d.addView(this.f19790i, layoutParams);
            }
            this.f19785d.setLayoutParams(layoutParams);
            b(z);
            a(p.EXPANDED);
        }
    }

    public final void a(d dVar) {
        c.C0370c a2 = sg.bigo.ads.core.mraid.c.a(this.f19782a);
        this.f19789h = a2;
        if (a2 == null) {
            return;
        }
        if (dVar != null) {
            dVar.a();
        }
        this.f19791j.a(this.f19789h);
        this.f19784c.addView(this.f19789h, new FrameLayout.LayoutParams(-1, -1));
    }

    final void a(p pVar) {
        sg.bigo.ads.common.k.a.a(0, 3, "MraidController", "MRAID state set to ".concat(String.valueOf(pVar)));
        p pVar2 = this.f19787f;
        this.f19787f = pVar;
        this.f19791j.a(pVar);
        if (this.f19792k.f19764c) {
            this.f19792k.a(pVar);
        }
        b bVar = this.f19788g;
        if (bVar != null) {
            if (pVar == p.EXPANDED) {
                bVar.d();
            } else if ((pVar2 == p.EXPANDED && pVar == p.DEFAULT) || pVar == p.HIDDEN) {
                bVar.f();
            } else if ((pVar2 == p.RESIZED && pVar == p.DEFAULT) || pVar == p.RESIZED) {
                bVar.e();
            }
        }
        a((Runnable) null);
    }

    public final void a(boolean z) {
        this.f19794m = true;
        p();
        c.C0370c c0370c = this.f19789h;
        if (c0370c != null) {
            a(c0370c, z);
        }
        c.C0370c c0370c2 = this.f19790i;
        if (c0370c2 != null) {
            a(c0370c2, z);
        }
    }

    final void a(boolean z, i iVar) {
        if (!a(iVar)) {
            throw new sg.bigo.ads.core.mraid.d("Unable to force orientation to ".concat(String.valueOf(iVar)));
        }
        this.v = z;
        this.w = iVar;
        if (this.f19787f == p.EXPANDED || (this.f19783b == n.INTERSTITIAL && !this.f19794m)) {
            m();
        }
    }

    final boolean a() {
        l lVar = this.f19798q;
        if (lVar != null) {
            return lVar.b();
        }
        return true;
    }

    final boolean a(JsResult jsResult) {
        l lVar = this.f19798q;
        if (lVar != null) {
            return lVar.a();
        }
        jsResult.confirm();
        return true;
    }

    public final c.C0370c b() {
        return this.f19792k.c() ? this.f19790i : this.f19789h;
    }

    protected final void b(boolean z) {
        if (z == o()) {
            return;
        }
        this.f19785d.setCloseVisible(!z);
    }

    final boolean c() {
        Activity activity = this.f19795n.get();
        if (activity == null || b() == null) {
            return false;
        }
        if (this.f19783b != n.INLINE) {
            return true;
        }
        return h.a(activity);
    }

    public final void d() {
        this.f19797p.a();
        try {
            this.f19799r.a();
        } catch (IllegalArgumentException e2) {
            if (!e2.getMessage().contains("Receiver not registered")) {
                throw e2;
            }
        }
        if (!this.f19794m) {
            a(true);
        }
        u.a(this.f19785d);
        k();
        l();
        n();
        p();
        this.f19796o = null;
        u.a(this.f19784c);
        u.a(this.f19785d);
        this.y = true;
    }

    final void e() {
        b bVar;
        if (this.f19783b != n.INTERSTITIAL || (bVar = this.f19788g) == null) {
            return;
        }
        bVar.g();
    }

    protected final void f() {
        ViewGroup.LayoutParams layoutParams;
        c.C0370c c0370c;
        if (this.f19789h == null || this.f19787f == p.LOADING || this.f19787f == p.HIDDEN) {
            return;
        }
        if (this.f19787f == p.EXPANDED || this.f19783b == n.INTERSTITIAL) {
            n();
        }
        if (this.f19787f != p.RESIZED && this.f19787f != p.EXPANDED) {
            if (this.f19787f == p.DEFAULT) {
                this.f19784c.setVisibility(4);
                a(p.HIDDEN);
                return;
            }
            return;
        }
        if (!this.f19792k.c() || (c0370c = this.f19790i) == null) {
            this.f19785d.removeView(this.f19789h);
            this.f19784c.addView(this.f19789h, new FrameLayout.LayoutParams(-1, -1));
            this.f19784c.setVisibility(0);
        } else {
            l();
            this.f19785d.removeView(c0370c);
        }
        c cVar = this.f19793l;
        if (e.this.f19789h != null && cVar.f19810a > 0 && cVar.f19811b > 0 && (layoutParams = e.this.f19789h.getLayoutParams()) != null) {
            layoutParams.width = cVar.f19810a;
            layoutParams.height = cVar.f19811b;
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
            }
            e.this.f19789h.setLayoutParams(layoutParams);
        }
        u.a(this.f19785d);
        a(p.DEFAULT);
    }

    final void g() {
        b bVar = this.f19788g;
        if (bVar != null) {
            bVar.c();
        }
    }

    final ViewGroup h() {
        ViewGroup viewGroup = this.f19796o;
        if (viewGroup != null) {
            return viewGroup;
        }
        View a2 = u.a(this.f19795n.get(), this.f19784c);
        return a2 instanceof ViewGroup ? (ViewGroup) a2 : this.f19784c;
    }

    final ViewGroup i() {
        if (this.f19796o == null) {
            this.f19796o = h();
        }
        return this.f19796o;
    }

    public final void j() {
        if (this.y || this.f19787f == p.LOADING || this.f19787f == p.HIDDEN || this.f19789h == null) {
            return;
        }
        Context context = this.f19782a;
        if (this.z != null) {
            p();
        }
        this.z = new sg.bigo.ads.core.mraid.a(this.A, context.getApplicationContext(), new a.InterfaceC0368a() { // from class: sg.bigo.ads.core.mraid.e.7
            @Override // sg.bigo.ads.core.mraid.a.InterfaceC0368a
            public final void a(float f2) {
                e.this.f19791j.c("mraidbridge.notifyAudioVolumeChangeEvent(" + f2 + ");");
            }
        });
        context.getApplicationContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.z);
    }
}
