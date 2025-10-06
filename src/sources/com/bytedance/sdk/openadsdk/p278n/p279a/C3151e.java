package com.bytedance.sdk.openadsdk.p278n.p279a;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: PAGMrcTrackerManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.n.a.e */
/* loaded from: classes2.dex */
public class C3151e {

    /* renamed from: a */
    private static final Map<Integer, AbstractC3148b> f12994a = new ConcurrentHashMap();

    /* renamed from: a */
    public static void m18173a(View view, AbstractC2944q abstractC2944q, int i2) {
        if (view == null || abstractC2944q == null || abstractC2944q.mo16276aB()) {
            return;
        }
        boolean m18180c = m18180c(abstractC2944q);
        if (C2947t.m16460b(abstractC2944q)) {
            i2 = -1;
        }
        m18176a(m18171a(view, abstractC2944q, m18180c, i2));
    }

    /* renamed from: c */
    private static boolean m18180c(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null) {
            return false;
        }
        String m18276a = C3164ac.m18276a(abstractC2944q);
        return ((("open_ad".equals(m18276a) || "fullscreen_interstitial_ad".equals(m18276a) || "rewarded_video".equals(m18276a)) && !C2947t.m16460b(abstractC2944q)) && abstractC2944q.mo16398o() != 5) && AbstractC2944q.m16212c(abstractC2944q) && abstractC2944q.mo16236K() != null;
    }

    /* renamed from: a */
    private static AbstractC3148b m18171a(View view, AbstractC2944q abstractC2944q, boolean z, int i2) {
        if (view == null || abstractC2944q == null || abstractC2944q.mo16250Y() == null) {
            return null;
        }
        Integer m18178b = m18178b(abstractC2944q);
        Map<Integer, AbstractC3148b> map = f12994a;
        if (map.containsKey(m18178b)) {
            AbstractC3148b abstractC3148b = map.get(m18178b);
            if (abstractC3148b != null) {
                abstractC3148b.m18155a(view);
            }
            return abstractC3148b;
        }
        AbstractC3148b m18152a = AbstractC3148b.m18152a(z, m18178b, view, abstractC2944q, i2);
        map.put(m18178b, m18152a);
        return m18152a;
    }

    /* renamed from: a */
    private static void m18176a(AbstractC3148b abstractC3148b) {
        if (abstractC3148b == null) {
            return;
        }
        abstractC3148b.mo18153a();
    }

    /* renamed from: a */
    public static void m18175a(AbstractC2944q abstractC2944q, int i2) {
        if (abstractC2944q == null || abstractC2944q.mo16250Y() == null) {
            return;
        }
        m18177a(f12994a.get(m18178b(abstractC2944q)), i2);
    }

    /* renamed from: a */
    public static void m18177a(AbstractC3148b abstractC3148b, int i2) {
        if (abstractC3148b == null) {
            return;
        }
        abstractC3148b.m18154a(i2);
    }

    /* renamed from: a */
    public static void m18174a(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null || abstractC2944q.mo16250Y() == null) {
            return;
        }
        Integer m18178b = m18178b(abstractC2944q);
        Map<Integer, AbstractC3148b> map = f12994a;
        AbstractC3148b abstractC3148b = map.get(m18178b);
        if (abstractC3148b != null) {
            abstractC3148b.m18165j();
        }
        m18179b(m18178b);
        if (map.size() <= 0) {
            C3153g.m18183a();
        }
    }

    /* renamed from: a */
    public static AbstractC3148b m18172a(Integer num) {
        return f12994a.get(num);
    }

    /* renamed from: b */
    public static void m18179b(Integer num) {
        f12994a.remove(num);
    }

    /* renamed from: b */
    public static Integer m18178b(AbstractC2944q abstractC2944q) {
        return Integer.valueOf((abstractC2944q.mo16336bc() + abstractC2944q.mo16250Y()).hashCode());
    }
}
