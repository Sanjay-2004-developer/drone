package sg.bigo.ads.ad.interstitial.a.a;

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
import sg.bigo.ads.ad.interstitial.a.b.c;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.core.l;
import sg.bigo.ads.common.h.d;
import sg.bigo.ads.common.h.e;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.core.f.a.a;
import sg.bigo.ads.core.f.a.p;

/* loaded from: classes4.dex */
public final class c implements sg.bigo.ads.ad.interstitial.a.b.c {

    /* renamed from: a, reason: collision with root package name */
    final sg.bigo.ads.api.core.c f17794a;

    /* renamed from: b, reason: collision with root package name */
    final c.b f17795b;

    /* renamed from: c, reason: collision with root package name */
    View f17796c;

    /* renamed from: d, reason: collision with root package name */
    WebView f17797d;

    /* renamed from: e, reason: collision with root package name */
    public c.a f17798e;

    /* renamed from: g, reason: collision with root package name */
    long f17800g;

    /* renamed from: h, reason: collision with root package name */
    boolean f17801h;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f17803j;

    /* renamed from: l, reason: collision with root package name */
    private final sg.bigo.ads.core.player.c f17805l;

    /* renamed from: m, reason: collision with root package name */
    private final p f17806m;

    /* renamed from: n, reason: collision with root package name */
    private final Ad f17807n;

    /* renamed from: f, reason: collision with root package name */
    boolean f17799f = false;

    /* renamed from: i, reason: collision with root package name */
    boolean f17802i = false;

    /* renamed from: k, reason: collision with root package name */
    private final List<a.C0366a> f17804k = new ArrayList();

    class a extends FrameLayout {

        /* renamed from: b, reason: collision with root package name */
        private Point f17819b;

        public a(Context context) {
            super(context);
        }

