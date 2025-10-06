package sg.bigo.ads.core.p504f.p505a;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import sg.bigo.ads.common.utils.C9126k;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.core.p497c.C9249a;
import sg.bigo.ads.core.p504f.C9268a;
import sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9278b;
import sg.bigo.ads.core.p504f.p505a.p506a.p507a.C9272b;

/* renamed from: sg.bigo.ads.core.f.a.g */
/* loaded from: classes4.dex */
public class C9290g {

    /* renamed from: a */
    final List<InterfaceC9278b> f27514a = new ArrayList();

    /* renamed from: b */
    protected final Node f27515b;

    public C9290g(Node node) {
        this.f27515b = node;
    }

    /* renamed from: a */
    public final List<C9297n> m31288a() {
        ArrayList arrayList = new ArrayList();
        List<Node> m31268c = C9268a.m31268c(this.f27515b, "Error");
        if (m31268c == null) {
            return arrayList;
        }
        Iterator<Node> it = m31268c.iterator();
        while (it.hasNext()) {
            String m31261a = C9268a.m31261a(it.next());
            if (!TextUtils.isEmpty(m31261a)) {
                arrayList.add(new C9297n(m31261a));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final List<C9291h> m31289a(String... strArr) {
        List<Node> m31268c;
        ArrayList arrayList = new ArrayList();
        Node m31262a = C9268a.m31262a(this.f27515b, "Creatives");
        if (m31262a == null || (m31268c = C9268a.m31268c(m31262a, "Creative")) == null) {
            return arrayList;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("Linear");
        if (!C9126k.m30752a(strArr)) {
            linkedHashSet.addAll(Arrays.asList(strArr));
        }
        for (Node node : m31268c) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Node m31262a2 = C9268a.m31262a(node, str);
                if (m31262a2 != null) {
                    str.hashCode();
                    if (str.equals("Linear")) {
                        arrayList.add(new C9291h(m31262a2));
                    } else if (str.equals("CompanionAds")) {
                        this.f27514a.add(new C9272b(m31262a2));
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public final List<C9297n> m31290b() {
        List<Node> m31267b = C9268a.m31267b(this.f27515b, "Impression", null, null);
        ArrayList arrayList = new ArrayList();
        if (m31267b == null) {
            return arrayList;
        }
        Iterator<Node> it = m31267b.iterator();
        while (it.hasNext()) {
            String m31261a = C9268a.m31261a(it.next());
            if (!TextUtils.isEmpty(m31261a)) {
                arrayList.add(new C9297n(m31261a));
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public final List<C9297n> m31291c() {
        List<Node> m31268c;
        Node m31263a = C9268a.m31263a(this.f27515b, "ViewableImpression", null, null);
        ArrayList arrayList = new ArrayList();
        if (m31263a == null || (m31268c = C9268a.m31268c(m31263a, "Viewable")) == null) {
            return arrayList;
        }
        Iterator<Node> it = m31268c.iterator();
        while (it.hasNext()) {
            String m31261a = C9268a.m31261a(it.next());
            if (!TextUtils.isEmpty(m31261a)) {
                arrayList.add(new C9297n(m31261a));
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public final List<C9297n> m31292d() {
        List<Node> m31268c;
        Node m31263a = C9268a.m31263a(this.f27515b, "ViewableImpression", null, null);
        ArrayList arrayList = new ArrayList();
        if (m31263a == null || (m31268c = C9268a.m31268c(m31263a, "NotViewable")) == null) {
            return arrayList;
        }
        Iterator<Node> it = m31268c.iterator();
        while (it.hasNext()) {
            String m31261a = C9268a.m31261a(it.next());
            if (!TextUtils.isEmpty(m31261a)) {
                arrayList.add(new C9297n(m31261a));
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public final int m31293e() {
        String m31266b = C9268a.m31266b(this.f27515b, HttpHeaders.EXPIRES);
        if (C9132q.m30789a((CharSequence) m31266b)) {
            return 0;
        }
        try {
            return Integer.parseInt(m31266b);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    /* renamed from: f */
    public final String m31294f() {
        String m31266b = C9268a.m31266b(this.f27515b, "AdTitle");
        return m31266b == null ? "" : m31266b;
    }

    /* renamed from: g */
    public final String m31295g() {
        String m31266b = C9268a.m31266b(this.f27515b, "Description");
        return m31266b == null ? "" : m31266b;
    }

    /* renamed from: h */
    public final String m31296h() {
        String m31266b = C9268a.m31266b(this.f27515b, "AdSystem");
        return m31266b == null ? "" : m31266b;
    }

    /* renamed from: i */
    public final int m31297i() {
        List<Node> m31267b;
        Node m31263a = C9268a.m31263a(this.f27515b, "Extensions", null, null);
        if (m31263a != null && (m31267b = C9268a.m31267b(m31263a, "Extension", null, null)) != null && !m31267b.isEmpty()) {
            Iterator<Node> it = m31267b.iterator();
            while (it.hasNext()) {
                String m31266b = C9268a.m31266b(it.next(), "Mute");
                if (C9132q.m30792b(m31266b)) {
                    return C9132q.m30782a(m31266b, -1);
                }
            }
        }
        return -1;
    }

    /* renamed from: j */
    final List<C9249a> m31298j() {
        List<Node> m31267b;
        List<Node> m31268c;
        Node namedItem;
        NodeList childNodes;
        String str;
        NodeList childNodes2;
        String nodeValue;
        String nodeValue2;
        Node m31263a = C9268a.m31263a(this.f27515b, "Extensions", null, null);
        if (m31263a == null || (m31267b = C9268a.m31267b(m31263a, "Extension", null, null)) == null || m31267b.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Node> it = m31267b.iterator();
        while (it.hasNext()) {
            Node m31262a = C9268a.m31262a(it.next(), "AdVerifications");
            if (m31262a != null && (m31268c = C9268a.m31268c(m31262a, "Verification")) != null && !m31268c.isEmpty()) {
                for (Node node : m31268c) {
                    NamedNodeMap attributes = node.getAttributes();
                    if (attributes != null && (namedItem = attributes.getNamedItem("vendor")) != null) {
                        C9249a c9249a = new C9249a();
                        c9249a.f27309b = namedItem.getNodeValue();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(CampaignEx.KEY_OMID);
                        Node m31263a2 = C9268a.m31263a(node, "JavaScriptResource", "apiFramework", arrayList2);
                        if (m31263a2 != null && (childNodes = m31263a2.getChildNodes()) != null) {
                            int i2 = 0;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= childNodes.getLength()) {
                                    str = "";
                                    break;
                                }
                                Node item = childNodes.item(i3);
                                if (item != null && (nodeValue2 = item.getNodeValue()) != null && nodeValue2.trim().startsWith("http")) {
                                    str = nodeValue2.trim();
                                    break;
                                }
                                i3++;
                            }
                            if (!str.isEmpty()) {
                                c9249a.f27308a = str;
                                Node m31262a2 = C9268a.m31262a(node, "VerificationParameters");
                                if (m31262a2 != null && (childNodes2 = m31262a2.getChildNodes()) != null) {
                                    while (true) {
                                        if (i2 >= childNodes2.getLength()) {
                                            break;
                                        }
                                        Node item2 = childNodes2.item(i2);
                                        if (item2 != null && (nodeValue = item2.getNodeValue()) != null && nodeValue.trim().length() > 0) {
                                            c9249a.f27310c = nodeValue.trim();
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                                arrayList.add(c9249a);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
