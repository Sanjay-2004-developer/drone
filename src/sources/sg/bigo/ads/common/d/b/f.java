package sg.bigo.ads.common.d.b;

import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes4.dex */
final class f {

    /* renamed from: b, reason: collision with root package name */
    private static f f18452b = new f();

    /* renamed from: a, reason: collision with root package name */
    HashMap<String, CopyOnWriteArrayList<e>> f18453a = new HashMap<>();

    /* renamed from: sg.bigo.ads.common.d.b.f$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18454a;

        static {
            int[] iArr = new int[h.a().length];
            f18454a = iArr;
            try {
                iArr[h.f18456a - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18454a[h.f18457b - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18454a[h.f18458c - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18454a[h.f18459d - 1] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18454a[h.f18460e - 1] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18454a[h.f18461f - 1] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18454a[h.f18462g - 1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    f() {
    }

    protected static f a() {
        return f18452b;
    }

    private void a(String str, e eVar) {
        CopyOnWriteArrayList<e> copyOnWriteArrayList;
        if (this.f18453a.containsKey(str) && (copyOnWriteArrayList = this.f18453a.get(str)) != null && copyOnWriteArrayList.contains(eVar)) {
            copyOnWriteArrayList.remove(eVar);
        }
    }

    private void a(a aVar, CopyOnWriteArrayList<e> copyOnWriteArrayList) {
        switch (AnonymousClass1.f18454a[aVar.f18445e - 1]) {
            case 1:
                Iterator<e> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                break;
            case 2:
                Iterator<e> it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
                break;
            case 3:
                Iterator<e> it3 = copyOnWriteArrayList.iterator();
                while (it3.hasNext()) {
                    it3.next().a(aVar.f18441a);
                }
                break;
            case 4:
                Iterator<e> it4 = copyOnWriteArrayList.iterator();
                while (it4.hasNext()) {
                    e next = it4.next();
                    String str = aVar.f18441a;
                    j.a(aVar.f18444d);
                    next.b(str);
                }
                break;
            case 5:
                Iterator<e> it5 = copyOnWriteArrayList.iterator();
                while (it5.hasNext()) {
                    it5.next().c(aVar.f18441a);
                }
                break;
            case 6:
                Iterator<e> it6 = copyOnWriteArrayList.iterator();
                while (it6.hasNext()) {
                    e next2 = it6.next();
                    next2.d(aVar.f18441a);
                    a(aVar.f18441a, next2);
                }
                break;
            case 7:
                Iterator<e> it7 = copyOnWriteArrayList.iterator();
                while (it7.hasNext()) {
                    e next3 = it7.next();
                    next3.a(aVar.f18441a, aVar.f18446f, aVar.f18442b.f18402f);
                    a(aVar.f18441a, next3);
                }
                break;
        }
    }

    public final void a(String str) {
        CopyOnWriteArrayList<e> copyOnWriteArrayList;
        a c2;
        if (!this.f18453a.containsKey(str) || (copyOnWriteArrayList = this.f18453a.get(str)) == null || (c2 = i.c(str)) == null) {
            return;
        }
        a(c2, copyOnWriteArrayList);
    }

    protected final void b(String str) {
        if (!this.f18453a.containsKey(str) || this.f18453a.get(str) == null) {
            return;
        }
        this.f18453a.get(str).clear();
    }
}
