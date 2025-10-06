package sg.bigo.ads.core.player;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import sg.bigo.ads.api.core.C9005a;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p479q.C9113b;
import sg.bigo.ads.common.p480r.C9115a;
import sg.bigo.ads.core.player.p513b.C9344b;

/* renamed from: sg.bigo.ads.core.player.d */
/* loaded from: classes4.dex */
public final class C9348d implements C9005a.a, C9113b.a {

    /* renamed from: a */
    public boolean f27932a;

    /* renamed from: b */
    final Handler f27933b;

    /* renamed from: c */
    private final ArrayList<WeakReference<View>> f27934c;

    /* renamed from: d */
    private final Runnable f27935d;

    /* renamed from: sg.bigo.ads.core.player.d$a */
    public static class a {

        /* renamed from: a */
        private static final C9348d f27937a = new C9348d(0);
    }

    private C9348d() {
        this.f27932a = false;
        this.f27933b = new Handler(Looper.getMainLooper());
        this.f27934c = new ArrayList<>();
        this.f27935d = new Runnable() { // from class: sg.bigo.ads.core.player.d.1
            @Override // java.lang.Runnable
            public final void run() {
                if (C9348d.this.m31625c()) {
                    C9348d.this.f27933b.postDelayed(this, 500L);
                }
            }
        };
        C9060c.m30440a(2, new Runnable() { // from class: sg.bigo.ads.api.core.a.1

            /* renamed from: a */
            final /* synthetic */ a f26050a;

            public AnonymousClass1(a this) {
                r2 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                Iterator it = C9005a.this.f26049b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    a aVar = (a) ((WeakReference) it.next()).get();
                    if (aVar != null && aVar == r2) {
                        z = true;
                        break;
                    }
                }
                if (z) {
                    return;
                }
                C9005a.this.f26049b.add(new WeakReference(r2));
            }
        }, 1L);
    }

    /* synthetic */ C9348d(byte b2) {
        this();
    }

    /* renamed from: d */
    private synchronized void m31621d() {
        m31622e();
        C9080a.m30531a(0, 3, "VideoPlayerManager", "startCheckTask called");
        this.f27933b.post(this.f27935d);
    }

    /* renamed from: e */
    private synchronized void m31622e() {
        C9080a.m30531a(0, 3, "VideoPlayerManager", "removeCheckTask called");
        this.f27933b.removeCallbacksAndMessages(null);
        m31625c();
    }

    @Override // sg.bigo.ads.api.core.C9005a.a
    /* renamed from: a */
    public final void mo30062a() {
        m31621d();
        C9080a.m30531a(0, 3, "VideoPlayerManager", "onActivityResumed");
    }

    @Override // sg.bigo.ads.common.p479q.C9113b.a
    /* renamed from: a */
    public final void mo30686a(int i2) {
        if (i2 == 1) {
            m31621d();
        }
    }

    /* renamed from: a */
    public final synchronized void m31623a(C9344b c9344b) {
        boolean z;
        Iterator<WeakReference<View>> it = this.f27934c.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            View view = it.next().get();
            if (view == null) {
                it.remove();
            } else if (view == c9344b) {
                z = true;
                break;
            }
        }
        if (z) {
            C9080a.m30535b("VideoPlayerManager", "register playerView exist already");
            return;
        }
        this.f27934c.add(new WeakReference<>(c9344b));
        C9080a.m30531a(0, 3, "VideoPlayerManager", "register playerView, size = " + this.f27934c.size());
        m31621d();
        if (!this.f27932a) {
            this.f27932a = true;
            C9113b.m30672a(this);
        }
    }

    @Override // sg.bigo.ads.api.core.C9005a.a
    /* renamed from: b */
    public final void mo30063b() {
        C9080a.m30531a(0, 3, "VideoPlayerManager", "onActivityPaused");
        m31622e();
    }

    /* renamed from: b */
    public final synchronized void m31624b(C9344b c9344b) {
        Iterator<WeakReference<View>> it = this.f27934c.iterator();
        while (it.hasNext()) {
            View view = it.next().get();
            if (view != null) {
                if (view == c9344b) {
                    ((C9344b) view).m31604i();
                }
            }
            it.remove();
        }
        C9080a.m30531a(0, 3, "VideoPlayerManager", "unregister player, size = " + this.f27934c.size());
        if (this.f27934c.isEmpty()) {
            m31622e();
        }
    }

    /* renamed from: c */
    final synchronized boolean m31625c() {
        C9344b c9344b;
        int playStatus;
        if (this.f27934c.isEmpty()) {
            return false;
        }
        Context context = C9025a.f26104a;
        boolean z = context != null && C9113b.m30673a();
        Iterator<WeakReference<View>> it = this.f27934c.iterator();
        View view = null;
        int i2 = 0;
        while (it.hasNext()) {
            View view2 = it.next().get();
            if (view2 instanceof C9344b) {
                if (context == null) {
                    context = view2.getContext();
                }
                float f2 = 0.0f;
                if (C9115a.m30690a(view2, new Rect())) {
                    float height = view2.getHeight() * 1.0f * view2.getWidth();
                    float height2 = r7.height() * 1.0f * r7.width();
                    if (height <= 0.0f) {
                        C9080a.m30531a(0, 3, "ImpressionChecker", "adView is not visible, width or height is 0");
                    } else {
                        f2 = height2 / height;
                    }
                }
                int i3 = (int) (100.0f * f2);
                if (i3 >= i2 && i3 >= 50 && z) {
                    if (i3 == i2) {
                        ((C9344b) view).m31604i();
                    } else {
                        i2 = i3;
                    }
                    view = view2;
                }
                ((C9344b) view2).m31604i();
            } else {
                it.remove();
                C9080a.m30531a(0, 3, "VideoPlayerManager", "playView is recycled, remove it");
            }
        }
        if (view != null && (playStatus = (c9344b = (C9344b) view).getPlayStatus()) != 2 && playStatus != 5 && playStatus != 0) {
            c9344b.m31603h();
        }
        return z;
    }
}
