package sg.bigo.ads.core.player;

import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.iab.omid.library.bigosg.c.f;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;
import sg.bigo.ads.common.l.a.e;
import sg.bigo.ads.common.l.g;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.core.c.b;
import sg.bigo.ads.core.f.a.l;
import sg.bigo.ads.core.f.a.n;
import sg.bigo.ads.core.f.a.p;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final p f20015a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f20016b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f20017c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f20018d;

    /* renamed from: e, reason: collision with root package name */
    public sg.bigo.ads.core.c.b f20019e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f20020f;

    /* renamed from: i, reason: collision with root package name */
    private final sg.bigo.ads.core.e.a.a f20023i;

    /* renamed from: j, reason: collision with root package name */
    private final List<Integer> f20024j;

    /* renamed from: k, reason: collision with root package name */
    private final List<Integer> f20025k;

    /* renamed from: h, reason: collision with root package name */
    private boolean f20022h = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f20021g = false;

    public c(p pVar, sg.bigo.ads.core.e.a.a aVar) {
        ArrayList arrayList = new ArrayList(4);
        this.f20024j = arrayList;
        ArrayList arrayList2 = new ArrayList(5);
        this.f20025k = arrayList2;
        this.f20015a = pVar;
        this.f20023i = aVar;
        arrayList.add(0);
        arrayList.add(25);
        arrayList.add(50);
        arrayList.add(75);
        arrayList2.add(2000);
        arrayList2.add(Integer.valueOf(PathInterpolatorCompat.MAX_NUM_POINTS));
        arrayList2.add(5000);
        arrayList2.add(8000);
        arrayList2.add(10000);
    }

    private static String a(String str) {
        if (q.a((CharSequence) str)) {
            return "";
        }
        String a2 = q.a(str, "[TIMESTAMP]", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.getDefault()).format(new Date()), true);
        StringBuilder sb = new StringBuilder();
        sb.append(((int) (Math.random() * 9.0E7d)) + 10000000);
        return q.a(a2, "[CACHEBUSTING]", sb.toString(), true);
    }

    public static void a(List<n> list) {
        if (list != null) {
            for (n nVar : list) {
                if (nVar != null) {
                    String str = nVar.f19670b;
                    if (q.a((CharSequence) str) || (nVar.f19671c && !nVar.f19672d)) {
                        sg.bigo.ads.common.k.a.a(0, "VASTController", "invalidate tracking url or is tracked");
                    } else {
                        sg.bigo.ads.common.l.b.a aVar = new sg.bigo.ads.common.l.b.a(new sg.bigo.ads.common.l.b.d(str));
                        aVar.f18631g = e.g();
                        g.a(aVar, null);
                    }
                }
            }
        }
    }

    public static void a(sg.bigo.ads.api.core.n nVar, int i2) {
        sg.bigo.ads.core.d.a.a(nVar, i2, nVar.ar(), nVar.at());
    }

    public final void a() {
        if (this.f20022h) {
            return;
        }
        a(this.f20015a.f19684j, "va_cli");
    }

    public final void a(String str, List<n> list) {
        if (list != null) {
            Iterator<n> it = list.iterator();
            while (it.hasNext()) {
                n next = it.next();
                String str2 = next.f19670b;
                if (q.a((CharSequence) str2) || (next.f19671c && !next.f19672d)) {
                    sg.bigo.ads.common.k.a.a(0, "VASTController", "invalidate tracking url or is tracked");
                } else {
                    String a2 = a(str2);
                    String a3 = q.a((CharSequence) a2) ? "" : q.a(a2, "[ERRORCODE]", str, false);
                    next.f19671c = true;
                    if (!q.a((CharSequence) a3)) {
                        this.f20023i.a("va_err", a3, "bigoad");
                        sg.bigo.ads.common.k.a.a(0, 3, "VASTController", "Send track info, action: va_err, url: ".concat(String.valueOf(a3)));
                    }
                }
                it.remove();
            }
        }
    }

    public final void a(n nVar, String str) {
        String str2 = nVar.f19670b;
        if (q.a((CharSequence) str2) || (nVar.f19671c && !nVar.f19672d)) {
            sg.bigo.ads.common.k.a.a(0, "VASTController", "invalidate tracking url or is tracked");
            return;
        }
        String a2 = a(str2);
        nVar.f19671c = true;
        if (q.a((CharSequence) a2)) {
            return;
        }
        this.f20023i.a(str, a2, "bigoad");
        sg.bigo.ads.common.k.a.a(0, 3, "VASTController", "Send track info, action: " + str + ", url: " + a2);
    }

    public final void a(int[] iArr, sg.bigo.ads.api.core.n nVar) {
        if (iArr == null || iArr.length <= 2) {
            return;
        }
        int i2 = iArr[0];
        int i3 = iArr[2];
        Iterator<l> it = this.f20015a.f19676b.iterator();
        while (it.hasNext()) {
            l next = it.next();
            if (i3 >= next.f19667a) {
                a(next, "va_prog1");
                it.remove();
            }
        }
        Iterator<sg.bigo.ads.core.f.a.c> it2 = this.f20015a.f19677c.iterator();
        while (it2.hasNext()) {
            sg.bigo.ads.core.f.a.c next2 = it2.next();
            if (i2 >= next2.f19636a) {
                a(next2, "va_prog2");
                it2.remove();
            }
        }
        Iterator<Integer> it3 = this.f20025k.iterator();
        while (it3.hasNext()) {
            int intValue = it3.next().intValue();
            if (i2 >= intValue) {
                if (intValue == 2000) {
                    intValue = 11;
                } else if (intValue == 3000) {
                    intValue = 12;
                } else if (intValue == 5000) {
                    intValue = 13;
                } else if (intValue == 8000) {
                    intValue = 14;
                } else if (intValue == 10000) {
                    intValue = 15;
                }
                a(nVar, intValue);
                it3.remove();
            }
        }
        Iterator<Integer> it4 = this.f20024j.iterator();
        while (it4.hasNext()) {
            int intValue2 = it4.next().intValue();
            if (i3 >= intValue2) {
                if (intValue2 == 0) {
                    sg.bigo.ads.core.c.b bVar = this.f20019e;
                    if (bVar != null) {
                        float f2 = this.f20015a.f19693s;
                        float f3 = this.f20020f ? 0.0f : 1.0f;
                        if (bVar.f19447a != null) {
                            com.iab.omid.library.bigosg.b.a.b bVar2 = bVar.f19447a;
                            if (f2 <= 0.0f) {
                                throw new IllegalArgumentException("Invalid Media duration");
                            }
                            com.iab.omid.library.bigosg.b.a.b.a(f3);
                            com.iab.omid.library.bigosg.e.d.b(bVar2.f8179a);
                            JSONObject jSONObject = new JSONObject();
                            com.iab.omid.library.bigosg.e.b.a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f2));
                            com.iab.omid.library.bigosg.e.b.a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
                            com.iab.omid.library.bigosg.e.b.a(jSONObject, "deviceVolume", Float.valueOf(f.a().f8279a));
                            bVar2.f8179a.f8243c.a("start", jSONObject);
                            bVar.f19448b = true;
                            bVar.a("video start, duration: " + f2 + ", volume: " + f3);
                        }
                    }
                    intValue2 = 2;
                } else if (intValue2 == 25) {
                    sg.bigo.ads.core.c.b bVar3 = this.f20019e;
                    if (bVar3 != null) {
                        bVar3.a(b.EnumC0362b.f19459a);
                    }
                    intValue2 = 3;
                } else if (intValue2 == 50) {
                    sg.bigo.ads.core.c.b bVar4 = this.f20019e;
                    if (bVar4 != null) {
                        bVar4.a(b.EnumC0362b.f19460b);
                    }
                    intValue2 = 4;
                } else if (intValue2 == 75) {
                    sg.bigo.ads.core.c.b bVar5 = this.f20019e;
                    if (bVar5 != null) {
                        bVar5.a(b.EnumC0362b.f19461c);
                    }
                    intValue2 = 5;
                }
                a(nVar, intValue2);
                it4.remove();
            }
        }
    }

    public final boolean a(List<? extends n> list, String str) {
        Iterator<? extends n> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (str.equals("va_cpn_cli")) {
                this.f20022h = true;
            }
            a(it.next(), str);
            it.remove();
            z = true;
        }
        return z;
    }

    public final void b() {
        a(this.f20015a.y, "va_cpn_imp");
    }
}
