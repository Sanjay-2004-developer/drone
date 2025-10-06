package com.google.protobuf;

@CheckReturnValue
/* loaded from: classes3.dex */
final class OneofInfo {
    private final java.lang.reflect.Field caseField;

    /* renamed from: id */
    private final int f13477id;
    private final java.lang.reflect.Field valueField;

    public OneofInfo(int i2, java.lang.reflect.Field field, java.lang.reflect.Field field2) {
        this.f13477id = i2;
        this.caseField = field;
        this.valueField = field2;
    }

    public int getId() {
        return this.f13477id;
    }

    public java.lang.reflect.Field getCaseField() {
        return this.caseField;
    }

    public java.lang.reflect.Field getValueField() {
        return this.valueField;
    }
}
