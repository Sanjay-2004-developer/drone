package sg.bigo.ads.core.f.a;

import android.os.SystemClock;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import sg.bigo.ads.common.utils.r;
import sg.bigo.ads.core.f.a.a;

/* loaded from: classes4.dex */
public final class k {

    /* renamed from: f, reason: collision with root package name */
    private static final String[] f19653f = {MimeTypes.VIDEO_MP4, "video/3gp", MimeTypes.VIDEO_H263};

    /* renamed from: a, reason: collision with root package name */
    public int f19654a;

    /* renamed from: d, reason: collision with root package name */
    public e f19657d;

    /* renamed from: e, reason: collision with root package name */
    public List<n> f19658e;

    /* renamed from: g, reason: collision with root package name */
    private float f19659g;

    /* renamed from: j, reason: collision with root package name */
    private final int f19662j;

    /* renamed from: k, reason: collision with root package name */
    private int f19663k;

    /* renamed from: b, reason: collision with root package name */
    public long f19655b = 0;

    /* renamed from: c, reason: collision with root package name */
    public String f19656c = "";

    /* renamed from: h, reason: collision with root package name */
    private final List<sg.bigo.ads.core.f.a.a.b> f19660h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    private a f19661i = new a() { // from class: sg.bigo.ads.core.f.a.k.1
        @Override // sg.bigo.ads.core.f.a.k.a
        public final String a(q qVar, List<n> list) {
            return k.a(k.this, qVar, list);
        }
    };

    /* renamed from: l, reason: collision with root package name */
    private String f19664l = "";

    /* renamed from: m, reason: collision with root package name */
    private final List<sg.bigo.ads.core.c.a> f19665m = new ArrayList();

    public interface a {
        String a(q qVar, List<n> list);
    }

    public k(int i2, int i3) {
        this.f19659g = 0.1f;
        this.f19663k = 0;
        this.f19659g = 30.0f;
        this.f19662j = i2;
        this.f19663k = i3;
    }

    static /* synthetic */ String a(k kVar, q qVar, List list) {
        String str;
        kVar.f19658e = list;
        String k2 = qVar.k();
        if (sg.bigo.ads.common.utils.q.a((CharSequence) k2)) {
            sg.bigo.ads.common.k.a.a(1, "VASTParser", "The redirect url from wrapper is invalid.");
            kVar.f19657d = new e(10070, "The redirect url from wrapper is invalid.");
            return null;
        }
        int i2 = kVar.f19654a;
        if (i2 >= 6) {
            sg.bigo.ads.common.k.a.a(1, "VASTParser", "The wrapper redirects too much times.");
            kVar.f19657d = new e(10071, "The wrapper redirects too much times");
            return null;
        }
        kVar.f19654a = i2 + 1;
        kVar.f19656c = k2;
        sg.bigo.ads.common.l.b.a aVar = new sg.bigo.ads.common.l.b.a(new sg.bigo.ads.common.l.b.d(k2));
        aVar.f18631g = sg.bigo.ads.common.l.a.e.f();
        sg.bigo.ads.common.l.c<sg.bigo.ads.common.l.c.a> a2 = sg.bigo.ads.common.l.g.a(aVar);
        if (a2.f18636a != null) {
            return new sg.bigo.ads.common.l.c.d(a2.f18636a).a();
        }
        sg.bigo.ads.common.k.a.a(1, "VASTParser", "The wrapper failed to redirect http request.");
        if (a2.f18637b != null) {
            str = "The wrapper failed to redirect http request., code: " + a2.f18637b.f18655a + ", msg: " + a2.f18637b.getMessage();
        } else {
            str = "The wrapper failed to redirect http request., response to string failed";
        }
        kVar.f19657d = new e(10072, str);
        return null;
    }

