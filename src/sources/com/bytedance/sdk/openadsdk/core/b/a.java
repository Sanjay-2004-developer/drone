package com.bytedance.sdk.openadsdk.core.b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.i;
import java.lang.ref.WeakReference;

/* compiled from: ClickCreativeListener.java */
/* loaded from: classes2.dex */
public class a extends b {
    private boolean G;
    private WeakReference<InterfaceC0137a> H;
    private int I;

    /* renamed from: a, reason: collision with root package name */
    private boolean f5835a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5836b;

    /* compiled from: ClickCreativeListener.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0137a {
        long getVideoProgress();
    }

    public boolean b() {
        return false;
    }

    public boolean c() {
        return false;
    }

    public a(Context context, q qVar, String str, int i2) {
        super(context, qVar, str, i2);
        this.f5835a = true;
        this.f5836b = false;
        this.G = false;
    }

    public void a(boolean z) {
        this.f5835a = z;
    }

    public void b(boolean z) {
        this.f5836b = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:170:0x0396, code lost:
    
        if (r3.booleanValue() != false) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0384, code lost:
    
        if ((r2 instanceof com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView) == false) goto L177;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0139  */
    @Override // com.bytedance.sdk.openadsdk.core.b.b, com.bytedance.sdk.openadsdk.core.b.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.view.View r35, float r36, float r37, float r38, float r39, android.util.SparseArray<com.bytedance.sdk.openadsdk.core.b.c.a> r40, boolean r41) {
        /*
            Method dump skipped, instructions count: 992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.b.a.a(android.view.View, float, float, float, float, android.util.SparseArray, boolean):void");
    }

    protected boolean a() {
        if (this.f5841e == null) {
            return true;
        }
        int b2 = o.d().b(this.f5841e.aZ());
        int c2 = com.bytedance.sdk.component.utils.o.c(o.a());
        if (b2 == 1) {
            return ac.d(c2);
        }
        if (b2 == 2) {
            return ac.e(c2) || ac.d(c2) || ac.f(c2);
        }
        if (b2 != 3) {
            return b2 != 5 || ac.d(c2) || ac.f(c2);
        }
        return false;
    }

    private boolean h() {
        return q.c(this.f5841e) && this.f5841e.w() == 1;
    }

    private boolean d(View view) {
        if (view == null) {
            return false;
        }
        if (view instanceof NativeVideoTsView) {
            l.c("ClickCreativeListener", "NativeVideoTsView....");
            return true;
        }
        if (view.getId() == i.aE || view.getId() == i.K || view.getId() == i.L || view.getId() == i.M || view.getId() == i.N) {
            l.c("ClickCreativeListener", "tt_video_ad_cover_center_layout....");
            return true;
        }
        if (view.getId() == 520093726 || view.getId() == i.aJ) {
            l.c("ClickCreativeListener", "tt_root_view....");
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        int i2 = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i2 >= viewGroup.getChildCount()) {
                return false;
            }
            if (d(viewGroup.getChildAt(i2))) {
                return true;
            }
            i2++;
        }
    }

    private boolean i() {
        return this instanceof com.bytedance.sdk.openadsdk.core.nativeexpress.f;
    }

    private boolean j() {
        if (this.f5841e == null || i()) {
            return false;
        }
        if (this.f5841e.ad() != 5 && this.f5841e.ad() != 15) {
            return false;
        }
        if (this.I == 0) {
            this.I = this.f5841e.aS();
        }
        StringBuilder sb = new StringBuilder("!isViewVisibility()=");
        sb.append(!b());
        sb.append(",isAutoPlay()=");
        sb.append(a());
        sb.append(",!isCoverPageVisibility()=");
        sb.append(!c());
        l.b("ClickCreativeListener", sb.toString());
        if (this.I == 5 && h() && a() && !b() && !c()) {
            return false;
        }
        int i2 = this.I;
        return i2 == 1 || i2 == 2 || i2 == 5;
    }

    private String b(String str) {
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return "banner_call";
            case "open_ad":
                return "open_ad";
            case "embeded_ad":
                return "feed_call";
            case "interaction":
                return "interaction_call";
            case "slide_banner_ad":
                return "banner_call";
            default:
                return "";
        }
    }

    public void c(boolean z) {
        this.G = z;
    }

    public void a(InterfaceC0137a interfaceC0137a) {
        this.H = new WeakReference<>(interfaceC0137a);
    }
}
