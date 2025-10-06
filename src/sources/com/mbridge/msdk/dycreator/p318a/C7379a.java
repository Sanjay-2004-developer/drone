package com.mbridge.msdk.dycreator.p318a;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: MBLayoutInflate.java */
/* renamed from: com.mbridge.msdk.dycreator.a.a */
/* loaded from: classes3.dex */
public final class C7379a {

    /* renamed from: f */
    private static final Class[] f19316f = {Context.class, AttributeSet.class};

    /* renamed from: g */
    private static final HashMap<String, Constructor> f19317g = new HashMap<>();

    /* renamed from: j */
    private static String f19318j = "com.mbridge.msdk.dycreator.baseview.MB";

    /* renamed from: a */
    protected final Context f19319a;

    /* renamed from: c */
    private a f19321c;

    /* renamed from: d */
    private b f19322d;

    /* renamed from: h */
    private HashMap<String, Boolean> f19324h;

    /* renamed from: i */
    private long f19325i;

    /* renamed from: b */
    private final boolean f19320b = true;

    /* renamed from: e */
    private final Object[] f19323e = new Object[2];

    /* compiled from: MBLayoutInflate.java */
    /* renamed from: com.mbridge.msdk.dycreator.a.a$a */
    public interface a {
        /* renamed from: a */
        View m24647a(String str, Context context, AttributeSet attributeSet);
    }

    /* compiled from: MBLayoutInflate.java */
    /* renamed from: com.mbridge.msdk.dycreator.a.a$b */
    public interface b {
        /* renamed from: a */
        boolean m24648a(Class cls);
    }

    public C7379a(Context context) {
        this.f19319a = context;
    }

    /* renamed from: a */
    private XmlPullParser m24642a(String str) {
        XmlPullParser newPullParser = Xml.newPullParser();
        try {
            newPullParser.setInput(new FileInputStream(str), C7199b.f17716L);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return newPullParser;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.view.View, android.view.ViewGroup, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View] */
    /* renamed from: a */
    private View m24641a(XmlPullParser xmlPullParser, ViewGroup viewGroup, boolean z) {
        int next;
        ViewGroup.LayoutParams layoutParams;
        synchronized (this.f19323e) {
            AttributeSet asAttributeSet = Xml.asAttributeSet(xmlPullParser);
            this.f19323e[0] = this.f19319a;
            do {
                try {
                    try {
                        next = xmlPullParser.next();
                        if (next == 2) {
                            break;
                        }
                    } catch (XmlPullParserException e2) {
                        InflateException inflateException = new InflateException(e2.getMessage());
                        inflateException.initCause(e2);
                        throw inflateException;
                    }
                } catch (IOException e3) {
                    InflateException inflateException2 = new InflateException(xmlPullParser.getPositionDescription() + ": " + e3.getMessage());
                    inflateException2.initCause(e3);
                    throw inflateException2;
                }
            } while (next != 1);
            if (next != 2) {
                throw new InflateException(xmlPullParser.getPositionDescription() + ": No start tag found!");
            }
            String name = xmlPullParser.getName();
            System.out.println("**************************");
            System.out.println("Creating root view: " + name);
            System.out.println("**************************");
            if (!"merge".equals(name)) {
                View m24639a = m24639a(name, asAttributeSet);
                if (viewGroup != 0) {
                    System.out.println("Creating params from root: " + ((Object) viewGroup));
                    layoutParams = viewGroup.generateLayoutParams(asAttributeSet);
                    if (!z) {
                        m24639a.setLayoutParams(layoutParams);
                    }
                } else {
                    layoutParams = null;
                }
                System.out.println("-----> start inflating children");
                m24643a(xmlPullParser, m24639a, asAttributeSet);
                System.out.println("-----> done inflating children");
                if (viewGroup != 0 && z) {
                    viewGroup.addView(m24639a, layoutParams);
                }
                if (viewGroup == 0 || !z) {
                    viewGroup = m24639a;
                }
            } else {
                if (viewGroup == 0 || !z) {
                    throw new InflateException("<merge /> can be used only with a valid ViewGroup root and attachToRoot=true");
                }
                m24643a(xmlPullParser, (View) viewGroup, asAttributeSet);
            }
        }
        return viewGroup;
    }

    /* renamed from: a */
    private View m24640a(String str, String str2, AttributeSet attributeSet) throws ClassNotFoundException, InflateException {
        String str3;
        String str4;
        HashMap<String, Constructor> hashMap = f19317g;
        Constructor<?> constructor = hashMap.get(str);
        Class<?> cls = null;
        try {
            if (constructor == null) {
                ClassLoader classLoader = this.f19319a.getClassLoader();
                if (str2 != null) {
                    str4 = str2 + str;
                } else {
                    str4 = str;
                }
                cls = classLoader.loadClass(str4);
                b bVar = this.f19322d;
                if (bVar != null && cls != null && !bVar.m24648a(cls)) {
                    m24644b(str, str2, attributeSet);
                }
                constructor = cls.getConstructor(f19316f);
                hashMap.put(str, constructor);
            } else if (this.f19322d != null) {
                Boolean bool = this.f19324h.get(str);
                if (bool == null) {
                    ClassLoader classLoader2 = this.f19319a.getClassLoader();
                    if (str2 != null) {
                        str3 = str2 + str;
                    } else {
                        str3 = str;
                    }
                    cls = classLoader2.loadClass(str3);
                    boolean z = cls != null && this.f19322d.m24648a(cls);
                    this.f19324h.put(str, Boolean.valueOf(z));
                    if (!z) {
                        m24644b(str, str2, attributeSet);
                    }
                } else if (bool.equals(Boolean.FALSE)) {
                    m24644b(str, str2, attributeSet);
                }
            }
            Object[] objArr = this.f19323e;
            objArr[1] = attributeSet;
            return (View) constructor.newInstance(objArr);
        } catch (ClassNotFoundException e2) {
            throw e2;
        } catch (NoSuchMethodException e3) {
            StringBuilder sb = new StringBuilder();
            sb.append(attributeSet.getPositionDescription());
            sb.append(": Error inflating class ");
            if (str2 != null) {
                str = str2 + str;
            }
            sb.append(str);
            InflateException inflateException = new InflateException(sb.toString());
            inflateException.initCause(e3);
            throw inflateException;
        } catch (Exception e4) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(attributeSet.getPositionDescription());
            sb2.append(": Error inflating class ");
            sb2.append(cls == null ? "<unknown>" : cls.getName());
            InflateException inflateException2 = new InflateException(sb2.toString());
            inflateException2.initCause(e4);
            throw inflateException2;
        }
    }

