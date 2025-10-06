package com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.p131a;

import java.util.TimeZone;

/* compiled from: ISO8601Utils.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.a.a.a */
/* loaded from: classes.dex */
public final class C1949a {

    /* renamed from: a */
    private static final TimeZone f6211a = TimeZone.getTimeZone("UTC");

    /* JADX WARN: Removed duplicated region for block: B:44:0x00cf A[Catch: IllegalArgumentException -> 0x01af, NumberFormatException -> 0x01b1, IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01b3, TryCatch #2 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01b3, blocks: (B:3:0x0004, B:5:0x0016, B:6:0x0018, B:8:0x0024, B:9:0x0026, B:11:0x0035, B:13:0x003b, B:18:0x0050, B:20:0x0060, B:21:0x0062, B:23:0x006e, B:24:0x0070, B:26:0x0076, B:30:0x0080, B:35:0x0090, B:37:0x0098, B:42:0x00c9, B:44:0x00cf, B:46:0x00d6, B:47:0x0176, B:52:0x00e0, B:53:0x00f8, B:54:0x00f9, B:57:0x0115, B:59:0x0122, B:62:0x012b, B:64:0x0143, B:67:0x0152, B:68:0x0171, B:70:0x0174, B:71:0x0104, B:72:0x01a7, B:73:0x01ae, B:74:0x00b0, B:75:0x00b3), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a7 A[Catch: IllegalArgumentException -> 0x01af, NumberFormatException -> 0x01b1, IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01b3, TryCatch #2 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01b3, blocks: (B:3:0x0004, B:5:0x0016, B:6:0x0018, B:8:0x0024, B:9:0x0026, B:11:0x0035, B:13:0x003b, B:18:0x0050, B:20:0x0060, B:21:0x0062, B:23:0x006e, B:24:0x0070, B:26:0x0076, B:30:0x0080, B:35:0x0090, B:37:0x0098, B:42:0x00c9, B:44:0x00cf, B:46:0x00d6, B:47:0x0176, B:52:0x00e0, B:53:0x00f8, B:54:0x00f9, B:57:0x0115, B:59:0x0122, B:62:0x012b, B:64:0x0143, B:67:0x0152, B:68:0x0171, B:70:0x0174, B:71:0x0104, B:72:0x01a7, B:73:0x01ae, B:74:0x00b0, B:75:0x00b3), top: B:2:0x0004 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Date m10733a(java.lang.String r17, java.text.ParsePosition r18) throws java.text.ParseException {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.p131a.C1949a.m10733a(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    /* renamed from: a */
    private static boolean m10734a(String str, int i2, char c2) {
        return i2 < str.length() && str.charAt(i2) == c2;
    }

    /* renamed from: a */
    private static int m10732a(String str, int i2, int i3) throws NumberFormatException {
        int i4;
        int i5;
        if (i2 < 0 || i3 > str.length() || i2 > i3) {
            throw new NumberFormatException(str);
        }
        if (i2 < i3) {
            i5 = i2 + 1;
            int digit = Character.digit(str.charAt(i2), 10);
            if (digit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i2, i3));
            }
            i4 = -digit;
        } else {
            i4 = 0;
            i5 = i2;
        }
        while (i5 < i3) {
            int i6 = i5 + 1;
            int digit2 = Character.digit(str.charAt(i5), 10);
            if (digit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i2, i3));
            }
            i4 = (i4 * 10) - digit2;
            i5 = i6;
        }
        return -i4;
    }

    /* renamed from: a */
    private static int m10731a(String str, int i2) {
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            if (charAt < '0' || charAt > '9') {
                return i2;
            }
            i2++;
        }
        return str.length();
    }
}