    private b a(List<i> list) {
        int i2;
        i iVar;
        ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            sg.bigo.ads.common.k.a.a(1, 4, "VASTParser", "Failed to parse vast data: Media file node can not found.");
            this.f19657d = new e(10065, " media file node can not found");
            return null;
        }
        Iterator<i> it = list.iterator();
        StringBuilder sb = null;
        while (it.hasNext()) {
            String a2 = it.next().a();
            if (sg.bigo.ads.common.utils.q.a((CharSequence) a2) || !Arrays.asList(f19653f).contains(a2.toLowerCase())) {
                it.remove();
                if (sb == null) {
                    sb = new StringBuilder(" media file all mimetype unsupport, types are ");
                }
                sb.append(a2);
                sb.append(",");
                sg.bigo.ads.common.k.a.a(1, 4, "VASTParser", "Failed to parse vast data: mime type is unsupported, ignore. mediaType = ".concat(String.valueOf(a2)));
            }
        }
        if (list.isEmpty()) {
            this.f19657d = new e(10066, sb == null ? " media file all mimetype unsupport" : sb.toString());
            return null;
        }
        Iterator<i> it2 = list.iterator();
        while (it2.hasNext()) {
            if (sg.bigo.ads.common.utils.q.a((CharSequence) it2.next().b())) {
                it2.remove();
                sg.bigo.ads.common.k.a.a(1, 4, "VASTParser", "Failed to parse vast data: Video url is empty.");
            }
        }
        if (list.isEmpty()) {
            this.f19657d = new e(10067, " though mimetype support but url is empty");
            return null;
        }
        Iterator<i> it3 = list.iterator();
        ArrayList arrayList2 = null;
        while (true) {
            i2 = 0;
            if (!it3.hasNext()) {
                break;
            }
            i next = it3.next();
            String a3 = next.a();
            String b2 = next.b();
            if (!sg.bigo.ads.common.utils.q.a((CharSequence) b2)) {
                int intValue = sg.bigo.ads.core.f.a.d(next.f19651a, "width").intValue();
                int intValue2 = sg.bigo.ads.core.f.a.d(next.f19651a, "height").intValue();
                if (intValue <= 0 || intValue2 <= 0) {
                    it3.remove();
                    sg.bigo.ads.common.k.a.a(1, 4, "VASTParser", "Failed to parse vast data: Video width or height is invalidate, ignore and stash.");
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(next);
                } else {
                    int c2 = next.c();
                    int d2 = next.d();
                    String e2 = next.e();
                    int i3 = this.f19662j;
                    if (i3 == 0 || (i3 != 1 ? !(i3 != 2 || intValue < intValue2) : intValue <= intValue2)) {
                        i2 = 1;
                    }
                    if (i2 != 0) {
                        arrayList.add(new b(intValue, intValue2, c2, d2, b2, a3, e2));
                    }
                }
            }
        }
        if (arrayList.isEmpty() && arrayList2 != null && !arrayList2.isEmpty() && (iVar = (i) arrayList2.get(0)) != null) {
            arrayList.add(new b(0, 0, iVar.c(), iVar.d(), iVar.b(), iVar.a(), iVar.e()));
        }
        if (arrayList.isEmpty()) {
            sg.bigo.ads.common.k.a.a(1, "VASTParser", "Cannot find the best network media config.");
            this.f19657d = new e(10068, "video width to height ratio is not suitable for its direction");
            return null;
        }
        if (arrayList.size() == 1) {
            sg.bigo.ads.common.k.a.a(0, 3, "VASTParser", "find best network media config, bestNetWorkMediaConfigList size  = " + arrayList.size());
            return (b) arrayList.get(0);
        }
        b bVar = (b) arrayList.get(0);
        ArrayList arrayList3 = new ArrayList(arrayList);
        if (arrayList3.size() <= 1) {
            return bVar;
        }
        int i4 = this.f19663k;
        if (i4 == 0) {
            i2 = sg.bigo.ads.common.utils.e.b(sg.bigo.ads.common.b.a.f18332a);
        } else if (i4 != 1) {
            if (i4 == 2) {
                i2 = 720;
            } else if (i4 == 3) {
                i2 = 1080;
            }
        }
        return a(arrayList3, Math.min(i2, sg.bigo.ads.common.utils.e.b(sg.bigo.ads.common.b.a.f18332a)));
    }

    private static b a(List<b> list, int i2) {
        b bVar = null;
        int i3 = Integer.MAX_VALUE;
        for (b bVar2 : list) {
            int abs = Math.abs(Math.min(bVar2.f19629a, bVar2.f19630b) - i2);
            if (abs < i3) {
                bVar = bVar2;
                i3 = abs;
            }
        }
        return bVar;
    }

    private p a(String str, a aVar, List<n> list) {
        e eVar;
        this.f19658e = list;
        m mVar = new m();
        try {
            mVar.f19668a = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(str.replaceFirst("<\\?.*\\?>", ""))));
        } catch (Exception unused) {
        }
        List<d> a2 = mVar.a();
        if (a2.isEmpty()) {
            eVar = new e(10062, "not found ad node");
        } else {
            d dVar = a2.get(0);
            Node a3 = sg.bigo.ads.core.f.a.a(dVar.f19637a, "InLine");
            g gVar = a3 != null ? new g(a3) : null;
            if (gVar != null) {
                p a4 = a(gVar, list);
                this.f19660h.addAll(gVar.f19648a);
                if (a4 != null) {
                    return a4;
                }
                if (this.f19657d == null) {
                    this.f19657d = new e(10063, "not match media file found other reason");
                }
                return null;
            }
            Node a5 = sg.bigo.ads.core.f.a.a(dVar.f19637a, "Wrapper");
            q qVar = a5 != null ? new q(a5) : null;
            if (qVar != null) {
                String h2 = qVar.h();
                if (sg.bigo.ads.common.utils.q.b(h2)) {
                    this.f19664l = h2;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.addAll(qVar.a());
                String a6 = aVar.a(qVar, arrayList);
                if (a6 == null) {
                    return null;
                }
                List<sg.bigo.ads.core.c.a> j2 = qVar.j();
                if (j2 != null && j2.size() > 0) {
                    this.f19665m.addAll(j2);
                }
                p a7 = a(a6, aVar, arrayList);
                if (a7 == null) {
                    return null;
                }
                a7.a(qVar.b());
                List<h> a8 = qVar.a("CompanionAds");
                this.f19660h.addAll(qVar.f19648a);
                Iterator<h> it = a8.iterator();
                while (it.hasNext()) {
                    a(it.next(), a7);
                }
                a(qVar, a7);
                int i2 = qVar.i();
                if (a7.v == -1) {
                    a7.v = i2;
                }
                if (this.f19665m.size() > 0) {
                    a7.B = this.f19665m;
                }
                return a7;
            }
            eVar = new e(10064, "not found wrapper node");
        }
        this.f19657d = eVar;
        return null;
    }

    private p a(g gVar, List<n> list) {
        List<Node> c2;
        List<h> a2 = gVar.a("CompanionAds");
        String h2 = gVar.h();
        if (sg.bigo.ads.common.utils.q.b(h2)) {
            this.f19664l = h2;
        }
        for (h hVar : a2) {
            ArrayList arrayList = new ArrayList();
            Node a3 = sg.bigo.ads.core.f.a.a(hVar.f19650a, "MediaFiles");
            if (a3 != null && (c2 = sg.bigo.ads.core.f.a.c(a3, "MediaFile")) != null) {
                Iterator<Node> it = c2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new i(it.next()));
                }
            }
            b a4 = a(arrayList);
            if (a4 != null) {
                p pVar = new p();
                pVar.a(gVar.b());
                a(hVar, pVar);
                pVar.f19687m = hVar.a();
                long i2 = hVar.i();
                if (i2 > 0) {
                    pVar.f19693s = i2;
                }
                pVar.f19688n = a4;
                if (pVar.f19688n != null) {
                    int i3 = pVar.f19688n.f19629a;
                    int i4 = pVar.f19688n.f19630b;
                    pVar.x = i3;
                    pVar.w = i4;
                }
                pVar.f19690p = gVar.f();
                pVar.f19691q = gVar.g();
                pVar.f19692r = this.f19664l;
                pVar.v = gVar.i();
                long a5 = r.a();
                if (a5 > 0) {
                    pVar.u = a5;
                }
                pVar.t = gVar.e() * 1000;
                list.addAll(gVar.a());
                pVar.f19685k.addAll(list);
                a(gVar, pVar);
                List<sg.bigo.ads.core.c.a> j2 = gVar.j();
                if (j2 != null && j2.size() > 0) {
                    this.f19665m.addAll(j2);
                }
                if (this.f19665m.size() > 0) {
                    pVar.B = this.f19665m;
                }
                return pVar;
            }
        }
        return null;
    }

    private static void a(g gVar, p pVar) {
        pVar.b(gVar.c());
        pVar.c(gVar.d());
    }

    private static void a(h hVar, p pVar) {
        pVar.l(hVar.h());
        pVar.k(hVar.g());
        pVar.d(hVar.a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE));
        pVar.e(hVar.a("skip"));
        pVar.f(hVar.d());
        pVar.g(hVar.c());
        pVar.h(hVar.f());
        pVar.i(hVar.e());
        pVar.j(hVar.b());
    }

    private void a(p pVar) {
        a.C0366a c0366a;
        List<a.C0366a> list;
        List<sg.bigo.ads.core.f.a.a.b> list2 = this.f19660h;
        if (sg.bigo.ads.common.utils.k.a((Collection) list2)) {
            return;
        }
        Iterator<sg.bigo.ads.core.f.a.a.b> it = list2.iterator();
        while (it.hasNext()) {
            List<sg.bigo.ads.core.f.a.a.d> a2 = it.next().a();
            if (!sg.bigo.ads.common.utils.k.a((Collection) a2)) {
                sg.bigo.ads.core.f.a.a aVar = new sg.bigo.ads.core.f.a.a();
                for (sg.bigo.ads.core.f.a.a.d dVar : a2) {
                    if (dVar != null) {
                        List<sg.bigo.ads.core.f.a.a.g> c2 = dVar.c();
                        if (!sg.bigo.ads.common.utils.k.a((Collection) c2)) {
                            for (sg.bigo.ads.core.f.a.a.g gVar : c2) {
                                if (gVar instanceof sg.bigo.ads.core.f.a.a.h) {
                                    sg.bigo.ads.core.f.a.a.h hVar = (sg.bigo.ads.core.f.a.a.h) gVar;
                                    String a3 = hVar.a();
                                    if (a3 != null && a3.contains("image/")) {
                                        c0366a = new a.C0366a(hVar.b(), dVar.a(), dVar.b(), a3, dVar.d());
                                        list = aVar.f19603b;
                                        list.add(c0366a);
                                    }
                                } else if (gVar instanceof sg.bigo.ads.core.f.a.a.e) {
                                    c0366a = new a.C0366a(((sg.bigo.ads.core.f.a.a.e) gVar).a(), dVar.a(), dVar.b(), null, dVar.d());
                                    list = aVar.f19602a;
                                    list.add(c0366a);
                                }
                            }
                            List<sg.bigo.ads.core.f.a.a.c> e2 = dVar.e();
                            if (!sg.bigo.ads.common.utils.k.a((Collection) e2)) {
                                Iterator<sg.bigo.ads.core.f.a.a.c> it2 = e2.iterator();
                                while (it2.hasNext()) {
                                    pVar.z.add(new n(it2.next().a()));
                                }
                            }
                            List<String> f2 = dVar.f();
                            if (!sg.bigo.ads.common.utils.k.a((Collection) f2)) {
                                Iterator<String> it3 = f2.iterator();
                                while (it3.hasNext()) {
                                    pVar.y.add(new n(it3.next()));
                                }
                            }
                        }
                    }
                }
                pVar.A.add(aVar);
            }
        }
    }

    public final p a(String str) {
        p pVar = null;
        this.f19657d = null;
        this.f19654a = 0;
        if (sg.bigo.ads.common.utils.q.a((CharSequence) str)) {
            this.f19657d = new e(10060, "invalidate delivery params");
            return null;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            pVar = a(str, this.f19661i, new ArrayList());
            if (pVar != null) {
                a(pVar);
            }
            this.f19655b = SystemClock.elapsedRealtime() - elapsedRealtime;
            sg.bigo.ads.common.k.a.a(0, 3, "VASTParser", "end cost = ".concat(String.valueOf(elapsedRealtime)));
        } catch (IOException | ParserConfigurationException | SAXException e2) {
            sg.bigo.ads.common.k.a.a(1, "VASTParser", "Parse vast xml failed: " + e2.getCause());
            this.f19657d = new e(10061, "Parse vast xml failed.");
        }
        return pVar;
    }
}
