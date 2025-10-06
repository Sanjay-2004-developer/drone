package com.bytedance.sdk.openadsdk.n.a;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: PAGMrcTrackerManager.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<Integer, b> f7626a = new ConcurrentHashMap();

    public static void a(View view, q qVar, int i2) {
        if (view == null || qVar == null || qVar.aB()) {
            return;
        }
        boolean c2 = c(qVar);
        if (t.b(qVar)) {
            i2 = -1;
        }
        a(a(view, qVar, c2, i2));
    }

    private static boolean c(q qVar) {
        if (qVar == null) {
            return false;
        }
        String a2 = ac.a(qVar);
        return ((("open_ad".equals(a2) || "fullscreen_interstitial_ad".equals(a2) || "rewarded_video".equals(a2)) && !t.b(qVar)) && qVar.o() != 5) && q.c(qVar) && qVar.K() != null;
    }

    private static b a(View view, q qVar, boolean z, int i2) {
        if (view == null || qVar == null || qVar.Y() == null) {
            return null;
        }
        Integer b2 = b(qVar);
        Map<Integer, b> map = f7626a;
        if (map.containsKey(b2)) {
            b bVar = map.get(b2);
            if (bVar != null) {
                bVar.a(view);
            }
            return bVar;
        }
        b a2 = b.a(z, b2, view, qVar, i2);
        map.put(b2, a2);
        return a2;
    }

    private static void a(b bVar) {
        if (bVar == null) {
            return;
        }
        bVar.a();
    }

    public static void a(q qVar, int i2) {
        if (qVar == null || qVar.Y() == null) {
            return;
        }
        a(f7626a.get(b(qVar)), i2);
    }

    public static void a(b bVar, int i2) {
        if (bVar == null) {
            return;
        }
        bVar.a(i2);
    }

    public static void a(q qVar) {
        if (qVar == null || qVar.Y() == null) {
            return;
        }
        Integer b2 = b(qVar);
        Map<Integer, b> map = f7626a;
        b bVar = map.get(b2);
        if (bVar != null) {
            bVar.j();
        }
        b(b2);
        if (map.size() <= 0) {
            g.a();
        }
    }

    public static b a(Integer num) {
        return f7626a.get(num);
    }

    public static void b(Integer num) {
        f7626a.remove(num);
    }

    public static Integer b(q qVar) {
        return Integer.valueOf((qVar.bc() + qVar.Y()).hashCode());
    }
}
