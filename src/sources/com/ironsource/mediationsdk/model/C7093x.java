package com.ironsource.mediationsdk.model;

import com.ironsource.mediationsdk.testSuite.C7125c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0015\u0010\u0003\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\u0005\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\f\u0010\u000e¨\u0006\u0010"}, m29324d2 = {"Lcom/ironsource/mediationsdk/model/x;", "", "", "a", C7125c.f16636b, "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "<init>", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.model.x */
/* loaded from: classes3.dex */
public final /* data */ class C7093x {

    /* renamed from: a, reason: from kotlin metadata */
    private String controllerUrl;

    /* JADX WARN: Multi-variable type inference failed */
    public C7093x() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C7093x(String str) {
        this.controllerUrl = str;
    }

    public /* synthetic */ C7093x(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str);
    }

    /* renamed from: a */
    public static /* synthetic */ C7093x m22106a(C7093x c7093x, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = c7093x.controllerUrl;
        }
        return c7093x.m22107a(str);
    }

    /* renamed from: a */
    public final C7093x m22107a(String controllerUrl) {
        return new C7093x(controllerUrl);
    }

    /* renamed from: a, reason: from getter */
    public final String getControllerUrl() {
        return this.controllerUrl;
    }

    /* renamed from: b */
    public final String m22109b() {
        return this.controllerUrl;
    }

    /* renamed from: b */
    public final void m22110b(String str) {
        this.controllerUrl = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof C7093x) && Intrinsics.areEqual(this.controllerUrl, ((C7093x) other).controllerUrl);
    }

    public int hashCode() {
        String str = this.controllerUrl;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "TestSuiteSettings(controllerUrl=" + this.controllerUrl + ')';
    }
}
