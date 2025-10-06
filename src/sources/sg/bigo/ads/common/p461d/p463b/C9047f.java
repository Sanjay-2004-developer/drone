package sg.bigo.ads.common.p461d.p463b;

import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: sg.bigo.ads.common.d.b.f */
/* loaded from: classes4.dex */
final class C9047f {

    /* renamed from: b */
    private static C9047f f26224b = new C9047f();

    /* renamed from: a */
    HashMap<String, CopyOnWriteArrayList<InterfaceC9046e>> f26225a = new HashMap<>();

    /* renamed from: sg.bigo.ads.common.d.b.f$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f26226a;

        static {
            int[] iArr = new int[C9049h.m30349a().length];
            f26226a = iArr;
            try {
                iArr[C9049h.f26228a - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26226a[C9049h.f26229b - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26226a[C9049h.f26230c - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26226a[C9049h.f26231d - 1] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26226a[C9049h.f26232e - 1] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26226a[C9049h.f26233f - 1] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26226a[C9049h.f26234g - 1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    C9047f() {
    }

    /* renamed from: a */
    protected static C9047f m30342a() {
        return f26224b;
    }

    /* renamed from: a */
    private void m30343a(String str, InterfaceC9046e interfaceC9046e) {
        CopyOnWriteArrayList<InterfaceC9046e> copyOnWriteArrayList;
        if (this.f26225a.containsKey(str) && (copyOnWriteArrayList = this.f26225a.get(str)) != null && copyOnWriteArrayList.contains(interfaceC9046e)) {
            copyOnWriteArrayList.remove(interfaceC9046e);
        }
    }

    /* renamed from: a */
    private void m30344a(C9042a c9042a, CopyOnWriteArrayList<InterfaceC9046e> copyOnWriteArrayList) {
        switch (AnonymousClass1.f26226a[c9042a.f26217e - 1]) {
            case 1:
                Iterator<InterfaceC9046e> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                break;
            case 2:
                Iterator<InterfaceC9046e> it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
                break;
            case 3:
                Iterator<InterfaceC9046e> it3 = copyOnWriteArrayList.iterator();
                while (it3.hasNext()) {
                    it3.next().mo30317a(c9042a.f26213a);
                }
                break;
            case 4:
                Iterator<InterfaceC9046e> it4 = copyOnWriteArrayList.iterator();
                while (it4.hasNext()) {
                    InterfaceC9046e next = it4.next();
                    String str = c9042a.f26213a;
                    C9051j.m30357a(c9042a.f26216d);
                    next.mo30320b(str);
                }
                break;
            case 5:
                Iterator<InterfaceC9046e> it5 = copyOnWriteArrayList.iterator();
                while (it5.hasNext()) {
                    it5.next().mo30321c(c9042a.f26213a);
                }
                break;
            case 6:
                Iterator<InterfaceC9046e> it6 = copyOnWriteArrayList.iterator();
                while (it6.hasNext()) {
                    InterfaceC9046e next2 = it6.next();
                    next2.mo30322d(c9042a.f26213a);
                    m30343a(c9042a.f26213a, next2);
                }
                break;
            case 7:
                Iterator<InterfaceC9046e> it7 = copyOnWriteArrayList.iterator();
                while (it7.hasNext()) {
                    InterfaceC9046e next3 = it7.next();
                    next3.mo30318a(c9042a.f26213a, c9042a.f26218f, c9042a.f26214b.f26174f);
                    m30343a(c9042a.f26213a, next3);
                }
                break;
        }
    }

    /* renamed from: a */
    public final void m30345a(String str) {
        CopyOnWriteArrayList<InterfaceC9046e> copyOnWriteArrayList;
        C9042a m30356c;
        if (!this.f26225a.containsKey(str) || (copyOnWriteArrayList = this.f26225a.get(str)) == null || (m30356c = C9050i.m30356c(str)) == null) {
            return;
        }
        m30344a(m30356c, copyOnWriteArrayList);
    }

    /* renamed from: b */
    protected final void m30346b(String str) {
        if (!this.f26225a.containsKey(str) || this.f26225a.get(str) == null) {
            return;
        }
        this.f26225a.get(str).clear();
    }
}
