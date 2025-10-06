package sg.bigo.ads.core.mraid;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
final class m {

    /* renamed from: a, reason: collision with root package name */
    List<Rect> f19873a;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        final int f19876a;

        /* renamed from: b, reason: collision with root package name */
        final int f19877b;

        a(int i2, int i3) {
            this.f19876a = i2;
            this.f19877b = i3;
        }

        final boolean a(a aVar) {
            return this.f19876a <= aVar.f19877b && this.f19877b >= aVar.f19876a;
        }

        public final String toString() {
            return String.format("Range: %s - %s", Integer.valueOf(this.f19876a), Integer.valueOf(this.f19877b));
        }
    }

    m(List<Rect> list, int[] iArr) {
        List<Integer> a2 = a(list);
        this.f19873a = new ArrayList();
        int i2 = 0;
        while (i2 < a2.size() - 1) {
            int intValue = a2.get(i2).intValue();
            i2++;
            int intValue2 = a2.get(i2).intValue();
            if (intValue < intValue2) {
                a aVar = new a(intValue, intValue2);
                this.f19873a.addAll(b(aVar, a(aVar, list)));
            }
        }
        Collections.sort(this.f19873a, new Comparator<Rect>() { // from class: sg.bigo.ads.core.mraid.m.1
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Rect rect, Rect rect2) {
                Rect rect3 = rect;
                Rect rect4 = rect2;
                return (rect3.width() * rect3.height()) - (rect4.width() * rect4.height());
            }
        });
        Iterator<Rect> it = this.f19873a.iterator();
        while (it.hasNext()) {
            it.next().offset(-iArr[0], -iArr[1]);
        }
    }

    private List<Integer> a(List<Rect> list) {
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

    private static List<a> a(List<a> list, a aVar) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            a aVar2 = list.get(i2);
            if (!aVar.a(aVar2)) {
                arrayList.add(aVar2);
            } else if (aVar.a(aVar2)) {
                aVar = new a(aVar.f19876a < aVar2.f19876a ? aVar.f19876a : aVar2.f19876a, aVar.f19877b > aVar2.f19877b ? aVar.f19877b : aVar2.f19877b);
            }
        }
        arrayList.add(aVar);
        return arrayList;
    }

    private static List<a> a(a aVar, List<Rect> list) {
        List<a> arrayList = new ArrayList<>();
        for (Rect rect : list) {
            if (aVar.f19876a < rect.right && aVar.f19877b > rect.left) {
                arrayList = a(arrayList, new a(rect.top, rect.bottom));
            }
        }
        return arrayList;
    }

    private static List<Rect> b(a aVar, List<a> list) {
        ArrayList arrayList = new ArrayList();
        for (a aVar2 : list) {
            arrayList.add(new Rect(aVar.f19876a, aVar2.f19876a, aVar.f19877b, aVar2.f19877b));
        }
        return arrayList;
    }

    final float a() {
        float f2 = 0.0f;
        for (Rect rect : this.f19873a) {
            f2 += rect.width() * rect.height();
        }
        return f2;
    }
}
