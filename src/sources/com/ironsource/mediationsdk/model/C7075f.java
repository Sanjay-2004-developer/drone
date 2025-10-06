package com.ironsource.mediationsdk.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003J\u001f\u0010\u0004\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0003HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m29324d2 = {"Lcom/ironsource/mediationsdk/model/f;", "", "", "", "a", "mediationTypes", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "<init>", "(Ljava/util/Map;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.model.f */
/* loaded from: classes3.dex */
public final /* data */ class C7075f {

    /* renamed from: a, reason: from kotlin metadata */
    private final Map<String, String> mediationTypes;

    /* JADX WARN: Multi-variable type inference failed */
    public C7075f() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C7075f(Map<String, String> mediationTypes) {
        Intrinsics.checkNotNullParameter(mediationTypes, "mediationTypes");
        this.mediationTypes = mediationTypes;
    }

    public /* synthetic */ C7075f(Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? MapsKt.emptyMap() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ C7075f m21933a(C7075f c7075f, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = c7075f.mediationTypes;
        }
        return c7075f.m21934a(map);
    }

    /* renamed from: a */
    public final C7075f m21934a(Map<String, String> mediationTypes) {
        Intrinsics.checkNotNullParameter(mediationTypes, "mediationTypes");
        return new C7075f(mediationTypes);
    }

    /* renamed from: a */
    public final Map<String, String> m21935a() {
        return this.mediationTypes;
    }

    /* renamed from: b */
    public final Map<String, String> m21936b() {
        return this.mediationTypes;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof C7075f) && Intrinsics.areEqual(this.mediationTypes, ((C7075f) other).mediationTypes);
    }

    public int hashCode() {
        return this.mediationTypes.hashCode();
    }

    public String toString() {
        return "ApplicationExternalSettings(mediationTypes=" + this.mediationTypes + ')';
    }
}
