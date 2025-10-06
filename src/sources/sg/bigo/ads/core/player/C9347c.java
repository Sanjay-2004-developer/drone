package sg.bigo.ads.core.player;

import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.iab.omid.library.bigosg.p294b.p295a.C6602b;
import com.iab.omid.library.bigosg.p296c.C6622f;
import com.iab.omid.library.bigosg.p298e.C6628b;
import com.iab.omid.library.bigosg.p298e.C6630d;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p471l.C9100g;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.common.p471l.p473b.C9088a;
import sg.bigo.ads.common.p471l.p473b.C9091d;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.core.p497c.C9250b;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.core.p502e.p503a.C9261a;
import sg.bigo.ads.core.p504f.p505a.C9286c;
import sg.bigo.ads.core.p504f.p505a.C9295l;
import sg.bigo.ads.core.p504f.p505a.C9297n;
import sg.bigo.ads.core.p504f.p505a.C9299p;

/* renamed from: sg.bigo.ads.core.player.c */
/* loaded from: classes4.dex */
public final class C9347c {

    /* renamed from: a */
    public final C9299p f27921a;

    /* renamed from: b */
    public boolean f27922b;

    /* renamed from: c */
    public boolean f27923c;

    /* renamed from: d */
    public boolean f27924d;

    /* renamed from: e */
    public C9250b f27925e;

    /* renamed from: f */
    public boolean f27926f;

    /* renamed from: i */
    private final C9261a f27929i;

    /* renamed from: j */
    private final List<Integer> f27930j;

    /* renamed from: k */
    private final List<Integer> f27931k;

    /* renamed from: h */
    private boolean f27928h = false;

    /* renamed from: g */
    public boolean f27927g = false;

    public C9347c(C9299p c9299p, C9261a c9261a) {
        ArrayList arrayList = new ArrayList(4);
        this.f27930j = arrayList;
        ArrayList arrayList2 = new ArrayList(5);
        this.f27931k = arrayList2;
        this.f27921a = c9299p;
        this.f27929i = c9261a;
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

    /* renamed from: a */
    private static String m31612a(String str) {
        if (C9132q.m30789a((CharSequence) str)) {
            return "";
        }
        String m30786a = C9132q.m30786a(str, "[TIMESTAMP]", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.getDefault()).format(new Date()), true);
        StringBuilder sb = new StringBuilder();
        sb.append(((int) (Math.random() * 9.0E7d)) + 10000000);
        return C9132q.m30786a(m30786a, "[CACHEBUSTING]", sb.toString(), true);
    }

