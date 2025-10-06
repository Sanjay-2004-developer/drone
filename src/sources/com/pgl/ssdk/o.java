package com.pgl.ssdk;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private static final Map f17120a;

    static {
        HashMap hashMap = new HashMap();
        f17120a = hashMap;
        hashMap.put(Boolean.class, Boolean.TYPE);
        hashMap.put(Byte.class, Byte.TYPE);
        hashMap.put(Character.class, Character.TYPE);
        hashMap.put(Short.class, Short.TYPE);
        hashMap.put(Integer.class, Integer.TYPE);
        hashMap.put(Float.class, Float.TYPE);
        hashMap.put(Long.class, Long.TYPE);
        hashMap.put(Double.class, Double.TYPE);
        Class cls = Boolean.TYPE;
        hashMap.put(cls, cls);
        Class cls2 = Byte.TYPE;
        hashMap.put(cls2, cls2);
        Class cls3 = Character.TYPE;
        hashMap.put(cls3, cls3);
        Class cls4 = Short.TYPE;
        hashMap.put(cls4, cls4);
        Class cls5 = Integer.TYPE;
        hashMap.put(cls5, cls5);
        Class cls6 = Float.TYPE;
        hashMap.put(cls6, cls6);
        Class cls7 = Long.TYPE;
        hashMap.put(cls7, cls7);
        Class cls8 = Double.TYPE;
        hashMap.put(cls8, cls8);
    }

    public static void a(Class cls, String str, Object... objArr) {
        Class[] clsArr;
        Object[] objArr2;
        if (objArr == null || objArr.length <= 0) {
            clsArr = null;
        } else {
            clsArr = new Class[objArr.length];
            for (int i2 = 0; i2 < objArr.length; i2++) {
                Object obj = objArr[i2];
                if (obj == null || !(obj instanceof n)) {
                    clsArr[i2] = obj == null ? null : obj.getClass();
                } else {
                    clsArr[i2] = ((n) obj).f17118a;
                }
            }
        }
        Method a2 = a(cls, str, clsArr);
        if (objArr == null || objArr.length <= 0) {
            objArr2 = null;
        } else {
            objArr2 = new Object[objArr.length];
            for (int i3 = 0; i3 < objArr.length; i3++) {
                Object obj2 = objArr[i3];
                if (obj2 == null || !(obj2 instanceof n)) {
                    objArr2[i3] = obj2;
                } else {
                    objArr2[i3] = ((n) obj2).f17119b;
                }
            }
        }
        a2.invoke(null, objArr2);
    }

    public static void a(String str, String str2, Object... objArr) {
        try {
            a(Class.forName(str), str2, objArr);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
    
        if (r13.length != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0027, code lost:
    
        if (r6.length == 0) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.reflect.Method a(java.lang.Class r11, java.lang.String r12, java.lang.Class... r13) {
        /*
            java.lang.reflect.Method[] r0 = r11.getDeclaredMethods()
            if (r12 == 0) goto L83
            int r1 = r0.length
            r2 = 0
            r3 = 0
        L9:
            r4 = 1
            if (r3 >= r1) goto L67
            r5 = r0[r3]
            java.lang.String r6 = r5.getName()
            boolean r6 = r6.equals(r12)
            if (r6 == 0) goto L64
            java.lang.Class[] r6 = r5.getParameterTypes()
            if (r6 != 0) goto L24
            if (r13 == 0) goto L60
            int r6 = r13.length
            if (r6 != 0) goto L5b
            goto L60
        L24:
            if (r13 != 0) goto L2a
            int r6 = r6.length
            if (r6 != 0) goto L5b
            goto L60
        L2a:
            int r7 = r6.length
            int r8 = r13.length
            if (r7 == r8) goto L2f
            goto L5b
        L2f:
            r7 = 0
        L30:
            int r8 = r6.length
            if (r7 >= r8) goto L60
            r8 = r6[r7]
            r9 = r13[r7]
            boolean r8 = r8.isAssignableFrom(r9)
            if (r8 != 0) goto L5d
            java.util.Map r8 = com.pgl.ssdk.o.f17120a
            r9 = r6[r7]
            boolean r9 = r8.containsKey(r9)
            if (r9 == 0) goto L5b
            r9 = r6[r7]
            java.lang.Object r9 = r8.get(r9)
            java.lang.Class r9 = (java.lang.Class) r9
            r10 = r13[r7]
            java.lang.Object r8 = r8.get(r10)
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L5d
        L5b:
            r6 = 0
            goto L61
        L5d:
            int r7 = r7 + 1
            goto L30
        L60:
            r6 = 1
        L61:
            if (r6 == 0) goto L64
            goto L68
        L64:
            int r3 = r3 + 1
            goto L9
        L67:
            r5 = 0
        L68:
            if (r5 != 0) goto L7f
            java.lang.Class r0 = r11.getSuperclass()
            if (r0 == 0) goto L79
            java.lang.Class r11 = r11.getSuperclass()
            java.lang.reflect.Method r11 = a(r11, r12, r13)
            return r11
        L79:
            java.lang.NoSuchMethodException r11 = new java.lang.NoSuchMethodException
            r11.<init>()
            throw r11
        L7f:
            r5.setAccessible(r4)
            return r5
        L83:
            java.lang.NullPointerException r11 = new java.lang.NullPointerException
            java.lang.String r12 = "Method name must not be null."
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.o.a(java.lang.Class, java.lang.String, java.lang.Class[]):java.lang.reflect.Method");
    }
}
