package sg.bigo.ads.ad.banner;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final List<WeakReference<sg.bigo.ads.ad.b>> f17691a;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private static e f17692a = new e(0);
    }

    private e() {
        this.f17691a = new LinkedList();
    }

    /* synthetic */ e(byte b2) {
        this();
    }

    public final boolean a(sg.bigo.ads.ad.b bVar) {
        if (bVar.isExpired() || bVar.i() || bVar.f17609i) {
            return false;
        }
        synchronized (this.f17691a) {
            Iterator<WeakReference<sg.bigo.ads.ad.b>> it = this.f17691a.iterator();
            boolean z = false;
            while (it.hasNext()) {
                sg.bigo.ads.ad.b bVar2 = it.next().get();
                if (bVar2 == bVar) {
                    z = true;
                } else if (bVar2 == null || bVar2.isExpired() || bVar2.i() || bVar2.f17609i) {
                    it.remove();
                }
            }
            if (z || this.f17691a.size() >= 3) {
                return false;
            }
            this.f17691a.add(new WeakReference<>(bVar));
            return true;
        }
    }

    public final boolean b(sg.bigo.ads.ad.b bVar) {
        if (bVar == null) {
            return false;
        }
        synchronized (this.f17691a) {
            Iterator<WeakReference<sg.bigo.ads.ad.b>> it = this.f17691a.iterator();
            while (it.hasNext()) {
                if (it.next().get() == bVar) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }
    }
}
