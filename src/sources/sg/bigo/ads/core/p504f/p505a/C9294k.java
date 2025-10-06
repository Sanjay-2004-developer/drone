package sg.bigo.ads.core.p504f.p505a;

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
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p471l.C9092c;
import sg.bigo.ads.common.p471l.C9100g;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.common.p471l.p473b.C9088a;
import sg.bigo.ads.common.p471l.p473b.C9091d;
import sg.bigo.ads.common.p471l.p474c.C9093a;
import sg.bigo.ads.common.p471l.p474c.C9096d;
import sg.bigo.ads.common.utils.C9120e;
import sg.bigo.ads.common.utils.C9126k;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.utils.C9133r;
import sg.bigo.ads.core.p497c.C9249a;
import sg.bigo.ads.core.p504f.C9268a;
import sg.bigo.ads.core.p504f.p505a.C9269a;
import sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9278b;
import sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9279c;
import sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9280d;
import sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9281e;
import sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9283g;
import sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9284h;

/* renamed from: sg.bigo.ads.core.f.a.k */
/* loaded from: classes4.dex */
public final class C9294k {

    /* renamed from: f */
    private static final String[] f27519f = {MimeTypes.VIDEO_MP4, "video/3gp", MimeTypes.VIDEO_H263};

    /* renamed from: a */
    public int f27520a;

    /* renamed from: d */
    public C9288e f27523d;

    /* renamed from: e */
    public List<C9297n> f27524e;

    /* renamed from: g */
    private float f27525g;

    /* renamed from: j */
    private final int f27528j;

    /* renamed from: k */
    private int f27529k;

    /* renamed from: b */
    public long f27521b = 0;

    /* renamed from: c */
    public String f27522c = "";

    /* renamed from: h */
    private final List<InterfaceC9278b> f27526h = new ArrayList();

    /* renamed from: i */
    private a f27527i = new a() { // from class: sg.bigo.ads.core.f.a.k.1
        @Override // sg.bigo.ads.core.p504f.p505a.C9294k.a
        /* renamed from: a */
        public final String mo31325a(C9300q c9300q, List<C9297n> list) {
            return C9294k.m31316a(C9294k.this, c9300q, list);
        }
    };

    /* renamed from: l */
    private String f27530l = "";

    /* renamed from: m */
    private final List<C9249a> f27531m = new ArrayList();

    /* renamed from: sg.bigo.ads.core.f.a.k$a */
    public interface a {
        /* renamed from: a */
        String mo31325a(C9300q c9300q, List<C9297n> list);
    }

    public C9294k(int i2, int i3) {
        this.f27525g = 0.1f;
        this.f27529k = 0;
        this.f27525g = 30.0f;
        this.f27528j = i2;
        this.f27529k = i3;
    }

    /* renamed from: a */
    static /* synthetic */ String m31316a(C9294k c9294k, C9300q c9300q, List list) {
        String str;
        c9294k.f27524e = list;
        String m31343k = c9300q.m31343k();
        if (C9132q.m30789a((CharSequence) m31343k)) {
            C9080a.m30532a(1, "VASTParser", "The redirect url from wrapper is invalid.");
            c9294k.f27523d = new C9288e(10070, "The redirect url from wrapper is invalid.");
            return null;
        }
        int i2 = c9294k.f27520a;
        if (i2 >= 6) {
            C9080a.m30532a(1, "VASTParser", "The wrapper redirects too much times.");
            c9294k.f27523d = new C9288e(10071, "The wrapper redirects too much times");
            return null;
        }
        c9294k.f27520a = i2 + 1;
        c9294k.f27522c = m31343k;
        C9088a c9088a = new C9088a(new C9091d(m31343k));
        c9088a.f26403g = RunnableC9086e.m30565f();
        C9092c<C9093a> m30589a = C9100g.m30589a(c9088a);
        if (m30589a.f26408a != null) {
            return new C9096d(m30589a.f26408a).m30587a();
        }
        C9080a.m30532a(1, "VASTParser", "The wrapper failed to redirect http request.");
        if (m30589a.f26409b != null) {
            str = "The wrapper failed to redirect http request., code: " + m30589a.f26409b.f26427a + ", msg: " + m30589a.f26409b.getMessage();
        } else {
            str = "The wrapper failed to redirect http request., response to string failed";
        }
        c9294k.f27523d = new C9288e(10072, str);
        return null;
    }