        @Override // android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 1) {
                this.f17819b = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            }
            return super.onTouchEvent(motionEvent);
        }
    }

    class b implements View.OnTouchListener {

        /* renamed from: a, reason: collision with root package name */
        final a.C0366a f17820a;

        /* renamed from: b, reason: collision with root package name */
        final ViewConfiguration f17821b;

        /* renamed from: c, reason: collision with root package name */
        final int f17822c;

        /* renamed from: d, reason: collision with root package name */
        boolean f17823d = false;

        /* renamed from: e, reason: collision with root package name */
        float f17824e;

        /* renamed from: f, reason: collision with root package name */
        float f17825f;

        public b(Context context, a.C0366a c0366a) {
            this.f17820a = c0366a;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f17821b = viewConfiguration;
            this.f17822c = viewConfiguration.getScaledTouchSlop();
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 0) {
                this.f17823d = true;
                this.f17824e = motionEvent.getX();
                this.f17825f = motionEvent.getY();
            } else if (motionEvent.getActionMasked() == 1) {
                if (this.f17823d) {
                    this.f17823d = false;
                    if (Math.abs(this.f17824e - motionEvent.getX()) < this.f17822c && Math.abs(this.f17825f - motionEvent.getY()) < this.f17822c) {
                        c.a(c.this, new Point((int) motionEvent.getX(), (int) motionEvent.getY()), this.f17820a);
                    }
                }
            } else if (motionEvent.getAction() == 3) {
                this.f17823d = false;
            }
            return true;
        }
    }

    public c(Ad ad, sg.bigo.ads.api.core.c cVar, sg.bigo.ads.core.player.c cVar2, p pVar, c.b bVar) {
        this.f17805l = cVar2;
        this.f17806m = pVar;
        this.f17807n = ad;
        this.f17794a = cVar;
        this.f17795b = bVar;
        if (pVar != null) {
            Iterator<sg.bigo.ads.core.f.a.a> it = pVar.A.iterator();
            while (it.hasNext()) {
                List<a.C0366a> list = it.next().f19603b;
                if (list != null) {
                    for (a.C0366a c0366a : list) {
                        if (c0366a.a() && c0366a.b()) {
                            this.f17804k.add(c0366a);
                        }
                    }
                    for (a.C0366a c0366a2 : list) {
                        if (c0366a2.a() && c0366a2.c()) {
                            this.f17804k.add(c0366a2);
                        }
                    }
                }
            }
        }
        this.f17803j = !this.f17804k.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final Context context, final List<a.C0366a> list, final a.C0366a c0366a, final int i2) {
        sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.a.c.1
            @Override // java.lang.Runnable
            public final void run() {
                if (c.this.f17799f) {
                    sg.bigo.ads.common.k.a.a(0, 3, "StaticVastCompanion", "static vast companion destroyed, stop preload.");
                    return;
                }
                if (list.isEmpty()) {
                    sg.bigo.ads.common.k.a.a(0, 3, "StaticVastCompanion", "image list empty, stop preload.");
                    if (c.this.f17795b != null) {
                        c.b bVar = c.this.f17795b;
                        sg.bigo.ads.api.core.c cVar = c.this.f17794a;
                        long elapsedRealtime = SystemClock.elapsedRealtime() - c.this.f17800g;
                        a.C0366a c0366a2 = c0366a;
                        String str = c0366a2 == null ? null : c0366a2.f19605b;
                        int i3 = i2 - 1;
                        a.C0366a c0366a3 = c0366a;
                        bVar.a(cVar, elapsedRealtime, str, i3, c0366a3 != null ? c0366a3.f19608e : null, "load failed");
                        return;
                    }
                    return;
                }
                final a.C0366a c0366a4 = (a.C0366a) list.remove(0);
                String str2 = c0366a4.f19605b;
                sg.bigo.ads.common.k.a.a(0, 3, "StaticVastCompanion", "try to preload image: ".concat(String.valueOf(str2)));
                if (URLUtil.isNetworkUrl(str2)) {
                    sg.bigo.ads.common.h.c.a(str2, c.this.f17794a.aa(), new e() { // from class: sg.bigo.ads.ad.interstitial.a.a.c.1.1
                        @Override // sg.bigo.ads.common.h.e
                        public final void a(int i4, String str3, String str4) {
                            sg.bigo.ads.common.k.a.a(0, 3, "StaticVastCompanion", "image load failed: " + str3 + ", try to preload next image.");
                            c.this.a(context, list, c0366a4, i2 + 1);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // sg.bigo.ads.common.h.e
                        public final void a(Bitmap bitmap, d dVar) {
                            String str3;
                            sg.bigo.ads.common.k.a.a(0, 3, "StaticVastCompanion", "image load success.");
                            final c cVar2 = c.this;
                            Context context2 = context;
                            final a.C0366a c0366a5 = c0366a4;
                            int i4 = i2;
                            sg.bigo.ads.common.k.a.a(0, 3, "StaticVastCompanion", "try to handle image.");
                            WebView webView = null;
                            if (c0366a5.b()) {
                                sg.bigo.ads.common.k.a.a(0, 3, "StaticVastCompanion", "handle jpg/png image.");
                                AdImageView adImageView = new AdImageView(context2);
                                adImageView.setImageBitmap(bitmap);
                                adImageView.setOnTouchListener(cVar2.new b(context2, c0366a5));
                                str3 = null;
                                webView = adImageView;
                            } else if (c0366a5.c()) {
                                sg.bigo.ads.common.k.a.a(0, 3, "StaticVastCompanion", "handle gif image.");
                                try {
                                    File file = new File(dVar.f18539d);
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
                                        webView2.setOnTouchListener(cVar2.new b(context2, c0366a5));
                                        cVar2.f17797d = webView2;
                                        str3 = null;
                                        webView = webView2;
                                    } else {
                                        sg.bigo.ads.common.k.a.a(0, 3, "StaticVastCompanion", "gif image file is not exists.");
                                        str3 = "git file not exists";
                                    }
                                } catch (Exception e2) {
                                    str3 = e2.toString();
                                }
                            } else {
                                str3 = null;
                            }
                            if (webView == null) {
                                if (cVar2.f17795b != null) {
                                    cVar2.f17802i = true;
                                    cVar2.f17795b.a(cVar2.f17794a, SystemClock.elapsedRealtime() - cVar2.f17800g, c0366a5.f19605b, i4, c0366a5.f19608e, str3);
                                    return;
                                }
                                return;
                            }
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            if (width <= 0 || height <= 0) {
                                width = sg.bigo.ads.common.utils.e.a(context2, c0366a5.f19606c);
                                height = sg.bigo.ads.common.utils.e.a(context2, c0366a5.f19607d);
                            }
                            float f2 = context2.getResources().getDisplayMetrics().widthPixels;
                            float c2 = sg.bigo.ads.common.utils.e.c(context2);
                            if (f2 > 0.0f && c2 > 0.0f) {
                                float f3 = height;
                                float f4 = width;
                                float f5 = (f3 * f2) / f4;
                                if (f5 > c2) {
                                    f2 = (f4 * c2) / f3;
                                } else {
                                    c2 = f5;
                                }
                                width = (int) f2;
                                height = (int) c2;
                            }
                            FrameLayout.LayoutParams layoutParams = (width <= 0 || height <= 0) ? new FrameLayout.LayoutParams(-1, -1) : new FrameLayout.LayoutParams(width, height, 17);
                            final a aVar = cVar2.new a(context2);
                            aVar.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.interstitial.a.a.c.2
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    c.a(c.this, aVar.f17819b, c0366a5);
                                }
                            });
                            aVar.addView(webView, layoutParams);
                            cVar2.f17796c = aVar;
                            if (cVar2.f17795b != null) {
                                cVar2.f17801h = true;
                                cVar2.f17795b.a(cVar2.f17794a, SystemClock.elapsedRealtime() - cVar2.f17800g, c0366a5.f19605b, i4, c0366a5.f19608e);
                            }
                        }
                    });
                    return;
                }
                sg.bigo.ads.common.k.a.a(0, 3, "StaticVastCompanion", "image url is invalid: " + str2 + ", try to preload next image.");
                c.this.a(context, list, c0366a4, i2 + 1);
            }
        });
    }

    static /* synthetic */ void a(c cVar, Point point, a.C0366a c0366a) {
        sg.bigo.ads.common.k.a.a(0, 3, "StaticVastCompanion", "handle ad click.");
        sg.bigo.ads.api.core.e a2 = sg.bigo.ads.ad.interstitial.a.a.a.a(cVar.f17807n, cVar.f17794a, null, cVar.f17806m, cVar.f17805l, c0366a);
        c.a aVar = cVar.f17798e;
        if (aVar != null) {
            aVar.a(point, a2);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final View a() {
        return this.f17796c;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void a(int i2) {
        sg.bigo.ads.core.player.c cVar;
        if (i2 != 1 || (cVar = this.f17805l) == null) {
            return;
        }
        cVar.b();
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final boolean a(Context context) {
        String str;
        if (!this.f17803j) {
            str = "image resource is disable.";
        } else if (this.f17799f) {
            str = "static vast companion destroyed, stop preload.";
        } else {
            if (!this.f17804k.isEmpty()) {
                this.f17800g = SystemClock.elapsedRealtime();
                c.b bVar = this.f17795b;
                if (bVar != null) {
                    bVar.a(this.f17794a);
                }
                a(context, this.f17804k, null, 0);
                return true;
            }
            str = "image list empty, stop preload.";
        }
        sg.bigo.ads.common.k.a.a(0, 3, "StaticVastCompanion", str);
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final boolean b() {
        return (this.f17799f || this.f17796c == null) ? false : true;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void c() {
        sg.bigo.ads.common.k.a.a(0, 3, "StaticVastCompanion", "release");
        WebView webView = this.f17797d;
        if (webView != null) {
            webView.setOnTouchListener(null);
            this.f17797d.destroy();
            this.f17797d = null;
        }
        View view = this.f17796c;
        if (view != null) {
            u.a(view);
            this.f17796c = null;
        }
        Ad ad = this.f17807n;
        if (ad instanceof l) {
            ((l) ad).m();
        }
        this.f17799f = true;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void d() {
        c.b bVar;
        if (this.f17802i || this.f17801h || (bVar = this.f17795b) == null || this.f17800g <= 0) {
            return;
        }
        bVar.a(this.f17794a, SystemClock.elapsedRealtime() - this.f17800g);
    }
}
