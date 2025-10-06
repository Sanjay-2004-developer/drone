package com.applovin.impl.sdk.utils;

import android.util.Xml;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

/* renamed from: com.applovin.impl.sdk.utils.z */
/* loaded from: classes.dex */
public class C1817z {
    private Stack<a> aWD;
    private StringBuilder aWE;
    private long aWF;
    private a aWG;
    private final C1820x logger;

    C1817z(C1760n c1760n) {
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        this.logger = c1760n.m9105BN();
    }

    /* renamed from: e */
    public static C1816y m10004e(String str, C1760n c1760n) throws SAXException {
        return new C1817z(c1760n).m10006dM(str);
    }

    /* renamed from: dM */
    public C1816y m10006dM(String str) throws SAXException {
        if (str == null) {
            throw new IllegalArgumentException("Unable to parse. No XML specified.");
        }
        this.aWE = new StringBuilder();
        this.aWD = new Stack<>();
        this.aWG = null;
        Xml.parse(str, new ContentHandler() { // from class: com.applovin.impl.sdk.utils.z.1
            @Override // org.xml.sax.ContentHandler
            public void endPrefixMapping(String str2) {
            }

            @Override // org.xml.sax.ContentHandler
            public void ignorableWhitespace(char[] cArr, int i2, int i3) {
            }

            @Override // org.xml.sax.ContentHandler
            public void processingInstruction(String str2, String str3) {
            }

            @Override // org.xml.sax.ContentHandler
            public void setDocumentLocator(Locator locator) {
            }

            @Override // org.xml.sax.ContentHandler
            public void skippedEntity(String str2) {
            }

            @Override // org.xml.sax.ContentHandler
            public void startPrefixMapping(String str2, String str3) {
            }

            @Override // org.xml.sax.ContentHandler
            public void startDocument() {
                C1820x unused = C1817z.this.logger;
                if (C1820x.m10022Fn()) {
                    C1817z.this.logger.m10033f("XmlParser", "Begin parsing...");
                }
                C1817z.this.aWF = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
            }

            @Override // org.xml.sax.ContentHandler
            public void endDocument() {
                long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) - C1817z.this.aWF;
                C1820x unused = C1817z.this.logger;
                if (C1820x.m10022Fn()) {
                    C1817z.this.logger.m10033f("XmlParser", "Finished parsing in " + seconds + " seconds");
                }
            }

            @Override // org.xml.sax.ContentHandler
            public void startElement(String str2, String str3, String str4, Attributes attributes) throws SAXException {
                try {
                    a aVar = !C1817z.this.aWD.isEmpty() ? (a) C1817z.this.aWD.peek() : null;
                    a aVar2 = new a(str3, C1817z.this.m10000a(attributes), aVar);
                    if (aVar != null) {
                        aVar.m10007c(aVar2);
                    }
                    C1817z.this.aWD.push(aVar2);
                } catch (Exception e2) {
                    C1820x unused = C1817z.this.logger;
                    if (C1820x.m10022Fn()) {
                        C1817z.this.logger.m10032c("XmlParser", "Unable to process element <" + str3 + ">", e2);
                    }
                    throw new SAXException("Failed to start element", e2);
                }
            }

            @Override // org.xml.sax.ContentHandler
            public void endElement(String str2, String str3, String str4) {
                C1817z c1817z = C1817z.this;
                c1817z.aWG = (a) c1817z.aWD.pop();
                C1817z.this.aWG.m10008dN(C1817z.this.aWE.toString().trim());
                C1817z.this.aWE.setLength(0);
            }

            @Override // org.xml.sax.ContentHandler
            public void characters(char[] cArr, int i2, int i3) {
                String trim = new String(Arrays.copyOfRange(cArr, i2, i3)).trim();
                if (StringUtils.isValidString(trim)) {
                    C1817z.this.aWE.append(trim);
                }
            }
        });
        a aVar = this.aWG;
        if (aVar != null) {
            return aVar;
        }
        throw new SAXException("Unable to parse XML into node");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Map<String, String> m10000a(Attributes attributes) {
        if (attributes != null) {
            int length = attributes.getLength();
            HashMap hashMap = new HashMap(length);
            for (int i2 = 0; i2 < length; i2++) {
                hashMap.put(attributes.getQName(i2), attributes.getValue(i2));
            }
            return hashMap;
        }
        return Collections.emptyMap();
    }

    /* renamed from: com.applovin.impl.sdk.utils.z$a */
    private static class a extends C1816y {
        a(String str, Map<String, String> map, C1816y c1816y) {
            super(str, map, c1816y);
        }

        /* renamed from: dN */
        void m10008dN(String str) {
            this.f5637JN = str;
        }

        /* renamed from: c */
        void m10007c(C1816y c1816y) {
            if (c1816y == null) {
                throw new IllegalArgumentException("None specified.");
            }
            this.f5638SG.add(c1816y);
        }
    }
}
