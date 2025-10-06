package sg.bigo.ads.core.f.a;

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

/* loaded from: classes4.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    final List<sg.bigo.ads.core.f.a.a.b> f19648a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    protected final Node f19649b;

    public g(Node node) {
        this.f19649b = node;
    }

    public final List<n> a() {
        ArrayList arrayList = new ArrayList();
        List<Node> c2 = sg.bigo.ads.core.f.a.c(this.f19649b, "Error");
        if (c2 == null) {
            return arrayList;
        }
        Iterator<Node> it = c2.iterator();
        while (it.hasNext()) {
            String a2 = sg.bigo.ads.core.f.a.a(it.next());
            if (!TextUtils.isEmpty(a2)) {
                arrayList.add(new n(a2));
            }
        }
        return arrayList;
    }

    public final List<h> a(String... strArr) {
        List<Node> c2;
        ArrayList arrayList = new ArrayList();
        Node a2 = sg.bigo.ads.core.f.a.a(this.f19649b, "Creatives");
        if (a2 == null || (c2 = sg.bigo.ads.core.f.a.c(a2, "Creative")) == null) {
            return arrayList;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("Linear");
        if (!sg.bigo.ads.common.utils.k.a(strArr)) {
            linkedHashSet.addAll(Arrays.asList(strArr));
        }
        for (Node node : c2) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Node a3 = sg.bigo.ads.core.f.a.a(node, str);
                if (a3 != null) {
                    str.hashCode();
                    if (str.equals("Linear")) {
                        arrayList.add(new h(a3));
                    } else if (str.equals("CompanionAds")) {
                        this.f19648a.add(new sg.bigo.ads.core.f.a.a.a.b(a3));
                    }
                }
            }
        }
        return arrayList;
    }

    public final List<n> b() {
        List<Node> b2 = sg.bigo.ads.core.f.a.b(this.f19649b, "Impression", null, null);
        ArrayList arrayList = new ArrayList();
        if (b2 == null) {
            return arrayList;
        }
        Iterator<Node> it = b2.iterator();
        while (it.hasNext()) {
            String a2 = sg.bigo.ads.core.f.a.a(it.next());
            if (!TextUtils.isEmpty(a2)) {
                arrayList.add(new n(a2));
            }
        }
        return arrayList;
    }

    public final List<n> c() {
        List<Node> c2;
        Node a2 = sg.bigo.ads.core.f.a.a(this.f19649b, "ViewableImpression", null, null);
        ArrayList arrayList = new ArrayList();
        if (a2 == null || (c2 = sg.bigo.ads.core.f.a.c(a2, "Viewable")) == null) {
            return arrayList;
        }
        Iterator<Node> it = c2.iterator();
        while (it.hasNext()) {
            String a3 = sg.bigo.ads.core.f.a.a(it.next());
            if (!TextUtils.isEmpty(a3)) {
                arrayList.add(new n(a3));
            }
        }
        return arrayList;
    }

    public final List<n> d() {
        List<Node> c2;
        Node a2 = sg.bigo.ads.core.f.a.a(this.f19649b, "ViewableImpression", null, null);
        ArrayList arrayList = new ArrayList();
        if (a2 == null || (c2 = sg.bigo.ads.core.f.a.c(a2, "NotViewable")) == null) {
            return arrayList;
        }
        Iterator<Node> it = c2.iterator();
        while (it.hasNext()) {
            String a3 = sg.bigo.ads.core.f.a.a(it.next());
            if (!TextUtils.isEmpty(a3)) {
                arrayList.add(new n(a3));
            }
        }
        return arrayList;
    }

    public final int e() {
        String b2 = sg.bigo.ads.core.f.a.b(this.f19649b, HttpHeaders.EXPIRES);
        if (sg.bigo.ads.common.utils.q.a((CharSequence) b2)) {
            return 0;
        }
        try {
            return Integer.parseInt(b2);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public final String f() {
        String b2 = sg.bigo.ads.core.f.a.b(this.f19649b, "AdTitle");
        return b2 == null ? "" : b2;
    }

    public final String g() {
        String b2 = sg.bigo.ads.core.f.a.b(this.f19649b, "Description");
        return b2 == null ? "" : b2;
    }

    public final String h() {
        String b2 = sg.bigo.ads.core.f.a.b(this.f19649b, "AdSystem");
        return b2 == null ? "" : b2;
    }

    public final int i() {
        List<Node> b2;
        Node a2 = sg.bigo.ads.core.f.a.a(this.f19649b, "Extensions", null, null);
        if (a2 != null && (b2 = sg.bigo.ads.core.f.a.b(a2, "Extension", null, null)) != null && !b2.isEmpty()) {
            Iterator<Node> it = b2.iterator();
            while (it.hasNext()) {
                String b3 = sg.bigo.ads.core.f.a.b(it.next(), "Mute");
                if (sg.bigo.ads.common.utils.q.b(b3)) {
                    return sg.bigo.ads.common.utils.q.a(b3, -1);
                }
            }
        }
        return -1;
    }

    final List<sg.bigo.ads.core.c.a> j() {
        List<Node> b2;
        List<Node> c2;
        Node namedItem;
        NodeList childNodes;
        String str;
        NodeList childNodes2;
        String nodeValue;
        String nodeValue2;
        Node a2 = sg.bigo.ads.core.f.a.a(this.f19649b, "Extensions", null, null);
        if (a2 == null || (b2 = sg.bigo.ads.core.f.a.b(a2, "Extension", null, null)) == null || b2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Node> it = b2.iterator();
        while (it.hasNext()) {
            Node a3 = sg.bigo.ads.core.f.a.a(it.next(), "AdVerifications");
            if (a3 != null && (c2 = sg.bigo.ads.core.f.a.c(a3, "Verification")) != null && !c2.isEmpty()) {
                for (Node node : c2) {
                    NamedNodeMap attributes = node.getAttributes();
                    if (attributes != null && (namedItem = attributes.getNamedItem("vendor")) != null) {
                        sg.bigo.ads.core.c.a aVar = new sg.bigo.ads.core.c.a();
                        aVar.f19445b = namedItem.getNodeValue();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(CampaignEx.KEY_OMID);
                        Node a4 = sg.bigo.ads.core.f.a.a(node, "JavaScriptResource", "apiFramework", arrayList2);
                        if (a4 != null && (childNodes = a4.getChildNodes()) != null) {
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
                                aVar.f19444a = str;
                                Node a5 = sg.bigo.ads.core.f.a.a(node, "VerificationParameters");
                                if (a5 != null && (childNodes2 = a5.getChildNodes()) != null) {
                                    while (true) {
                                        if (i2 >= childNodes2.getLength()) {
                                            break;
                                        }
                                        Node item2 = childNodes2.item(i2);
                                        if (item2 != null && (nodeValue = item2.getNodeValue()) != null && nodeValue.trim().length() > 0) {
                                            aVar.f19446c = nodeValue.trim();
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                                arrayList.add(aVar);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