    /* renamed from: a */
    public static void m31613a(List<C9297n> list) {
        if (list != null) {
            for (C9297n c9297n : list) {
                if (c9297n != null) {
                    String str = c9297n.f27536b;
                    if (C9132q.m30789a((CharSequence) str) || (c9297n.f27537c && !c9297n.f27538d)) {
                        C9080a.m30532a(0, "VASTController", "invalidate tracking url or is tracked");
                    } else {
                        C9088a c9088a = new C9088a(new C9091d(str));
                        c9088a.f26403g = RunnableC9086e.m30566g();
                        C9100g.m30590a(c9088a, null);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m31614a(InterfaceC9018n interfaceC9018n, int i2) {
        C9252a.m31142a(interfaceC9018n, i2, interfaceC9018n.mo30207ar(), interfaceC9018n.mo30209at());
    }

    /* renamed from: a */
    public final void m31615a() {
        if (this.f27928h) {
            return;
        }
        m31619a(this.f27921a.f27553j, "va_cli");
    }

    /* renamed from: a */
    public final void m31616a(String str, List<C9297n> list) {
        if (list != null) {
            Iterator<C9297n> it = list.iterator();
            while (it.hasNext()) {
                C9297n next = it.next();
                String str2 = next.f27536b;
                if (C9132q.m30789a((CharSequence) str2) || (next.f27537c && !next.f27538d)) {
                    C9080a.m30532a(0, "VASTController", "invalidate tracking url or is tracked");
                } else {
                    String m31612a = m31612a(str2);
                    String m30786a = C9132q.m30789a((CharSequence) m31612a) ? "" : C9132q.m30786a(m31612a, "[ERRORCODE]", str, false);
                    next.f27537c = true;
                    if (!C9132q.m30789a((CharSequence) m30786a)) {
                        this.f27929i.m31211a("va_err", m30786a, "bigoad");
                        C9080a.m30531a(0, 3, "VASTController", "Send track info, action: va_err, url: ".concat(String.valueOf(m30786a)));
                    }
                }
                it.remove();
            }
        }
    }

    /* renamed from: a */
    public final void m31617a(C9297n c9297n, String str) {
        String str2 = c9297n.f27536b;
        if (C9132q.m30789a((CharSequence) str2) || (c9297n.f27537c && !c9297n.f27538d)) {
            C9080a.m30532a(0, "VASTController", "invalidate tracking url or is tracked");
            return;
        }
        String m31612a = m31612a(str2);
        c9297n.f27537c = true;
        if (C9132q.m30789a((CharSequence) m31612a)) {
            return;
        }
        this.f27929i.m31211a(str, m31612a, "bigoad");
        C9080a.m30531a(0, 3, "VASTController", "Send track info, action: " + str + ", url: " + m31612a);
    }

    /* renamed from: a */
    public final void m31618a(int[] iArr, InterfaceC9018n interfaceC9018n) {
        if (iArr == null || iArr.length <= 2) {
            return;
        }
        int i2 = iArr[0];
        int i3 = iArr[2];
        Iterator<C9295l> it = this.f27921a.f27545b.iterator();
        while (it.hasNext()) {
            C9295l next = it.next();
            if (i3 >= next.f27533a) {
                m31617a(next, "va_prog1");
                it.remove();
            }
        }
        Iterator<C9286c> it2 = this.f27921a.f27546c.iterator();
        while (it2.hasNext()) {
            C9286c next2 = it2.next();
            if (i2 >= next2.f27502a) {
                m31617a(next2, "va_prog2");
                it2.remove();
            }
        }
        Iterator<Integer> it3 = this.f27931k.iterator();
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
                m31614a(interfaceC9018n, intValue);
                it3.remove();
            }
        }
        Iterator<Integer> it4 = this.f27930j.iterator();
        while (it4.hasNext()) {
            int intValue2 = it4.next().intValue();
            if (i3 >= intValue2) {
                if (intValue2 == 0) {
                    C9250b c9250b = this.f27925e;
                    if (c9250b != null) {
                        float f2 = this.f27921a.f27562s;
                        float f3 = this.f27926f ? 0.0f : 1.0f;
                        if (c9250b.f27311a != null) {
                            C6602b c6602b = c9250b.f27311a;
                            if (f2 <= 0.0f) {
                                throw new IllegalArgumentException("Invalid Media duration");
                            }
                            C6602b.m19453a(f3);
                            C6630d.m19523b(c6602b.f13871a);
                            JSONObject jSONObject = new JSONObject();
                            C6628b.m19513a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f2));
                            C6628b.m19513a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
                            C6628b.m19513a(jSONObject, "deviceVolume", Float.valueOf(C6622f.m19502a().f13971a));
                            c6602b.f13871a.f13935c.m19535a("start", jSONObject);
                            c9250b.f27312b = true;
                            c9250b.m31102a("video start, duration: " + f2 + ", volume: " + f3);
                        }
                    }
                    intValue2 = 2;
                } else if (intValue2 == 25) {
                    C9250b c9250b2 = this.f27925e;
                    if (c9250b2 != null) {
                        c9250b2.m31100a(C9250b.b.f27323a);
                    }
                    intValue2 = 3;
                } else if (intValue2 == 50) {
                    C9250b c9250b3 = this.f27925e;
                    if (c9250b3 != null) {
                        c9250b3.m31100a(C9250b.b.f27324b);
                    }
                    intValue2 = 4;
                } else if (intValue2 == 75) {
                    C9250b c9250b4 = this.f27925e;
                    if (c9250b4 != null) {
                        c9250b4.m31100a(C9250b.b.f27325c);
                    }
                    intValue2 = 5;
                }
                m31614a(interfaceC9018n, intValue2);
                it4.remove();
            }
        }
    }

    /* renamed from: a */
    public final boolean m31619a(List<? extends C9297n> list, String str) {
        Iterator<? extends C9297n> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (str.equals("va_cpn_cli")) {
                this.f27928h = true;
            }
            m31617a(it.next(), str);
            it.remove();
            z = true;
        }
        return z;
    }

    /* renamed from: b */
    public final void m31620b() {
        m31619a(this.f27921a.f27568y, "va_cpn_imp");
    }
}
