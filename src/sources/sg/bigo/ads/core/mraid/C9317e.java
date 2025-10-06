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
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p479q.C9113b;
import sg.bigo.ads.common.utils.C9120e;
import sg.bigo.ads.common.utils.C9136u;
import sg.bigo.ads.core.mraid.C9312a;
import sg.bigo.ads.core.mraid.C9315c;
import sg.bigo.ads.core.mraid.p510a.C9313a;

/* renamed from: sg.bigo.ads.core.mraid.e */
/* loaded from: classes4.dex */
public final class C9317e {

    /* renamed from: A */
    private final Handler f27658A;

    /* renamed from: B */
    private final C9315c.b f27659B;

    /* renamed from: C */
    private final C9315c.b f27660C;

    /* renamed from: a */
    final Context f27661a;

    /* renamed from: b */
    final EnumC9326n f27662b;

    /* renamed from: c */
    final FrameLayout f27663c;

    /* renamed from: d */
    final C9313a f27664d;

    /* renamed from: e */
    final C9322j f27665e;

    /* renamed from: f */
    EnumC9328p f27666f;

    /* renamed from: g */
    public b f27667g;

    /* renamed from: h */
    public C9315c.c f27668h;

    /* renamed from: i */
    public C9315c.c f27669i;

    /* renamed from: j */
    public final C9315c f27670j;

    /* renamed from: k */
    final C9315c f27671k;

    /* renamed from: l */
    final c f27672l;

    /* renamed from: m */
    public boolean f27673m;

    /* renamed from: n */
    private WeakReference<Activity> f27674n;

    /* renamed from: o */
    private ViewGroup f27675o;

    /* renamed from: p */
    private final f f27676p;

    /* renamed from: q */
    private InterfaceC9324l f27677q;

    /* renamed from: r */
    private e f27678r;

    /* renamed from: s */
    private Integer f27679s;

    /* renamed from: t */
    private final int f27680t;

    /* renamed from: u */
    private int f27681u;

    /* renamed from: v */
    private boolean f27682v;

    /* renamed from: w */
    private EnumC9321i f27683w;

    /* renamed from: x */
    private final C9320h f27684x;

    /* renamed from: y */
    private boolean f27685y;

    /* renamed from: z */
    private C9312a f27686z;

    /* renamed from: sg.bigo.ads.core.mraid.e$a */
    public interface a extends b {
        /* renamed from: a */
        void mo29626a(String str, String str2);
    }

    /* renamed from: sg.bigo.ads.core.mraid.e$b */
    public interface b {
        /* renamed from: a */
        void mo29624a();

        /* renamed from: a */
        void mo29625a(String str, Point point);

        /* renamed from: a */
        boolean mo29627a(Activity activity, int i2);

        /* renamed from: b */
        void mo29628b();

        /* renamed from: b */
        boolean mo29629b(Activity activity, int i2);

        /* renamed from: c */
        void mo29630c();

        /* renamed from: d */
        void mo29631d();

        /* renamed from: e */
        void mo29632e();

        /* renamed from: f */
        void mo29633f();

        /* renamed from: g */
        void mo29634g();
    }

    /* renamed from: sg.bigo.ads.core.mraid.e$c */
    class c {

        /* renamed from: a */
        int f27696a;

        /* renamed from: b */
        int f27697b;

        private c() {
            this.f27696a = -1;
            this.f27697b = -1;
        }

        /* synthetic */ c(C9317e c9317e, byte b2) {
            this();
        }

