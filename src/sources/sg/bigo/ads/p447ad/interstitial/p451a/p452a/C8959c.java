package sg.bigo.ads.p447ad.interstitial.p451a.p452a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.URLUtil;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sg.bigo.ads.api.InterfaceC8983Ad;
import sg.bigo.ads.api.core.C9009e;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9016l;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p467h.C9071c;
import sg.bigo.ads.common.p467h.C9072d;
import sg.bigo.ads.common.p467h.InterfaceC9073e;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9120e;
import sg.bigo.ads.common.utils.C9136u;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.core.p504f.p505a.C9269a;
import sg.bigo.ads.core.p504f.p505a.C9299p;
import sg.bigo.ads.core.player.C9347c;
import sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8963c;

/* renamed from: sg.bigo.ads.ad.interstitial.a.a.c */
/* loaded from: classes4.dex */
public final class C8959c implements InterfaceC8963c {

    /* renamed from: a */
    final InterfaceC9007c f25521a;

    /* renamed from: b */
    final InterfaceC8963c.b f25522b;

    /* renamed from: c */
    View f25523c;

    /* renamed from: d */
    WebView f25524d;

    /* renamed from: e */
    public InterfaceC8963c.a f25525e;

    /* renamed from: g */
    long f25527g;

    /* renamed from: h */
    boolean f25528h;

    /* renamed from: j */
    private final boolean f25530j;

    /* renamed from: l */
    private final C9347c f25532l;

    /* renamed from: m */
    private final C9299p f25533m;

    /* renamed from: n */
    private final InterfaceC8983Ad f25534n;

    /* renamed from: f */
    boolean f25526f = false;

    /* renamed from: i */
    boolean f25529i = false;

    /* renamed from: k */
    private final List<C9269a.a> f25531k = new ArrayList();

    /* renamed from: sg.bigo.ads.ad.interstitial.a.a.c$a */
    class a extends FrameLayout {

        /* renamed from: b */
        private Point f25546b;

        public a(Context context) {
            super(context);
        }

        @Override // android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 1) {
                this.f25546b = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            }
            return super.onTouchEvent(motionEvent);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.a.a.c$b */
    class b implements View.OnTouchListener {

        /* renamed from: a */
        final C9269a.a f25547a;

        /* renamed from: b */
        final ViewConfiguration f25548b;

        /* renamed from: c */
        final int f25549c;

        /* renamed from: d */
        boolean f25550d = false;

        /* renamed from: e */
        float f25551e;

        /* renamed from: f */
        float f25552f;

