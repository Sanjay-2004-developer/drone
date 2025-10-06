package com.bykv.p106vk.openvk.preload.p127a.p129b;

/* compiled from: JavaVersion.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.e */
/* loaded from: classes.dex */
public final class C1969e {

    /* renamed from: a */
    private static final int f6390a;

    /* renamed from: a */
    private static int m10827a(String str) {
        try {
            String[] split = str.split("[._]");
            int parseInt = Integer.parseInt(split[0]);
            return (parseInt != 1 || split.length <= 1) ? parseInt : Integer.parseInt(split[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: b */
    private static int m10828b(String str) {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (!Character.isDigit(charAt)) {
                    break;
                }
                sb.append(charAt);
            }
            return Integer.parseInt(sb.toString());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public static int m10826a() {
        return f6390a;
    }

    /* renamed from: b */
    public static boolean m10829b() {
        return f6390a >= 9;
    }

    static {
        String property = System.getProperty("java.version");
        int m10827a = m10827a(property);
        if (m10827a == -1) {
            m10827a = m10828b(property);
        }
        if (m10827a == -1) {
            m10827a = 6;
        }
        f6390a = m10827a;
    }
}