        /* renamed from: a */
        final void m31472a() {
            int measuredWidth = C9317e.this.f27668h.getMeasuredWidth();
            int measuredHeight = C9317e.this.f27668h.getMeasuredHeight();
            this.f27696a = measuredWidth;
            this.f27697b = measuredHeight;
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.e$d */
    public interface d {
        /* renamed from: a */
        void mo29635a();
    }

    /* renamed from: sg.bigo.ads.core.mraid.e$e */
    class e extends BroadcastReceiver {

        /* renamed from: a */
        Context f27699a;

        /* renamed from: c */
        private int f27701c = -1;

        e() {
        }

        /* renamed from: a */
        public final void m31473a() {
            Context context = this.f27699a;
            if (context != null) {
                context.unregisterReceiver(this);
                this.f27699a = null;
            }
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            int rotation;
            if (this.f27699a == null || !"android.intent.action.CONFIGURATION_CHANGED".equals(intent.getAction()) || (rotation = ((WindowManager) C9317e.this.f27661a.getSystemService("window")).getDefaultDisplay().getRotation()) == this.f27701c) {
                return;
            }
            this.f27701c = rotation;
            C9317e.this.m31451a((Runnable) null);
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.e$f */
    static class f {

        /* renamed from: a */
        final Handler f27702a = new Handler(Looper.getMainLooper());

        /* renamed from: b */
        a f27703b;

        /* renamed from: sg.bigo.ads.core.mraid.e$f$a */
        static class a {

            /* renamed from: a */
            final View[] f27704a;

            /* renamed from: b */
            final Handler f27705b;

            /* renamed from: c */
            Runnable f27706c;

            /* renamed from: d */
            int f27707d;

            /* renamed from: e */
            final Runnable f27708e;

            private a(Handler handler, View[] viewArr) {
                this.f27708e = new Runnable() { // from class: sg.bigo.ads.core.mraid.e.f.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        for (final View view : a.this.f27704a) {
                            if (view.getHeight() > 0 || view.getWidth() > 0) {
                                a.m31475a(a.this);
                            } else {
                                view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: sg.bigo.ads.core.mraid.e.f.a.1.1
                                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                                    public final boolean onPreDraw() {
                                        view.getViewTreeObserver().removeOnPreDrawListener(this);
                                        a.m31475a(a.this);
                                        return true;
                                    }
                                });
                            }
                        }
                    }
                };
                this.f27705b = handler;
                this.f27704a = viewArr;
            }

            /* synthetic */ a(Handler handler, View[] viewArr, byte b2) {
                this(handler, viewArr);
            }

            /* renamed from: a */
            static /* synthetic */ void m31475a(a aVar) {
                Runnable runnable;
                int i2 = aVar.f27707d - 1;
                aVar.f27707d = i2;
                if (i2 != 0 || (runnable = aVar.f27706c) == null) {
                    return;
                }
                runnable.run();
                aVar.f27706c = null;
            }

            /* renamed from: a */
            final void m31476a() {
                this.f27705b.removeCallbacks(this.f27708e);
                this.f27706c = null;
            }
        }

        f() {
        }

        /* renamed from: a */
        final void m31474a() {
            a aVar = this.f27703b;
            if (aVar != null) {
                aVar.m31476a();
                this.f27703b = null;
            }
        }
    }

    public C9317e(Context context, EnumC9326n enumC9326n) {
        this(context, enumC9326n, new C9315c(enumC9326n), new C9315c(EnumC9326n.INTERSTITIAL), new f());
    }