    /* renamed from: b */
    private void m24644b(String str, String str2, AttributeSet attributeSet) {
        StringBuilder sb = new StringBuilder();
        sb.append(attributeSet.getPositionDescription());
        sb.append(": Class not allowed to be inflated ");
        if (str2 != null) {
            str = str2 + str;
        }
        sb.append(str);
        throw new InflateException(sb.toString());
    }

    /* renamed from: a */
    private View m24639a(String str, AttributeSet attributeSet) {
        if (str.equals(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW)) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        System.out.println("******** Creating view: " + str);
        try {
            a aVar = this.f19321c;
            View m24647a = aVar == null ? null : aVar.m24647a(str, this.f19319a, attributeSet);
            if (m24647a == null) {
                if (-1 != str.indexOf(46)) {
                    m24647a = m24640a(str, (String) null, attributeSet);
                } else {
                    if (!str.equals("MBStarLevelLayoutView") && !str.equals("LuckPan")) {
                        m24647a = m24640a(str, f19318j, attributeSet);
                    }
                    m24647a = m24640a(str, "", attributeSet);
                }
            }
            System.out.println("Created view is: " + m24647a);
            return m24647a;
        } catch (InflateException e2) {
            throw e2;
        } catch (ClassNotFoundException e3) {
            InflateException inflateException = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
            inflateException.initCause(e3);
            throw inflateException;
        } catch (Exception e4) {
            InflateException inflateException2 = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
            inflateException2.initCause(e4);
            throw inflateException2;
        }
    }