        public b(Context context, C9269a.a aVar) {
            this.f25547a = aVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f25548b = viewConfiguration;
            this.f25549c = viewConfiguration.getScaledTouchSlop();
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 0) {
                this.f25550d = true;
                this.f25551e = motionEvent.getX();
                this.f25552f = motionEvent.getY();
            } else if (motionEvent.getActionMasked() == 1) {
                if (this.f25550d) {
                    this.f25550d = false;
                    if (Math.abs(this.f25551e - motionEvent.getX()) < this.f25549c && Math.abs(this.f25552f - motionEvent.getY()) < this.f25549c) {
                        C8959c.m29776a(C8959c.this, new Point((int) motionEvent.getX(), (int) motionEvent.getY()), this.f25547a);
                    }
                }
            } else if (motionEvent.getAction() == 3) {
                this.f25550d = false;
            }
            return true;
        }
    }

    public C8959c(InterfaceC8983Ad interfaceC8983Ad, InterfaceC9007c interfaceC9007c, C9347c c9347c, C9299p c9299p, InterfaceC8963c.b bVar) {
        this.f25532l = c9347c;
        this.f25533m = c9299p;
        this.f25534n = interfaceC8983Ad;
        this.f25521a = interfaceC9007c;
        this.f25522b = bVar;
        if (c9299p != null) {
            Iterator<C9269a> it = c9299p.f27541A.iterator();
            while (it.hasNext()) {
                List<C9269a.a> list = it.next().f27469b;
                if (list != null) {
                    for (C9269a.a aVar : list) {
                        if (aVar.m31273a() && aVar.m31274b()) {
                            this.f25531k.add(aVar);
                        }
                    }
                    for (C9269a.a aVar2 : list) {
                        if (aVar2.m31273a() && aVar2.m31275c()) {
                            this.f25531k.add(aVar2);
                        }
                    }
                }
            }
        }
        this.f25530j = !this.f25531k.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29774a(final Context context, final List<C9269a.a> list, final C9269a.a aVar, final int i2) {
        C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.a.c.1
            @Override // java.lang.Runnable
            public final void run() {
                if (C8959c.this.f25526f) {
                    C9080a.m30531a(0, 3, "StaticVastCompanion", "static vast companion destroyed, stop preload.");
                    return;
                }
                if (list.isEmpty()) {
                    C9080a.m30531a(0, 3, "StaticVastCompanion", "image list empty, stop preload.");
                    if (C8959c.this.f25522b != null) {
                        InterfaceC8963c.b bVar = C8959c.this.f25522b;
                        InterfaceC9007c interfaceC9007c = C8959c.this.f25521a;
                        long elapsedRealtime = SystemClock.elapsedRealtime() - C8959c.this.f25527g;
                        C9269a.a aVar2 = aVar;
                        String str = aVar2 == null ? null : aVar2.f27471b;
                        int i3 = i2 - 1;
                        C9269a.a aVar3 = aVar;
                        bVar.mo29770a(interfaceC9007c, elapsedRealtime, str, i3, aVar3 != null ? aVar3.f27474e : null, "load failed");
                        return;
                    }
                    return;
                }
                final C9269a.a aVar4 = (C9269a.a) list.remove(0);
                String str2 = aVar4.f27471b;
                C9080a.m30531a(0, 3, "StaticVastCompanion", "try to preload image: ".concat(String.valueOf(str2)));
                if (URLUtil.isNetworkUrl(str2)) {
                    C9071c.m30485a(str2, C8959c.this.f25521a.mo30100aa(), new InterfaceC9073e() { // from class: sg.bigo.ads.ad.interstitial.a.a.c.1.1
                        @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                        /* renamed from: a */
                        public final void mo29500a(int i4, String str3, String str4) {
                            C9080a.m30531a(0, 3, "StaticVastCompanion", "image load failed: " + str3 + ", try to preload next image.");
                            C8959c.this.m29774a(context, list, aVar4, i2 + 1);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                        /* renamed from: a */
                        public final void mo29501a(Bitmap bitmap, C9072d c9072d) {
                            String str3;
                            C9080a.m30531a(0, 3, "StaticVastCompanion", "image load success.");
                            final C8959c c8959c = C8959c.this;
                            Context context2 = context;
                            final C9269a.a aVar5 = aVar4;
                            int i4 = i2;
                            C9080a.m30531a(0, 3, "StaticVastCompanion", "try to handle image.");
                            WebView webView = null;
                            if (aVar5.m31274b()) {
                                C9080a.m30531a(0, 3, "StaticVastCompanion", "handle jpg/png image.");
                                AdImageView adImageView = new AdImageView(context2);
                                adImageView.setImageBitmap(bitmap);
                                adImageView.setOnTouchListener(c8959c.new b(context2, aVar5));
                                str3 = null;
                                webView = adImageView;
                            } else if (aVar5.m31275c()) {
                                C9080a.m30531a(0, 3, "StaticVastCompanion", "handle gif image.");
                                try {
                                    File file = new File(c9072d.f26311d);
                                    if (file.exists()) {
                                        URI uri = file.toURI();
                                        WebView webView2 = new WebView(context2);
                                        webView2.getSettings().setAllowFileAccess(true);
                                        webView2.getSettings().setAllowFileAccessFromFileURLs(false);
                                        webView2.getSettings().setAllowUniversalAccessFromFileURLs(false);
                                        if (uri.toString().startsWith(AdPayload.FILE_SCHEME)) {
                                            webView2.getSettings().setJavaScriptEnabled(false);
                                        } else {
                                            webView2.getSettings().setJavaScriptEnabled(true);
                                        }
                                        webView2.loadUrl(uri.toString());
                                        webView2.getSettings().setLoadWithOverviewMode(true);
                                        webView2.getSettings().setUseWideViewPort(true);
                                        webView2.setOnTouchListener(c8959c.new b(context2, aVar5));
                                        c8959c.f25524d = webView2;
                                        str3 = null;
                                        webView = webView2;
                                    } else {
                                        C9080a.m30531a(0, 3, "StaticVastCompanion", "gif image file is not exists.");
                                        str3 = "git file not exists";
                                    }
                                } catch (Exception e2) {
                                    str3 = e2.toString();
                                }
                            } else {
                                str3 = null;
                            }
                            if (webView == null) {
                                if (c8959c.f25522b != null) {
                                    c8959c.f25529i = true;
                                    c8959c.f25522b.mo29770a(c8959c.f25521a, SystemClock.elapsedRealtime() - c8959c.f25527g, aVar5.f27471b, i4, aVar5.f27474e, str3);
                                    return;
                                }
                                return;
                            }
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            if (width <= 0 || height <= 0) {
                                width = C9120e.m30723a(context2, aVar5.f27472c);
                                height = C9120e.m30723a(context2, aVar5.f27473d);
                            }
                            float f2 = context2.getResources().getDisplayMetrics().widthPixels;
                            float m30725c = C9120e.m30725c(context2);
                            if (f2 > 0.0f && m30725c > 0.0f) {
                                float f3 = height;
                                float f4 = width;
                                float f5 = (f3 * f2) / f4;
                                if (f5 > m30725c) {
                                    f2 = (f4 * m30725c) / f3;
                                } else {
                                    m30725c = f5;
                                }
                                width = (int) f2;
                                height = (int) m30725c;
                            }
                            FrameLayout.LayoutParams layoutParams = (width <= 0 || height <= 0) ? new FrameLayout.LayoutParams(-1, -1) : new FrameLayout.LayoutParams(width, height, 17);
                            final a aVar6 = c8959c.new a(context2);
                            aVar6.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.interstitial.a.a.c.2
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    C8959c.m29776a(C8959c.this, aVar6.f25546b, aVar5);
                                }
                            });
                            aVar6.addView(webView, layoutParams);
                            c8959c.f25523c = aVar6;
                            if (c8959c.f25522b != null) {
                                c8959c.f25528h = true;
                                c8959c.f25522b.mo29769a(c8959c.f25521a, SystemClock.elapsedRealtime() - c8959c.f25527g, aVar5.f27471b, i4, aVar5.f27474e);
                            }
                        }
                    });
                    return;
                }
                C9080a.m30531a(0, 3, "StaticVastCompanion", "image url is invalid: " + str2 + ", try to preload next image.");
                C8959c.this.m29774a(context, list, aVar4, i2 + 1);
            }
        });
    }

    /* renamed from: a */
    static /* synthetic */ void m29776a(C8959c c8959c, Point point, C9269a.a aVar) {
        C9080a.m30531a(0, 3, "StaticVastCompanion", "handle ad click.");
        C9009e m29766a = C8957a.m29766a(c8959c.f25534n, c8959c.f25521a, null, c8959c.f25533m, c8959c.f25532l, aVar);
        InterfaceC8963c.a aVar2 = c8959c.f25525e;
        if (aVar2 != null) {
            aVar2.mo29785a(point, m29766a);
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: a */
    public final View mo29752a() {
        return this.f25523c;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: a */
    public final void mo29753a(int i2) {
        C9347c c9347c;
        if (i2 != 1 || (c9347c = this.f25532l) == null) {
            return;
        }
        c9347c.m31620b();
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: a */
    public final boolean mo29754a(Context context) {
        String str;
        if (!this.f25530j) {
            str = "image resource is disable.";
        } else if (this.f25526f) {
            str = "static vast companion destroyed, stop preload.";
        } else {
            if (!this.f25531k.isEmpty()) {
                this.f25527g = SystemClock.elapsedRealtime();
                InterfaceC8963c.b bVar = this.f25522b;
                if (bVar != null) {
                    bVar.mo29767a(this.f25521a);
                }
                m29774a(context, this.f25531k, null, 0);
                return true;
            }
            str = "image list empty, stop preload.";
        }
        C9080a.m30531a(0, 3, "StaticVastCompanion", str);
        return false;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: b */
    public final boolean mo29755b() {
        return (this.f25526f || this.f25523c == null) ? false : true;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: c */
    public final void mo29756c() {
        C9080a.m30531a(0, 3, "StaticVastCompanion", "release");
        WebView webView = this.f25524d;
        if (webView != null) {
            webView.setOnTouchListener(null);
            this.f25524d.destroy();
            this.f25524d = null;
        }
        View view = this.f25523c;
        if (view != null) {
            C9136u.m30809a(view);
            this.f25523c = null;
        }
        InterfaceC8983Ad interfaceC8983Ad = this.f25534n;
        if (interfaceC8983Ad instanceof InterfaceC9016l) {
            ((InterfaceC9016l) interfaceC8983Ad).mo29566m();
        }
        this.f25526f = true;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: d */
    public final void mo29757d() {
        InterfaceC8963c.b bVar;
        if (this.f25529i || this.f25528h || (bVar = this.f25522b) == null || this.f25527g <= 0) {
            return;
        }
        bVar.mo29768a(this.f25521a, SystemClock.elapsedRealtime() - this.f25527g);
    }
}
