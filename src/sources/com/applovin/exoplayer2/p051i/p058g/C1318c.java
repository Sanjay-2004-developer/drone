package com.applovin.exoplayer2.p051i.p058g;

import android.text.Layout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.p051i.AbstractC1301d;
import com.applovin.exoplayer2.p051i.C1324h;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1393aj;
import com.applovin.exoplayer2.p063l.C1409q;
import com.cooingdv.rcufo.tools.IConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: com.applovin.exoplayer2.i.g.c */
/* loaded from: classes.dex */
public final class C1318c extends AbstractC1301d {

    /* renamed from: Si */
    private static final Pattern f4615Si = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: Sj */
    private static final Pattern f4616Sj = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: Sk */
    private static final Pattern f4617Sk = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: Sl */
    static final Pattern f4618Sl = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: Sm */
    static final Pattern f4619Sm = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: Sn */
    private static final Pattern f4620Sn = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* renamed from: So */
    private static final Pattern f4621So = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: Sp */
    private static final b f4622Sp = new b(30.0f, 1, 1);

    /* renamed from: Sq */
    private static final a f4623Sq = new a(32, 15);

    /* renamed from: Sr */
    private final XmlPullParserFactory f4624Sr;

    public C1318c() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.f4624Sr = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    @Override // com.applovin.exoplayer2.p051i.AbstractC1301d
    /* renamed from: c */
    protected InterfaceC1312f mo5271c(byte[] bArr, int i2, boolean z) throws C1324h {
        b bVar;
        try {
            XmlPullParser newPullParser = this.f4624Sr.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new C1320e(""));
            c cVar = null;
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i2), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            b bVar2 = f4622Sp;
            a aVar = f4623Sq;
            C1323h c1323h = null;
            int i3 = 0;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                C1319d c1319d = (C1319d) arrayDeque.peek();
                if (i3 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if (TtmlNode.TAG_TT.equals(name)) {
                            bVar2 = m5354d(newPullParser);
                            aVar = m5342a(newPullParser, f4623Sq);
                            cVar = m5355e(newPullParser);
                        }
                        c cVar2 = cVar;
                        b bVar3 = bVar2;
                        a aVar2 = aVar;
                        if (m5352aq(name)) {
                            if (TtmlNode.TAG_HEAD.equals(name)) {
                                bVar = bVar3;
                                m5347a(newPullParser, hashMap, aVar2, cVar2, hashMap2, hashMap3);
                            } else {
                                bVar = bVar3;
                                try {
                                    C1319d m5343a = m5343a(newPullParser, c1319d, hashMap2, bVar);
                                    arrayDeque.push(m5343a);
                                    if (c1319d != null) {
                                        c1319d.m5366a(m5343a);
                                    }
                                } catch (C1324h e2) {
                                    C1409q.m5996b("TtmlDecoder", "Suppressing parser error", e2);
                                    i3++;
                                }
                            }
                            bVar2 = bVar;
                        } else {
                            C1409q.m6000g("TtmlDecoder", "Ignoring unsupported tag: " + newPullParser.getName());
                            i3++;
                            bVar2 = bVar3;
                        }
                        cVar = cVar2;
                        aVar = aVar2;
                    } else if (eventType == 4) {
                        ((C1319d) C1383a.checkNotNull(c1319d)).m5366a(C1319d.m5364as(newPullParser.getText()));
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals(TtmlNode.TAG_TT)) {
                            c1323h = new C1323h((C1319d) C1383a.checkNotNull((C1319d) arrayDeque.peek()), hashMap, hashMap2, hashMap3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i3++;
                } else if (eventType == 3) {
                    i3--;
                }
                newPullParser.next();
            }
            if (c1323h != null) {
                return c1323h;
            }
            throw new C1324h("No TTML subtitles found");
        } catch (IOException e3) {
            throw new IllegalStateException("Unexpected error when reading input.", e3);
        } catch (XmlPullParserException e4) {
            throw new C1324h("Unable to decode source", e4);
        }
    }

    /* renamed from: d */
    private static b m5354d(XmlPullParser xmlPullParser) throws C1324h {
        float f2;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            if (C1392ai.m5914l(attributeValue2, " ").length != 2) {
                throw new C1324h("frameRateMultiplier doesn't have 2 parts");
            }
            f2 = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f2 = 1.0f;
        }
        b bVar = f4622Sp;
        int i2 = bVar.f4628Sv;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        int i3 = bVar.f4629Sw;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i3 = Integer.parseInt(attributeValue4);
        }
        return new b(parseInt * f2, i2, i3);
    }

    /* renamed from: a */
    private static a m5342a(XmlPullParser xmlPullParser, a aVar) throws C1324h {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = f4621So.matcher(attributeValue);
        if (!matcher.matches()) {
            C1409q.m6001h("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
        try {
            int parseInt = Integer.parseInt((String) C1383a.checkNotNull(matcher.group(1)));
            int parseInt2 = Integer.parseInt((String) C1383a.checkNotNull(matcher.group(2)));
            if (parseInt == 0 || parseInt2 == 0) {
                throw new C1324h("Invalid cell resolution " + parseInt + " " + parseInt2);
            }
            return new a(parseInt, parseInt2);
        } catch (NumberFormatException unused) {
            C1409q.m6001h("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
    }

    /* renamed from: e */
    private static c m5355e(XmlPullParser xmlPullParser) {
        String m5930c = C1393aj.m5930c(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
        if (m5930c == null) {
            return null;
        }
        Matcher matcher = f4620Sn.matcher(m5930c);
        if (!matcher.matches()) {
            C1409q.m6001h("TtmlDecoder", "Ignoring non-pixel tts extent: " + m5930c);
            return null;
        }
        try {
            return new c(Integer.parseInt((String) C1383a.checkNotNull(matcher.group(1))), Integer.parseInt((String) C1383a.checkNotNull(matcher.group(2))));
        } catch (NumberFormatException unused) {
            C1409q.m6001h("TtmlDecoder", "Ignoring malformed tts extent: " + m5930c);
            return null;
        }
    }

    /* renamed from: a */
    private static Map<String, C1322g> m5347a(XmlPullParser xmlPullParser, Map<String, C1322g> map, a aVar, c cVar, Map<String, C1320e> map2, Map<String, String> map3) throws IOException, XmlPullParserException {
        do {
            xmlPullParser.next();
            if (C1393aj.m5929b(xmlPullParser, TtmlNode.TAG_STYLE)) {
                String m5930c = C1393aj.m5930c(xmlPullParser, TtmlNode.TAG_STYLE);
                C1322g m5346a = m5346a(xmlPullParser, new C1322g());
                if (m5930c != null) {
                    for (String str : m5350ao(m5930c)) {
                        m5346a.m5387b(map.get(str));
                    }
                }
                String m5404mQ = m5346a.m5404mQ();
                if (m5404mQ != null) {
                    map.put(m5404mQ, m5346a);
                }
            } else if (C1393aj.m5929b(xmlPullParser, TtmlNode.TAG_REGION)) {
                C1320e m5344a = m5344a(xmlPullParser, aVar, cVar);
                if (m5344a != null) {
                    map2.put(m5344a.f4652do, m5344a);
                }
            } else if (C1393aj.m5929b(xmlPullParser, "metadata")) {
                m5349a(xmlPullParser, map3);
            }
        } while (!C1393aj.m5928a(xmlPullParser, TtmlNode.TAG_HEAD));
        return map;
    }

    /* renamed from: a */
    private static void m5349a(XmlPullParser xmlPullParser, Map<String, String> map) throws IOException, XmlPullParserException {
        String m5930c;
        do {
            xmlPullParser.next();
            if (C1393aj.m5929b(xmlPullParser, IConstants.IMAGE) && (m5930c = C1393aj.m5930c(xmlPullParser, "id")) != null) {
                map.put(m5930c, xmlPullParser.nextText());
            }
        } while (!C1393aj.m5928a(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x019d, code lost:
    
        if (r0.equals("tb") == false) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0170  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.applovin.exoplayer2.p051i.p058g.C1320e m5344a(org.xmlpull.v1.XmlPullParser r17, com.applovin.exoplayer2.p051i.p058g.C1318c.a r18, com.applovin.exoplayer2.p051i.p058g.C1318c.c r19) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p051i.p058g.C1318c.m5344a(org.xmlpull.v1.XmlPullParser, com.applovin.exoplayer2.i.g.c$a, com.applovin.exoplayer2.i.g.c$c):com.applovin.exoplayer2.i.g.e");
    }

    /* renamed from: ao */
    private static String[] m5350ao(String str) {
        String trim = str.trim();
        return trim.isEmpty() ? new String[0] : C1392ai.m5914l(trim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01d7, code lost:
    
        if (r3.equals("text") == false) goto L100;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.applovin.exoplayer2.p051i.p058g.C1322g m5346a(org.xmlpull.v1.XmlPullParser r12, com.applovin.exoplayer2.p051i.p058g.C1322g r13) {
        /*
            Method dump skipped, instructions count: 918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p051i.p058g.C1318c.m5346a(org.xmlpull.v1.XmlPullParser, com.applovin.exoplayer2.i.g.g):com.applovin.exoplayer2.i.g.g");
    }

    /* renamed from: a */
    private static C1322g m5345a(C1322g c1322g) {
        return c1322g == null ? new C1322g() : c1322g;
    }

    /* renamed from: ap */
    private static Layout.Alignment m5351ap(String str) {
        String lowerCase = Ascii.toLowerCase(str);
        lowerCase.hashCode();
        switch (lowerCase) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private static C1319d m5343a(XmlPullParser xmlPullParser, C1319d c1319d, Map<String, C1320e> map, b bVar) throws C1324h {
        long j2;
        long j3;
        char c2;
        int attributeCount = xmlPullParser.getAttributeCount();
        C1322g m5346a = m5346a(xmlPullParser, (C1322g) null);
        String[] strArr = null;
        String str = null;
        String str2 = "";
        long j4 = C7963C.TIME_UNSET;
        long j5 = C7963C.TIME_UNSET;
        long j6 = C7963C.TIME_UNSET;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            String attributeName = xmlPullParser.getAttributeName(i2);
            String attributeValue = xmlPullParser.getAttributeValue(i2);
            attributeName.hashCode();
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals(TtmlNode.TAG_REGION)) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 99841:
                    if (attributeName.equals("dur")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 100571:
                    if (attributeName.equals(TtmlNode.END)) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 93616297:
                    if (attributeName.equals("begin")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 109780401:
                    if (attributeName.equals(TtmlNode.TAG_STYLE)) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1292595405:
                    if (attributeName.equals("backgroundImage")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    if (!map.containsKey(attributeValue)) {
                        break;
                    } else {
                        str2 = attributeValue;
                        continue;
                    }
                case 1:
                    j6 = m5341a(attributeValue, bVar);
                    break;
                case 2:
                    j5 = m5341a(attributeValue, bVar);
                    break;
                case 3:
                    j4 = m5341a(attributeValue, bVar);
                    break;
                case 4:
                    String[] m5350ao = m5350ao(attributeValue);
                    if (m5350ao.length > 0) {
                        strArr = m5350ao;
                        break;
                    }
                    break;
                case 5:
                    if (attributeValue.startsWith("#")) {
                        str = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
        }
        if (c1319d != null) {
            long j7 = c1319d.f4631Gi;
            j2 = C7963C.TIME_UNSET;
            if (j7 != C7963C.TIME_UNSET) {
                if (j4 != C7963C.TIME_UNSET) {
                    j4 += c1319d.f4631Gi;
                }
                if (j5 != C7963C.TIME_UNSET) {
                    j5 += c1319d.f4631Gi;
                }
            }
        } else {
            j2 = C7963C.TIME_UNSET;
        }
        long j8 = j4;
        if (j5 == j2) {
            if (j6 != j2) {
                j3 = j8 + j6;
            } else if (c1319d != null && c1319d.f4641Sy != j2) {
                j3 = c1319d.f4641Sy;
            }
            return C1319d.m5357a(xmlPullParser.getName(), j8, j3, m5346a, strArr, str2, str, c1319d);
        }
        j3 = j5;
        return C1319d.m5357a(xmlPullParser.getName(), j8, j3, m5346a, strArr, str2, str, c1319d);
    }

    /* renamed from: aq */
    private static boolean m5352aq(String str) {
        return str.equals(TtmlNode.TAG_TT) || str.equals(TtmlNode.TAG_HEAD) || str.equals("body") || str.equals(TtmlNode.TAG_DIV) || str.equals("p") || str.equals(TtmlNode.TAG_SPAN) || str.equals(TtmlNode.TAG_BR) || str.equals(TtmlNode.TAG_STYLE) || str.equals(TtmlNode.TAG_STYLING) || str.equals(TtmlNode.TAG_LAYOUT) || str.equals(TtmlNode.TAG_REGION) || str.equals("metadata") || str.equals(IConstants.IMAGE) || str.equals("data") || str.equals("information");
    }

    /* renamed from: a */
    private static void m5348a(String str, C1322g c1322g) throws C1324h {
        Matcher matcher;
        String str2;
        String[] m5914l = C1392ai.m5914l(str, "\\s+");
        if (m5914l.length == 1) {
            matcher = f4617Sk.matcher(str);
        } else if (m5914l.length == 2) {
            matcher = f4617Sk.matcher(m5914l[1]);
            C1409q.m6001h("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            throw new C1324h("Invalid number of entries for fontSize: " + m5914l.length + ".");
        }
        if (matcher.matches()) {
            str2 = (String) C1383a.checkNotNull(matcher.group(3));
            str2.hashCode();
            switch (str2) {
                case "%":
                    c1322g.m5394eH(3);
                    break;
                case "em":
                    c1322g.m5394eH(2);
                    break;
                case "px":
                    c1322g.m5394eH(1);
                    break;
                default:
                    throw new C1324h("Invalid unit for fontSize: '" + str2 + "'.");
            }
            c1322g.m5414t(Float.parseFloat((String) C1383a.checkNotNull(matcher.group(1))));
            return;
        }
        throw new C1324h("Invalid expression for fontSize: '" + str + "'.");
    }

    /* renamed from: ar */
    private static float m5353ar(String str) {
        Matcher matcher = f4618Sl.matcher(str);
        if (!matcher.matches()) {
            C1409q.m6001h("TtmlDecoder", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) C1383a.checkNotNull(matcher.group(1)))));
        } catch (NumberFormatException e2) {
            C1409q.m5996b("TtmlDecoder", "Failed to parse shear: " + str, e2);
            return Float.MAX_VALUE;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bf, code lost:
    
        if (r13.equals("ms") == false) goto L21;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static long m5341a(java.lang.String r13, com.applovin.exoplayer2.p051i.p058g.C1318c.b r14) throws com.applovin.exoplayer2.p051i.C1324h {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p051i.p058g.C1318c.m5341a(java.lang.String, com.applovin.exoplayer2.i.g.c$b):long");
    }

    /* renamed from: com.applovin.exoplayer2.i.g.c$b */
    private static final class b {

        /* renamed from: Su */
        final float f4627Su;

        /* renamed from: Sv */
        final int f4628Sv;

        /* renamed from: Sw */
        final int f4629Sw;

        b(float f2, int i2, int i3) {
            this.f4627Su = f2;
            this.f4628Sv = i2;
            this.f4629Sw = i3;
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.g.c$a */
    private static final class a {

        /* renamed from: Ss */
        final int f4625Ss;

        /* renamed from: St */
        final int f4626St;

        a(int i2, int i3) {
            this.f4625Ss = i2;
            this.f4626St = i3;
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.g.c$c */
    private static final class c {

        /* renamed from: dE */
        final int f4630dE;
        final int height;

        c(int i2, int i3) {
            this.f4630dE = i2;
            this.height = i3;
        }
    }
}
