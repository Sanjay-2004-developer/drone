package sg.bigo.ads.core.mraid;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* renamed from: sg.bigo.ads.core.mraid.m */
/* loaded from: classes4.dex */
final class C9325m {

    /* renamed from: a */
    List<Rect> f27759a;

    /* renamed from: sg.bigo.ads.core.mraid.m$a */
    static class a {

        /* renamed from: a */
        final int f27762a;

        /* renamed from: b */
        final int f27763b;

        a(int i2, int i3) {
            this.f27762a = i2;
            this.f27763b = i3;
        }

        /* renamed from: a */
        final boolean m31507a(a aVar) {
            return this.f27762a <= aVar.f27763b && this.f27763b >= aVar.f27762a;
        }

        public final String toString() {
            return String.format("Range: %s - %s", Integer.valueOf(this.f27762a), Integer.valueOf(this.f27763b));
        }
    }

    C9325m(List<Rect> list, int[] iArr) {
        List<Integer> m31502a = m31502a(list);
        this.f27759a = new ArrayList();
        int i2 = 0;
        while (i2 < m31502a.size() - 1) {
            int intValue = m31502a.get(i2).intValue();
            i2++;
            int intValue2 = m31502a.get(i2).intValue();
            if (intValue < intValue2) {
                a aVar = new a(intValue, intValue2);
                this.f27759a.addAll(m31505b(aVar, m31504a(aVar, list)));
            }
        }
        Collections.sort(this.f27759a, new Comparator<Rect>() { // from class: sg.bigo.ads.core.mraid.m.1
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Rect rect, Rect rect2) {
                Rect rect3 = rect;
                Rect rect4 = rect2;
                return (rect3.width() * rect3.height()) - (rect4.width() * rect4.height());
            }
        });
        Iterator<Rect> it = this.f27759a.iterator();
        while (it.hasNext()) {
            it.next().offset(-iArr[0], -iArr[1]);
        }
    }

    /* renamed from: a */
    private List<Integer> m31502a(List<Rect> list) {
        ArrayList arrayList = new ArrayList();
        for (Rect rect : list) {
            arrayList.add(Integer.valueOf(rect.left));
            arrayList.add(Integer.valueOf(rect.right));
        }
        Collections.sort(arrayList, new Comparator<Integer>() { // from class: sg.bigo.ads.core.mraid.m.2
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Integer num, Integer num2) {
                return num.intValue() - num2.intValue();
            }
        });
        return arrayList;
    }

    /* renamed from: a */
    private static List<a> m31503a(List<a> list, a aVar) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            a aVar2 = list.get(i2);
            if (!aVar.m31507a(aVar2)) {
                arrayList.add(aVar2);
            } else if (aVar.m31507a(aVar2)) {
                aVar = new a(aVar.f27762a < aVar2.f27762a ? aVar.f27762a : aVar2.f27762a, aVar.f27763b > aVar2.f27763b ? aVar.f27763b : aVar2.f27763b);
            }
        }
        arrayList.add(aVar);
        return arrayList;
    }

    /* renamed from: a */
    private static List<a> m31504a(a aVar, List<Rect> list) {
        List<a> arrayList = new ArrayList<>();
        for (Rect rect : list) {
            if (aVar.f27762a < rect.right && aVar.f27763b > rect.left) {
                arrayList = m31503a(arrayList, new a(rect.top, rect.bottom));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    private static List<Rect> m31505b(a aVar, List<a> list) {
        ArrayList arrayList = new ArrayList();
        for (a aVar2 : list) {
            arrayList.add(new Rect(aVar.f27762a, aVar2.f27762a, aVar.f27763b, aVar2.f27763b));
        }
        return arrayList;
    }

    /* renamed from: a */
    final float m31506a() {
        float f2 = 0.0f;
        for (Rect rect : this.f27759a) {
            f2 += rect.width() * rect.height();
        }
        return f2;
    }
}
