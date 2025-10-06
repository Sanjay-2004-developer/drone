package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A05' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: com.facebook.ads.redexgen.X.1a */
/* loaded from: assets/audience_network.dex */
public final class EnumC34061a {
    public static byte[] A01;
    public static final /* synthetic */ EnumC34061a[] A02;
    public static final EnumC34061a A03;
    public static final EnumC34061a A04;
    public static final EnumC34061a A05;
    public final String A00;

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 32);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{24, 23, 18, 27, 1, 14, 12, 27, 29, 31, 29, 22, 27, 3, 1, 28, 11, 10, 12, 3, 1, 22, 16, 18, 16, 27, 22, 119, 101, 98, 118, 105, 101, 119, Byte.MAX_VALUE, 112, 114, 101, 99, 97, 99, 104, 101};
    }

    static {
        A02();
        String A012 = A01(27, 16, 0);
        EnumC34061a enumC34061a = new EnumC34061a(A012, 0, A012);
        A05 = enumC34061a;
        String A013 = A01(13, 14, 115);
        EnumC34061a enumC34061a2 = new EnumC34061a(A013, 1, A013);
        A04 = enumC34061a2;
        String A014 = A01(0, 13, 126);
        EnumC34061a enumC34061a3 = new EnumC34061a(A014, 2, A014);
        A03 = enumC34061a3;
        A02 = new EnumC34061a[]{enumC34061a, enumC34061a2, enumC34061a3};
    }

    public EnumC34061a(String str, int i2, String str2) {
        this.A00 = str2;
    }

    public static EnumC34061a A00(String str) {
        for (EnumC34061a enumC34061a : values()) {
            if (enumC34061a.A00.equalsIgnoreCase(str)) {
                return enumC34061a;
            }
        }
        return A03;
    }

    public static EnumC34061a valueOf(String str) {
        return (EnumC34061a) Enum.valueOf(EnumC34061a.class, str);
    }

    public static EnumC34061a[] values() {
        return (EnumC34061a[]) A02.clone();
    }
}
