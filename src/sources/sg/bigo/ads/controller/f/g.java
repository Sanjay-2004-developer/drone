package sg.bigo.ads.controller.f;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    private static final g f19153b = new g();

    /* renamed from: a, reason: collision with root package name */
    final Map<String, a> f19154a = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    private boolean f19155c = false;

    public class a {

        /* renamed from: a, reason: collision with root package name */
        final AtomicInteger f19156a = new AtomicInteger(0);

        /* renamed from: b, reason: collision with root package name */
        final AtomicInteger f19157b = new AtomicInteger(0);

        /* renamed from: c, reason: collision with root package name */
        final AtomicInteger f19158c = new AtomicInteger(0);

        public a() {
        }
    }

    public static g a() {
        return f19153b;
    }

    public final a a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "null";
        }
        a aVar = this.f19154a.get(str);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.f19154a.put(str, aVar2);
        return aVar2;
    }

    public final void a(boolean z) {
        this.f19155c = z;
        if (z) {
            Iterator<Map.Entry<String, a>> it = this.f19154a.entrySet().iterator();
            while (it.hasNext()) {
                a value = it.next().getValue();
                if (value != null) {
                    value.f19158c.set(0);
                }
            }
        }
    }
}
