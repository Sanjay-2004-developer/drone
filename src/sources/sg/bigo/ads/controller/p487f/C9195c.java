package sg.bigo.ads.controller.p487f;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: sg.bigo.ads.controller.f.c */
/* loaded from: classes4.dex */
public final class C9195c {

    /* renamed from: c */
    private static final C9195c f26972c = new C9195c();

    /* renamed from: a */
    Map<String, Long> f26973a;

    /* renamed from: b */
    public final AtomicInteger f26974b = new AtomicInteger(0);

    private C9195c() {
    }

    /* renamed from: a */
    public static C9195c m30916a() {
        return f26972c;
    }

    /* renamed from: a */
    static boolean m30917a(Map<String, Long> map, String str) {
        Long l2;
        return map == null || str == null || (l2 = map.get(str)) == null || SystemClock.elapsedRealtime() - l2.longValue() > TTAdConstant.AD_MAX_EVENT_TIME;
    }

    /* renamed from: a */
    public final boolean m30918a(String str) {
        return m30917a(this.f26973a, str);
    }

    /* renamed from: b */
    public final void m30919b() {
        Map<String, Long> map = this.f26973a;
        if (map != null) {
            map.clear();
        }
        this.f26974b.set(1);
    }
}
