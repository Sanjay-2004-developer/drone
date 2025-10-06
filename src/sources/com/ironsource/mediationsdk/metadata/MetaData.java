package com.ironsource.mediationsdk.metadata;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class MetaData {

    /* renamed from: a */
    private String f16118a;

    /* renamed from: b */
    private List<String> f16119b;

    /* renamed from: c */
    private List<MetaDataValueTypes> f16120c;

    public enum MetaDataValueTypes {
        META_DATA_VALUE_STRING,
        META_DATA_VALUE_BOOLEAN,
        META_DATA_VALUE_INT,
        META_DATA_VALUE_LONG,
        META_DATA_VALUE_DOUBLE,
        META_DATA_VALUE_FLOAT
    }

    public MetaData(String str, List<String> list) {
        this.f16118a = str;
        this.f16119b = list;
        this.f16120c = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f16120c.add(MetaDataValueTypes.META_DATA_VALUE_STRING);
        }
    }

    public MetaData(String str, List<String> list, List<MetaDataValueTypes> list2) {
        this.f16118a = str;
        this.f16119b = list;
        this.f16120c = list2;
    }

    public String getMetaDataKey() {
        return this.f16118a;
    }

    public List<String> getMetaDataValue() {
        return this.f16119b;
    }

    public List<MetaDataValueTypes> getMetaDataValueType() {
        return this.f16120c;
    }
}