    /* renamed from: a */
    private C9285b m31317a(List<C9292i> list) {
        int i2;
        C9292i c9292i;
        ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            C9080a.m30531a(1, 4, "VASTParser", "Failed to parse vast data: Media file node can not found.");
            this.f27523d = new C9288e(10065, " media file node can not found");
            return null;
        }
        Iterator<C9292i> it = list.iterator();
        StringBuilder sb = null;
        while (it.hasNext()) {
            String m31311a = it.next().m31311a();
            if (C9132q.m30789a((CharSequence) m31311a) || !Arrays.asList(f27519f).contains(m31311a.toLowerCase())) {
                it.remove();
                if (sb == null) {
                    sb = new StringBuilder(" media file all mimetype unsupport, types are ");
                }
                sb.append(m31311a);
                sb.append(",");
                C9080a.m30531a(1, 4, "VASTParser", "Failed to parse vast data: mime type is unsupported, ignore. mediaType = ".concat(String.valueOf(m31311a)));
            }
        }
        if (list.isEmpty()) {
            this.f27523d = new C9288e(10066, sb == null ? " media file all mimetype unsupport" : sb.toString());
            return null;
        }
        Iterator<C9292i> it2 = list.iterator();
        while (it2.hasNext()) {
            if (C9132q.m30789a((CharSequence) it2.next().m31312b())) {
                it2.remove();
                C9080a.m30531a(1, 4, "VASTParser", "Failed to parse vast data: Video url is empty.");
            }
        }
        if (list.isEmpty()) {
            this.f27523d = new C9288e(10067, " though mimetype support but url is empty");
            return null;
        }
        Iterator<C9292i> it3 = list.iterator();
        ArrayList arrayList2 = null;
        while (true) {
            i2 = 0;
            if (!it3.hasNext()) {
                break;
            }
            C9292i next = it3.next();
            String m31311a2 = next.m31311a();
            String m31312b = next.m31312b();
            if (!C9132q.m30789a((CharSequence) m31312b)) {
                int intValue = C9268a.m31269d(next.f27517a, "width").intValue();
                int intValue2 = C9268a.m31269d(next.f27517a, "height").intValue();
                if (intValue <= 0 || intValue2 <= 0) {
                    it3.remove();
                    C9080a.m30531a(1, 4, "VASTParser", "Failed to parse vast data: Video width or height is invalidate, ignore and stash.");
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(next);
                } else {
                    int m31313c = next.m31313c();
                    int m31314d = next.m31314d();
                    String m31315e = next.m31315e();
                    int i3 = this.f27528j;
                    if (i3 == 0 || (i3 != 1 ? !(i3 != 2 || intValue < intValue2) : intValue <= intValue2)) {
                        i2 = 1;
                    }
                    if (i2 != 0) {
                        arrayList.add(new C9285b(intValue, intValue2, m31313c, m31314d, m31312b, m31311a2, m31315e));
                    }
                }
            }
        }
        if (arrayList.isEmpty() && arrayList2 != null && !arrayList2.isEmpty() && (c9292i = (C9292i) arrayList2.get(0)) != null) {
            arrayList.add(new C9285b(0, 0, c9292i.m31313c(), c9292i.m31314d(), c9292i.m31312b(), c9292i.m31311a(), c9292i.m31315e()));
        }
        if (arrayList.isEmpty()) {
            C9080a.m30532a(1, "VASTParser", "Cannot find the best network media config.");
            this.f27523d = new C9288e(10068, "video width to height ratio is not suitable for its direction");
            return null;
        }
        if (arrayList.size() == 1) {
            C9080a.m30531a(0, 3, "VASTParser", "find best network media config, bestNetWorkMediaConfigList size  = " + arrayList.size());
            return (C9285b) arrayList.get(0);
        }
        C9285b c9285b = (C9285b) arrayList.get(0);
        ArrayList arrayList3 = new ArrayList(arrayList);
        if (arrayList3.size() <= 1) {
            return c9285b;
        }
        int i4 = this.f27529k;
        if (i4 == 0) {
            i2 = C9120e.m30724b(C9025a.f26104a);
        } else if (i4 != 1) {
            if (i4 == 2) {
                i2 = 720;
            } else if (i4 == 3) {
                i2 = 1080;
            }
        }
        return m31318a(arrayList3, Math.min(i2, C9120e.m30724b(C9025a.f26104a)));
    }

    /* renamed from: a */
    private static C9285b m31318a(List<C9285b> list, int i2) {
        C9285b c9285b = null;
        int i3 = Integer.MAX_VALUE;
        for (C9285b c9285b2 : list) {
            int abs = Math.abs(Math.min(c9285b2.f27495a, c9285b2.f27496b) - i2);
            if (abs < i3) {
                c9285b = c9285b2;
                i3 = abs;
            }
        }
        return c9285b;
    }

    /* renamed from: a */
    private C9299p m31319a(String str, a aVar, List<C9297n> list) {
        C9288e c9288e;
        this.f27524e = list;
        C9296m c9296m = new C9296m();
        try {
            c9296m.f27534a = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(str.replaceFirst("<\\?.*\\?>", ""))));
        } catch (Exception unused) {
        }
        List<C9287d> m31326a = c9296m.m31326a();
        if (m31326a.isEmpty()) {
            c9288e = new C9288e(10062, "not found ad node");
        } else {
            C9287d c9287d = m31326a.get(0);
            Node m31262a = C9268a.m31262a(c9287d.f27503a, "InLine");
            C9290g c9290g = m31262a != null ? new C9290g(m31262a) : null;
            if (c9290g != null) {
                C9299p m31320a = m31320a(c9290g, list);
                this.f27526h.addAll(c9290g.f27514a);
                if (m31320a != null) {
                    return m31320a;
                }
                if (this.f27523d == null) {
                    this.f27523d = new C9288e(10063, "not match media file found other reason");
                }
                return null;
            }
            Node m31262a2 = C9268a.m31262a(c9287d.f27503a, "Wrapper");
            C9300q c9300q = m31262a2 != null ? new C9300q(m31262a2) : null;
            if (c9300q != null) {
                String h2 = c9300q.m31296h();
                if (C9132q.m30792b(h2)) {
                    this.f27530l = h2;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.addAll(c9300q.m31288a());
                String mo31325a = aVar.mo31325a(c9300q, arrayList);
                if (mo31325a == null) {
                    return null;
                }
                List<C9249a> j2 = c9300q.m31298j();
                if (j2 != null && j2.size() > 0) {
                    this.f27531m.addAll(j2);
                }
                C9299p m31319a = m31319a(mo31325a, aVar, arrayList);
                if (m31319a == null) {
                    return null;
                }
                m31319a.m31331a(c9300q.m31290b());
                List<C9291h> a2 = c9300q.m31289a("CompanionAds");
                this.f27526h.addAll(c9300q.f27514a);
                Iterator<C9291h> it = a2.iterator();
                while (it.hasNext()) {
                    m31322a(it.next(), m31319a);
                }
                m31321a(c9300q, m31319a);
                int i2 = c9300q.m31297i();
                if (m31319a.f27565v == -1) {
                    m31319a.f27565v = i2;
                }
                if (this.f27531m.size() > 0) {
                    m31319a.f27542B = this.f27531m;
                }
                return m31319a;
            }
            c9288e = new C9288e(10064, "not found wrapper node");
        }
        this.f27523d = c9288e;
        return null;
    }

    /* renamed from: a */
    private C9299p m31320a(C9290g c9290g, List<C9297n> list) {
        List<Node> m31268c;
        List<C9291h> m31289a = c9290g.m31289a("CompanionAds");
        String m31296h = c9290g.m31296h();
        if (C9132q.m30792b(m31296h)) {
            this.f27530l = m31296h;
        }
        for (C9291h c9291h : m31289a) {
            ArrayList arrayList = new ArrayList();
            Node m31262a = C9268a.m31262a(c9291h.f27516a, "MediaFiles");
            if (m31262a != null && (m31268c = C9268a.m31268c(m31262a, "MediaFile")) != null) {
                Iterator<Node> it = m31268c.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C9292i(it.next()));
                }
            }
            C9285b m31317a = m31317a(arrayList);
            if (m31317a != null) {
                C9299p c9299p = new C9299p();
                c9299p.m31331a(c9290g.m31290b());
                m31322a(c9291h, c9299p);
                c9299p.f27556m = c9291h.m31301a();
                long m31310i = c9291h.m31310i();
                if (m31310i > 0) {
                    c9299p.f27562s = m31310i;
                }
                c9299p.f27557n = m31317a;
                if (c9299p.f27557n != null) {
                    int i2 = c9299p.f27557n.f27495a;
                    int i3 = c9299p.f27557n.f27496b;
                    c9299p.f27567x = i2;
                    c9299p.f27566w = i3;
                }
                c9299p.f27559p = c9290g.m31294f();
                c9299p.f27560q = c9290g.m31295g();
                c9299p.f27561r = this.f27530l;
                c9299p.f27565v = c9290g.m31297i();
                long m30798a = C9133r.m30798a();
                if (m30798a > 0) {
                    c9299p.f27564u = m30798a;
                }
                c9299p.f27563t = c9290g.m31293e() * 1000;
                list.addAll(c9290g.m31288a());
                c9299p.f27554k.addAll(list);
                m31321a(c9290g, c9299p);
                List<C9249a> m31298j = c9290g.m31298j();
                if (m31298j != null && m31298j.size() > 0) {
                    this.f27531m.addAll(m31298j);
                }
                if (this.f27531m.size() > 0) {
                    c9299p.f27542B = this.f27531m;
                }
                return c9299p;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static void m31321a(C9290g c9290g, C9299p c9299p) {
        c9299p.m31332b(c9290g.m31291c());
        c9299p.m31333c(c9290g.m31292d());
    }

    /* renamed from: a */
    private static void m31322a(C9291h c9291h, C9299p c9299p) {
        c9299p.m31342l(c9291h.m31309h());
        c9299p.m31341k(c9291h.m31308g());
        c9299p.m31334d(c9291h.m31302a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE));
        c9299p.m31335e(c9291h.m31302a("skip"));
        c9299p.m31336f(c9291h.m31305d());
        c9299p.m31337g(c9291h.m31304c());
        c9299p.m31338h(c9291h.m31307f());
        c9299p.m31339i(c9291h.m31306e());
        c9299p.m31340j(c9291h.m31303b());
    }

    /* renamed from: a */
    private void m31323a(C9299p c9299p) {
        C9269a.a aVar;
        List<C9269a.a> list;
        List<InterfaceC9278b> list2 = this.f27526h;
        if (C9126k.m30750a((Collection) list2)) {
            return;
        }
        Iterator<InterfaceC9278b> it = list2.iterator();
        while (it.hasNext()) {
            List<InterfaceC9280d> mo31276a = it.next().mo31276a();
            if (!C9126k.m30750a((Collection) mo31276a)) {
                C9269a c9269a = new C9269a();
                for (InterfaceC9280d interfaceC9280d : mo31276a) {
                    if (interfaceC9280d != null) {
                        List<InterfaceC9283g> mo31281c = interfaceC9280d.mo31281c();
                        if (!C9126k.m30750a((Collection) mo31281c)) {
                            for (InterfaceC9283g interfaceC9283g : mo31281c) {
                                if (interfaceC9283g instanceof InterfaceC9284h) {
                                    InterfaceC9284h interfaceC9284h = (InterfaceC9284h) interfaceC9283g;
                                    String mo31286a = interfaceC9284h.mo31286a();
                                    if (mo31286a != null && mo31286a.contains("image/")) {
                                        aVar = new C9269a.a(interfaceC9284h.mo31287b(), interfaceC9280d.mo31279a(), interfaceC9280d.mo31280b(), mo31286a, interfaceC9280d.mo31282d());
                                        list = c9269a.f27469b;
                                        list.add(aVar);
                                    }
                                } else if (interfaceC9283g instanceof InterfaceC9281e) {
                                    aVar = new C9269a.a(((InterfaceC9281e) interfaceC9283g).mo31285a(), interfaceC9280d.mo31279a(), interfaceC9280d.mo31280b(), null, interfaceC9280d.mo31282d());
                                    list = c9269a.f27468a;
                                    list.add(aVar);
                                }
                            }
                            List<InterfaceC9279c> mo31283e = interfaceC9280d.mo31283e();
                            if (!C9126k.m30750a((Collection) mo31283e)) {
                                Iterator<InterfaceC9279c> it2 = mo31283e.iterator();
                                while (it2.hasNext()) {
                                    c9299p.f27569z.add(new C9297n(it2.next().mo31277a()));
                                }
                            }
                            List<String> mo31284f = interfaceC9280d.mo31284f();
                            if (!C9126k.m30750a((Collection) mo31284f)) {
                                Iterator<String> it3 = mo31284f.iterator();
                                while (it3.hasNext()) {
                                    c9299p.f27568y.add(new C9297n(it3.next()));
                                }
                            }
                        }
                    }
                }
                c9299p.f27541A.add(c9269a);
            }
        }
    }

    /* renamed from: a */
    public final C9299p m31324a(String str) {
        C9299p c9299p = null;
        this.f27523d = null;
        this.f27520a = 0;
        if (C9132q.m30789a((CharSequence) str)) {
            this.f27523d = new C9288e(10060, "invalidate delivery params");
            return null;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            c9299p = m31319a(str, this.f27527i, new ArrayList());
            if (c9299p != null) {
                m31323a(c9299p);
            }
            this.f27521b = SystemClock.elapsedRealtime() - elapsedRealtime;
            C9080a.m30531a(0, 3, "VASTParser", "end cost = ".concat(String.valueOf(elapsedRealtime)));
        } catch (IOException | ParserConfigurationException | SAXException e2) {
            C9080a.m30532a(1, "VASTParser", "Parse vast xml failed: " + e2.getCause());
            this.f27523d = new C9288e(10061, "Parse vast xml failed.");
        }
        return c9299p;
    }
}
