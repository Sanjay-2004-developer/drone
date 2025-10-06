package sg.bigo.ads.controller.f;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    private static final c f19109c = new c();

    /* renamed from: a, reason: collision with root package name */
    Map<String, Long> f19110a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f19111b = new AtomicInteger(0);

    private c() {
    }

    public static c a() {
        return f19109c;
    }

    static boolean a(Map<String, Long> map, String str) {
        Long l2;
        return map == null || str == null || (l2 = map.get(str)) == null || SystemClock.elapsedRealtime() - l2.longValue() > TTAdConstant.AD_MAX_EVENT_TIME;
    }

    public final boolean a(String str) {
        return a(this.f19110a, str);
    }

    public final void b() {
        Map<String, Long> map = this.f19110a;
        if (map != null) {
            map.clear();
        }
        this.f19111b.set(1);
    }
}
