package sg.bigo.ads.common.p476n;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.XmlResourceParser;
import com.ironsource.sdk.constants.C7198a;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.common.n.a */
/* loaded from: classes4.dex */
public final class C9107a {

    /* renamed from: a */
    public final Set<String> f26470a = new HashSet();

    /* renamed from: b */
    public final Set<String> f26471b = new HashSet();

    public C9107a(Context context) {
        XmlResourceParser m30618a = m30618a(context);
        if (m30618a == null) {
            return;
        }
        try {
            int depth = m30618a.getDepth();
            while (true) {
                int next = m30618a.next();
                if (next == 1) {
                    return;
                }
                if (next == 3 && m30618a.getDepth() <= depth) {
                    return;
                }
                if (next == 2 && "queries".equalsIgnoreCase(m30618a.getName())) {
                    m30619a(m30618a);
                    return;
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private static XmlResourceParser m30618a(Context context) {
        Method method;
        AssetManager assets = context.getAssets();
        try {
            Method[] declaredMethods = assets.getClass().getDeclaredMethods();
            int length = declaredMethods.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    method = null;
                    break;
                }
                method = declaredMethods[i2];
                C9080a.m30531a(0, 3, "QueryInfo", "method->".concat(String.valueOf(method)));
                if (method.getName().equals("addAssetPath") && method.getParameterTypes() != null && method.getParameterTypes().length == 1 && method.getParameterTypes()[0].getSimpleName().equals("String")) {
                    break;
                }
                i2++;
            }
            if (method == null) {
                return null;
            }
            method.setAccessible(true);
            return assets.openXmlResourceParser(((Integer) method.invoke(assets, context.getApplicationInfo().sourceDir)).intValue(), "AndroidManifest.xml");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private void m30619a(XmlResourceParser xmlResourceParser) {
        int depth = xmlResourceParser.getDepth();
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return;
            }
            if (next == 3 && xmlResourceParser.getDepth() <= depth) {
                return;
            }
            if (next == 2) {
                if (xmlResourceParser.getName().equals("intent")) {
                    int depth2 = xmlResourceParser.getDepth();
                    while (true) {
                        int next2 = xmlResourceParser.next();
                        if (next2 != 1 && (next2 != 3 || xmlResourceParser.getDepth() > depth2)) {
                            if (next2 == 2) {
                                String name = xmlResourceParser.getName();
                                name.hashCode();
                                if (name.equals(C7198a.h.f17597h)) {
                                    String attributeValue = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
                                    if (!C9132q.m30789a((CharSequence) attributeValue)) {
                                        this.f26470a.add(attributeValue);
                                    }
                                }
                            }
                        }
                    }
                } else if (xmlResourceParser.getName().equals("package")) {
                    String attributeValue2 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
                    if (!C9132q.m30789a((CharSequence) attributeValue2)) {
                        this.f26471b.add(attributeValue2);
                    }
                }
            }
        }
    }
}
