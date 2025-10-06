package sg.bigo.ads.controller.p487f;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: sg.bigo.ads.controller.f.g */
/* loaded from: classes4.dex */
public final class C9199g {

    /* renamed from: b */
    private static final C9199g f27017b = new C9199g();

    /* renamed from: a */
    final Map<String, a> f27018a = new ConcurrentHashMap();

    /* renamed from: c */
    private boolean f27019c = false;

    /* renamed from: sg.bigo.ads.controller.f.g$a */
    public class a {

        /* renamed from: a */
        final AtomicInteger f27020a = new AtomicInteger(0);

        /* renamed from: b */
        final AtomicInteger f27021b = new AtomicInteger(0);

        /* renamed from: c */
        final AtomicInteger f27022c = new AtomicInteger(0);

        public a() {
        }
    }

    /* renamed from: a */
    public static C9199g m30925a() {
        return f27017b;
    }

    /* renamed from: a */
    public final a m30927a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "null";
        }
        a aVar = this.f27018a.get(str);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.f27018a.put(str, aVar2);
        return aVar2;
    }

    /* renamed from: a */
    public final void m30928a(boolean z) {
        this.f27019c = z;
        if (z) {
            Iterator<Map.Entry<String, a>> it = this.f27018a.entrySet().iterator();
            while (it.hasNext()) {
                a value = it.next().getValue();
                if (value != null) {
                    value.f27022c.set(0);
                }
            }
        }
    }
}
