package com.bytedance.sdk.component.p159a;

import android.text.TextUtils;

/* compiled from: PermissionGroup.java */
/* renamed from: com.bytedance.sdk.component.a.x */
/* loaded from: classes2.dex */
public enum EnumC2131x {
    PUBLIC,
    PROTECTED,
    PRIVATE;

    /* renamed from: a */
    static EnumC2131x m11197a(String str) {
        if (TextUtils.isEmpty(str)) {
            return PUBLIC;
        }
        String lowerCase = str.toLowerCase();
        if (TextUtils.equals("protected", lowerCase)) {
            return PROTECTED;
        }
        if (TextUtils.equals("private", lowerCase)) {
            return PRIVATE;
        }
        return PUBLIC;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this == PRIVATE ? "private" : this == PROTECTED ? "protected" : "public";
    }
}