    /* renamed from: a */
    private void m24643a(XmlPullParser xmlPullParser, View view, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int next;
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next2 = xmlPullParser.next();
            if ((next2 == 3 && xmlPullParser.getDepth() <= depth) || next2 == 1) {
                return;
            }
            if (next2 == 2) {
                String name = xmlPullParser.getName();
                if (!"requestFocus".equals(name)) {
                    if ("include".equals(name)) {
                        if (xmlPullParser.getDepth() == 0) {
                            throw new InflateException("<include /> cannot be the root element");
                        }
                        m24645b(xmlPullParser, view, attributeSet);
                    } else {
                        if ("merge".equals(name)) {
                            throw new InflateException("<merge /> must be the root element");
                        }
                        View m24639a = m24639a(name, attributeSet);
                        ViewGroup viewGroup = (ViewGroup) view;
                        ViewGroup.LayoutParams generateLayoutParams = viewGroup.generateLayoutParams(attributeSet);
                        m24643a(xmlPullParser, m24639a, attributeSet);
                        viewGroup.addView(m24639a, generateLayoutParams);
                    }
                } else {
                    view.requestFocus();
                    int depth2 = xmlPullParser.getDepth();
                    do {
                        next = xmlPullParser.next();
                        if (next != 3 || xmlPullParser.getDepth() > depth2) {
                        }
                    } while (next != 1);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x006a, code lost:
    
        if (r8 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006c, code lost:
    
        r2.setLayoutParams(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0079, code lost:
    
        m24643a(r0, r2, r1);
        r7.addView(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0076, code lost:
    
        if (r8 == null) goto L32;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m24645b(org.xmlpull.v1.XmlPullParser r6, android.view.View r7, android.util.AttributeSet r8) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r5 = this;
            boolean r0 = r7 instanceof android.view.ViewGroup
            if (r0 == 0) goto Lb8
            r0 = 0
            r1 = 0
            java.lang.String r2 = "layout"
            int r0 = r8.getAttributeResourceValue(r1, r2, r0)
            if (r0 != 0) goto L35
            java.lang.String r6 = r8.getAttributeValue(r1, r2)
            if (r6 != 0) goto L1c
            android.view.InflateException r6 = new android.view.InflateException
            java.lang.String r7 = "You must specifiy a layout in the include tag: <include layout=\"@layout/layoutID\" />"
            r6.<init>(r7)
            throw r6
        L1c:
            android.view.InflateException r7 = new android.view.InflateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "You must specifiy a valid layout reference. The layout ID "
            r8.<init>(r0)
            r8.append(r6)
            java.lang.String r6 = " is not valid."
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            r7.<init>(r6)
            throw r7
        L35:
            android.content.Context r1 = r5.f19319a
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.XmlResourceParser r0 = r1.getLayout(r0)
            android.util.AttributeSet r1 = android.util.Xml.asAttributeSet(r0)     // Catch: java.lang.Throwable -> Lb3
        L43:
            int r2 = r0.next()     // Catch: java.lang.Throwable -> Lb3
            r3 = 1
            r4 = 2
            if (r2 == r4) goto L4e
            if (r2 == r3) goto L4e
            goto L43
        L4e:
            if (r2 != r4) goto L98
            java.lang.String r2 = r0.getName()     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r4 = "merge"
            boolean r4 = r4.equals(r2)     // Catch: java.lang.Throwable -> Lb3
            if (r4 == 0) goto L60
            r5.m24643a(r0, r7, r1)     // Catch: java.lang.Throwable -> Lb3
            goto L7f
        L60:
            android.view.View r2 = r5.m24639a(r2, r1)     // Catch: java.lang.Throwable -> Lb3
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7     // Catch: java.lang.Throwable -> Lb3
            android.view.ViewGroup$LayoutParams r8 = r7.generateLayoutParams(r8)     // Catch: java.lang.Throwable -> L70 java.lang.RuntimeException -> L72
            if (r8 == 0) goto L79
        L6c:
            r2.setLayoutParams(r8)     // Catch: java.lang.Throwable -> Lb3
            goto L79
        L70:
            r6 = move-exception
            goto L97
        L72:
            android.view.ViewGroup$LayoutParams r8 = r7.generateLayoutParams(r1)     // Catch: java.lang.Throwable -> L70
            if (r8 == 0) goto L79
            goto L6c
        L79:
            r5.m24643a(r0, r2, r1)     // Catch: java.lang.Throwable -> Lb3
            r7.addView(r2)     // Catch: java.lang.Throwable -> Lb3
        L7f:
            r0.close()
            int r7 = r6.getDepth()
        L86:
            int r8 = r6.next()
            r0 = 3
            if (r8 != r0) goto L93
            int r0 = r6.getDepth()
            if (r0 <= r7) goto L96
        L93:
            if (r8 == r3) goto L96
            goto L86
        L96:
            return
        L97:
            throw r6     // Catch: java.lang.Throwable -> Lb3
        L98:
            android.view.InflateException r6 = new android.view.InflateException     // Catch: java.lang.Throwable -> Lb3
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb3
            r7.<init>()     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r8 = r0.getPositionDescription()     // Catch: java.lang.Throwable -> Lb3
            r7.append(r8)     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r8 = ": No start tag found!"
            r7.append(r8)     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lb3
            r6.<init>(r7)     // Catch: java.lang.Throwable -> Lb3
            throw r6     // Catch: java.lang.Throwable -> Lb3
        Lb3:
            r6 = move-exception
            r0.close()
            throw r6
        Lb8:
            android.view.InflateException r6 = new android.view.InflateException
            java.lang.String r7 = "<include /> can only be used inside of a ViewGroup"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.dycreator.p318a.C7379a.m24645b(org.xmlpull.v1.XmlPullParser, android.view.View, android.util.AttributeSet):void");
    }

    /* renamed from: a */
    public final View m24646a(String str, ViewGroup viewGroup) {
        boolean z = viewGroup != null;
        this.f19325i = System.currentTimeMillis();
        System.out.println("INFLATING from resource: " + str);
        return m24641a(m24642a(str), viewGroup, z);
    }
}
