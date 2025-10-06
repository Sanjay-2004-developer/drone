package sg.bigo.ads.controller.p481a.p482a;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import sg.bigo.ads.common.utils.C9126k;
import sg.bigo.ads.controller.p481a.C9156j;

/* renamed from: sg.bigo.ads.controller.a.a.g */
/* loaded from: classes4.dex */
public abstract class AbstractC9146g {

    /* renamed from: c */
    public static final long f26607c = TimeUnit.SECONDS.toMillis(30);

    /* renamed from: a */
    protected static <T extends C9140a> T m30850a(List<T> list) {
        if (C9126k.m30750a((Collection) list)) {
            return null;
        }
        T t = (T) C9126k.m30748a((List) list);
        if (t != null) {
            t.f26556d = false;
        }
        return t;
    }

    /* renamed from: a */
    public abstract C9156j mo30838a(String str);

    /* renamed from: a */
    public void mo30840a(boolean z) {
    }

    public String toString() {
        return super.toString();
    }
}
