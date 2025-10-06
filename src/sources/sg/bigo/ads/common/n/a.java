package sg.bigo.ads.common.n;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.XmlResourceParser;
import com.ironsource.sdk.constants.a;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Set<String> f18698a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final Set<String> f18699b = new HashSet();

    public a(Context context) {
        XmlResourceParser a2 = a(context);
        if (a2 == null) {
            return;
        }
        try {
            int depth = a2.getDepth();
            while (true) {
                int next = a2.next();
                if (next == 1) {
                    return;
                }
                if (next == 3 && a2.getDepth() <= depth) {
                    return;
                }
                if (next == 2 && "queries".equalsIgnoreCase(a2.getName())) {
                    a(a2);
                    return;
                }
            }
        } catch (Exception unused) {
        }
    }

    private static XmlResourceParser a(Context context) {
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
                sg.bigo.ads.common.k.a.a(0, 3, "QueryInfo", "method->".concat(String.valueOf(method)));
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

    private void a(XmlResourceParser xmlResourceParser) {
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
                                if (name.equals(a.h.f11160h)) {
                                    String attributeValue = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
                                    if (!q.a((CharSequence) attributeValue)) {
                                        this.f18698a.add(attributeValue);
                                    }
                                }
                            }
                        }
                    }
                } else if (xmlResourceParser.getName().equals("package")) {
                    String attributeValue2 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
                    if (!q.a((CharSequence) attributeValue2)) {
                        this.f18699b.add(attributeValue2);
                    }
                }
            }
        }
    }
}
