package com.amazon.aps.ads.util.adview;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: ApsAdViewBase.kt */
@Metadata(m29325k = 3, m29326mv = {1, 6, 0}, m29328xi = 48)
/* loaded from: classes.dex */
/* synthetic */ class ApsAdViewBase$verifyIsVisible$1 extends FunctionReferenceImpl implements Function2<Boolean, Boolean, Unit> {
    ApsAdViewBase$verifyIsVisible$1(Object obj) {
        super(2, obj, ApsAdViewBase.class, "notifyViewabilityAndSetIsVisible", "notifyViewabilityAndSetIsVisible(ZZ)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
        invoke(bool.booleanValue(), bool2.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, boolean z2) {
        ((ApsAdViewBase) this.receiver).notifyViewabilityAndSetIsVisible(z, z2);
    }
}
