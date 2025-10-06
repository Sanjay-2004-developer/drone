package sg.bigo.ads.core.f;

import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.CDATASection;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class a {
    public static String a(Node node) {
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

    public static Node a(Node node, String str) {
        return a(node, str, null, null);
    }

    public static Node a(Node node, String str, String str2, List<String> list) {
        List<Node> b2;
        if (node == null || str == null || (b2 = b(node, str, str2, list)) == null || b2.isEmpty()) {
            return null;
        }
        return b2.get(0);
    }

    private static boolean a(Node node, String str, List<String> list) {
        Node namedItem;
        if (str == null || list == null) {
            return true;
        }
        NamedNodeMap attributes = node.getAttributes();
        return (attributes == null || (namedItem = attributes.getNamedItem(str)) == null || !list.contains(namedItem.getNodeValue())) ? false : true;
    }

    public static String b(Node node) {
        if (node != null && node.hasChildNodes()) {
            NodeList childNodes = node.getChildNodes();
            for (int i2 = 0; i2 < childNodes.getLength(); i2++) {
                Node item = childNodes.item(i2);
                if (item != null && !q.c(item.getNodeValue())) {
                    return item.getNodeValue();
                }
            }
        }
        return null;
    }

    public static String b(Node node, String str) {
        Node a2 = a(node, str, null, null);
        if (a2 == null) {
            return null;
        }
        String b2 = b(a2);
        if (q.a((CharSequence) b2)) {
            return null;
        }
        return b2;
    }

    public static List<Node> b(Node node, String str, String str2, List<String> list) {
        if (node == null || str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        NodeList childNodes = node.getChildNodes();
        for (int i2 = 0; i2 < childNodes.getLength(); i2++) {
            Node item = childNodes.item(i2);
            if (item.getNodeName().equals(str) && a(item, str2, list)) {
                arrayList.add(item);
            }
        }
        return arrayList;
    }

    public static List<Node> c(Node node, String str) {
        return b(node, str, null, null);
    }

    public static Integer d(Node node, String str) {
        if (node == null) {
            return -1;
        }
        String e2 = e(node, str);
        if (q.a((CharSequence) e2)) {
            return -1;
        }
        try {
            return Integer.valueOf(Integer.parseInt(e2));
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static String e(Node node, String str) {
        Node namedItem;
        if (node == null || str == null || (namedItem = node.getAttributes().getNamedItem(str)) == null) {
            return null;
        }
        return namedItem.getNodeValue();
    }
}