    private C9317e(Context context, EnumC9326n enumC9326n, C9315c c9315c, C9315c c9315c2, f fVar) {
        this.f27666f = EnumC9328p.LOADING;
        this.f27678r = new e();
        this.f27682v = true;
        this.f27683w = EnumC9321i.NONE;
        this.f27673m = true;
        byte b2 = 0;
        this.f27685y = false;
        C9315c.a aVar = new C9315c.a() { // from class: sg.bigo.ads.core.mraid.e.3
            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31422a() {
                C9317e c9317e = C9317e.this;
                c9317e.f27670j.m31412a(C9320h.m31487b(c9317e.f27661a), C9320h.m31483a(c9317e.f27661a), C9320h.m31490d(c9317e.f27661a), C9320h.m31489c(c9317e.f27661a), c9317e.m31464c());
                c9317e.f27670j.m31409a(c9317e.f27662b);
                c9317e.f27670j.m31411a(c9317e.f27670j.m31414b());
                c9317e.f27670j.m31408a(c9317e.f27665e);
                c9317e.m31471j();
                c9317e.m31457a(EnumC9328p.DEFAULT);
                c9317e.f27670j.m31415c("mraidbridge.notifyReadyEvent();");
                if (C9317e.this.f27667g != null) {
                    C9317e.this.f27667g.mo29624a();
                }
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31423a(int i2, int i3, int i4, int i5, C9313a.a aVar2, boolean z) {
                C9317e c9317e = C9317e.this;
                if (c9317e.f27668h == null) {
                    throw new C9316d("Unable to resize after the WebView is destroyed");
                }
                if (c9317e.f27666f == EnumC9328p.LOADING || c9317e.f27666f == EnumC9328p.HIDDEN) {
                    return;
                }
                if (c9317e.f27666f == EnumC9328p.EXPANDED) {
                    throw new C9316d("Not allowed to resize from an already expanded ad");
                }
                if (c9317e.f27662b == EnumC9326n.INTERSTITIAL) {
                    throw new C9316d("Not allowed to resize from an interstitial ad");
                }
                c9317e.f27672l.m31472a();
                Context context2 = c9317e.f27661a;
                int m30723a = C9120e.m30723a(context2, i2);
                int m30723a2 = C9120e.m30723a(context2, i3);
                int m30723a3 = C9120e.m30723a(context2, i4);
                int m30723a4 = C9120e.m30723a(context2, i5);
                int i6 = c9317e.f27665e.f27754g.left + m30723a3;
                int i7 = c9317e.f27665e.f27754g.top + m30723a4;
                Rect rect = new Rect(i6, i7, m30723a + i6, i7 + m30723a2);
                if (!z) {
                    Rect rect2 = c9317e.f27665e.f27750c;
                    if (rect.width() > rect2.width() || rect.height() > rect2.height()) {
                        throw new C9316d("resizeProperties specified a size (" + i2 + ", " + i3 + ") and offset (" + i4 + ", " + i5 + ") that doesn't allow the ad to appear within the max allowed size (" + c9317e.f27665e.f27751d.width() + ", " + c9317e.f27665e.f27751d.height() + ")");
                    }
                    rect.offsetTo(C9317e.m31440a(rect2.left, rect.left, rect2.right - rect.width()), C9317e.m31440a(rect2.top, rect.top, rect2.bottom - rect.height()));
                }
                Rect rect3 = new Rect();
                c9317e.f27664d.m31388a(aVar2, rect, rect3);
                if (!c9317e.f27665e.f27750c.contains(rect3)) {
                    throw new C9316d("resizeProperties specified a size (" + i2 + ", " + i3 + ") and offset (" + i4 + ", " + i5 + ") that doesn't allow the close region to appear within the max allowed size (" + c9317e.f27665e.f27751d.width() + ", " + c9317e.f27665e.f27751d.height() + ")");
                }
                if (!rect.contains(rect3)) {
                    throw new C9316d("resizeProperties specified a size (" + i2 + ", " + m30723a2 + ") and offset (" + i4 + ", " + i5 + ") that don't allow the close region to appear within the resized ad.");
                }
                c9317e.f27664d.setCloseVisible(false);
                c9317e.f27664d.setClosePosition(aVar2);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rect.width(), rect.height());
                layoutParams.leftMargin = rect.left - c9317e.f27665e.f27750c.left;
                layoutParams.topMargin = rect.top - c9317e.f27665e.f27750c.top;
                if (c9317e.f27666f == EnumC9328p.DEFAULT) {
                    c9317e.f27663c.removeView(c9317e.f27668h);
                    c9317e.f27663c.setVisibility(4);
                    c9317e.f27664d.addView(c9317e.f27668h, new FrameLayout.LayoutParams(-1, -1));
                    c9317e.m31470i().addView(c9317e.f27664d, layoutParams);
                } else if (c9317e.f27666f == EnumC9328p.RESIZED) {
                    c9317e.f27664d.setLayoutParams(layoutParams);
                }
                c9317e.f27664d.setClosePosition(aVar2);
                c9317e.m31457a(EnumC9328p.RESIZED);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31424a(String str) {
                C9317e.this.m31452a(str);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31425a(String str, Point point) {
                C9317e.this.m31453a(str, point);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.a
            /* renamed from: a */
            public final void mo31421a(String str, String str2) {
                if (C9317e.this.f27667g == null || !(C9317e.this.f27667g instanceof a)) {
                    return;
                }
                ((a) C9317e.this.f27667g).mo29626a(str, str2);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31426a(String str, boolean z) {
                C9317e.this.m31455a(str, z);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31427a(C9314b c9314b) {
                if (C9317e.this.f27671k.m31416c()) {
                    return;
                }
                C9317e.this.f27670j.m31405a(c9314b);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31428a(boolean z) {
                if (C9317e.this.f27671k.m31416c()) {
                    return;
                }
                C9317e.this.f27670j.m31411a(z);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31429a(boolean z, EnumC9321i enumC9321i) {
                C9317e.this.m31459a(z, enumC9321i);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final boolean mo31430a(JsResult jsResult) {
                return C9317e.this.m31461a(jsResult);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: b */
            public final void mo31431b() {
                if (C9317e.this.f27667g != null) {
                    C9317e.this.f27667g.mo29628b();
                }
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: b */
            public final void mo31432b(boolean z) {
                C9317e.this.m31463b(z);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: c */
            public final void mo31433c() {
                C9317e.this.m31468g();
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: d */
            public final boolean mo31434d() {
                return C9317e.this.m31460a();
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: e */
            public final void mo31435e() {
                C9317e.this.m31466e();
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: f */
            public final void mo31436f() {
                C9317e.this.m31467f();
            }
        };
        this.f27659B = aVar;
        C9315c.b bVar = new C9315c.b() { // from class: sg.bigo.ads.core.mraid.e.4
            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31422a() {
                final C9317e c9317e = C9317e.this;
                c9317e.m31451a(new Runnable() { // from class: sg.bigo.ads.core.mraid.e.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        C9317e.this.f27671k.m31412a(C9320h.m31487b(C9317e.this.f27661a), C9320h.m31483a(C9317e.this.f27661a), C9320h.m31490d(C9317e.this.f27661a), C9320h.m31489c(C9317e.this.f27661a), C9317e.this.m31464c());
                        C9317e.this.f27671k.m31410a(C9317e.this.f27666f);
                        C9317e.this.f27671k.m31409a(C9317e.this.f27662b);
                        C9317e.this.f27671k.m31411a(C9317e.this.f27671k.m31414b());
                        C9317e.this.f27671k.m31415c("mraidbridge.notifyReadyEvent();");
                    }
                });
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31423a(int i2, int i3, int i4, int i5, C9313a.a aVar2, boolean z) {
                throw new C9316d("Not allowed to resize from an expanded state");
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31424a(String str) {
                C9317e.this.m31452a(str);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31425a(String str, Point point) {
                C9317e.this.m31453a(str, point);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31426a(String str, boolean z) {
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31427a(C9314b c9314b) {
                C9317e.this.f27670j.m31405a(c9314b);
                C9317e.this.f27671k.m31405a(c9314b);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31428a(boolean z) {
                C9317e.this.f27670j.m31411a(z);
                C9317e.this.f27671k.m31411a(z);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final void mo31429a(boolean z, EnumC9321i enumC9321i) {
                C9317e.this.m31459a(z, enumC9321i);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: a */
            public final boolean mo31430a(JsResult jsResult) {
                return C9317e.this.m31461a(jsResult);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: b */
            public final void mo31431b() {
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: b */
            public final void mo31432b(boolean z) {
                C9317e.this.m31463b(z);
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: c */
            public final void mo31433c() {
                C9317e.this.m31468g();
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: d */
            public final boolean mo31434d() {
                return C9317e.this.m31460a();
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: e */
            public final void mo31435e() {
                C9317e.this.m31466e();
            }

            @Override // sg.bigo.ads.core.mraid.C9315c.b
            /* renamed from: f */
            public final void mo31436f() {
                C9317e.this.m31467f();
            }
        };
        this.f27660C = bVar;
        this.f27658A = new Handler(Looper.getMainLooper());
        this.f27661a = context;
        this.f27674n = context instanceof Activity ? new WeakReference<>((Activity) context) : new WeakReference<>(null);
        this.f27662b = enumC9326n;
        this.f27670j = c9315c;
        this.f27671k = c9315c2;
        this.f27676p = fVar;
        this.f27672l = new c(this, b2);
        this.f27666f = EnumC9328p.LOADING;
        this.f27665e = new C9322j(context, context.getResources().getDisplayMetrics().density);
        this.f27663c = new FrameLayout(context);
        C9313a c9313a = new C9313a(context);
        this.f27664d = c9313a;
        c9313a.setOnCloseListener(new C9313a.b() { // from class: sg.bigo.ads.core.mraid.e.1
            @Override // sg.bigo.ads.core.mraid.p510a.C9313a.b
            /* renamed from: a */
            public final void mo31389a() {
                C9317e.this.m31467f();
            }
        });
        View view = new View(context);
        view.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.core.mraid.e.2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
        c9313a.addView(view, new FrameLayout.LayoutParams(-1, -1));
        e eVar = this.f27678r;
        eVar.f27699a = context.getApplicationContext();
        if (eVar.f27699a != null) {
            eVar.f27699a.registerReceiver(eVar, new IntentFilter("android.intent.action.CONFIGURATION_CHANGED"));
        }
        c9315c.f27638a = aVar;
        c9315c2.f27638a = bVar;
        this.f27684x = new C9320h();
        this.f27680t = 4871;
    }

    /* renamed from: a */
    static int m31440a(int i2, int i3, int i4) {
        return Math.max(i2, Math.min(i3, i4));
    }

    /* renamed from: a */
    private void m31441a(int i2) {
        Activity activity = this.f27674n.get();
        if (activity == null || !m31444a(this.f27683w)) {
            throw new C9316d("Attempted to lock orientation to unsupported value: " + this.f27683w.name());
        }
        if (this.f27679s == null) {
            this.f27679s = Integer.valueOf(activity.getRequestedOrientation());
        }
        b bVar = this.f27667g;
        if (bVar == null || !bVar.mo29627a(activity, i2)) {
            activity.setRequestedOrientation(i2);
        }
    }

    /* renamed from: a */
    private static void m31442a(WebView webView, boolean z) {
        if (z) {
            webView.stopLoading();
            webView.loadUrl("");
        }
        webView.onPause();
    }

    /* renamed from: a */
    private static boolean m31443a(int i2, int i3) {
        return (i2 & i3) != 0;
    }

    /* renamed from: a */
    private boolean m31444a(EnumC9321i enumC9321i) {
        ActivityInfo activityInfo;
        if (enumC9321i == EnumC9321i.NONE) {
            return true;
        }
        Activity activity = this.f27674n.get();
        if (activity == null) {
            return false;
        }
        try {
            activityInfo = activity.getPackageManager().getActivityInfo(new ComponentName(activity, activity.getClass()), 0);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return m31443a(activityInfo.configChanges, 128) && m31443a(activityInfo.configChanges, 1024);
    }

    /* renamed from: k */
    private void m31445k() {
        this.f27670j.m31403a();
        this.f27668h = null;
    }

    /* renamed from: l */
    private void m31446l() {
        this.f27671k.m31403a();
        this.f27669i = null;
    }

    /* renamed from: m */
    private void m31447m() {
        int i2;
        if (this.f27683w != EnumC9321i.NONE) {
            i2 = this.f27683w.f27747d;
        } else {
            if (this.f27682v) {
                m31448n();
                return;
            }
            Activity activity = this.f27674n.get();
            if (activity == null) {
                throw new C9316d("Unable to set MRAID expand orientation to 'none'; expected passed in Activity Context.");
            }
            i2 = C9113b.m30670a(activity);
        }
        m31441a(i2);
    }

    /* renamed from: n */
    private void m31448n() {
        Integer num;
        m31470i().setSystemUiVisibility(this.f27681u);
        Activity activity = this.f27674n.get();
        if (activity != null && (num = this.f27679s) != null) {
            b bVar = this.f27667g;
            if (bVar != null && bVar.mo29629b(activity, num.intValue())) {
                return;
            } else {
                activity.setRequestedOrientation(this.f27679s.intValue());
            }
        }
        this.f27679s = null;
    }

    /* renamed from: o */
    private boolean m31449o() {
        return !this.f27664d.f27611a.isVisible();
    }

    /* renamed from: p */
    private void m31450p() {
        if (this.f27686z != null) {
            this.f27661a.getContentResolver().unregisterContentObserver(this.f27686z);
            this.f27686z = null;
        }
    }

    /* renamed from: a */
    final void m31451a(final Runnable runnable) {
        this.f27676p.m31474a();
        final C9315c.c m31462b = m31462b();
        if (m31462b == null) {
            return;
        }
        f fVar = this.f27676p;
        fVar.f27703b = new f.a(fVar.f27702a, new View[]{this.f27663c, m31462b}, (byte) 0);
        f.a aVar = fVar.f27703b;
        aVar.f27706c = new Runnable() { // from class: sg.bigo.ads.core.mraid.e.6
            @Override // java.lang.Runnable
            public final void run() {
                DisplayMetrics displayMetrics = C9317e.this.f27661a.getResources().getDisplayMetrics();
                C9322j c9322j = C9317e.this.f27665e;
                c9322j.f27748a.set(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
                c9322j.m31499a(c9322j.f27748a, c9322j.f27749b);
                int[] iArr = new int[2];
                ViewGroup m31469h = C9317e.this.m31469h();
                m31469h.getLocationOnScreen(iArr);
                C9322j c9322j2 = C9317e.this.f27665e;
                int i2 = iArr[0];
                int i3 = iArr[1];
                c9322j2.f27750c.set(i2, i3, m31469h.getWidth() + i2, m31469h.getHeight() + i3);
                c9322j2.m31499a(c9322j2.f27750c, c9322j2.f27751d);
                C9317e.this.f27663c.getLocationOnScreen(iArr);
                C9322j c9322j3 = C9317e.this.f27665e;
                int i4 = iArr[0];
                int i5 = iArr[1];
                c9322j3.f27754g.set(i4, i5, C9317e.this.f27663c.getWidth() + i4, C9317e.this.f27663c.getHeight() + i5);
                c9322j3.m31499a(c9322j3.f27754g, c9322j3.f27755h);
                m31462b.getLocationOnScreen(iArr);
                C9322j c9322j4 = C9317e.this.f27665e;
                int i6 = iArr[0];
                int i7 = iArr[1];
                c9322j4.f27752e.set(i6, i7, m31462b.getWidth() + i6, m31462b.getHeight() + i7);
                c9322j4.m31499a(c9322j4.f27752e, c9322j4.f27753f);
                C9317e.this.f27670j.m31408a(C9317e.this.f27665e);
                if (C9317e.this.f27671k.m31416c()) {
                    C9317e.this.f27671k.m31408a(C9317e.this.f27665e);
                }
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        };
        aVar.f27707d = aVar.f27704a.length;
        aVar.f27705b.post(aVar.f27708e);
    }

    /* renamed from: a */
    final void m31452a(String str) {
        MraidVideoActivity.m31382a(this.f27661a, str);
    }

    /* renamed from: a */
    final void m31453a(String str, Point point) {
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if ("tel".equalsIgnoreCase(scheme) || "voicemail".equalsIgnoreCase(scheme) || "sms".equalsIgnoreCase(scheme) || "mailto".equalsIgnoreCase(scheme) || "geo".equalsIgnoreCase(scheme) || "google.streetview".equalsIgnoreCase(scheme)) {
            C9080a.m30532a(2, "MraidController", String.format("Uri scheme %s is not allowed.", parse.getScheme()));
            return;
        }
        b bVar = this.f27667g;
        if (bVar != null) {
            bVar.mo29625a(str, point);
        }
    }

    /* renamed from: a */
    public final void m31454a(String str, d dVar) {
        m31456a(dVar);
        this.f27670j.m31404a(str);
    }

    /* renamed from: a */
    final void m31455a(String str, boolean z) {
        C9313a c9313a;
        C9315c.c cVar;
        if (this.f27668h == null) {
            throw new C9316d("Unable to expand after the WebView is destroyed");
        }
        if (this.f27662b == EnumC9326n.INTERSTITIAL) {
            return;
        }
        if (this.f27666f == EnumC9328p.DEFAULT || this.f27666f == EnumC9328p.RESIZED) {
            m31447m();
            boolean z2 = str != null;
            if (z2) {
                C9315c.c m31395a = C9315c.m31395a(this.f27661a);
                this.f27669i = m31395a;
                if (m31395a == null) {
                    return;
                }
                this.f27671k.m31406a(m31395a);
                this.f27671k.m31413b(str);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (this.f27666f == EnumC9328p.DEFAULT) {
                this.f27681u = m31470i().getSystemUiVisibility();
                m31470i().setSystemUiVisibility(this.f27680t);
                if (z2) {
                    c9313a = this.f27664d;
                    cVar = this.f27669i;
                } else {
                    this.f27672l.m31472a();
                    this.f27663c.removeView(this.f27668h);
                    this.f27663c.setVisibility(4);
                    c9313a = this.f27664d;
                    cVar = this.f27668h;
                }
                c9313a.addView(cVar, layoutParams);
                m31470i().addView(this.f27664d, new FrameLayout.LayoutParams(-1, -1));
            } else if (this.f27666f == EnumC9328p.RESIZED && z2) {
                this.f27664d.removeView(this.f27668h);
                this.f27663c.addView(this.f27668h, layoutParams);
                this.f27663c.setVisibility(4);
                this.f27664d.addView(this.f27669i, layoutParams);
            }
            this.f27664d.setLayoutParams(layoutParams);
            m31463b(z);
            m31457a(EnumC9328p.EXPANDED);
        }
    }

    /* renamed from: a */
    public final void m31456a(d dVar) {
        C9315c.c m31395a = C9315c.m31395a(this.f27661a);
        this.f27668h = m31395a;
        if (m31395a == null) {
            return;
        }
        if (dVar != null) {
            dVar.mo29635a();
        }
        this.f27670j.m31406a(this.f27668h);
        this.f27663c.addView(this.f27668h, new FrameLayout.LayoutParams(-1, -1));
    }

    /* renamed from: a */
    final void m31457a(EnumC9328p enumC9328p) {
        C9080a.m30531a(0, 3, "MraidController", "MRAID state set to ".concat(String.valueOf(enumC9328p)));
        EnumC9328p enumC9328p2 = this.f27666f;
        this.f27666f = enumC9328p;
        this.f27670j.m31410a(enumC9328p);
        if (this.f27671k.f27640c) {
            this.f27671k.m31410a(enumC9328p);
        }
        b bVar = this.f27667g;
        if (bVar != null) {
            if (enumC9328p == EnumC9328p.EXPANDED) {
                bVar.mo29631d();
            } else if ((enumC9328p2 == EnumC9328p.EXPANDED && enumC9328p == EnumC9328p.DEFAULT) || enumC9328p == EnumC9328p.HIDDEN) {
                bVar.mo29633f();
            } else if ((enumC9328p2 == EnumC9328p.RESIZED && enumC9328p == EnumC9328p.DEFAULT) || enumC9328p == EnumC9328p.RESIZED) {
                bVar.mo29632e();
            }
        }
        m31451a((Runnable) null);
    }

    /* renamed from: a */
    public final void m31458a(boolean z) {
        this.f27673m = true;
        m31450p();
        C9315c.c cVar = this.f27668h;
        if (cVar != null) {
            m31442a(cVar, z);
        }
        C9315c.c cVar2 = this.f27669i;
        if (cVar2 != null) {
            m31442a(cVar2, z);
        }
    }

    /* renamed from: a */
    final void m31459a(boolean z, EnumC9321i enumC9321i) {
        if (!m31444a(enumC9321i)) {
            throw new C9316d("Unable to force orientation to ".concat(String.valueOf(enumC9321i)));
        }
        this.f27682v = z;
        this.f27683w = enumC9321i;
        if (this.f27666f == EnumC9328p.EXPANDED || (this.f27662b == EnumC9326n.INTERSTITIAL && !this.f27673m)) {
            m31447m();
        }
    }

    /* renamed from: a */
    final boolean m31460a() {
        InterfaceC9324l interfaceC9324l = this.f27677q;
        if (interfaceC9324l != null) {
            return interfaceC9324l.m31501b();
        }
        return true;
    }

    /* renamed from: a */
    final boolean m31461a(JsResult jsResult) {
        InterfaceC9324l interfaceC9324l = this.f27677q;
        if (interfaceC9324l != null) {
            return interfaceC9324l.m31500a();
        }
        jsResult.confirm();
        return true;
    }

    /* renamed from: b */
    public final C9315c.c m31462b() {
        return this.f27671k.m31416c() ? this.f27669i : this.f27668h;
    }

    /* renamed from: b */
    protected final void m31463b(boolean z) {
        if (z == m31449o()) {
            return;
        }
        this.f27664d.setCloseVisible(!z);
    }

    /* renamed from: c */
    final boolean m31464c() {
        Activity activity = this.f27674n.get();
        if (activity == null || m31462b() == null) {
            return false;
        }
        if (this.f27662b != EnumC9326n.INLINE) {
            return true;
        }
        return C9320h.m31482a(activity);
    }

    /* renamed from: d */
    public final void m31465d() {
        this.f27676p.m31474a();
        try {
            this.f27678r.m31473a();
        } catch (IllegalArgumentException e2) {
            if (!e2.getMessage().contains("Receiver not registered")) {
                throw e2;
            }
        }
        if (!this.f27673m) {
            m31458a(true);
        }
        C9136u.m30809a(this.f27664d);
        m31445k();
        m31446l();
        m31448n();
        m31450p();
        this.f27675o = null;
        C9136u.m30809a(this.f27663c);
        C9136u.m30809a(this.f27664d);
        this.f27685y = true;
    }

    /* renamed from: e */
    final void m31466e() {
        b bVar;
        if (this.f27662b != EnumC9326n.INTERSTITIAL || (bVar = this.f27667g) == null) {
            return;
        }
        bVar.mo29634g();
    }

    /* renamed from: f */
    protected final void m31467f() {
        ViewGroup.LayoutParams layoutParams;
        C9315c.c cVar;
        if (this.f27668h == null || this.f27666f == EnumC9328p.LOADING || this.f27666f == EnumC9328p.HIDDEN) {
            return;
        }
        if (this.f27666f == EnumC9328p.EXPANDED || this.f27662b == EnumC9326n.INTERSTITIAL) {
            m31448n();
        }
        if (this.f27666f != EnumC9328p.RESIZED && this.f27666f != EnumC9328p.EXPANDED) {
            if (this.f27666f == EnumC9328p.DEFAULT) {
                this.f27663c.setVisibility(4);
                m31457a(EnumC9328p.HIDDEN);
                return;
            }
            return;
        }
        if (!this.f27671k.m31416c() || (cVar = this.f27669i) == null) {
            this.f27664d.removeView(this.f27668h);
            this.f27663c.addView(this.f27668h, new FrameLayout.LayoutParams(-1, -1));
            this.f27663c.setVisibility(0);
        } else {
            m31446l();
            this.f27664d.removeView(cVar);
        }
        c cVar2 = this.f27672l;
        if (C9317e.this.f27668h != null && cVar2.f27696a > 0 && cVar2.f27697b > 0 && (layoutParams = C9317e.this.f27668h.getLayoutParams()) != null) {
            layoutParams.width = cVar2.f27696a;
            layoutParams.height = cVar2.f27697b;
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
            }
            C9317e.this.f27668h.setLayoutParams(layoutParams);
        }
        C9136u.m30809a(this.f27664d);
        m31457a(EnumC9328p.DEFAULT);
    }

    /* renamed from: g */
    final void m31468g() {
        b bVar = this.f27667g;
        if (bVar != null) {
            bVar.mo29630c();
        }
    }

    /* renamed from: h */
    final ViewGroup m31469h() {
        ViewGroup viewGroup = this.f27675o;
        if (viewGroup != null) {
            return viewGroup;
        }
        View m30808a = C9136u.m30808a(this.f27674n.get(), this.f27663c);
        return m30808a instanceof ViewGroup ? (ViewGroup) m30808a : this.f27663c;
    }

    /* renamed from: i */
    final ViewGroup m31470i() {
        if (this.f27675o == null) {
            this.f27675o = m31469h();
        }
        return this.f27675o;
    }

    /* renamed from: j */
    public final void m31471j() {
        if (this.f27685y || this.f27666f == EnumC9328p.LOADING || this.f27666f == EnumC9328p.HIDDEN || this.f27668h == null) {
            return;
        }
        Context context = this.f27661a;
        if (this.f27686z != null) {
            m31450p();
        }
        this.f27686z = new C9312a(this.f27658A, context.getApplicationContext(), new C9312a.a() { // from class: sg.bigo.ads.core.mraid.e.7
            @Override // sg.bigo.ads.core.mraid.C9312a.a
            /* renamed from: a */
            public final void mo31383a(float f2) {
                C9317e.this.f27670j.m31415c("mraidbridge.notifyAudioVolumeChangeEvent(" + f2 + ");");
            }
        });
        context.getApplicationContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.f27686z);
    }
}
