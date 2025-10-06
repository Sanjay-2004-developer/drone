package sg.bigo.ads.core.p504f;

import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.CDATASection;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.core.f.a */
/* loaded from: classes4.dex */
public final class C9268a {
    /* renamed from: a */
    public static String m31261a(Node node) {
        String nodeValue;
        if (node != null && node.hasChildNodes()) {
            NodeList childNodes = node.getChildNodes();
            int min = Math.min(childNodes.getLength(), 5);
            if (min > 0) {
                for (int i2 = 0; i2 < min; i2++) {
                    Node item = childNodes.item(i2);
                    if ((item instanceof CDATASection) && item.getNodeValue() != null) {
                        nodeValue = item.getNodeValue();
                        break;
                    }
                }
            }
        }
        if (node == null || node.getFirstChild() == null || node.getFirstChild().getNodeValue() == null) {
            return null;
        }
        nodeValue = node.getFirstChild().getNodeValue();
        return nodeValue.trim();
    }

    /* renamed from: a */
    public static Node m31262a(Node node, String str) {
        return m31263a(node, str, null, null);
    }

    /* renamed from: a */
    public static Node m31263a(Node node, String str, String str2, List<String> list) {
        List<Node> m31267b;
        if (node == null || str == null || (m31267b = m31267b(node, str, str2, list)) == null || m31267b.isEmpty()) {
            return null;
        }
        return m31267b.get(0);
    }

    /* renamed from: a */
    private static boolean m31264a(Node node, String str, List<String> list) {
        Node namedItem;
        if (str == null || list == null) {
            return true;
        }
        NamedNodeMap attributes = node.getAttributes();
        return (attributes == null || (namedItem = attributes.getNamedItem(str)) == null || !list.contains(namedItem.getNodeValue())) ? false : true;
    }

    /* renamed from: b */
    public static String m31265b(Node node) {
        if (node != null && node.hasChildNodes()) {
            NodeList childNodes = node.getChildNodes();
            for (int i2 = 0; i2 < childNodes.getLength(); i2++) {
                Node item = childNodes.item(i2);
                if (item != null && !C9132q.m30793c(item.getNodeValue())) {
                    return item.getNodeValue();
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m31266b(Node node, String str) {
        Node m31263a = m31263a(node, str, null, null);
        if (m31263a == null) {
            return null;
        }
        String m31265b = m31265b(m31263a);
        if (C9132q.m30789a((CharSequence) m31265b)) {
            return null;
        }
        return m31265b;
    }

    /* renamed from: b */
    public static List<Node> m31267b(Node node, String str, String str2, List<String> list) {
        if (node == null || str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        NodeList childNodes = node.getChildNodes();
        for (int i2 = 0; i2 < childNodes.getLength(); i2++) {
            Node item = childNodes.item(i2);
            if (item.getNodeName().equals(str) && m31264a(item, str2, list)) {
                arrayList.add(item);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static List<Node> m31268c(Node node, String str) {
        return m31267b(node, str, null, null);
    }

    /* renamed from: d */
    public static Integer m31269d(Node node, String str) {
        if (node == null) {
            return -1;
        }
        String m31270e = m31270e(node, str);
        if (C9132q.m30789a((CharSequence) m31270e)) {
            return -1;
        }
        try {
            return Integer.valueOf(Integer.parseInt(m31270e));
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: e */
    public static String m31270e(Node node, String str) {
        Node namedItem;
        if (node == null || str == null || (namedItem = node.getAttributes().getNamedItem(str)) == null) {
            return null;
        }
        return namedItem.getNodeValue();
    }
}
