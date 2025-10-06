package sg.bigo.ads.p447ad.banner;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import sg.bigo.ads.p447ad.AbstractC8940b;

/* renamed from: sg.bigo.ads.ad.banner.e */
/* loaded from: classes4.dex */
public final class C8948e {

    /* renamed from: a */
    private final List<WeakReference<AbstractC8940b>> f25408a;

    /* renamed from: sg.bigo.ads.ad.banner.e$a */
    static class a {

        /* renamed from: a */
        private static C8948e f25409a = new C8948e(0);
    }

    private C8948e() {
        this.f25408a = new LinkedList();
    }

    /* synthetic */ C8948e(byte b2) {
        this();
    }

    /* renamed from: a */
    public final boolean m29676a(AbstractC8940b abstractC8940b) {
        if (abstractC8940b.isExpired() || abstractC8940b.mo29562i() || abstractC8940b.f25315i) {
            return false;
        }
        synchronized (this.f25408a) {
            Iterator<WeakReference<AbstractC8940b>> it = this.f25408a.iterator();
            boolean z = false;
            while (it.hasNext()) {
                AbstractC8940b abstractC8940b2 = it.next().get();
                if (abstractC8940b2 == abstractC8940b) {
                    z = true;
                } else if (abstractC8940b2 == null || abstractC8940b2.isExpired() || abstractC8940b2.mo29562i() || abstractC8940b2.f25315i) {
                    it.remove();
                }
            }
            if (z || this.f25408a.size() >= 3) {
                return false;
            }
            this.f25408a.add(new WeakReference<>(abstractC8940b));
            return true;
        }
    }

    /* renamed from: b */
    public final boolean m29677b(AbstractC8940b abstractC8940b) {
        if (abstractC8940b == null) {
            return false;
        }
        synchronized (this.f25408a) {
            Iterator<WeakReference<AbstractC8940b>> it = this.f25408a.iterator();
            while (it.hasNext()) {
                if (it.next().get() == abstractC8940b) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }
    }
}
