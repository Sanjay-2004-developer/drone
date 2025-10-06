package sg.bigo.ads.core.player;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import sg.bigo.ads.api.core.a;
import sg.bigo.ads.common.q.b;

/* loaded from: classes4.dex */
public final class d implements a.InterfaceC0338a, b.a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f20026a;

    /* renamed from: b, reason: collision with root package name */
    final Handler f20027b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList<WeakReference<View>> f20028c;

    /* renamed from: d, reason: collision with root package name */
    private final Runnable f20029d;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final d f20031a = new d(0);
    }

    private d() {
        this.f20026a = false;
        this.f20027b = new Handler(Looper.getMainLooper());
        this.f20028c = new ArrayList<>();
        this.f20029d = new Runnable() { // from class: sg.bigo.ads.core.player.d.1
            @Override // java.lang.Runnable
            public final void run() {
                if (d.this.c()) {
                    d.this.f20027b.postDelayed(this, 500L);
                }
            }
        };
        sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.api.core.a.1

            /* renamed from: a */
            final /* synthetic */ InterfaceC0338a f18278a;

            public AnonymousClass1(InterfaceC0338a this) {
                r2 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                Iterator it = a.this.f18277b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    InterfaceC0338a interfaceC0338a = (InterfaceC0338a) ((WeakReference) it.next()).get();
                    if (interfaceC0338a != null && interfaceC0338a == r2) {
                        z = true;
                        break;
                    }
                }
                if (z) {
                    return;
                }
                a.this.f18277b.add(new WeakReference(r2));
            }
        }, 1L);
    }

    /* synthetic */ d(byte b2) {
        this();
    }

    private synchronized void d() {
        e();
        sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayerManager", "startCheckTask called");
        this.f20027b.post(this.f20029d);
    }

    private synchronized void e() {
        sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayerManager", "removeCheckTask called");
        this.f20027b.removeCallbacksAndMessages(null);
        c();
    }

    @Override // sg.bigo.ads.api.core.a.InterfaceC0338a
    public final void a() {
        d();
        sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayerManager", "onActivityResumed");
    }

    @Override // sg.bigo.ads.common.q.b.a
    public final void a(int i2) {
        if (i2 == 1) {
            d();
        }
    }

    public final synchronized void a(sg.bigo.ads.core.player.b.b bVar) {
        boolean z;
        Iterator<WeakReference<View>> it = this.f20028c.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            View view = it.next().get();
            if (view == null) {
                it.remove();
            } else if (view == bVar) {
                z = true;
                break;
            }
        }
        if (z) {
            sg.bigo.ads.common.k.a.b("VideoPlayerManager", "register playerView exist already");
            return;
        }
        this.f20028c.add(new WeakReference<>(bVar));
        sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayerManager", "register playerView, size = " + this.f20028c.size());
        d();
        if (!this.f20026a) {
            this.f20026a = true;
            sg.bigo.ads.common.q.b.a(this);
        }
    }

    @Override // sg.bigo.ads.api.core.a.InterfaceC0338a
    public final void b() {
        sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayerManager", "onActivityPaused");
        e();
    }

    public final synchronized void b(sg.bigo.ads.core.player.b.b bVar) {
        Iterator<WeakReference<View>> it = this.f20028c.iterator();
        while (it.hasNext()) {
            View view = it.next().get();
            if (view != null) {
                if (view == bVar) {
                    ((sg.bigo.ads.core.player.b.b) view).i();
                }
            }
            it.remove();
        }
        sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayerManager", "unregister player, size = " + this.f20028c.size());
        if (this.f20028c.isEmpty()) {
            e();
        }
    }

    final synchronized boolean c() {
        sg.bigo.ads.core.player.b.b bVar;
        int playStatus;
        if (this.f20028c.isEmpty()) {
            return false;
        }
        Context context = sg.bigo.ads.common.b.a.f18332a;
        boolean z = context != null && sg.bigo.ads.common.q.b.a();
        Iterator<WeakReference<View>> it = this.f20028c.iterator();
        View view = null;
        int i2 = 0;
        while (it.hasNext()) {
            View view2 = it.next().get();
            if (view2 instanceof sg.bigo.ads.core.player.b.b) {
                if (context == null) {
                    context = view2.getContext();
                }
                float f2 = 0.0f;
                if (sg.bigo.ads.common.r.a.a(view2, new Rect())) {
                    float height = view2.getHeight() * 1.0f * view2.getWidth();
                    float height2 = r7.height() * 1.0f * r7.width();
                    if (height <= 0.0f) {
                        sg.bigo.ads.common.k.a.a(0, 3, "ImpressionChecker", "adView is not visible, width or height is 0");
                    } else {
                        f2 = height2 / height;
                    }
                }
                int i3 = (int) (100.0f * f2);
                if (i3 >= i2 && i3 >= 50 && z) {
                    if (i3 == i2) {
                        ((sg.bigo.ads.core.player.b.b) view).i();
                    } else {
                        i2 = i3;
                    }
                    view = view2;
                }
                ((sg.bigo.ads.core.player.b.b) view2).i();
            } else {
                it.remove();
                sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayerManager", "playView is recycled, remove it");
            }
        }
        if (view != null && (playStatus = (bVar = (sg.bigo.ads.core.player.b.b) view).getPlayStatus()) != 2 && playStatus != 5 && playStatus != 0) {
            bVar.h();
        }
        return z;
    }
}
