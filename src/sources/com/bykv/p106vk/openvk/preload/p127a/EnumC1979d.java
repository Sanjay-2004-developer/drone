package com.bykv.p106vk.openvk.preload.p127a;

import java.lang.reflect.Field;
import java.util.Locale;

/* compiled from: FieldNamingPolicy.java */
/* renamed from: com.bykv.vk.openvk.preload.a.d */
/* loaded from: classes.dex */
public enum EnumC1979d implements InterfaceC1984e {
    IDENTITY { // from class: com.bykv.vk.openvk.preload.a.d.1
        @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC1984e
        /* renamed from: a */
        public final String mo10854a(Field field) {
            return field.getName();
        }
    },
    UPPER_CAMEL_CASE { // from class: com.bykv.vk.openvk.preload.a.d.2
        @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC1984e
        /* renamed from: a */
        public final String mo10854a(Field field) {
            return m10852a(field.getName());
        }
    },
    UPPER_CAMEL_CASE_WITH_SPACES { // from class: com.bykv.vk.openvk.preload.a.d.3
        @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC1984e
        /* renamed from: a */
        public final String mo10854a(Field field) {
            return m10852a(m10853a(field.getName(), " "));
        }
    },
    LOWER_CASE_WITH_UNDERSCORES { // from class: com.bykv.vk.openvk.preload.a.d.4
        @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC1984e
        /* renamed from: a */
        public final String mo10854a(Field field) {
            return m10853a(field.getName(), "_").toLowerCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_DASHES { // from class: com.bykv.vk.openvk.preload.a.d.5
        @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC1984e
        /* renamed from: a */
        public final String mo10854a(Field field) {
            return m10853a(field.getName(), "-").toLowerCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_DOTS { // from class: com.bykv.vk.openvk.preload.a.d.6
        @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC1984e
        /* renamed from: a */
        public final String mo10854a(Field field) {
            return m10853a(field.getName(), ".").toLowerCase(Locale.ENGLISH);
        }
    };

    /* synthetic */ EnumC1979d(byte b2) {
        this();
    }

    /* renamed from: a */
    static String m10853a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (Character.isUpperCase(charAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    /* renamed from: a */
    static String m10852a(String str) {
        int length = str.length() - 1;
        int i2 = 0;
        while (!Character.isLetter(str.charAt(i2)) && i2 < length) {
            i2++;
        }
        char charAt = str.charAt(i2);
        if (Character.isUpperCase(charAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(charAt);
        if (i2 == 0) {
            return upperCase + str.substring(1);
        }
        return str.substring(0, i2) + upperCase + str.substring(i2 + 1);
    }
}
