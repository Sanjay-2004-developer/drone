package com.bytedance.sdk.openadsdk.core.p240b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2974f;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import java.lang.ref.WeakReference;

/* compiled from: ClickCreativeListener.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.b.a */
/* loaded from: classes2.dex */
public class C2856a extends C2857b {

    /* renamed from: G */
    private boolean f10771G;

    /* renamed from: H */
    private WeakReference<a> f10772H;

    /* renamed from: I */
    private int f10773I;

    /* renamed from: a */
    private boolean f10774a;

    /* renamed from: b */
    private boolean f10775b;

    /* compiled from: ClickCreativeListener.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.b.a$a */
    public interface a {
        long getVideoProgress();
    }

    /* renamed from: b */
    public boolean mo15471b() {
        return false;
    }

    /* renamed from: c */
    public boolean mo15473c() {
        return false;
    }

    public C2856a(Context context, AbstractC2944q abstractC2944q, String str, int i2) {
        super(context, abstractC2944q, str, i2);
        this.f10774a = true;
        this.f10775b = false;
        this.f10771G = false;
    }

    /* renamed from: a */
    public void m15468a(boolean z) {
        this.f10774a = z;
    }

    /* renamed from: b */
    public void m15470b(boolean z) {
        this.f10775b = z;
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
    @Override // com.bytedance.sdk.openadsdk.core.p240b.C2857b, com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo13882a(android.view.View r35, float r36, float r37, float r38, float r39, android.util.SparseArray<com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c.a> r40, boolean r41) {
        /*
            Method dump skipped, instructions count: 992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.p240b.C2856a.mo13882a(android.view.View, float, float, float, float, android.util.SparseArray, boolean):void");
    }

    /* renamed from: a */
    protected boolean m15469a() {
        if (this.f10781e == null) {
            return true;
        }
        int mo16875b = C2985o.m16727d().mo16875b(this.f10781e.mo16300aZ());
        int m13509c = C2531o.m13509c(C2985o.m16723a());
        if (mo16875b == 1) {
            return C3164ac.m18302d(m13509c);
        }
        if (mo16875b == 2) {
            return C3164ac.m18306e(m13509c) || C3164ac.m18302d(m13509c) || C3164ac.m18309f(m13509c);
        }
        if (mo16875b != 3) {
            return mo16875b != 5 || C3164ac.m18302d(m13509c) || C3164ac.m18309f(m13509c);
        }
        return false;
    }

    /* renamed from: h */
    private boolean m15464h() {
        return AbstractC2944q.m16212c(this.f10781e) && this.f10781e.mo16422w() == 1;
    }

    /* renamed from: d */
    private boolean m15463d(View view) {
        if (view == null) {
            return false;
        }
        if (view instanceof NativeVideoTsView) {
            C2528l.m13482c("ClickCreativeListener", "NativeVideoTsView....");
            return true;
        }
        if (view.getId() == C3174i.f13116aE || view.getId() == C3174i.f13095K || view.getId() == C3174i.f13096L || view.getId() == C3174i.f13097M || view.getId() == C3174i.f13098N) {
            C2528l.m13482c("ClickCreativeListener", "tt_video_ad_cover_center_layout....");
            return true;
        }
        if (view.getId() == 520093726 || view.getId() == C3174i.f13121aJ) {
            C2528l.m13482c("ClickCreativeListener", "tt_root_view....");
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
            if (m15463d(viewGroup.getChildAt(i2))) {
                return true;
            }
            i2++;
        }
    }

    /* renamed from: i */
    private boolean m15465i() {
        return this instanceof C2974f;
    }

    /* renamed from: j */
    private boolean m15466j() {
        if (this.f10781e == null || m15465i()) {
            return false;
        }
        if (this.f10781e.mo16304ad() != 5 && this.f10781e.mo16304ad() != 15) {
            return false;
        }
        if (this.f10773I == 0) {
            this.f10773I = this.f10781e.mo16293aS();
        }
        StringBuilder sb = new StringBuilder("!isViewVisibility()=");
        sb.append(!mo15471b());
        sb.append(",isAutoPlay()=");
        sb.append(m15469a());
        sb.append(",!isCoverPageVisibility()=");
        sb.append(!mo15473c());
        C2528l.m13477b("ClickCreativeListener", sb.toString());
        if (this.f10773I == 5 && m15464h() && m15469a() && !mo15471b() && !mo15473c()) {
            return false;
        }
        int i2 = this.f10773I;
        return i2 == 1 || i2 == 2 || i2 == 5;
    }

    /* renamed from: b */
    private String m15462b(String str) {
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

    /* renamed from: c */
    public void m15472c(boolean z) {
        this.f10771G = z;
    }

    /* renamed from: a */
    public void m15467a(a aVar) {
        this.f10772H = new WeakReference<>(aVar);
    }
}
