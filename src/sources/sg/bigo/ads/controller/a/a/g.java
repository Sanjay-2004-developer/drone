package sg.bigo.ads.controller.a.a;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.controller.a.j;

/* loaded from: classes4.dex */
public abstract class g {

    /* renamed from: c, reason: collision with root package name */
    public static final long f18835c = TimeUnit.SECONDS.toMillis(30);

    protected static <T extends a> T a(List<T> list) {
        if (k.a((Collection) list)) {
            return null;
        }
        T t = (T) k.a((List) list);
        if (t != null) {
            t.f18784d = false;
        }
        return t;
    }

    public abstract j a(String str);

    public void a(boolean z) {
    }

    public String toString() {
        return super.toString();
    }
}
